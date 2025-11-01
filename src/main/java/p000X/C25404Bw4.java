package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25404Bw4 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2Q0 A01;

    public C25404Bw4() {
        super("ViewPagerComponent");
    }

    public static C23990BWp A05(C41681s6 c41681s6) {
        C25404Bw4 c25404Bw4 = new C25404Bw4();
        C23990BWp c23990BWp = new C23990BWp(c25404Bw4, c41681s6, 0, 0);
        c23990BWp.A03 = new String[]{"dataDiffSection"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c23990BWp.A02 = bitSetA1D;
        c23990BWp.A01 = c25404Bw4;
        c23990BWp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23990BWp;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -511607246) {
            return AnonymousClass001.A0K();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2Q0 c2q0 = this.A01;
        int i = this.A00;
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A02 = Integer.MAX_VALUE;
        c2sw.A06 = new DJO();
        C51982Sb c51982SbACS = c2sw.ACS();
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A0K();
        c2SdA05.A2a(true);
        AbstractC22352AkD.A1I(c41681s6);
        C25627Bzf c25627Bzf = new C25627Bzf();
        c25627Bzf.A01 = c2q0;
        c25627Bzf.A00 = i;
        AbstractC22358AkJ.A1K(c25627Bzf, c2SdA05, 0);
        c2SdA05.A2X(null);
        c2SdA05.A2Y(c51982SbACS);
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, false, null, Integer.valueOf(this.A00)};
    }
}
