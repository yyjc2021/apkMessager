package p000X;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: X.K5d */
/* loaded from: classes8.dex */
public final class C42375K5d implements InterfaceC44423KwR {
    public final Scroller A00;
    public final Scroller A01;
    public final Scroller A02;

    public C42375K5d(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = new Scroller(context, EnumC39907Iwq.A02.value);
        this.A01 = new Scroller(context, EnumC39907Iwq.A03.value);
        this.A00 = new Scroller(context, EnumC39907Iwq.A08.value);
    }

    @Override // p000X.InterfaceC44423KwR
    public int Akk(Integer num) {
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        return JCN.A00(iA0E != 0 ? iA0E != 1 ? C0RG.A0j : C0RG.A1G : C0RG.A15);
    }

    @Override // p000X.InterfaceC44423KwR
    public Scroller BCF(Integer num) {
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        return iA0E != 0 ? iA0E != 1 ? this.A00 : this.A01 : this.A02;
    }
}
