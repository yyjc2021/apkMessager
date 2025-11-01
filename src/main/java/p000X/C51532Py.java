package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2Py */
/* loaded from: classes2.dex */
public final class C51532Py extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    public C51532Py() {
        super("Line");
        this.A00 = -16777216;
        this.A03 = "Line";
        this.A02 = 0;
    }

    public static C51542Pz A05(C41681s6 c41681s6) {
        return new C51542Pz(new C51532Py(), c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C4KA c4kaA01;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        String str = this.A03;
        C24750yX.A0G(c41681s6, 0);
        boolean z = true;
        if (i == 1) {
            c4kaA01 = C26D.A01(c41681s6, str, 0);
        } else {
            z = false;
            c4kaA01 = AbstractC474926y.A01(c41681s6, str);
        }
        c4kaA01.A0Z(0.0f);
        c4kaA01.A2Q(C28u.FLEX_START);
        C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
        c51762RaA05.A2P(i2);
        c51762RaA05.A0Z(0.0f);
        c51762RaA05.A1J(z ? i3 : 0);
        if (z) {
            i3 = 0;
        }
        c51762RaA05.A19(i3);
        c51762RaA05.A0Y(1.0f);
        c4kaA01.A2O(c51762RaA05);
        C1GB c1gbA2N = c4kaA01.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, Integer.valueOf(this.A02)};
    }
}
