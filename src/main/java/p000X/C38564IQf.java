package p000X;

import android.text.Layout;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.IQf */
/* loaded from: classes8.dex */
public final class C38564IQf extends C1H4 {
    public final Layout.Alignment A00;
    public final EnumC41571rt A01;
    public final EnumC41571rt A02;
    public final EnumC41571rt A03;
    public final HTO A04;
    public final JW1 A05;
    public final JWT A06;
    public final EnumC39792Iuz A07;
    public final EnumC39824IvV A08;
    public final IF1 A09;
    public final IF1 A0A;
    public final IF1 A0B;
    public final BTQ A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C38564IQf(Layout.Alignment alignment, EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, HTO hto, JW1 jw1, JWT jwt, EnumC39792Iuz enumC39792Iuz, EnumC39824IvV enumC39824IvV, IF1 if1, IF1 if12, IF1 if13, BTQ btq, boolean z) {
        C24750yX.A0G(enumC39792Iuz, 1);
        this.A07 = enumC39792Iuz;
        this.A06 = jwt;
        this.A02 = enumC41571rt;
        this.A0A = if1;
        this.A0D = z;
        this.A0F = true;
        this.A05 = jw1;
        this.A01 = enumC41571rt2;
        this.A09 = if12;
        this.A0C = btq;
        this.A03 = enumC41571rt3;
        this.A0B = if13;
        this.A00 = alignment;
        this.A08 = enumC39824IvV;
        this.A0E = true;
        this.A04 = hto;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39791Iuy enumC39791Iuy;
        EnumC39830Ivb enumC39830Ivb;
        I1A i1aA00 = AbstractC40400JCr.A00(AbstractC22352AkD.A0N(c479229a));
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 0) {
            enumC39791Iuy = EnumC39791Iuy.A02;
        } else if (iOrdinal == 1) {
            enumC39791Iuy = EnumC39791Iuy.A03;
        } else if (iOrdinal == 2) {
            enumC39791Iuy = EnumC39791Iuy.A04;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            enumC39791Iuy = EnumC39791Iuy.A05;
        }
        i1aA00.A00 = enumC39791Iuy;
        JWT jwt = this.A06;
        i1aA00.A0s(jwt != null ? new C37938I1i(jwt.A00()) : null);
        C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
        EnumC41571rt enumC41571rt = this.A02;
        if (enumC41571rt == null) {
            enumC41571rt = EnumC41571rt.A1X;
        }
        C41921Jrm.A01(AbstractC40397JCo.A00(enumC41571rt, this.A0A, c41731sBA01), i1aA00.A0H);
        C37937I1h c37937I1h = null;
        JW1 jw1 = this.A05;
        if (jw1 != null) {
            c37937I1h = new C37937I1h(jw1.A00());
        }
        i1aA00.A0r(c37937I1h);
        C41731sB c41731sBA012 = AbstractC480329m.A01(c479229a);
        EnumC41571rt enumC41571rt2 = this.A01;
        if (enumC41571rt2 == null) {
            enumC41571rt2 = this.A0C != null ? EnumC41571rt.A1X : EnumC41571rt.A20;
        }
        C41921Jrm.A01(AbstractC40397JCo.A00(enumC41571rt2, this.A09, c41731sBA012), i1aA00.A0G);
        C37939I1j c37939I1j = null;
        BTQ btq = this.A0C;
        if (btq != null) {
            c37939I1j = new C37939I1j(btq.A01());
        }
        i1aA00.A0t(c37939I1j);
        C41731sB c41731sBA013 = AbstractC480329m.A01(c479229a);
        EnumC41571rt enumC41571rt3 = this.A03;
        if (enumC41571rt3 == null) {
            enumC41571rt3 = EnumC41571rt.A20;
        }
        C41921Jrm.A01(AbstractC40397JCo.A00(enumC41571rt3, this.A0B, c41731sBA013), i1aA00.A0I);
        i1aA00.A0q(this.A00);
        HTO hto = this.A04;
        i1aA00.A0c(hto != null ? hto.A01 : null);
        i1aA00.A0D = this.A0D;
        i1aA00.A0F = this.A0F;
        switch (this.A08.ordinal()) {
            case 0:
                enumC39830Ivb = EnumC39830Ivb.A07;
                break;
            case 1:
                enumC39830Ivb = EnumC39830Ivb.A02;
                break;
            case 2:
                enumC39830Ivb = EnumC39830Ivb.A03;
                break;
            case 3:
                enumC39830Ivb = EnumC39830Ivb.A04;
                break;
            case 4:
                enumC39830Ivb = EnumC39830Ivb.A06;
                break;
            case 5:
                enumC39830Ivb = EnumC39830Ivb.A05;
                break;
            default:
                throw C18N.A16();
        }
        i1aA00.A05 = enumC39830Ivb;
        i1aA00.A0E = this.A0E;
        return i1aA00.A0T(CallerContext.A08);
    }
}
