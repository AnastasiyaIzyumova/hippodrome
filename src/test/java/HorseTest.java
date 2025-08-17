import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HorseTest {

        @Test
        public void shouldTrowExceptionIfNameIsNull(){
            assertThrows(IllegalArgumentException.class, ()-> new Horse(null, 1.0, 1.0));
        }
        @Test
        public void shouldShowSpecialMessageIfNameArgumentIsNull(){
            Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, 1.0, 1.0)
            );
            assertEquals("Name cannot be null.", exception.getMessage());
        }
        @ParameterizedTest
        @ValueSource(strings={"", " ", "  ", "\t", "\n\r"})
        public void shouldTrowsExceptionWhenNameParamInConstructorHaveEmptyAndWhitespaceString(String firstParam){
            assertThrows(IllegalArgumentException.class, () -> {new Horse(firstParam, 0.1, 0.2);
            });
        }
        @ParameterizedTest
        @ValueSource(strings={"", " ", "  ", "\t", "\n\r"})
        public void shouldShowSpecialMessageWhenNameParamConstructorHaveEmptyAndWhitespaceString(String firstParam){
            Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(firstParam, 1.0, 1.0)
);
            assertEquals("Name cannot be blank.", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(ints={-1, -100})
        public void shouldTrowsExceptionWhenSpeedParamInConstructorIsNegative (int secondParam){
            String name ="Name";
            assertThrows(IllegalArgumentException.class, () -> {new Horse(name, secondParam, 0.2);
            });
        }
        @ParameterizedTest
        @ValueSource(ints={-1, -100})
        public void shouldShowSpecialMessageWhenSpeedParamInConstructorIsNegative(int secondParam){
            String name ="Name";
            Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, secondParam, 1.0));
            assertEquals("Speed cannot be negative.", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(ints={-1, -100})
        public void shouldTrowsExceptionWhenDistanceParamInConstructorIsNegative(int thirdParam){
            String name ="Name";
            assertThrows(IllegalArgumentException.class, () -> {new Horse(name, 1.0, thirdParam);
            });
        }
        @ParameterizedTest
        @ValueSource(ints={-1, -100})
        public void shouldShowSpecialMessageWhenDistanceParamInConstructorIsNegative(int thirdParam){
            String name ="Name";
            Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, 1.0, thirdParam));
            assertEquals("Distance cannot be negative.", exception.getMessage());
        }


        @Test
    public void shouldReturnNameParam() {
        Horse testHorse = new Horse("Name", 1.0, 2.0);
        String result = testHorse.getName();
        assertEquals("Name", result);
    }

    @Test
    public void shouldReturnSpeedParam() {
        Horse testHorse = new Horse("Name", 1.0, 2.0);
        Double result = testHorse.getSpeed();
        assertEquals(1.0, result);
    }

    @Test
    public void shouldReturnDistanceParam() {
        Horse testHorse = new Horse("Name", 1.0, 2.0);
        Double result = testHorse.getDistance();
        assertEquals(2.0, result);
    }

    @Test
    public void shouldReturnNullWhenMethodHaveOnlyTwoParam() {
        Horse testHorse = new Horse("Name", 1.0);
        Double distance = testHorse.getDistance();
        assertEquals(0, distance);
    }

    @Test
    public void shouldTestThatMethodUseGetRandomDoubleWithSpecialParam() {
        try (MockedStatic<Horse> mockedStatic = mockStatic(Horse.class)) {
            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(0.5);
            Horse horse = new Horse("Name", 5.0, 10.0);
            horse.move();
            mockedStatic.verify(() -> Horse.getRandomDouble(0.2, 0.9), times(1));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.3, 0.7, 0.9})
    void testMoveWithParameterized(double mockRandomValue) {
        try (MockedStatic<Horse> mocked = mockStatic(Horse.class)) {
            mocked.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(mockRandomValue);
            Horse horse = new Horse("Name", 16.0, 10.0);
            horse.move();
            assertEquals(10.0 + 16.0 * mockRandomValue, horse.getDistance());
            mocked.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }
}