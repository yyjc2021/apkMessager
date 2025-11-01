package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class IT5 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public IT5() {
        super("NTFBExpandableTextComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C52122Sr c52122SrA0S;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1109243225) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            c41681s6 = c1gf.A00;
            IT5 it5 = (IT5) c4aq;
            L02 l02 = it5.A00;
            C118825ig c118825ig = it5.A01;
            boolean zA1a = AbstractC22361AkM.A1a(c41681s6, l02, c118825ig);
            AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 48);
            if (abstractC41993JtOA05 != null) {
                abstractC41993JtOA05.A06();
            }
            if (c41681s6.A02 != null) {
                c52122SrA0S = AbstractC22360AkL.A0S(Boolean.valueOf(zA1a));
                c41681s6.A0T(c52122SrA0S, "updateState:NTFBExpandableTextComponent.setExpanded");
            }
        } else if (i == 2137867948) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            c41681s6 = c1gf2.A00;
            IT5 it52 = (IT5) c4aq2;
            L02 l022 = it52.A00;
            C118825ig c118825ig2 = it52.A01;
            C24750yX.A0G(c41681s6, 0);
            C18P.A1I(l022, c118825ig2);
            AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l022, c118825ig2, 51);
            if (abstractC41993JtOA052 != null) {
                abstractC41993JtOA052.A06();
            }
            if (c41681s6.A02 != null) {
                c52122SrA0S = AbstractC165627oS.A0W(false, 0);
                c41681s6.A0T(c52122SrA0S, "updateState:NTFBExpandableTextComponent.setExpanded");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        Object[] objArr;
        C1GE c1ge;
        Class<IT5> cls;
        String str;
        int i;
        IW2 iw2 = (IW2) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean z2 = iw2.A00;
        C18P.A1I(l02, c118825ig);
        L02 l02B0l = l02.B0l(55);
        if (l02B0l == null) {
            return null;
        }
        if (!z2) {
            z = l02.getBoolean(49, false);
        }
        II3 ii3A05 = C38694IVj.A05(c41681s6);
        C38694IVj c38694IVj = ii3A05.A01;
        c38694IVj.A00 = l02B0l;
        BitSet bitSet = ii3A05.A02;
        bitSet.set(1);
        c38694IVj.A01 = c118825ig;
        bitSet.set(0);
        c38694IVj.A03 = z2;
        c38694IVj.A02 = z;
        if (z2) {
            if (l02.getBoolean(56, false)) {
                objArr = null;
                c1ge = C1GE.A03;
                cls = IT5.class;
                str = "NTFBExpandableTextComponent";
                i = 2137867948;
            }
            return ii3A05.A2N();
        }
        objArr = null;
        c1ge = C1GE.A03;
        cls = IT5.class;
        str = "NTFBExpandableTextComponent";
        i = 1109243225;
        ii3A05.A1a(c41681s6.A06(c1ge, cls, str, objArr, i));
        return ii3A05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW2();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IW2) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
