package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.JlS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C41669JlS {
    public static final int[] A02;
    public Bitmap A00;
    public ProgressBar A01;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16843067;
        iArrA1Z[1] = 16843068;
        A02 = iArrA1Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.drawable.Drawable, android.graphics.drawable.ShapeDrawable] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.graphics.drawable.LayerDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Drawable A01(Drawable drawable, boolean z) {
        ?? shapeDrawable;
        boolean z2;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                Drawable drawable2 = layerDrawable.getDrawable(i);
                if (id != 16908301) {
                    z2 = false;
                    if (id == 16908303) {
                        z2 = true;
                    }
                }
                drawableArr[i] = A01(drawable2, z2);
            }
            shapeDrawable = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                shapeDrawable.setId(i2, layerDrawable.getId(i2));
                shapeDrawable.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                shapeDrawable.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                shapeDrawable.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                shapeDrawable.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                shapeDrawable.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                shapeDrawable.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                shapeDrawable.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                shapeDrawable.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                shapeDrawable.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
            }
        } else {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.A00 == null) {
                this.A00 = bitmap;
            }
            shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
        }
        return shapeDrawable;
    }

    public void A02(AttributeSet attributeSet, int i) {
        ProgressBar progressBar = this.A01;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(progressBar.getContext(), attributeSet, A02, i, 0);
        Drawable drawableA02 = c1072451yA0b.A02(0);
        if (drawableA02 != null) {
            if (drawableA02 instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableA02;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableA01 = A01(animationDrawable.getFrame(i2), true);
                    drawableA01.setLevel(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                    animationDrawable2.addFrame(drawableA01, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                drawableA02 = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(drawableA02);
        }
        Drawable drawableA022 = c1072451yA0b.A02(1);
        if (drawableA022 != null) {
            progressBar.setProgressDrawable(A01(drawableA022, false));
        }
        c1072451yA0b.A02.recycle();
    }
}
