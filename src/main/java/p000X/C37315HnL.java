package p000X;

import android.widget.ImageView;

/* renamed from: X.HnL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37315HnL extends ImageView {
    @Override // android.widget.ImageView, android.view.View
    public synchronized void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1775749243);
        super.onDetachedFromWindow();
        setImageDrawable(null);
        C0DX.A0C(167765547, iA06);
    }
}
