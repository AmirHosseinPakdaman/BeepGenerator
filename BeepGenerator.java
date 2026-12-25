import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.LineUnavailableException;

public class BeepGenerator
{
    public static void main(String[] args)
    {
	try
        {
            createTone(3000,100);
        }
        catch(LineUnavailableException e)
        {
            e.printStackTrace();
        }
    }
    
    public static void createTone(int frequency,int volume)
            throws LineUnavailableException
    {
        float rate = 44100;
        byte[] buffer;
        AudioFormat audioformat;
        
        buffer = new byte[1];
        audioformat = new AudioFormat(rate,8,1,true,false);
        
        SourceDataLine sourcedataline;
        sourcedataline = AudioSystem.getSourceDataLine(audioformat);
        sourcedataline.open(audioformat);
        sourcedataline.start();
        
        for(int i=0; i<rate; i++)
        {
            double angle = (i/rate)*frequency*2.0*Math.PI;
            buffer[0]=(byte)(Math.sin(angle)*volume);
            sourcedataline.write(buffer,0,1);
        }
        
        sourcedataline.drain();
        sourcedataline.stop();
        sourcedataline.close();
    }
}