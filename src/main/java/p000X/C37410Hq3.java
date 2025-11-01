package p000X;

import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContainer;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.Hq3 */
/* loaded from: classes8.dex */
public final class C37410Hq3 extends C0VI {

    /* renamed from: $t */
    public final int f2214$t;
    public final Object A00;

    public C37410Hq3(Object obj, int i) {
        this.f2214$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0VI, p000X.C0VH
    public void onAnimationEnd(View view) {
        HZ0 hz0;
        View view2;
        View view3;
        switch (this.f2214$t) {
            case 0:
                hz0 = ((KQJ) this.A00).A00;
                hz0.A0M.setAlpha(1.0f);
                hz0.A0O.A08(null);
                hz0.A0O = null;
                break;
            case 1:
                hz0 = (HZ0) this.A00;
                hz0.A0M.setAlpha(1.0f);
                hz0.A0O.A08(null);
                hz0.A0O = null;
                break;
            case 2:
                HZ0 hz02 = ((C42285K1q) this.A00).A01;
                hz02.A0M.setVisibility(8);
                PopupWindow popupWindow = hz02.A0B;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hz02.A0M.getParent() instanceof View) {
                    AbstractC36439HSu.A0F(hz02.A0M).requestApplyInsets();
                }
                hz02.A0M.A04();
                hz02.A0O.A08(null);
                hz02.A0O = null;
                view2 = hz02.A09;
                view2.requestApplyInsets();
                break;
            case 3:
                C37355Hod c37355Hod = (C37355Hod) this.A00;
                if (c37355Hod.A0D && (view3 = c37355Hod.A03) != null) {
                    view3.setTranslationY(0.0f);
                    c37355Hod.A08.setTranslationY(0.0f);
                }
                c37355Hod.A08.setVisibility(8);
                ActionBarContainer actionBarContainer = c37355Hod.A08;
                actionBarContainer.A04 = false;
                actionBarContainer.setDescendantFocusability(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                c37355Hod.A07 = null;
                InterfaceC44545KyR interfaceC44545KyR = c37355Hod.A05;
                if (interfaceC44545KyR != null) {
                    interfaceC44545KyR.C0A(c37355Hod.A06);
                    c37355Hod.A06 = null;
                    c37355Hod.A05 = null;
                }
                view2 = c37355Hod.A0A;
                if (view2 == null) {
                }
                view2.requestApplyInsets();
                break;
            default:
                C37355Hod c37355Hod2 = (C37355Hod) this.A00;
                c37355Hod2.A07 = null;
                c37355Hod2.A08.requestLayout();
                break;
        }
    }

    @Override // p000X.C0VI, p000X.C0VH
    public void onAnimationStart(View view) {
        switch (this.f2214$t) {
            case 0:
                ((KQJ) this.A00).A00.A0M.setVisibility(0);
                break;
            case 1:
                HZ0 hz0 = (HZ0) this.A00;
                hz0.A0M.setVisibility(0);
                if (hz0.A0M.getParent() instanceof View) {
                    AbstractC36439HSu.A0F(hz0.A0M).requestApplyInsets();
                    break;
                }
                break;
        }
    }
}
