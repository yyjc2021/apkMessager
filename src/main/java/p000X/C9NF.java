package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.9NF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NF extends C1H4 {
    public final C176158Ke A00;
    public final MigColorScheme A01;
    public final ArrayList A02;
    public final FbUserSession A03;
    public final boolean A04;

    public C9NF(FbUserSession fbUserSession, C176158Ke c176158Ke, MigColorScheme migColorScheme, ArrayList arrayList, boolean z) {
        AbstractC165637oT.A1P(fbUserSession, c176158Ke, arrayList);
        C24750yX.A0G(migColorScheme, 5);
        this.A03 = fbUserSession;
        this.A00 = c176158Ke;
        this.A04 = z;
        this.A02 = arrayList;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H6 c2h6;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C2H6 c2h62 = null;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19000b));
        boolean z = this.A04;
        float f = z ? 50.0f : 100.0f;
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, f, zA1b ? 1 : 0);
        if (z) {
            c2h6 = new C2H6(AbstractC480029j.A02(c479229a));
        } else {
            c2h6 = null;
            c2h62 = new C2H6(AbstractC480029j.A01(c479229a));
        }
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, new C2H6(AbstractC480029j.A03(c479229a)), c2h62, new C2H6(AbstractC480029j.A01(c479229a)));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s6);
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            AbstractC200809ft abstractC200809ft = (AbstractC200809ft) it.next();
            MigColorScheme migColorScheme = this.A01;
            boolean z3 = abstractC200809ft instanceof C189888x0;
            String strA08 = AbstractC480029j.A08(anonymousClass655, z3 ? 2132035160 : abstractC200809ft instanceof C8x3 ? 2132035166 : abstractC200809ft instanceof C189908x2 ? 2132035155 : abstractC200809ft instanceof C189878wz ? 2132035169 : 2132035156);
            EnumC34131dQ enumC34131dQ = z3 ? ((C189888x0) abstractC200809ft).A00 : abstractC200809ft instanceof C8x3 ? ((C8x3) abstractC200809ft).A00 : abstractC200809ft instanceof C189908x2 ? ((C189908x2) abstractC200809ft).A00 : abstractC200809ft instanceof C189878wz ? ((C189878wz) abstractC200809ft).A00 : ((C189898x1) abstractC200809ft).A00;
            Integer num2 = C0RG.A01;
            Integer num3 = num;
            if (z3 ? ((C189888x0) abstractC200809ft).A02 : abstractC200809ft instanceof C8x3 ? ((C8x3) abstractC200809ft).A02 : abstractC200809ft instanceof C189908x2 ? ((C189908x2) abstractC200809ft).A02 : abstractC200809ft instanceof C189878wz ? ((C189878wz) abstractC200809ft).A02 : ((C189898x1) abstractC200809ft).A02) {
                num3 = num2;
            }
            AnonymousClass655.A00(new C25081BqA(enumC34131dQ, null, null, migColorScheme, num3, num2, strA08, new C90W(31, abstractC200809ft, this), Integer.MAX_VALUE), anonymousClass655, new C187138rF(abstractC200809ft, 28), zA1b);
            C176158Ke c176158Ke = this.A00;
            Integer numA00 = abstractC200809ft.A00();
            C24750yX.A0G(numA00, zA1b ? 1 : 0);
            String strA01 = C176158Ke.A01(numA00);
            Set set = c176158Ke.A0R;
            if (!set.contains(strA01)) {
                C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(c176158Ke.A0K);
                if (!C191188zH.A04(c191188zH)) {
                    AbstractC165637oT.A0n().A04(c191188zH.A01, "effects_entry_point_impression", strA01);
                }
                set.add(strA01);
            }
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA002, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), anonymousClass655.A01, null, null, null, null, null, null, c2h6, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
    }
}
