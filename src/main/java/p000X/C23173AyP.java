package p000X;

import android.animation.AnimatorSet;
import android.view.View;

/* renamed from: X.AyP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23173AyP extends C43621vt {
    public final /* synthetic */ C24651BjE A00;

    public C23173AyP(C24651BjE c24651BjE) {
        this.A00 = c24651BjE;
    }

    @Override // p000X.C43621vt, p000X.C4Hv
    public boolean A0R(C44C c44c) {
        View view;
        if (c44c == null || (view = c44c.A0I) == null) {
            return false;
        }
        int i = c44c.A05;
        if (i == -1) {
            i = c44c.A04;
        }
        view.setAlpha(0.0f);
        view.setY((-view.getHeight()) * 0.2f);
        AnimatorSet animatorSetA06 = AbstractC22363AkO.A06(view);
        animatorSetA06.setStartDelay(i * 75);
        C0ID.A00(animatorSetA06);
        return true;
    }
}
