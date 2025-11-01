package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

/* loaded from: classes6.dex */
public final class BuE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 6)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public BuE() {
        super("FBMessengerCTAContainerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A04;
        int i = this.A02;
        int i2 = this.A01;
        int i3 = this.A00;
        List list = this.A03;
        C18O.A1N(c41681s6, 0, list);
        C4KA c4kaA00 = z ? C26D.A00(c41681s6) : AbstractC474926y.A00(c41681s6);
        c4kaA00.A20(AnonymousClass277.HORIZONTAL, i3);
        c4kaA00.A1J(i);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C2GO c2goA0e = AbstractC165607oQ.A0e((C1GB) list.get(i4), c41681s6);
            if (!z) {
                c2goA0e.A0q(100.0f / list.size());
            }
            if (i4 > 0) {
                c2goA0e.A1y(z ? AnonymousClass277.TOP : AnonymousClass277.LEFT, i2);
            }
            c4kaA00.A2O(c2goA0e);
        }
        C1GB c1gbA2N = c4kaA00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A03, Boolean.valueOf(this.A04)};
    }
}
