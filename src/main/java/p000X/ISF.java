package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public ISF() {
        super("NTHScrollChildComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != -546900318 && i != 1785121639) {
            return null;
        }
        AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) c89744Gn.A03[0];
        C24750yX.A0G(abstractC41993JtO, 1);
        abstractC41993JtO.A06();
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        AbstractC93764aE.A13(c41681s6, l02, c118825ig);
        L02 l02A02 = L02.A02(l02);
        if (l02A02 == null) {
            return null;
        }
        C1GB c1gbA01 = C36597Ha8.A01(c41681s6, l02A02, c118825ig);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 55);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 56);
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbA01, c41681s6);
        if (abstractC41993JtOA05 != null) {
            c2goA0e.A1d(c41681s6.A0G(ISF.class, "NTHScrollChildComponent", new Object[]{abstractC41993JtOA05}, 1785121639));
        }
        if (abstractC41993JtOA052 != null) {
            c2goA0e.A1f(c41681s6.A0G(ISF.class, "NTHScrollChildComponent", new Object[]{abstractC41993JtOA052}, -546900318));
        }
        return c2goA0e.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
