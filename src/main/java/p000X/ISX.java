package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ISX extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public I1F A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39874IwJ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public ISX() {
        super("FDSToggleListCellImplComponent");
        this.A06 = true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C1GB c1gb;
        switch (c89744Gn.A01) {
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                ISX isx = (ISX) c4aq;
                EnumC39874IwJ enumC39874IwJ = isx.A01;
                z = isx.A05;
                C24750yX.A0I(c41681s6, enumC39874IwJ);
                if (!z || enumC39874IwJ != EnumC39874IwJ.A03) {
                    c1gb = c41681s6.A02;
                    break;
                } else {
                    return null;
                }
                break;
            case -1131858126:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                z = ((ISX) c4aq2).A05;
                C24750yX.A0G(c41681s62, 0);
                c1gb = c41681s62.A02;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C4AQ c4aq3 = c89744Gn.A00.A01;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                ISX isx2 = (ISX) c4aq3;
                CharSequence charSequence = isx2.A04;
                boolean z2 = isx2.A05;
                boolean z3 = isx2.A06;
                C18P.A1K(view, accessibilityNodeInfoCompat);
                C24750yX.A0G(c0u5, 6);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0J(true);
                accessibilityNodeInfoCompat.A0K(z2);
                accessibilityNodeInfoCompat.A02.setEnabled(z3);
                accessibilityNodeInfoCompat.A0E(charSequence);
                return null;
            default:
                return null;
        }
        if (c1gb != null) {
            C89744Gn c89744Gn2 = ((ISX) c1gb).A03;
            boolean z4 = !z;
            if (c89744Gn2 != null) {
                C40603JKu c40603JKu = new C40603JKu();
                c40603JKu.A00 = z4;
                c89744Gn2.A00(c40603JKu);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Class<ISX> cls;
        String str;
        I0l i0l;
        I1F i1f = this.A00;
        EnumC39874IwJ enumC39874IwJ = this.A01;
        C40334JAd c40334JAd = this.A02;
        boolean z = this.A05;
        boolean z2 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(i1f, enumC39874IwJ, c40334JAd);
        int iOrdinal = enumC39874IwJ.ordinal();
        if (iOrdinal == 0) {
            I0l i0l2 = new I0l(c41681s6);
            i0l2.A03 = true;
            i0l2.A02 = true;
            i0l2.A01 = z;
            i0l2.A03 = z2;
            i0l2.A02 = false;
            AbstractC37931I1b.A02(i0l2).A1B(2);
            cls = ISX.class;
            str = "FDSToggleListCellImplComponent";
            i0l2.A00 = c41681s6.A0E(cls, "FDSToggleListCellImplComponent", -1131858126);
            i0l = i0l2;
        } else if (iOrdinal == 1) {
            I0n i0n = new I0n(c41681s6);
            i0n.A03 = true;
            i0n.A02 = true;
            i0n.A01 = z;
            i0n.A03 = z2;
            i0n.A02 = false;
            AbstractC37931I1b.A02(i0n).A1B(2);
            cls = ISX.class;
            str = "FDSToggleListCellImplComponent";
            i0n.A00 = c41681s6.A0E(cls, "FDSToggleListCellImplComponent", -1131858126);
            i0l = i0n;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            I0m i0m = new I0m(c41681s6);
            i0m.A03 = true;
            i0m.A02 = true;
            i0m.A01 = z;
            i0m.A03 = z2;
            i0m.A02 = false;
            AbstractC37931I1b.A02(i0m).A1B(2);
            cls = ISX.class;
            str = "FDSToggleListCellImplComponent";
            i0m.A00 = c41681s6.A0E(cls, "FDSToggleListCellImplComponent", -1131858126);
            i0l = i0m;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40602JKt c40602JKt = new C40602JKt();
        c40602JKt.A00 = i0l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i1f.A05 = c40602JKt;
        i1f.A0B = z2 ? c41681s6.A0B(cls, str) : null;
        i1f.A0b(c41681s6.A08(cls, str));
        i1f.A0D = enumC39874IwJ.accessibilityRole;
        AbstractC88894Cm abstractC88894CmACd = i1f.ACd(c40334JAd);
        if (abstractC88894CmACd != null) {
            return abstractC88894CmACd.A2N();
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), this.A04, Boolean.valueOf(this.A06), this.A02, this.A00, C18N.A0g(), null, null, this.A01};
    }
}
