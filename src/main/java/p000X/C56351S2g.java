package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.S2g */
/* loaded from: classes11.dex */
public final class C56351S2g extends Drawable {
    public long A00;
    public Context A01;
    public Choreographer.FrameCallback A02;
    public Choreographer A03;
    public TBG A04;
    public List A05;
    public List A06;
    public List A07;

    public static final float A00(float f, float f2) {
        C08020Dh c08020Dh = AbstractC08010Dg.A00;
        C24750yX.A0G(c08020Dh, 0);
        C23170ue c23170ue = new C23170ue();
        c23170ue.impl = c08020Dh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC18590mV.A00((((((float) c23170ue.nextGaussian()) - (-2.8f)) / (2.8f - (-2.8f))) * (f2 - f)) + f, Math.min(f, f2), Math.max(f, f2));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Iterator it = this.A07.iterator();
        while (it.hasNext()) {
            ((TF6) it.next()).A00(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            ((Paint) it.next()).setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw AnonymousClass001.A0q("ConfettiDrawable doesn't support ColorFilters.");
    }
}
