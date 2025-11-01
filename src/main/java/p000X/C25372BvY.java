package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BvY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25372BvY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1087458v A00;

    public C25372BvY() {
        super("MigDividerListItemLayout");
    }

    public static C24064BZl A05(C41681s6 c41681s6) {
        C25372BvY c25372BvY = new C25372BvY();
        C24064BZl c24064BZl = new C24064BZl(c25372BvY, c41681s6, 0, 0);
        c24064BZl.A03 = new String[]{"model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c24064BZl.A02 = bitSetA1D;
        c24064BZl.A01 = c25372BvY;
        c24064BZl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24064BZl;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1087458v c1087458v = this.A00;
        C18O.A1K(c41681s6, 0, c1087458v);
        C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s6);
        c22722AqSA05.A2P(c1087458v.A04);
        c22722AqSA05.A01.A00 = 0;
        c22722AqSA05.A1t(AnonymousClass277.END, c1087458v.A03);
        c22722AqSA05.A1t(AnonymousClass277.START, c1087458v.A00);
        c22722AqSA05.A0y(c1087458v.A01);
        c22722AqSA05.A0x(c1087458v.A02);
        return c22722AqSA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
