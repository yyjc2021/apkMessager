package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public final class DAl {
    public long A00;
    public InterfaceC162287iU A01;
    public InterfaceC162297iV A02;
    public E7D A03;
    public UBW A04;
    public InterfaceC165347no A05;
    public CharSequence A08;
    public CJ8 A06 = CJ8.REGULAR;
    public Integer A09 = C0RG.A00;
    public final LinkedList A0B = new LinkedList();
    public MigColorScheme A07 = LightColorScheme.A00();
    public boolean A0A = true;

    public static C58G A00(C58H c58h, DAl dAl) {
        c58h.A2P(dAl.A05());
        return c58h.A2N();
    }

    public static DAl A01() {
        return new DAl();
    }

    public static C1086658n A02(DAl dAl, MigColorScheme migColorScheme) {
        dAl.A07 = migColorScheme;
        InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
        C24750yX.A0K(interfaceC163557keA05, "null cannot be cast to non-null type com.facebook.mig.listitem.small.MigSmallListItem");
        C1086658n c1086658n = (C1086658n) interfaceC163557keA05;
        AbstractC272018e.A05(49622);
        return c1086658n;
    }

    public static void A03(DAl dAl, C49D c49d, int i) {
        dAl.A08(AbstractC480029j.A08(c49d, i));
    }

    public static void A04(DAl dAl, Object obj, int i) {
        dAl.A04 = new DRS(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163557ke A05() {
        UBW ubw;
        if (this.A0A && (ubw = this.A04) != null) {
            MigColorScheme migColorScheme = this.A07;
            String strA01 = AbstractC114355Yz.A01(this.A03, Arrays.asList(this.A05));
            E7D e7d = this.A03;
            List listAsList = Arrays.asList(this.A05);
            C24750yX.A0G(listAsList, 1);
            if (!(AbstractC12100Xa.A0Z(listAsList) instanceof AbstractC156937Xd)) {
                boolean z = e7d instanceof AbstractC156937Xd;
                A06(C5Z0.A00(ubw, null, migColorScheme, this.A08, null, strA01, z, AbstractC114355Yz.A02(this.A03, Arrays.asList(this.A05))));
            }
        }
        return AnonymousClass575.A00(new C1086658n(this.A01, this.A02, this.A03, this.A05, this.A06, this.A07, this.A08, this.A09, this.A00, this.A0A), this.A0B);
    }

    public void A06(InterfaceC162267iS interfaceC162267iS) {
        this.A0B.add(interfaceC162267iS);
    }

    public void A07(CharSequence charSequence) {
        this.A02 = AbstractC29281Ij.A0A(charSequence) ? null : AnonymousClass570.A00(charSequence);
    }

    public void A08(CharSequence charSequence) {
        C1083956z c1083956zA00 = AbstractC1083856y.A00(charSequence);
        C0CO.A02(c1083956zA00);
        this.A01 = c1083956zA00;
    }
}
