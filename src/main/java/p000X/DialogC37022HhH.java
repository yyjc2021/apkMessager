package p000X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.HhH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37022HhH extends Dialog {
    public SlidingViewGroup A00;
    public boolean A01;
    public View A02;
    public final AbstractC40271J7q A03;
    public static final InterfaceC44231KtD A06 = JIR.A00;
    public static final InterfaceC44231KtD A04 = K61.A00;
    public static final InterfaceC44231KtD A05 = new I0E(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC37022HhH(Context context) {
        super(context, C01942._name_removed__res_0x7f1f000f);
        C24750yX.A0G(context, 1);
        this.A03 = new I0G(this);
        Context context2 = getContext();
        C24750yX.A0C(context2);
        SlidingViewGroup slidingViewGroup = new SlidingViewGroup(context2, null, 0);
        this.A00 = slidingViewGroup;
        slidingViewGroup.A07 = this.A03;
        if (!slidingViewGroup.A0H) {
            slidingViewGroup.A0H = true;
            slidingViewGroup.requestLayout();
        }
        SlidingViewGroup slidingViewGroup2 = this.A00;
        if (slidingViewGroup2 != null) {
            slidingViewGroup2.A04(new InterfaceC44231KtD[]{A06, A05, A04}, true);
            SlidingViewGroup slidingViewGroup3 = this.A00;
            if (slidingViewGroup3 != null) {
                slidingViewGroup3.A08 = new K62(this);
                slidingViewGroup3.setFitsSystemWindows(true);
                SlidingViewGroup slidingViewGroup4 = this.A00;
                if (slidingViewGroup4 != null) {
                    super.setContentView(slidingViewGroup4);
                    return;
                }
            }
        }
        C24750yX.A0O("slidingViewGroup");
        throw C0RU.createAndThrow();
    }

    public final void A00() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.A01 = true;
        SlidingViewGroup slidingViewGroup = this.A00;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A03(A06, slidingViewGroup.A02, false);
        slidingViewGroup.A0F = false;
        C42035JuG c42035JuG = slidingViewGroup.A0A;
        if (c42035JuG != null) {
            c42035JuG.A0C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setContentView(View view) {
        SlidingViewGroup slidingViewGroup;
        C24750yX.A0G(view, 0);
        View view2 = this.A02;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null) {
            this.A02 = view;
            slidingViewGroup = this.A00;
            if (slidingViewGroup != null) {
                slidingViewGroup.addView(view);
                return;
            }
        } else {
            SlidingViewGroup slidingViewGroup2 = this.A00;
            if (slidingViewGroup2 != null) {
                slidingViewGroup2.removeView(view2);
                this.A02 = view;
                slidingViewGroup = this.A00;
                if (slidingViewGroup != null) {
                }
            }
        }
        C24750yX.A0O("slidingViewGroup");
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Dialog
    public void show() {
        this.A01 = false;
        SlidingViewGroup slidingViewGroup = this.A00;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0F = true;
        super.show();
        slidingViewGroup.A03(A05, slidingViewGroup.A02, false);
    }
}
