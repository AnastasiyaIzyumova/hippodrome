import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

@Disabled("Метод отключен")
@Test
@Timeout(value = 22, unit = TimeUnit.SECONDS)
    public void methodExecutesInUnder22Seconds(){
    try{
        Thread.sleep(1000);
    }catch(InterruptedException e){
        Thread.currentThread().interrupt();
    }
}
}