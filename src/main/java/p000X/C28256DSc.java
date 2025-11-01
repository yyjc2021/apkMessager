package p000X;

import android.view.View;

/* renamed from: X.DSc */
/* loaded from: classes6.dex */
public final class C28256DSc implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1320$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28256DSc(int i, Object obj, Object obj2, Object obj3) {
        this.f1320$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        BT7 bt7;
        View.OnClickListener onClickListener;
        if (this.f1320$t == 0) {
            ((LE1) this.A00).A00((HTZ) this.A01, (InterfaceC44543KyP) this.A02);
            return;
        }
        BW6 bw6 = (BW6) this.A00;
        if (bw6 != null && (bt7 = bw6.A02) != null && (onClickListener = bt7.A00) != null) {
            onClickListener.onClick((View) this.A01);
        }
        AbstractC22352AkD.A1Q(this.A02);
    }
}
