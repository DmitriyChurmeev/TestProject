package ru.pro.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация может быть применена к методам для запуска тестов
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Test {


    /**
     * Приоритет выполнения теста, чем выше значение тем раньше будет выполняться тест
     * Значение по умолчанию 5
     * минимальный 1
     * максимальный 10
     * </p>
     * Примечание: можно было использовать валидацию @Max (или иные способы)
     * но в этом случае нужны дополнительные зависимости, которые кажется пока излишне на данном этапе
     * Или проверкой через рефлексию, но более удобно такую проверку проводить на этапе компиляции.
     * Использование enum оптимальное решение, чтобы были заданы оптимальные валидные значения.
     * При условии, что в будущем не будут добавляться новые значения
     */
    PriorityValue priority() default PriorityValue.VALUE_5;

    enum PriorityValue {
        VALUE_1(1),
        VALUE_2(2),
        VALUE_3(3),
        VALUE_4(4),
        VALUE_5(5),
        VALUE_6(6),
        VALUE_7(7),
        VALUE_8(8),
        VALUE_9(9),
        VALUE_10(10);

        private final int priority;

        PriorityValue(int priority) {
            this.priority = priority;
        }

        public Integer getPriority() {
            return priority;
        }
    }


}
