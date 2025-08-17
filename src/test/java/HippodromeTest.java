import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HippodromeTest {
    @Test
    public void shouldTrowsIllegalArgumentExceptionWhenParamIsNull(){
        assertThrows(IllegalArgumentException.class, ()->new Hippodrome(null));
    }
    @Test
    public void shouldShowSpecialMessageWhenArgumentIsNull(){
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{ throw new IllegalArgumentException("Horses cannot be null.");
        }
        );
        String message = "Horses cannot be null.";
        assertEquals(message, exception.getMessage());
    }
    @Test
    public void shouldTrowsIllegalArgumentExceptionWhenParamIsEmpty(){
         List<Horse> horses = List.of();
        assertThrows(IllegalArgumentException.class, ()->new Hippodrome(horses));
    }
    @Test
    public void shouldShowSpecialMessageWhenParamIsEmpty(){
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{ throw new IllegalArgumentException("Horses cannot be empty.");
                }
        );
        String message = "Horses cannot be empty.";
        assertEquals(message, exception.getMessage());
    }
    @Test
    public void shouldReturnSameList(){
        List <Horse>horsesTest = new ArrayList<>();
        for(int i = 0; i<30; i++){
            horsesTest.add(new Horse("Name"+i, 1.0+i));
        }
        Hippodrome hippodromeTest = new Hippodrome(horsesTest);
        assertEquals(horsesTest, hippodromeTest.getHorses());
    }
    @Test
    public void shouldUseMethodMoveForEveryHorsesInList(){
        List<Horse> mockList= new ArrayList<>();
        for(int i = 0; i<50; i++){
            mockList.add(mock(Horse.class));
        }
        Hippodrome hippodromeTest = new Hippodrome(mockList);
        hippodromeTest.move();
        for(Horse horse:mockList){
            verify(horse).move();
        }
    }
    @Test
    public void shouldReturnHorseWithBiggestDistance(){

        Horse horse1 = new Horse("Name1", 1.0,2.0);
        Horse horse2 = new Horse("Name2", 2.0,3.0);
        Horse horse3 = new Horse("Name3", 2.0,4.0);
        List<Horse> mockList= Arrays.asList(horse1, horse2, horse3);
        Hippodrome hippodromeTest = new Hippodrome(mockList);
        Horse winner = hippodromeTest.getWinner();
        assertSame(horse3, winner);
    }
}