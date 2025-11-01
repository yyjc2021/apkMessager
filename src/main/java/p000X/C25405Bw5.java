package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw5 */
/* loaded from: classes6.dex */
public final class C25405Bw5 extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25405Bw5() {
        super("ToggleButton");
        this.A02 = false;
    }

    public static BZT A05(C41681s6 c41681s6) {
        C25405Bw5 c25405Bw5 = new C25405Bw5();
        BZT bzt = new BZT(c25405Bw5, c41681s6, 0, 0);
        bzt.A03 = new String[]{"component", "toggledComponent"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzt.A02 = bitSetA1D;
        bzt.A00 = c25405Bw5;
        bzt.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzt;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A02;
        C1GB c1gb = this.A00;
        C1GB c1gb2 = this.A01;
        AbstractC93764aE.A0j(0, c41681s6, c1gb, c1gb2);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        if (z) {
            c1gb = c1gb2;
        }
        return AbstractC22352AkD.A0S(c1gb, anonymousClass273A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25405Bw5 c25405Bw5 = (C25405Bw5) super.makeShallowCopy();
        c25405Bw5.A00 = AbstractC22356AkH.A0L(c25405Bw5.A00);
        C1GB c1gb = c25405Bw5.A01;
        c25405Bw5.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25405Bw5;
    }
}
