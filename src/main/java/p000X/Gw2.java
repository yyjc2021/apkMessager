package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class Gw2 implements S2B {

    /* renamed from: $t */
    public final int f1937$t;
    public final Object A00;

    public Gw2(Object obj, int i) {
        this.f1937$t = i;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        C135536Wz c135536Wz;
        String str;
        switch (this.f1937$t) {
            case 0:
                C136426aV c136426aV = (C136426aV) this.A00;
                C29T c29t = C136426aV.A0a;
                c136426aV.AOh(null, C0RG.A00);
                return;
            case 1:
                c135536Wz = (C135536Wz) this.A00;
                int i = c135536Wz.A00;
                if (i < c135536Wz.A01 - 1) {
                    C135536Wz.A03(c135536Wz, i + 1);
                    C135536Wz.A06(c135536Wz, false);
                    str = "next";
                    break;
                } else {
                    return;
                }
            default:
                c135536Wz = (C135536Wz) this.A00;
                int i2 = c135536Wz.A00;
                if (i2 > 0) {
                    C135536Wz.A03(c135536Wz, i2 - 1);
                    C135536Wz.A06(c135536Wz, true);
                    str = "prev";
                    break;
                } else {
                    return;
                }
        }
        C135536Wz.A04(c135536Wz, str);
    }
}
