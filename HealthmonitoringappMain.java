public class HealthmonitoringappMain {
    public static void main (String args[]) {
        String []biomarkers = {
            "Body temperature",
            "Heart pulse rate",
            "Respiration rate",
        };
        
    int[] healthinfo = {34,130,30};
    int[] Safelimit = {38,110,16};
    
    int v = 0;
    while (v < healthinfo.length)
    {
        System.out.println(" Checking the biomarkers: " + healthinfo[v]);
        if (healthinfo[v] >= Safelimit[v])
        {
            System.out.println(" Health Warning very important:" + biomarkers[v] + " exceeds the safety level!!!" );
        }
        else{ System.out.println( biomarkers[v] + " Values within safe limits.");} 
        v++;
      }
    }  
} 
