package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25282Btj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BJ A00;

    public C25282Btj() {
        super("MigListSwitchAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BJ c5bj = this.A00;
        C18O.A1K(c41681s6, 0, c5bj);
        BZW bzwA05 = C25427BwR.A05(c41681s6);
        bzwA05.A2R(c5bj.A04);
        bzwA05.A2M(c5bj.A03);
        bzwA05.A01.A02 = c5bj.A02;
        bzwA05.A02.set(2);
        bzwA05.A2L(c5bj.A01);
        bzwA05.A1B(0);
        bzwA05.A2P(c5bj.A00);
        C25427BwR c25427BwRA2N = bzwA05.A2N();
        C24750yX.A0C(c25427BwRA2N);
        return c25427BwRA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
