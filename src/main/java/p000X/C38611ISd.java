package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38611ISd extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JWP A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39935IxI A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39912Iwv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JSR A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39916Iwz A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A05;
    public C89744Gn A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C38611ISd() {
        super("FDSToggleButtonImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            boolean z = ((C38611ISd) c4aq).A0C;
            C24750yX.A0I(c41681s6, view);
            if (C18N.A1X(C41868Jqo.A00(), 72341886514175838L)) {
                AbstractC41812Jo5.A02(view, !z ? C0RG.A00 : C0RG.A01);
            }
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C38611ISd) c1gb).A06) != null) {
                C40708JPb c40708JPb = new C40708JPb();
                c40708JPb.A00 = view;
                c40708JPb.A01 = !z;
                c89744Gn2.A00(c40708JPb);
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                Object[] objArr = c89744Gn.A03;
                boolean zA1b = AbstractC165617oR.A1b(objArr, 0);
                boolean zA1b2 = AbstractC165617oR.A1b(objArr, 1);
                C24750yX.A0G(c41681s62, 0);
                AbstractC93764aE.A0j(1, view2, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A02.setHintText(c41681s62.A0P(2132022725));
                if (zA1b2) {
                    accessibilityNodeInfoCompat.A0J(true);
                    accessibilityNodeInfoCompat.A0K(zA1b);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        JWP jwp = this.A00;
        C40334JAd c40334JAd = this.A05;
        String str = this.A09;
        CharSequence charSequence = this.A07;
        CharSequence charSequence2 = this.A08;
        boolean z2 = this.A0C;
        EnumC39916Iwz enumC39916Iwz = this.A04;
        EnumC39912Iwv enumC39912Iwv = this.A02;
        EnumC39935IxI enumC39935IxI = this.A01;
        JSR jsr = this.A03;
        boolean z3 = this.A0B;
        boolean z4 = this.A0A;
        c41681s6.A0L(ContextChain.class);
        C24750yX.A0G(c40334JAd, 2);
        AbstractC165637oT.A1O(enumC39916Iwz, enumC39912Iwv);
        AbstractC165617oR.A1V(enumC39935IxI, 10, jsr);
        EnumC39945IxS enumC39945IxS = (!z2 ? z3 : !z3) ? enumC39916Iwz.inactive : enumC39916Iwz.active;
        I0O i0o = new I0O(c41681s6);
        ((I1C) i0o).A00 = jwp;
        CharSequence charSequence3 = charSequence2;
        if (z2) {
            charSequence3 = charSequence;
        }
        i0o.A07 = charSequence3;
        i0o.A0t(str);
        if (enumC39945IxS != null) {
            ((I1C) i0o).A03 = enumC39945IxS;
        }
        ((I1C) i0o).A02 = enumC39935IxI;
        i0o.A0B = false;
        ((I1C) i0o).A04 = enumC39912Iwv;
        ((I1C) i0o).A01 = z2 ? EnumC40081Izv.FILLED : EnumC40081Izv.OUTLINE;
        i0o.A06 = c41681s6.A0B(C38611ISd.class, "FDSToggleButtonImplComponent");
        i0o.A0A = z4;
        i0o.A0m("android.widget.Button");
        if (charSequence != null) {
            z = charSequence.equals(charSequence2);
        }
        i0o.A0b(c41681s6.A0G(C38611ISd.class, "FDSToggleButtonImplComponent", AbstractC36436HSr.A1b(Boolean.valueOf(z2), z), 466811311));
        ((I1C) i0o).A05 = jsr;
        CallerContext callerContext = c40334JAd.A00;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
            C24750yX.A0D(callerContext);
        }
        return i0o.A0T(callerContext);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A05, Boolean.valueOf(this.A0A), this.A03, this.A00, this.A08, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), C18N.A0g(), this.A09, this.A01, this.A04, this.A02};
    }
}
