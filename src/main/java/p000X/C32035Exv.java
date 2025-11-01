package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32035Exv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC32581FQf A00;

    public C32035Exv() {
        super("MessagingViewpointTracking");
    }

    public static C31879Euw A05(C41681s6 c41681s6) {
        C32035Exv c32035Exv = new C32035Exv();
        C31879Euw c31879Euw = new C31879Euw(c32035Exv, c41681s6, 0, 0);
        c31879Euw.A03 = new String[]{"viewModelReference"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31879Euw.A02 = bitSetA1D;
        c31879Euw.A01 = c32035Exv;
        c31879Euw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31879Euw;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = View.MeasureSpec.getSize(i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        AbstractC32581FQf abstractC32581FQf = this.A00;
        InterfaceC36356HPh interfaceC36356HPh = (InterfaceC36356HPh) c41681s6.A0L(InterfaceC36356HPh.class);
        C24750yX.A0G(view, 1);
        if (abstractC32581FQf == null || interfaceC36356HPh == null) {
            return;
        }
        while (!(view instanceof LithoView)) {
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return;
            }
        }
        interfaceC36356HPh.Cmg(view, abstractC32581FQf);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        InterfaceC36356HPh interfaceC36356HPh = (InterfaceC36356HPh) c41681s6.A0L(InterfaceC36356HPh.class);
        C24750yX.A0G(view, 1);
        while (true) {
            if (view == null) {
                view = null;
                break;
            } else {
                if (view instanceof LithoView) {
                    break;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
        }
        if (interfaceC36356HPh == null || view == null) {
            return;
        }
        interfaceC36356HPh.DH8(view);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                AbstractC32581FQf abstractC32581FQf = this.A00;
                AbstractC32581FQf abstractC32581FQf2 = ((C32035Exv) c1gb).A00;
                if (abstractC32581FQf != null) {
                    if (!abstractC32581FQf.equals(abstractC32581FQf2)) {
                    }
                } else if (abstractC32581FQf2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        return c41681s6.A0L(InterfaceC36356HPh.class) != null ? c41681s6.A0L(InterfaceC36356HPh.class).equals(c41681s62.A0L(InterfaceC36356HPh.class)) : c41681s62.A0L(InterfaceC36356HPh.class) == null;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new View(context);
    }
}
