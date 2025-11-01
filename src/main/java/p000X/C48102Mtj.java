package p000X;

import android.view.View;

/* renamed from: X.Mtj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48102Mtj {
    public int A00;
    public int A01;
    public int A02;
    public View A03;

    public static final void A00(C48102Mtj c48102Mtj) {
        View view = c48102Mtj.A03;
        view.offsetTopAndBottom(c48102Mtj.A02 - (view.getTop() - c48102Mtj.A01));
        view.offsetLeftAndRight(-(view.getLeft() - c48102Mtj.A00));
    }
}
