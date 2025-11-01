package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISe */
/* loaded from: classes8.dex */
public final class C38612ISe extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JWP A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39929IxC A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JIT A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC41571rt A08;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C38612ISe() {
        super("FDSIconToggleButtonImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -192506059) {
            C24750yX.A0I(c89744Gn.A00.A00, ((C4b5) obj).A00);
            return null;
        }
        if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C0U5 c0u5 = c27632Cyy.A01;
            boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
            boolean z = ((C38612ISe) c4aq).A0B;
            C24750yX.A0G(c41681s6, 0);
            C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A02.setHintText(c41681s6.A0P(2132022725));
            if (z) {
                accessibilityNodeInfoCompat.A0J(z);
                accessibilityNodeInfoCompat.A0K(zA1b);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C40334JAd c40334JAd = this.A07;
        EnumC41571rt enumC41571rt = this.A08;
        JWP jwp = this.A04;
        EnumC39929IxC enumC39929IxC = this.A05;
        boolean z = this.A0D;
        JIT jit = this.A06;
        int i = this.A03;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = this.A01;
        boolean z2 = this.A0C;
        CharSequence charSequence = this.A0A;
        C89744Gn c89744GnA0E = this.A09;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c40334JAd, enumC41571rt, jwp, enumC39929IxC);
        C24750yX.A0G(jit, 6);
        I0Y i0y = new I0Y(c41681s6);
        ((I17) i0y).A00 = jwp;
        i0y.A07 = charSequence;
        ((I17) i0y).A01 = z ? EnumC40081Izv.FILLED : EnumC40081Izv.OUTLINE;
        ((I17) i0y).A02 = enumC39929IxC;
        ((I17) i0y).A04 = enumC41571rt;
        if (c89744GnA0E == null) {
            c89744GnA0E = c41681s6.A0E(C38612ISe.class, "FDSIconToggleButtonImplComponent", -192506059);
        }
        i0y.A06 = c89744GnA0E;
        i0y.A0m("android.widget.Button");
        i0y.A0b(c41681s6.A0G(C38612ISe.class, "FDSIconToggleButtonImplComponent", AbstractC93744aC.A1a(z), 466811311));
        i0y.A0h(AnonymousClass277.TOP, i);
        i0y.A0h(AnonymousClass277.BOTTOM, i2);
        i0y.A0h(AnonymousClass277.START, i3);
        i0y.A0h(AnonymousClass277.END, i4);
        ((I17) i0y).A03 = jit;
        i0y.A08 = z2;
        AbstractC88894Cm abstractC88894CmACd = i0y.ACd(c40334JAd);
        if (abstractC88894CmACd != null) {
            return abstractC88894CmACd.A2N();
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0B), this.A09, this.A0A, this.A07, Boolean.valueOf(this.A0C), this.A08, this.A04, this.A05, Boolean.valueOf(this.A0D), Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A06};
    }
}
