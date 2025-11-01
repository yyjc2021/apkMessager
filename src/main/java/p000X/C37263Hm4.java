package p000X;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.facebook.music.p079ui.musicshare.ProgressCircle;

/* renamed from: X.Hm4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37263Hm4 extends Animation {
    public float A00;
    public final ProgressCircle A01;

    public C37263Hm4(ProgressCircle progressCircle) {
        this.A01 = progressCircle;
        this.A00 = progressCircle.A00;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        float fA00 = AbstractC36435HSq.A00(360.0f, this.A00, f);
        ProgressCircle progressCircle = this.A01;
        progressCircle.A00 = fA00 % 360.0f;
        progressCircle.requestLayout();
    }
}
