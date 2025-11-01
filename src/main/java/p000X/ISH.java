package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public ISH() {
        super("FBMigButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) AbstractC22354AkF.A0v(c89744Gn);
        C24750yX.A0G(abstractC41993JtO, 1);
        abstractC41993JtO.A06();
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, l02, c118825ig);
        L02 l02B0l = l02.B0l(51);
        C1GB c1gbA01 = l02B0l == null ? null : C36597Ha8.A01(c41681s6, l02B0l, c118825ig);
        if (c1gbA01 == null) {
            return null;
        }
        int iAf3 = l02.Af3(c118825ig, 44, 65, 0);
        boolean z = l02.getBoolean(54, zA1a);
        float fA02 = AbstractC36435HSq.A02(C41681s6.A00(c41681s6), l02.Ap7(52, 0.0f));
        L02 l02B0l2 = l02.B0l(42);
        AbstractC41993JtO abstractC41993JtOA04 = l02B0l2 == null ? null : C36597Ha8.A04(l02B0l2, c118825ig);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c1gbA01);
        anonymousClass273A01.A1Q(z ? AbstractC50172Iv.A03(fA02, iAf3, C0BV.A01(iAf3) ? 536870911 : 520093696) : AbstractC50172Iv.A05(fA02, iAf3));
        anonymousClass273A01.A1a(abstractC41993JtOA04 != null ? c41681s6.A0F(ISH.class, "FBMigButtonComponent", new Object[]{abstractC41993JtOA04}) : null);
        AbstractC165607oQ.A1M(anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
