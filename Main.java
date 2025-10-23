package hw.stream_api2;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
        for (int i = 0; i < 10_000_000; i++) {
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }
        // Количество несовершеннолетних (т.е. людей младше 18 лет)
        long count = persons.stream()
                .filter(v -> v.getAge() < 18)
                .count();
        System.out.println(count);

        // Список фамилий призывников (т.е. мужчин от 18 и до 27 лет)
        List<String> list1 = persons.stream()
                .filter(x -> x.getAge() >= 18 && x.getAge() < 27)
                .filter(x -> x.getSex() == Sex.MAN)
                .map(Person::getFamily)
                .collect(Collectors.toList());
        System.out.println(list1);

        // Отсортированный по фамилии список потенциально работоспособных людей
        // с высшим образованием в выборке (т.е. людей с высшим образованием
        // от 18 до 60 лет для женщин
        // и до 65 лет для мужчин)
        List<Person> list2 = persons.parallelStream()
                .filter(x -> x.getAge() >= 18 && x.getEducation() == Education.HIGHER)
                .filter(x -> (x.getAge() <= (x.getSex() == Sex.WOMAN ? 60 : 65)))
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());
        System.out.println(list2);
    }
}
