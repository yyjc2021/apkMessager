package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvt */
/* loaded from: classes6.dex */
public final class C25393Bvt extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25393Bvt() {
        super("CardClip");
        this.A01 = -1;
    }

    public static C24040BYn A05(C41681s6 c41681s6) {
        C25393Bvt c25393Bvt = new C25393Bvt();
        C24040BYn c24040BYn = new C24040BYn(c25393Bvt, c41681s6, 0, 0);
        c24040BYn.A01 = c25393Bvt;
        c24040BYn.A00 = c41681s6;
        return c24040BYn;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A01;
        float f = this.A00;
        boolean z = this.A04;
        boolean z2 = this.A05;
        boolean z3 = this.A02;
        boolean z4 = this.A03;
        C24750yX.A0G(c41681s6, 0);
        BtW btW = new BtW();
        btW.A01 = i;
        btW.A00 = f;
        btW.A05 = z;
        btW.A06 = z2;
        btW.A03 = z3;
        btW.A04 = z4;
        btW.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btW;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A01), Float.valueOf(this.A00), Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05)};
    }
}
