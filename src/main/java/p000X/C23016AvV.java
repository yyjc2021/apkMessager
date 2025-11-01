package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.facebook.maps.FbStaticMapView;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.AvV */
/* loaded from: classes6.dex */
public final class C23016AvV extends Drawable {

    /* renamed from: $t */
    public final int f1037$t;
    public final Object A00;

    public C23016AvV(Object obj, int i) {
        this.f1037$t = i;
        this.A00 = obj;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        switch (this.f1037$t) {
            case 0:
                AbstractC37308Hn4 abstractC37308Hn4 = (AbstractC37308Hn4) this.A00;
                Drawable drawable = abstractC37308Hn4.A09;
                if (drawable == null) {
                    drawable = ((FbStaticMapView) abstractC37308Hn4).A04.getDrawable(C01892.fb_ic_info_circle_filled_16);
                    abstractC37308Hn4.A09 = drawable;
                }
                if (drawable != null) {
                    drawable.setBounds(abstractC37308Hn4.A06);
                    canvas.drawCircle(r1.centerX(), r1.centerY(), r1.width() >> 1, abstractC37308Hn4.A04);
                    abstractC37308Hn4.A09.setAlpha(76);
                    abstractC37308Hn4.A09.draw(canvas);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(canvas, 0);
                CZL czl = (CZL) this.A00;
                FrameLayout frameLayout = czl.A02;
                float f = (frameLayout != null ? czl.A03.A0X(frameLayout.getId()) : null) instanceof C34251de ? czl.A00 : 0.0f;
                czl.A00 = f;
                C27263Crb c27263Crb = czl.A08.A01;
                float f2 = f + c27263Crb.A01 + c27263Crb.A00 + 50.0f + 0.0f;
                AbstractC43351vP.A03(0.5f);
                AbstractC43351vP.A03(0.95f);
                AbstractC43351vP.A03(0.75f);
                AbstractC43351vP.A03(1.0f);
                LinearGradient linearGradient = new LinearGradient(0.0f, getBounds().bottom - f2, 0.0f, getBounds().bottom, new int[]{0, -16777216}, new float[]{0.0f, 0.6f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint();
                paint.setShader(linearGradient);
                canvas.drawRect(0.0f, getBounds().bottom - f2, getBounds().right, getBounds().bottom, paint);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 2 - this.f1037$t != 0 ? -1 : 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
