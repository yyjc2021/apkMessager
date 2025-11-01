package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.9PN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PN extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    public C9PN() {
        super("RoundedCornerSelfView");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        float f = this.A00;
        C24750yX.A0G(c44301x5, 4);
        int size = View.MeasureSpec.getSize(i2);
        c44301x5.A00 = size;
        c44301x5.A01 = (int) (f * size);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        int i = this.A01;
        C24750yX.A0G(view, 1);
        view.setForeground(new C36757Hcn(i, -16777216));
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C24750yX.A0I(c41681s6, viewGroup);
        viewGroup.addView(((C1930498x) AbstractC272018e.A05(66072)).A00(C41681s6.A00(c41681s6), AbstractC175878It.A01(viewGroup, "RoundedCornerSelfView"), 6));
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9PN c9pn = (C9PN) c1gb;
                if (Float.compare(this.A00, c9pn.A00) != 0 || this.A01 != c9pn.A01) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new FbFrameLayout(context);
    }
}
