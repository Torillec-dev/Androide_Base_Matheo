package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import android.os.Handler;

import androidx.annotation.Nullable;

public class CDessin extends View {
    float xText, yText;
    float x1=0, x2=0, y1, y2;
    int sizeTexte;
    Sensor accelerometre;
    OnTouchListener onTouchListener;

    public CDessin(Context context, AttributeSet attrs) {
        super(context, attrs);
        setOnTouchListener(onTouchListener);
        timerHandler.postDelayed(updateTimerThread, 10);
        setXYText (600,600);
        sizeTexte=0;
        SensorManager m	=	(SensorManager)	context.getSystemService (Context.SENSOR_SERVICE);
        accelerometre	=	m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        m.registerListener(mSensorEventListener,accelerometre, SensorManager.SENSOR_DELAY_UI);
    }
    public void setXYText (float x, float y){
        xText = x;
        yText = y;
    }
    Handler timerHandler = new Handler();
    Runnable updateTimerThread = new Runnable() {
        public void run() {
            timerHandler.postDelayed(this, 100);
            sizeTexte=(sizeTexte+10)%1000;
            invalidate(); // appel de onDraw pour redessiner
        }
    };


    {
        onTouchListener = new OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {

                float dx, dy;
                String direction;
                switch(event.getAction()) {
                    case(MotionEvent.ACTION_DOWN):
                        x1 = event.getX();
                        y1 = event.getY();
                        Log.i("pacman", "appuyé");
                        break;
                    case(MotionEvent.ACTION_UP): {
                        x2 = event.getX();
                        y2 = event.getY();
                        dx = x2-x1;
                        dy = y2-y1;
                        // Use dx and dy to determine the direction of the move
                        if(Math.abs(dx) > Math.abs(dy)) {
                            if(dx>0)
                                direction = "right";
                            else
                                direction = "left";
                        } else {
                            if(dy>0)
                                direction = "down";
                            else
                                direction = "up";
                        }
                        xText = event.getX();
                        yText = event.getY();
                        Log.i("pacman", "laché " + direction);
                        Log.i("pacman", "dx = " + dx +"; dy = " + dy);
                        break;
                    }
                }
                invalidate();
                return true;
            }
        };
    }


    /*@Override
    public boolean onTouchEvent(MotionEvent event){
        xText = event.getX();
        yText = event.getY();
        invalidate();
        return false;
    }*/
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
        p.setTextSize(sizeTexte);
/*dessiner le texte en positionnant son origine au centre
du
View */

        String texte = "Bonjour MONDE";
        canvas.drawText(texte, xText, yText, p);

        //dessine une image
        Bitmap b = BitmapFactory.decodeResource(getResources(), R.drawable.chat);
        canvas.drawBitmap(b, 200,200,p);
        //Toast.makeText(getContext(), "Il faut saisir une heure", Toast.LENGTH_SHORT).show();
    }
    final SensorEventListener mSensorEventListener	=	new
            SensorEventListener()	{
                public	void	onAccuracyChanged(Sensor	sensor,	int	accuracy)	{
                }
                public	void	onSensorChanged(SensorEvent sensorEvent)	{
                    //	Que	faire	en	cas	d'évènements	sur	le	capteur	?
                    int pencheH	=	-(int)(sensorEvent.values[0]);
                    Log.i("acce", "horizontale penche " + pencheH);
                    int pencheV	=	(int)(sensorEvent.values[1]);
                    Log.i("acce", "vertical penche " + pencheH);
                    int penche	= pencheH*pencheH+pencheV*pencheV;
                    Log.i("acce", "global penche " + pencheH);
                }
            };


}

