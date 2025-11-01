package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFo {
    /* JADX WARN: Removed duplicated region for block: B:50:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC163557ke A00(C33907Fxw c33907Fxw, GLA gla, MigColorScheme migColorScheme) {
        E7D e7dA01;
        Object objA00;
        ImmutableList immutableListM410of;
        CharSequence charSequence;
        InterfaceC162267iS interfaceC162267iS;
        C109995Dq c109995Dq;
        G5M g5m = (G5M) AbstractC272018e.A05(100690);
        g5m.A05 = migColorScheme;
        g5m.A04 = EnumC1083756x.REGULAR;
        CharSequence charSequence2 = gla.A08;
        C5DS c5ds = null;
        if (!AbstractC29281Ij.A09(charSequence2)) {
            c5ds = new C5DS();
            Preconditions.checkNotNull(charSequence2);
            c5ds.A00 = charSequence2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        g5m.A01 = c5ds;
        EnumC34131dQ enumC34131dQ = gla.A00;
        if (enumC34131dQ != null) {
            C24750yX.A0G(migColorScheme, 0);
            e7dA01 = AbstractC27822D5y.A01(enumC34131dQ, migColorScheme, "");
        } else {
            e7dA01 = gla.A01;
        }
        g5m.A03 = e7dA01;
        Boolean bool = gla.A05;
        if (bool == null) {
            objA00 = gla.A03;
            if (objA00 == null) {
                immutableListM410of = ImmutableList.m410of();
            }
            Preconditions.checkNotNull(immutableListM410of);
            g5m.A06 = immutableListM410of;
            if (gla.A02 != null) {
                Gv2 gv2 = new Gv2(gla, c33907Fxw, 21);
                CharSequence charSequence3 = gla.A06;
                if (charSequence3 == null) {
                    charSequence3 = charSequence2;
                }
                g5m.A00 = new C57A(AbstractC50172Iv.A02(migColorScheme, 0.0f), gv2, null, charSequence3, null, "android.widget.Button", migColorScheme.hashCode(), false, false);
            }
            charSequence = gla.A07;
            if (charSequence != null) {
                if (AbstractC29281Ij.A0A(charSequence) || AbstractC29281Ij.A09(charSequence)) {
                    c109995Dq = null;
                } else {
                    c109995Dq = new C109995Dq();
                    c109995Dq.A00 = charSequence;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                g5m.A02 = c109995Dq;
            }
            Preconditions.checkNotNull(g5m.A01);
            Preconditions.checkNotNull(g5m.A06);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = 0L;
            c1083656wA0c.A03(g5m.A01);
            c1083656wA0c.A04(g5m.A04);
            c1083656wA0c.A02 = g5m.A02;
            c1083656wA0c.A03 = g5m.A03;
            c1083656wA0c.A06(g5m.A06);
            c1083656wA0c.A05(g5m.A05);
            InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
            interfaceC162267iS = g5m.A00;
            if (interfaceC162267iS != null) {
                g5m.A07.add(interfaceC162267iS);
            }
            return AnonymousClass575.A00(interfaceC163557keA00, g5m.A07);
        }
        objA00 = D12.A00(migColorScheme, charSequence2.toString(), "", bool.booleanValue());
        immutableListM410of = ImmutableList.m411of(objA00);
        Preconditions.checkNotNull(immutableListM410of);
        g5m.A06 = immutableListM410of;
        if (gla.A02 != null) {
        }
        charSequence = gla.A07;
        if (charSequence != null) {
        }
        Preconditions.checkNotNull(g5m.A01);
        Preconditions.checkNotNull(g5m.A06);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A00 = 0L;
        c1083656wA0c2.A03(g5m.A01);
        c1083656wA0c2.A04(g5m.A04);
        c1083656wA0c2.A02 = g5m.A02;
        c1083656wA0c2.A03 = g5m.A03;
        c1083656wA0c2.A06(g5m.A06);
        c1083656wA0c2.A05(g5m.A05);
        InterfaceC163557ke interfaceC163557keA002 = c1083656wA0c2.A00();
        interfaceC162267iS = g5m.A00;
        if (interfaceC162267iS != null) {
        }
        return AnonymousClass575.A00(interfaceC163557keA002, g5m.A07);
    }
}
