package p000X;

import com.google.android.material.appbar.AppBarLayout;

/* renamed from: X.TnW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59390TnW implements InterfaceC165527o8 {
    public final /* synthetic */ TH3 A00;

    public C59390TnW(TH3 th3) {
        this.A00 = th3;
    }

    @Override // p000X.InterfaceC163297kD
    public final void CID(AppBarLayout appBarLayout, int i) {
        TH3 th3 = this.A00;
        int i2 = th3.A03;
        int iA0D = AbstractC36435HSq.A0D(i, i2);
        if (i2 < i) {
            iA0D = -iA0D;
        }
        th3.A03 = i;
        th3.A01(iA0D);
    }
}
