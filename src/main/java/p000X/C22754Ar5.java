package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ar5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22754Ar5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    public C22754Ar5() {
        super("TopRightDotBadgeOverlay");
        this.A00 = -1;
        this.A01 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A07;
        C1GB c1gb = this.A04;
        U9Q u9q = this.A05;
        U9Q u9q2 = this.A06;
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A00;
        int i4 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(migColorScheme, c1gb, u9q, u9q2);
        int iA00 = C0CS.A00(C41681s6.A00(c41681s6), C18N.A00(i3 == -1 ? Float.valueOf(16.0f) : Integer.valueOf(i3)));
        int i5 = (((int) (AbstractC22788Arf.A00 * i)) - (iA00 / 2)) + i2;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A1J(i);
        anonymousClass273A00.A19(i);
        anonymousClass273A00.A2P(c1gb);
        C78993ln c78993lnA05 = C78983lm.A05(c41681s6);
        c78993lnA05.A2R(migColorScheme.CsG(u9q));
        C78983lm c78983lm = c78993lnA05.A00;
        c78983lm.A03 = iA00;
        c78993lnA05.A02.set(1);
        c78983lm.A00 = migColorScheme.CsG(u9q2);
        float f = i4;
        if (i4 == -1) {
            f = 3.0f;
        }
        c78993lnA05.A2P(f);
        c78993lnA05.A0R();
        c78993lnA05.A22(AnonymousClass277.TOP, i5);
        c78993lnA05.A22(AnonymousClass277.RIGHT, i5);
        anonymousClass273A00.A2O(c78993lnA05);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, Integer.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), this.A07, this.A04, Integer.valueOf(this.A02), Integer.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22754Ar5 c22754Ar5 = (C22754Ar5) super.makeShallowCopy();
        c22754Ar5.A04 = AbstractC93754aD.A0R(c22754Ar5.A04);
        return c22754Ar5;
    }
}
