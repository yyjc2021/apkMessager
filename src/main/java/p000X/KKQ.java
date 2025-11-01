package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKQ implements InterfaceC44386Kvp {
    public Integer A00;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        boolean zA0V = C24750yX.A0V(context, interfaceC44222Kt4);
        Integer num = this.A00;
        if (num == null) {
            num = C0RG.A00;
        }
        int iA00 = (int) AbstractC41928Jrt.A00(interfaceC44222Kt4, C0RG.A0c);
        C42756KKd c42756KKd = new C42756KKd(S2E.A2G, C0RG.A15);
        S2E s2e = S2E.A2o;
        Integer num2 = C0RG.A00;
        C42756KKd c42756KKd2 = new C42756KKd(s2e, num2);
        C42756KKd c42756KKd3 = new C42756KKd(s2e, C0RG.A0j);
        Integer num3 = C0RG.A01;
        KKZ kkz = new KKZ(num2, num3, num3);
        C24750yX.A0G(num3, 16);
        C24750yX.A0G(num2, 17);
        C40356JAz c40356JAz = new C40356JAz();
        c40356JAz.A0D = c42756KKd;
        c40356JAz.A0J = 5;
        c40356JAz.A0I = 5;
        c40356JAz.A05 = zA0V ? 1 : 0;
        c40356JAz.A06 = zA0V ? 1 : 0;
        c40356JAz.A0C = c42756KKd2;
        c40356JAz.A0G = 5;
        c40356JAz.A0F = 5;
        c40356JAz.A01 = zA0V ? 1 : 0;
        c40356JAz.A0E = c42756KKd3;
        c40356JAz.A0L = 5;
        c40356JAz.A0K = 5;
        c40356JAz.A0O = num3;
        c40356JAz.A0N = num2;
        c40356JAz.A07 = 52;
        c40356JAz.A09 = 16;
        c40356JAz.A0A = 12;
        c40356JAz.A04 = 16;
        c40356JAz.A02 = 12;
        c40356JAz.A0B = kkz;
        c40356JAz.A08 = 12;
        c40356JAz.A0M = num;
        c40356JAz.A03 = 12;
        c40356JAz.A0H = num3;
        c40356JAz.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40356JAz;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KKQ) && this.A00 == ((KKQ) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        if (num != null) {
            return AbstractC41126Jcb.A00(num);
        }
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsListCellVariant(headlineMaxLinesOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", headlineTextColorOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", bodyMaxLinesOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", bodyTextColorOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", metaMaxLinesOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", metaTextColorOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", startAddOnVerticalAlignmentOverride=");
        return AbstractC22360AkL.A0t(AbstractC41126Jcb.A01(this.A00), sbA0k);
    }
}
