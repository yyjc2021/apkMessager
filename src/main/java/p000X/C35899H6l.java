package p000X;

import android.view.View;

/* renamed from: X.H6l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35899H6l implements EA0 {

    /* renamed from: $t */
    public final int f2020$t;
    public final Object A00;

    public C35899H6l(C34229GDq c34229GDq, int i) {
        this.f2020$t = i;
        this.A00 = c34229GDq;
    }

    @Override // p000X.EA0
    public void BsJ(View view, String str, int i) {
        int i2 = this.f2020$t;
        C34229GDq c34229GDq = (C34229GDq) this.A00;
        View.OnClickListener onClickListener = i2 != 0 ? c34229GDq.A02 : c34229GDq.A03;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
