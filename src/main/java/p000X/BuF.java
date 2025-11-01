package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes6.dex */
public final class BuF extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A05;

    public BuF() {
        super("Dots");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A04;
        int i2 = this.A05;
        int i3 = this.A01;
        int i4 = this.A00;
        int i5 = this.A02;
        int i6 = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0L();
        anonymousClass273A00.A2Q(C28u.FLEX_START);
        anonymousClass273A00.A2V();
        for (int i7 = 0; i7 < i; i7++) {
            C78993ln c78993lnA05 = C78983lm.A05(c41681s6);
            int i8 = i4;
            if (i7 == i2) {
                i8 = i5;
            }
            c78993lnA05.A2R(i8);
            C78983lm c78983lm = c78993lnA05.A00;
            c78983lm.A03 = i3;
            c78993lnA05.A02.set(1);
            c78983lm.A00 = 0;
            c78983lm.A01 = 0;
            if (i7 < i - 1) {
                c78993lnA05.A1y(AnonymousClass277.END, i6);
            }
            anonymousClass273A00.A2O(c78993lnA05);
        }
        anonymousClass273A00.A2L(c41681s6.A0C.getString(2132017783, AnonymousClass001.A1a(Integer.valueOf(i2 + 1), i)));
        AnonymousClass271 anonymousClass271 = anonymousClass273A00.A00;
        C24750yX.A0C(anonymousClass271);
        return anonymousClass271;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Integer numA10 = AbstractC93734aB.A10();
        return new Object[]{numA10, numA10, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05)};
    }
}
