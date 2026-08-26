public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
      public int expectedMinutesInOven() {
        return 40;
    }
    // TODO: define the 'remainingMinutesInOven()' method
        public int remainingMinutesInOven(int minutes){
            return 40 - minutes;
        }

    // TODO: define the 'preparationTimeInMinutes()' method

    public int preparationTimeInMinutes( int camadas){
         return camadas * 2;
    }
       
    

    // TODO: define the 'totalTimeInMinutes()' method
        public int totalTimeInMinutes(int camadas, int minutes){
            System.out.println("minutes = " + minutes);
            System.out.println("camadas = " + camadas);
            return preparationTimeInMinutes(camadas) + minutes;       
        }
}
