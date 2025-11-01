package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BwA */
/* loaded from: classes6.dex */
public final class C25410BwA extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25410BwA() {
        super("MigCardContainer");
        this.A00 = C01882._name_removed__res_0x7f19000e;
        this.A03 = false;
    }

    public static C24046BYt A05(C41681s6 c41681s6) {
        C25410BwA c25410BwA = new C25410BwA();
        C24046BYt c24046BYt = new C24046BYt(c25410BwA, c41681s6, 0, 0);
        c24046BYt.A03 = new String[]{"colorScheme", "content"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24046BYt.A02 = bitSetA1D;
        c24046BYt.A01 = c25410BwA;
        c24046BYt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24046BYt;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        C1GB c1gb = this.A01;
        boolean z = this.A03;
        int i = this.A00;
        C18O.A1K(c41681s6, 0, migColorScheme);
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2d(c1gb);
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        c6g4A05.A2X(z ? 0 : migColorScheme.BHB());
        c6g4A05.A2i(z);
        c6g4A05.A2Y(i);
        c6g4A05.A2Z(2132344832);
        c6g4A05.A2c(855638016);
        c6g4A05.A2b(0);
        return c6g4A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25410BwA c25410BwA = (C25410BwA) super.makeShallowCopy();
        c25410BwA.A01 = AbstractC93754aD.A0R(c25410BwA.A01);
        return c25410BwA;
    }
}
