public class Lasagna {
   public int expectedMinutesInOven() {
        return 40;
    }
    public int remainingMinutesInOven(int minutes){
            return 40 - minutes;
        }

    public int preparationTimeInMinutes( int camadas){
         return camadas * 2;
    }
  
        public int totalTimeInMinutes(int camadas, int minutes){
            return preparationTimeInMinutes(camadas) + minutes;       
        }
}
