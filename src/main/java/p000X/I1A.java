package p000X;

import android.text.Layout;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I1A extends AbstractC37931I1b {
    public EnumC39791Iuy A00;
    public C40878JWg A01;
    public C40878JWg A02;
    public C40878JWg A03;
    public EnumC39737Iu6 A04;
    public EnumC39830Ivb A05;
    public EnumC40022Iym A06;
    public EnumC40022Iym A07;
    public CharSequence A08;
    public CharSequence A09;
    public CharSequence A0A;
    public Integer A0B;
    public List A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final C41921Jrm A0G;
    public final C41921Jrm A0H;
    public final C41921Jrm A0I;
    public final C26u A0J;

    public I1A(C41681s6 c41681s6) {
        super(c41681s6);
        this.A0J = C26D.A01(c41681s6, "FDSTextPairing", 0);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(EnumC41571rt.A1X);
        this.A0H = c41921JrmA00;
        C40878JWg c40878JWg = new C40878JWg();
        c40878JWg.A03 = EnumC49622Gn.SPACE_BETWEEN;
        this.A02 = c40878JWg;
        this.A0B = C0RG.A00;
        this.A0G = C41921Jrm.A00();
        this.A01 = new C40878JWg();
        C41921Jrm c41921JrmA002 = C41921Jrm.A00();
        c41921JrmA002.A06(EnumC41571rt.A20);
        this.A0I = c41921JrmA002;
        this.A03 = new C40878JWg();
        this.A04 = EnumC39737Iu6.A02;
        this.A05 = EnumC39830Ivb.A07;
        this.A0E = true;
        this.A0F = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC44609KzT A00(EnumC39791Iuy enumC39791Iuy, JT8 jt8, EnumC39830Ivb enumC39830Ivb, EnumC40022Iym enumC40022Iym, C40831JUi c40831JUi, C41681s6 c41681s6, CharSequence charSequence, Integer num, boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        boolean z5;
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        i14A08.A06 = charSequence;
        i14A08.A04 = enumC40022Iym;
        i14A08.A05 = c40831JUi;
        switch (num.intValue()) {
            case 0:
                str = "HEADLINE";
                break;
            case 1:
                str = "BODY";
                break;
            default:
                str = "META";
                break;
        }
        AbstractC37931I1b.A02(i14A08).A29(str);
        i14A08.A0o(z2);
        i14A08.A07 = null;
        if (z3) {
            z5 = AbstractC879047q.A00(c41681s6.A0C);
        }
        i14A08.A0p(z5);
        i14A08.A0k(null);
        C24750yX.A0G(enumC39830Ivb, 0);
        i14A08.A03 = enumC39830Ivb;
        i14A08.A0n(str);
        C1GB c1gb = jt8.A00;
        if (c1gb == null && jt8.A01 == null) {
            float fA00 = z4 ? 16.0f : AbstractC41930Jrv.A00(enumC39791Iuy, c41681s6);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            if (z) {
                fA00 = 0.0f;
            }
            i14A08.A0e(anonymousClass277, fA00);
        }
        if (c1gb == null && jt8.A01 == null) {
            return i14A08;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2R(jt8.A02);
        anonymousClass273A00.A2S(jt8.A03);
        anonymousClass273A00.A0s(z ? 0.0f : AbstractC41930Jrv.A00(enumC39791Iuy, c41681s6));
        anonymousClass273A00.A2P(c1gb);
        AbstractC42040JuP.A0D(CallerContext.A08, i14A08, anonymousClass273A00);
        anonymousClass273A00.A2P(jt8.A01);
        K67 k67 = new K67();
        k67.A00 = anonymousClass273A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k67;
    }

    public static final EnumC40022Iym A01(EnumC39791Iuy enumC39791Iuy) {
        int iOrdinal = enumC39791Iuy.ordinal();
        if (iOrdinal == 0) {
            return EnumC40022Iym.A0M;
        }
        if (iOrdinal == 1) {
            return EnumC40022Iym.A0N;
        }
        if (iOrdinal == 2) {
            return EnumC40022Iym.A0O;
        }
        if (iOrdinal == 3) {
            return EnumC40022Iym.A0Q;
        }
        throw AnonymousClass002.A05(enumC39791Iuy, "Invalid FDSHierarchyLevel Level: ", AnonymousClass001.A0k());
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x014e  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        boolean z;
        C24750yX.A0G(c40334JAd, 0);
        EnumC39791Iuy enumC39791Iuy = this.A00;
        C26u c26u = null;
        if (enumC39791Iuy != null) {
            if (!this.A0E) {
                this.A0J.A0v(AbstractC41930Jrv.A01(EnumC40031Iyv.A1i, super.A04));
            }
            if (this.A04 == EnumC39737Iu6.A03) {
                C41681s6 c41681s6 = super.A04;
                Integer num = C0RG.A0C;
                InterfaceC44609KzT interfaceC44609KzTA00 = A00(enumC39791Iuy, this.A03.A00(), this.A05, A01(enumC39791Iuy), this.A0I.A02(), c41681s6, this.A0A, num, true, false, !this.A0F, false);
                if (interfaceC44609KzTA00 != null) {
                    this.A0J.A2O(interfaceC44609KzTA00.ACd(c40334JAd));
                    z = true;
                } else {
                    z = false;
                }
                C41681s6 c41681s62 = super.A04;
                boolean z2 = !z;
                Integer num2 = C0RG.A00;
                CharSequence charSequence = this.A09;
                C40831JUi c40831JUiA02 = this.A0H.A02();
                JT8 jt8A00 = this.A02.A00();
                EnumC40022Iym enumC40022IymA01 = this.A07;
                if (enumC40022IymA01 == null) {
                    enumC40022IymA01 = AbstractC41012Jaj.A01(enumC39791Iuy, this.A0B);
                }
                boolean z3 = false;
                InterfaceC44609KzT interfaceC44609KzTA002 = A00(enumC39791Iuy, jt8A00, this.A05, enumC40022IymA01, c40831JUiA02, c41681s62, charSequence, num2, z2, this.A0D, !this.A0F, false);
                if (interfaceC44609KzTA002 != null) {
                    this.A0J.A2O(interfaceC44609KzTA002.ACd(c40334JAd));
                    if (AbstractC879047q.A01(c41681s62.A0C, true)) {
                        interfaceC44609KzTA002.DKR("fds_headline_text_component");
                    }
                    z = true;
                }
                c26u = this.A0J;
                boolean z4 = !z;
                Integer num3 = C0RG.A01;
                CharSequence charSequence2 = this.A08;
                C41921Jrm c41921Jrm = this.A0G;
                CharSequence charSequence3 = this.A0A;
                if (c41921Jrm.A02().A06 == null) {
                    c41921Jrm.A06(charSequence3 != null ? EnumC41571rt.A1X : EnumC41571rt.A20);
                }
                C40831JUi c40831JUiA022 = c41921Jrm.A02();
                JT8 jt8A002 = this.A01.A00();
                EnumC40022Iym enumC40022IymA00 = this.A06;
                if (enumC40022IymA00 == null) {
                    enumC40022IymA00 = AbstractC41012Jaj.A00(enumC39791Iuy);
                }
                boolean z5 = !this.A0F;
                EnumC39830Ivb enumC39830Ivb = this.A05;
                if (this.A07 != null && this.A06 != null) {
                    z3 = true;
                }
                InterfaceC44609KzT interfaceC44609KzTA003 = A00(enumC39791Iuy, jt8A002, enumC39830Ivb, enumC40022IymA00, c40831JUiA022, c41681s62, charSequence2, num3, z4, false, z5, z3);
                if (interfaceC44609KzTA003 != null) {
                    c26u.A2O(interfaceC44609KzTA003.ACd(c40334JAd));
                    z = true;
                }
                if (this.A04 == EnumC39737Iu6.A02) {
                    Integer num4 = C0RG.A0C;
                    CharSequence charSequence4 = this.A0A;
                    InterfaceC44609KzT interfaceC44609KzTA004 = A00(enumC39791Iuy, this.A03.A00(), this.A05, A01(enumC39791Iuy), this.A0I.A02(), c41681s62, charSequence4, num4, !z, false, !this.A0F, false);
                    if (interfaceC44609KzTA004 != null) {
                        c26u.A2O(interfaceC44609KzTA004.ACd(c40334JAd));
                    }
                }
                List list = this.A0C;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c26u.A2O((AbstractC88894Cm) it.next());
                    }
                }
                if (AbstractC879047q.A01(c41681s62.A0C, true)) {
                    c26u.A1h(AbstractC165607oQ.A0b(C43822Klu.A00));
                }
            }
        }
        return c26u;
    }

    public final void A0q(Layout.Alignment alignment) {
        C24750yX.A0G(alignment, 0);
        int i = JIZ.A00[alignment.ordinal()];
        EnumC39877IwM enumC39877IwM = i != 1 ? i != 2 ? EnumC39877IwM.A03 : EnumC39877IwM.A04 : EnumC39877IwM.A02;
        this.A0H.A07(enumC39877IwM);
        this.A0G.A07(enumC39877IwM);
        this.A0I.A07(enumC39877IwM);
    }

    public final void A0r(C37937I1h c37937I1h) {
        if (c37937I1h != null) {
            this.A08 = c37937I1h.A02;
            c37937I1h.A00(this.A0G);
        }
    }

    public final void A0s(C37938I1i c37938I1i) {
        if (c37938I1i != null) {
            this.A09 = c37938I1i.A02;
            this.A0B = c37938I1i.A00;
            c37938I1i.A00(this.A0H);
        }
    }

    public final void A0t(C37939I1j c37939I1j) {
        if (c37939I1j != null) {
            this.A0A = c37939I1j.A02;
            c37939I1j.A00(this.A0I);
            this.A04 = c37939I1j.A00;
        }
    }
}
