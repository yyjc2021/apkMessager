package p000X;

import android.view.View;
import java.util.List;

/* loaded from: classes6.dex */
public final class CHK extends AbstractC40277J7w {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C26708CiH A01;
    public final /* synthetic */ CZD A02;
    public final /* synthetic */ CHQ A03;
    public final /* synthetic */ CHQ A04;
    public final /* synthetic */ List A05;

    public CHK(C26708CiH c26708CiH, CZD czd, CHQ chq, CHQ chq2, List list, int i) {
        this.A01 = c26708CiH;
        this.A05 = list;
        this.A02 = czd;
        this.A04 = chq;
        this.A00 = i;
        this.A03 = chq2;
    }

    @Override // p000X.AbstractC40277J7w
    public void A01(View view, float f) {
        int iA06 = AbstractC93754aD.A06(this.A05, 0) + C09670Ly.A01((AbstractC93754aD.A06(r1, AnonymousClass001.A05(r1)) - r3) * f);
        CZD czd = this.A02;
        int iMax = Math.max(czd.A01, czd.A02 - iA06);
        CHQ chq = this.A04;
        int i = this.A00;
        chq.A01 = i;
        chq.A00 = iMax;
        CHQ.A00(chq);
        CHQ chq2 = this.A03;
        chq2.A01 = i;
        chq2.A00 = iA06;
        CHQ.A00(chq2);
    }

    @Override // p000X.AbstractC40277J7w
    public void A02(View view, int i) {
        this.A01.A00 = i;
    }
}
