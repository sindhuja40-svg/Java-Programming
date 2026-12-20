public class SwitchCase2{
    public static void main(String []args){
//Traffic Light Simulator :
/*  'R': Print "Stop"
    'Y': Print "Slow down"
    'G': Print "Go"
    Any other character: Print "Invalid light color"*/
      char trafficSignal = 'G';
      switch(trafficSignal){
        case 'R':
            System.out.println("Stop");
            break;
        case 'Y':
            System.out.println("Slow Down");
            break;
        case 'G':
            System.out.println("Go");
            break;
        default:
            System.out.println("Invalid light color");

      }


    }
}