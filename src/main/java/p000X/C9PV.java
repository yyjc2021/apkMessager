package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PV extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    public C9PV() {
        super("Bubble");
        this.A00 = 0;
        this.A01 = 0;
        this.A04 = 15;
    }

    public static C9IY A05(C41681s6 c41681s6) {
        C9PV c9pv = new C9PV();
        C9IY c9iy = new C9IY(c9pv, c41681s6, 0, 0);
        c9iy.A03 = new String[]{"color", "cornerRadius"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9iy.A02 = bitSetA1D;
        c9iy.A00 = c9pv;
        c9iy.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9iy;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A00;
        int i4 = this.A01;
        int i5 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C195319Je c195319JeA05 = C9PW.A05(c41681s6);
        C9PW c9pw = c195319JeA05.A00;
        c9pw.A02 = i;
        c9pw.A01 = i4;
        c9pw.A00 = i3;
        c195319JeA05.A2S(i5);
        c195319JeA05.A2Q(i2);
        c195319JeA05.A0D();
        C9PW c9pw2 = c195319JeA05.A00;
        C24750yX.A0C(c9pw2);
        return c9pw2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04)};
    }
}
