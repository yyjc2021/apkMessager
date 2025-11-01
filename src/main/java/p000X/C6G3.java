package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.6G3 */
/* loaded from: classes4.dex */
public final class C6G3 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A09;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45441zC A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    public C6G3() {
        super("Card");
        this.A03 = -1;
        this.A04 = Integer.MIN_VALUE;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A05 = -1;
        this.A06 = 50331648;
        this.A02 = -1.0f;
        this.A07 = 922746880;
        this.A08 = -1;
        this.A0H = false;
    }

    public static C6G4 A05(C41681s6 c41681s6) {
        return new C6G4(c41681s6, new C6G3());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A0A;
        Drawable drawable = this.A09;
        String str = this.A0C;
        int i = this.A03;
        C45441zC c45441zC = this.A0B;
        int i2 = this.A04;
        int i3 = this.A07;
        int i4 = this.A06;
        float f = this.A00;
        float f2 = this.A01;
        int i5 = this.A08;
        int i6 = this.A05;
        float f3 = this.A02;
        boolean z = this.A0H;
        boolean z2 = this.A0F;
        boolean z3 = this.A0G;
        boolean z4 = this.A0D;
        boolean z5 = this.A0E;
        C24750yX.A0G(c41681s6, 0);
        if (c1gb != null) {
            return new C6G5(drawable, c1gb, c45441zC, str, f, f2, i5, i6, f3, i, i2, i3, i4, z, z2, z3, z4, z5);
        }
        throw AnonymousClass001.A0L("CardSpec requires a content");
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A03), this.A0B, this.A09, this.A0C, Integer.valueOf(this.A04), this.A0A, Float.valueOf(this.A00), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Float.valueOf(this.A01), Integer.valueOf(this.A05), Integer.valueOf(this.A06), Float.valueOf(-1.0f), Float.valueOf(this.A02), Integer.valueOf(this.A07), Integer.valueOf(this.A08), Boolean.valueOf(this.A0H)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C6G3 c6g3 = (C6G3) super.makeShallowCopy();
        c6g3.A0A = AbstractC93754aD.A0R(c6g3.A0A);
        return c6g3;
    }
}
