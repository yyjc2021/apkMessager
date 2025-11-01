package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Ng */
/* loaded from: classes5.dex */
public final class C196379Ng extends C1H4 {
    public final FbUserSession A00;
    public final C1GB A01;
    public final InterfaceC187048r6 A02;
    public final C178458aD A03;
    public final MigColorScheme A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C196379Ng(FbUserSession fbUserSession, C1GB c1gb, InterfaceC187048r6 interfaceC187048r6, C178458aD c178458aD, MigColorScheme migColorScheme, boolean z) {
        AbstractC165637oT.A11(1, fbUserSession, c178458aD, interfaceC187048r6);
        C24750yX.A0G(migColorScheme, 5);
        this.A00 = fbUserSession;
        this.A03 = c178458aD;
        this.A01 = c1gb;
        this.A02 = interfaceC187048r6;
        this.A04 = migColorScheme;
        this.A07 = true;
        this.A08 = true;
        this.A05 = z;
        this.A06 = true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iAz7;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(65848);
        C179528cC c179528cC = (C179528cC) AbstractC165627oS.A12(AbstractC480329m.A00(c479229a), 68319);
        C178458aD c178458aD = this.A03;
        boolean z = c178458aD.A0B;
        C1290065y c1290065yA00 = c179528cC.A00(EnumC179518cB.A04, EnumC179498c9.A03, z, this.A07, this.A08, this.A05, this.A06);
        if (z) {
            iAz7 = AbstractC179568cG.A00(this.A02, C0RG.A00, AbstractC179558cF.A00(c178458aD.A0I, false, c178458aD.A0J, c178458aD.A07, c178458aD.A0F, false));
        } else {
            iAz7 = this.A04.Az7();
        }
        C41681s6 c41681s6 = c479229a.A06;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C179548cE c179548cE = new C179548cE(c41681s6, new C179538cD());
        C179538cD c179538cD = c179548cE.A01;
        c179538cD.A02 = 255;
        c179538cD.A00 = -1;
        c179548cE.A2P(iAz7);
        c179538cD.A06 = false;
        c179548cE.A2Q(c1290065yA00);
        c179548cE.A0R();
        c179548cE.A0Q();
        c26uA01.A2O(c179548cE);
        c26uA01.A2P(this.A01);
        c26uA01.A1G(C01882._name_removed__res_0x7f190015);
        c26uA01.A1H((int) Math.max(AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f190015), 0.0f));
        c26uA01.A2S(EnumC49622Gn.SPACE_AROUND);
        if (C101734oz.A00(this.A00)) {
            c26uA01.A1h(c41681s6.A0E(C178468aE.class, "TextBubbleComponent", -1933296085));
        }
        return c26uA01.A00;
    }
}
