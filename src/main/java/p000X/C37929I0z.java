package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0z, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37929I0z extends AbstractC37931I1b {
    public EnumC39936IxJ A00;
    public EnumC39944IxR A01;
    public C40123J1m A02;
    public C40124J1n A03;
    public C89744Gn A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public final C41731sB A09;

    public C37929I0z(C41681s6 c41681s6) {
        super(c41681s6);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        this.A09 = c41731sB;
        this.A00 = EnumC39936IxJ.A03;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        InterfaceC44609KzT interfaceC44609KzT;
        Integer num;
        C40123J1m c40123J1m;
        C24750yX.A0G(c40334JAd, 0);
        if (this.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC88894Cm abstractC88894CmACd = null;
        if (this.A04 != null) {
            C41731sB c41731sB = this.A09;
            String strA0C = this.A06;
            if (strA0C == null) {
                strA0C = c41731sB.A0C(2132022498);
            }
            if (strA0C == null) {
                c40123J1m = null;
            } else {
                C41681s6 c41681s6 = super.A04;
                C24750yX.A0G(c41681s6, 0);
                I0P i0p = new I0P(c41681s6);
                i0p.A0t(strA0C);
                i0p.A06 = this.A04;
                ((I1C) i0p).A02 = EnumC39935IxI.A02;
                ((I1C) i0p).A04 = EnumC39912Iwv.A02;
                c40123J1m = new C40123J1m();
                c40123J1m.A00 = i0p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            this.A02 = c40123J1m;
        }
        J7c j7cA02 = c40334JAd.A02();
        EnumC39791Iuy enumC39791Iuy = EnumC39791Iuy.A03;
        j7cA02.A02 = enumC39791Iuy;
        C40334JAd c40334JAdA00 = j7cA02.A00();
        EnumC41571rt enumC41571rt = this.A00.textColor;
        boolean zA1X = C18N.A1X(C41868Jqo.A00(), 72342565118026636L);
        C41681s6 c41681s62 = super.A04;
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s62, "FDSFailedLoadingState", 0);
        c26uA0h.A0L();
        c26uA0h.A2V();
        C28u c28u = C28u.CENTER;
        c26uA0h.A2R(c28u);
        c26uA0h.A2Q(c28u);
        c26uA0h.A10(24.0f);
        c26uA0h.A2F(false);
        c26uA0h.A15(c40334JAdA00.A00(this.A00.backgroundColor));
        EnumC39944IxR enumC39944IxR = this.A01;
        if (enumC39944IxR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C40124J1n c40124J1n = this.A03;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2R((c40124J1n == null || (num = c40124J1n.A00) == null) ? enumC39944IxR.iconResId : num.intValue());
        c49312FhA05.A0p(132.0f);
        c49312FhA05.A0a(132.0f);
        c26uA0h.A2P(c49312FhA05.A2N());
        I1A i1aA00 = AbstractC40400JCr.A00(c41681s62);
        i1aA00.A00 = enumC39791Iuy;
        C41731sB c41731sB2 = this.A09;
        EnumC39944IxR enumC39944IxR2 = this.A01;
        if (enumC39944IxR2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = this.A08;
        String strA0C2 = this.A07;
        if (strA0C2 == null) {
            String strA0C3 = c41731sB2.A0C(enumC39944IxR2.specificTitleResId);
            strA0C2 = (str == null || str.length() == 0 || strA0C3 == null || strA0C3.length() == 0) ? c41731sB2.A0C(enumC39944IxR2.titleResId) : StringFormatUtil.formatStrLocaleSafe(strA0C3, str);
        }
        if (strA0C2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        i1aA00.A09 = strA0C2;
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(zA1X ? EnumC41571rt.A1X : enumC41571rt);
        c41921JrmA00.A03();
        C41921Jrm.A01(c41921JrmA00, i1aA00.A0H);
        i1aA00.A0D = true;
        i1aA00.A0F = false;
        EnumC39944IxR enumC39944IxR3 = this.A01;
        if (enumC39944IxR3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0C4 = this.A05;
        if (strA0C4 == null || strA0C4.length() == 0) {
            strA0C4 = c41731sB2.A0C(enumC39944IxR3.bodyResId);
        }
        if (strA0C4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        i1aA00.A08 = strA0C4;
        C41921Jrm c41921JrmA002 = C41921Jrm.A00();
        c41921JrmA002.A06(enumC41571rt);
        c41921JrmA002.A03();
        C41921Jrm.A01(c41921JrmA002, i1aA00.A0G);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        i1aA00.A0e(anonymousClass277, 20.0f);
        AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, AnonymousClass277.BOTTOM, 4.0f);
        i1aA00.A0p(AbstractC879047q.A00(c41681s62.A0C));
        if (zA1X) {
            i1aA00.A07 = EnumC40022Iym.A0D;
            i1aA00.A06 = EnumC40022Iym.A06;
        }
        c26uA0h.A2O(i1aA00.ACd(c40334JAdA00));
        C40123J1m c40123J1m2 = this.A02;
        if (c40123J1m2 != null && (interfaceC44609KzT = c40123J1m2.A00) != null) {
            interfaceC44609KzT.Bi7(anonymousClass277, this.A01 == EnumC39944IxR.A03 ? 24 : 16);
            abstractC88894CmACd = interfaceC44609KzT.ACd(c40334JAdA00);
        }
        c26uA0h.A2O(abstractC88894CmACd);
        return c26uA0h;
    }
}
