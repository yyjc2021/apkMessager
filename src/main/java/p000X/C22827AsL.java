package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.AsL */
/* loaded from: classes6.dex */
public final class C22827AsL extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44262Ktj A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C22827AsL() {
        super("VerticalScroll");
        this.A08 = true;
    }

    public static C22826AsK A05(C41681s6 c41681s6) {
        return new C22826AsK(c41681s6, new C22827AsL());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A02;
        boolean z = this.A07;
        boolean z2 = this.A08;
        boolean z3 = this.A09;
        boolean z4 = this.A06;
        int i = this.A00;
        boolean z5 = this.A04;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A01;
        InterfaceC44262Ktj interfaceC44262Ktj = this.A03;
        boolean z6 = this.A05;
        C24750yX.A0G(c41681s6, 0);
        if (c1gb == null) {
            throw C18N.A0j();
        }
        long jA05 = AbstractC22352AkD.A05(i);
        long jA04 = AbstractC165617oR.A04();
        return new C22828AsM(c1gb, null, null, null, interfaceC44262Ktj != null ? new HTW(interfaceC44262Ktj, 43) : null, interfaceC44205Ksn != null ? new HT6(interfaceC44205Ksn, 7) : null, jA05, jA04, z, z4, z3, z5, z2, z6);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        C1GB c1gb = this.A02;
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolValueOf = Boolean.valueOf(this.A04);
        Boolean boolValueOf2 = Boolean.valueOf(this.A05);
        Integer numA10 = AbstractC93734aB.A10();
        return new Object[]{c1gb, null, null, numValueOf, boolValueOf, boolValueOf2, numA10, numA10, Boolean.valueOf(this.A06), this.A03, this.A01, 1, null, Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), C18N.A0g(), Boolean.valueOf(this.A09)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22827AsL c22827AsL = (C22827AsL) super.makeShallowCopy();
        c22827AsL.A02 = AbstractC93754aD.A0R(c22827AsL.A02);
        return c22827AsL;
    }
}
