class ParkingSystem {

    int big;
        int small;
        int medium;

    public ParkingSystem(int big, int medium, int small) {
        this.small=small;
        this .big=big;
        this.medium=medium;
    }
    
    public boolean addCar(int carType) {
        if (carType==1 && big>0){
             big--;
            return true;
            

        }
        if(carType==2 && medium>0){
             medium--;
            return true;
           
        }
        if (carType==3&& small>0)
        {  small--;
            return true;
           
        }
        else{
            return false;
        }


        
    }
    public static void main (String args[])
    {
        
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */