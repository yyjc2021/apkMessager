package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bvw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25396Bvw extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public float A03;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public float A04;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public float A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A06;

    public C25396Bvw() {
        super("CardShadow");
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A03 = -1.0f;
        this.A04 = -1.0f;
    }

    public static BWX A05(C41681s6 c41681s6) {
        C25396Bvw c25396Bvw = new C25396Bvw();
        BWX bwx = new BWX(c25396Bvw, c41681s6, 0, 0);
        bwx.A01 = c25396Bvw;
        bwx.A00 = c41681s6;
        return bwx;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A06;
        float f = this.A00;
        float f2 = this.A05;
        float f3 = this.A01;
        float f4 = this.A02;
        float f5 = this.A03;
        float f6 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        return new C22520Amy(null, f, f2, f3, f4, f5, f6, i, 0, false, false);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Float.valueOf(this.A00), false, false, Float.valueOf(this.A01), Float.valueOf(this.A02), 0, Float.valueOf(this.A03), Float.valueOf(this.A04), Float.valueOf(this.A05), Integer.valueOf(this.A06)};
    }
}
