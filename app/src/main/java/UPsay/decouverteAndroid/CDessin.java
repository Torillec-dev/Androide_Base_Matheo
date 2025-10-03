package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class CDessin extends View {
    public CDessin(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }
    @Override
    public void onDraw (Canvas canvas) {
        Paint p = new Paint();
        /*définir la couleur de l’objet de dessin */
        p.setColor(Color.BLACK);
        /*définir son style en remplissage*/
        p.setStyle(android.graphics.Paint.Style.FILL);
        /*dessiner un rectangle qui occupe la totalité du View*/
        canvas.drawRect(0,0,getWidth(),getHeight(), p);
        /*définir une autre couleur pour dessiner un texte*/
        p.setColor(Color.GREEN);
        /*définir la taille du texte*/
        p.setTextSize(100);
        /*définir le centre du texte comme étant son origine*/
        p.setTextAlign(android.graphics.Paint.Align.CENTER);
/*dessiner le texte en positionnant son origine au centre
du
View */
        String texte = "Bonjour MONDE";
        canvas.drawText(texte, getWidth()/2, getHeight()/2, p);
        Bitmap b = BitmapFactory.decodeResource(getResources(),
                R.drawable.chat);
        canvas.drawBitmap(b, 200,200,p);
        Toast.makeText(getContext(), "Il faut saisir une heure",
                Toast.LENGTH_SHORT).show();
    }
}
