package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.IUm */
/* loaded from: classes8.dex */
public final class C38671IUm extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45441zC A00;
    public C45441zC[] A01;

    public C38671IUm() {
        super("QplOverlayDuration");
    }

    public static final FrameLayout A05(Context context) {
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context);
        AbstractC22355AkG.A15(customFrameLayout, -1);
        FbTextView fbTextView = new FbTextView(context);
        fbTextView.setTextColor(C41601rw.A02.A01(context));
        fbTextView.setGravity(17);
        fbTextView.setTextSize(2, 12.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        fbTextView.setLayoutParams(layoutParams);
        customFrameLayout.addView(fbTextView);
        return customFrameLayout;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Q(int i, Object obj) {
        if (i == 0) {
            ViewGroup viewGroup = (ViewGroup) obj;
            C45441zC c45441zC = this.A00;
            long jA07 = AnonymousClass001.A07(c45441zC != null ? c45441zC.A00 : null);
            C24750yX.A0G(viewGroup, 0);
            View childAt = viewGroup.getChildAt(0);
            C24750yX.A0K(childAt, AbstractC165597oP.A00(26));
            ((TextView) childAt).setText(AbstractC47133Mct.A00(jA07));
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45441zC[] A0j() {
        return this.A01;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        Context context = c41681s6.A0C;
        AbstractC165637oT.A12(context);
        FrameLayout frameLayoutA05 = A05(context);
        View viewA0N = AbstractC36436HSr.A0N(frameLayoutA05);
        C24750yX.A0K(viewA0N, AbstractC165597oP.A00(26));
        ((TextView) viewA0N).setText(AbstractC47133Mct.A00(9999L));
        frameLayoutA05.measure(i, i2);
        c44301x5.A01 = frameLayoutA05.getMeasuredWidth() + AbstractC22356AkH.A01(c41681s6, AbstractC165627oS.A0F());
        c44301x5.A00 = frameLayoutA05.getMeasuredHeight();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C45441zC c45441zC = this.A00;
                C45441zC c45441zC2 = ((C38671IUm) c1gb).A00;
                if (c45441zC != null) {
                    if (!c45441zC.equals(c45441zC2)) {
                    }
                } else if (c45441zC2 != null) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        return A05(context);
    }
}
