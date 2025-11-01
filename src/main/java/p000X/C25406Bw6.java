package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw6 */
/* loaded from: classes6.dex */
public final class C25406Bw6 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JLD A02;

    public C25406Bw6() {
        super("HorizontalScroll");
    }

    public static BZA A05(C41681s6 c41681s6) {
        C25406Bw6 c25406Bw6 = new C25406Bw6();
        BZA bza = new BZA(c25406Bw6, c41681s6, 0, 0);
        bza.A03 = new String[]{"contentProps"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bza.A02 = bitSetA1D;
        bza.A01 = c25406Bw6;
        bza.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bza;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A01;
        int i = this.A00;
        JLD jld = this.A02;
        C24750yX.A0G(c41681s6, 0);
        if (c1gb != null) {
            return new BtZ(c1gb, null, jld, null, null, 0, 9221401712017801216L, i | 9221401712017801216L, false, false);
        }
        throw C18N.A0j();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, 0, false, false, false, Integer.valueOf(this.A00), null, 0, null, false, false};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25406Bw6 c25406Bw6 = (C25406Bw6) super.makeShallowCopy();
        c25406Bw6.A01 = AbstractC93754aD.A0R(c25406Bw6.A01);
        return c25406Bw6;
    }
}
