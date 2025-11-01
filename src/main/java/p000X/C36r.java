package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.36r */
/* loaded from: classes2.dex */
public final class C36r extends AbstractC65082x7 {
    public C38661ln A00;
    public AbstractC72713Vx A01;
    public C57z A02;
    public C38981mM A03;
    public AbstractC65042x3 A04;

    public static C36r A00(EnumC38671lo enumC38671lo, C57z c57z, C38981mM c38981mM, AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        C38661ln c38661ln = (enumC38671lo == null || enumC38671lo == EnumC38671lo.USE_DEFAULTS) ? AbstractC65082x7.A00 : new C38661ln(enumC38671lo, null, null, null);
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        C36r c36r = new C36r();
        c36r.A01 = abstractC72713VxA02;
        c36r.A04 = abstractC65042x3;
        c36r.A03 = c38981mM;
        c36r.A02 = c57z;
        c36r.A00 = c38661ln;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36r;
    }
}
