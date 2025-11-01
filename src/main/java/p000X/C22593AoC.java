package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.AoC */
/* loaded from: classes6.dex */
public final class C22593AoC extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    public C22593AoC() {
        super("RoundedCorner");
        this.A00 = 0;
        this.A01 = 0;
    }

    public static C22594AoD A05(C41681s6 c41681s6) {
        return new C22594AoD(new C22593AoC(), c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A04;
        C1GB c1gb = this.A05;
        int i4 = this.A01;
        int i5 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        HXF hxf = new HXF(i2, i5, i3, i, i4, true);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        c2goA00.A1R(hxf);
        c2goA00.A0W(0.0f);
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A05, Integer.valueOf(this.A03), Integer.valueOf(this.A04), null};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22593AoC c22593AoC = (C22593AoC) super.makeShallowCopy();
        c22593AoC.A05 = AbstractC93754aD.A0R(c22593AoC.A05);
        return c22593AoC;
    }
}
