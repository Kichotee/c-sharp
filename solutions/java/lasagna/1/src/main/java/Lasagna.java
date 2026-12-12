public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    int timeToCook = 40;
    int layerPrepTime = 2;

    int prepTime;
    public int  expectedMinutesInOven(){
        return timeToCook;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int timePassed){
        int timeLeft = timeToCook - timePassed;
        if(timeLeft<0){
            return 0;
        }
        return timeLeft;
    }

    // TODO: define the 'preparationTimeInMinutes()' method

    public int preparationTimeInMinutes(int layers){
        prepTime = layerPrepTime * layers;
        return prepTime;
    }

    // TODO: define the 'totalTimeInMinutes()' method

    public int totalTimeInMinutes(int layers, int timeInOven){
        
        int prepTime = preparationTimeInMinutes(layers);
        return (timeInOven + prepTime);
    }

    
}
