package rendezvous.collection;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import rendezvous.entities.Thing;

public class Downloader {

	public static void Download(Thing thing) throws IOException {
		
		URL url = new URL(thing.getPath());
		
        BufferedImage img = ImageIO.read(url);
        
        File file = new File(thing.getDestination());
        if (!file.exists())
        		file.mkdirs();
        
        file = new File(thing.getDestination() + "/LB-WH-IPH6.jpg");
        ImageIO.write(img, "jpg", file);
	}
}
