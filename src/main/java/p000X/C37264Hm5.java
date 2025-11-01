package p000X;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.facebook.widget.SwitchCompat;

/* renamed from: X.Hm5 */
/* loaded from: classes8.dex */
public final class C37264Hm5 extends Animation {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ SwitchCompat A02;

    public C37264Hm5(SwitchCompat switchCompat, float f, float f2) {
        this.A02 = switchCompat;
        this.A01 = f;
        this.A00 = f2;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        SwitchCompat switchCompat = this.A02;
        switchCompat.A00 = this.A01 + (this.A00 * f);
        switchCompat.invalidate();
    }
}
