package az.ingress.msidtech.schedule;


import az.ingress.msidtech.entity.Teacher;
import az.ingress.msidtech.event.BirthdayEvent;
import az.ingress.msidtech.repository.TeacherRepository;
import az.ingress.msidtech.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BirthdayScheduler {

    private final TeacherRepository teacherRepository;
    private final RabbitTemplate rabbitTemplate;

    private static final String NOTIFICATIONS_EXCHANGE = "notifications.events.x";
    private static final String ROUTING_KEY = "birthday.teacher";

    @Scheduled(cron = "0 0 8 * * *")
    public void checkBirthdaysAndSend() {
        LocalDate today = LocalDate.now();

        List<Teacher> birthdayTeachers = teacherRepository.findAllByBirthDate(today);

        for (Teacher t : birthdayTeachers) {
            BirthdayEvent event = new BirthdayEvent();
            event.setTeacherId(t.getId());
            event.setTeacherName(t.getName());
            event.setTeacherSurName(t.getSurName());
            event.setEmail(t.getEmail());
            event.setMessage("Happy Birthday " + t.getName() + " " + t.getSurName() + "! 🎉");

            rabbitTemplate.convertAndSend(NOTIFICATIONS_EXCHANGE, ROUTING_KEY, event);
        }
    }
}