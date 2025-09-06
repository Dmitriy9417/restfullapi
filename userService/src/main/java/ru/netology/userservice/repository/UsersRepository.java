package ru.netology.userservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.userservice.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UsersRepository {
    private final Map<Integer, User> userRepository = new ConcurrentHashMap<>();

    public UsersRepository() {
        repoInit();
    }

    public Optional<User> getUserById(int id) {
        return Optional.ofNullable(userRepository.get(id));
    }

    public List<User> getAllUsers(){
        return new ArrayList<>(userRepository.values());
    }

    private void repoInit() {
        User user1 = new User(1, "Григорий", "Шмелев", "г.Санкт-Петербург,Невский 101", "+79111119194", "g.shmel@yandex.ru");
        User user2 = new User(2, "Дмитрий", "Медведев", "г.Москва, ул.Ленина 101", "89519843311", "medved.d@kremlin.ru");
        User user3 = new User(3, "Владимир", "Пресняков", "г.Новосибирск, ул.Пушкина 1", "+79684443311", "presnV@mail.ru");
        userRepository.put(1, user1);
        userRepository.put(2, user2);
        userRepository.put(3, user3);

    }
}

