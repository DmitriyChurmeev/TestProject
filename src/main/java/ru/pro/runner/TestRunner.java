package ru.pro.runner;

import ru.pro.annotations.AfterSuite;
import ru.pro.annotations.AfterTest;
import ru.pro.annotations.BeforeSuite;
import ru.pro.annotations.BeforeTest;
import ru.pro.annotations.CsvSource;
import ru.pro.annotations.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestRunner {

    public static void runTests(Class classForTest) {
        try {
            Constructor<?> constructor = classForTest.getDeclaredConstructor();
            Object instance = constructor.newInstance();
            Method[] methods = classForTest.getMethods();

            Optional<Method> afterSuite = getOneStaticMethodByAnnotation(methods, AfterSuite.class);
            Optional<Method> beforeSuite = getOneStaticMethodByAnnotation(methods, BeforeSuite.class);

            Optional<Method> afterMethod = getOneStaticMethodByAnnotation(methods, AfterTest.class);
            Optional<Method> beforeMethod = getOneStaticMethodByAnnotation(methods, BeforeTest.class);

            if (beforeSuite.isPresent()) {
                beforeSuite.get().invoke(instance, null);
            }

            for (Method method: getSortTestMethodWithAnnotation(methods)) {
                runMethod(instance, method, beforeMethod.orElse(null), afterMethod.orElse(null));
            }

            if (afterSuite.isPresent()) {
                afterSuite.get().invoke(instance, null);
            }

            for (Method method: getAnnotationMethod(methods, CsvSource.class)) {
                runCsvMethod(instance, method);
            }

        } catch (Exception e) {
            throw new RuntimeException("Ошибка при выполнении теста!", e);
        }


    }

    private static void runCsvMethod(Object instance, Method method) throws InvocationTargetException, IllegalAccessException {
        String value = method.getAnnotation(CsvSource.class).value();
        List<String> values = Arrays.stream(value.split(","))
                .map(String::trim)
                .collect(Collectors.toList());



        if (values.size() != method.getParameterCount()) {
            throw new RuntimeException("Метод содержит не верное количество аргументов");
        }
        List<Object> args = new ArrayList<>();

        for (int i = 0; i < values.size(); i++) {
            Parameter parameter = method.getParameters()[i];

            args.add(cast(parameter.getType(), values.get(i)));
        }

        method.invoke(instance, args.toArray());

    }

    /**
     * Конвертирует параметр в нужный тип
     * @param paramType тип параметра
     * @param value строка
     * @return тип параметра
     */
    private static Object cast(Class<?> paramType, String value) {
        if (Integer.class.equals(paramType) || int.class.equals(paramType)) {
            return Integer.parseInt(value);
        } else if (Long.class.equals(paramType) || long.class.equals(paramType)) {
            return Long.parseLong(value);
        } else if (Float.class.equals(paramType) || float.class.equals(paramType)) {
            return Float.parseFloat(value);
        } else if (Double.class.equals(paramType) || double.class.equals(paramType)) {
            return Double.parseDouble(value);
        } if (String.class.equals(paramType)) {
            return value;
        } else if (Boolean.class.equals(paramType) || boolean.class.equals(paramType)) {
            return Boolean.parseBoolean(value);
        } else {
            throw new RuntimeException("Не известный тип параметра");
        }
    }

    private static void runMethod(Object instance, Method method, Method beforeMethod, Method afterMethod) throws InvocationTargetException, IllegalAccessException {
        if (beforeMethod != null) {
            beforeMethod.invoke(instance, null);
        }

        method.invoke(instance, null);

        if (afterMethod != null) {
            afterMethod.invoke(instance, null);
        }
    }

    /**
     * Возвращает отсортированный по приоритету методы с аннотацией Test
     * @param methods массив методов
     * @return список методов с аннотацией Test
     */
    private static List<Method> getSortTestMethodWithAnnotation(Method[] methods) {
        return getAnnotationMethod(methods, Test.class).stream()
                .sorted((m1, m2) -> m2.getAnnotation(Test.class).priority().getPriority().compareTo(m1.getAnnotation(Test.class).priority().getPriority()))
                .collect(Collectors.toList());
    }

    /**
     * Возвращает методы с аннотацией
     * @param methods массив методов
     * @param annotationClass аннотация
     * @return методы с аннотацией
     */
    private static List<Method> getAnnotationMethod(Method[] methods, Class annotationClass) {
        return Stream.of(methods)
                .filter(m -> m.isAnnotationPresent(annotationClass))
                .collect(Collectors.toList());
    }


    private static Optional<Method> getOneStaticMethodByAnnotation(Method[] methods, Class annotationClass) {
        List<Method> methodList = Stream.of(methods)
                .filter(m -> m.isAnnotationPresent(annotationClass))
                .collect(Collectors.toList());

        if (methodList.isEmpty()) {
            return Optional.empty();
        }

        if (methodList.size() > 1) {
            throw new RuntimeException("Метод с @AfterSuite больше одного");
        }

        Method method = methodList.get(0);

        if (!Modifier.isStatic(method.getModifiers())) {
            throw new RuntimeException("Метод с @AfterSuite должен быть статическим");
        }

        return Optional.of(method);
    }



}
