package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        // Анонимный класс для сложения
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        // Лямбда-выражение для перевода строки в верхний регистр
        StringManipulator toUpperCase = str -> str.toUpperCase();

        // Ссылка на статический метод как Function<String, Integer>
        Function<String, Integer> uppercaseCounter = StringListProcessor::countUppercase;

        // Supplier<Integer> для случайного числа от 1 до 100
        Supplier<Integer> randomFrom1To100 = () -> RandomNumberGenerator.generateRandomNumber(1, 100);

        // Вызовы и вывод в консоль
        int sum = addition.operate(15, 27);
        System.out.println("Сумма (15 + 27): " + sum);

        String upperText = toUpperCase.manipulate("привет, java!");
        System.out.println("Верхний регистр: " + upperText);

        String text = "Привет Мир! Это Тестовая Строка.";
        int upperCount = uppercaseCounter.apply(text);
        System.out.println("Количество заглавных букв в \"" + text + "\": " + upperCount);

        int randomNum = randomFrom1To100.get();
        System.out.println("Случайное число (1..100): " + randomNum);
    }
}