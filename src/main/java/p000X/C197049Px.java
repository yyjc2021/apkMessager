package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Px */
/* loaded from: classes5.dex */
public final class C197049Px extends AbstractC63432tz {
    public static final EnumC49622Gn A07 = EnumC49622Gn.FLEX_START;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A06;

    public C197049Px() {
        super("Badge");
        this.A01 = 0;
        this.A02 = 0;
        this.A06 = A07;
        this.A04 = 15;
    }

    public static C195289Jb A05(C41681s6 c41681s6) {
        C197049Px c197049Px = new C197049Px();
        C195289Jb c195289Jb = new C195289Jb(c197049Px, c41681s6, 0, 0);
        c195289Jb.A03 = new String[]{"component", "cornerRadius"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c195289Jb.A02 = bitSetA1D;
        c195289Jb.A00 = c197049Px;
        c195289Jb.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195289Jb;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A05;
        int i = this.A03;
        int i2 = this.A00;
        int i3 = this.A01;
        int i4 = this.A02;
        EnumC49622Gn enumC49622Gn = this.A06;
        int i5 = this.A04;
        C18O.A1O(c41681s6, 0, enumC49622Gn);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2S(enumC49622Gn);
        C9IY c9iyA05 = C9PV.A05(c41681s6);
        C9PV c9pv = c9iyA05.A00;
        c9pv.A03 = i;
        BitSet bitSet = c9iyA05.A02;
        bitSet.set(1);
        c9pv.A02 = i2;
        bitSet.set(0);
        c9pv.A00 = i3;
        c9pv.A01 = i4;
        c9pv.A04 = i5;
        c9iyA05.A0R();
        c9iyA05.A0Q();
        c26uA00.A2O(c9iyA05);
        return AbstractC165607oQ.A0X(c26uA00, c1gb);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A05, Integer.valueOf(this.A03), this.A06, Integer.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C197049Px c197049Px = (C197049Px) super.makeShallowCopy();
        c197049Px.A05 = AbstractC93754aD.A0R(c197049Px.A05);
        return c197049Px;
    }
}
