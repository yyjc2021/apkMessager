package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class BuB extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E8T A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public BuB() {
        super("SharedContentSegmentedControl");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass273 anonymousClass273A01;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A04;
        MigColorScheme migColorScheme = this.A02;
        int i = this.A00;
        E8T e8t = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(immutableList, 2);
        C18O.A1N(migColorScheme, 3, e8t);
        if (immutableList.size() < 2) {
            anonymousClass273A01 = AbstractC474926y.A00(c41681s6);
        } else {
            C120685mW c120685mW = new C120685mW();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                c120685mW.A03(c41681s6.A0P(((C26157CUn) c4ggA0e.next()).A00));
            }
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            AbstractC22353AkE.A1G(anonymousClass273A01, migColorScheme);
            ImmutableList immutableListA00 = c120685mW.A00();
            EnumC120715ma enumC120715ma = EnumC120715ma.A03;
            C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
            C29Y c29y = C29X.A02;
            anonymousClass273A01.A2P(new C120725mb(c57162hEA0Q, AbstractC165637oT.A0P(null, C0RG.A00, 0), EnumC44251wz.A04, null, migColorScheme, enumC120715ma, e8t, immutableListA00, i, zA0Q, false, false));
            AbstractC1283062i.A00(anonymousClass273A01);
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, Integer.valueOf(this.A00), this.A01, this.A04, this.A03};
    }
}
