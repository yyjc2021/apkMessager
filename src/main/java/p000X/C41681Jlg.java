package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Jlg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41681Jlg {
    public Context A00;
    public JSS A01;
    public InterfaceC44385Kvo A02;
    public boolean A03;

    public static final void A00(C41681Jlg c41681Jlg) {
        if (A01(c41681Jlg)) {
            return;
        }
        Context context = c41681Jlg.A00;
        if (context instanceof FragmentActivity) {
            Activity activity = (Activity) context;
            View viewA0B = ECF.A0B(activity);
            C24750yX.A0C(viewA0B);
            if (viewA0B instanceof FrameLayout) {
                c41681Jlg.A03 = true;
                int iA0H = AbstractC36435HSq.A0H(context);
                AbstractC165617oR.A11(viewA0B, iA0H);
                if (activity.getWindow() != null) {
                    activity.getWindow().setStatusBarColor(iA0H);
                    activity.getWindow().setNavigationBarColor(iA0H);
                }
            }
        }
    }

    public static final boolean A01(C41681Jlg c41681Jlg) {
        Context context = c41681Jlg.A00;
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return activity.isDestroyed() || activity.isFinishing();
    }

    public final void A02(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        if (A01(this)) {
            return;
        }
        Context context = this.A00;
        if (context instanceof FragmentActivity) {
            View viewA0B = ECF.A0B((Activity) context);
            C24750yX.A0C(viewA0B);
            if (viewA0B instanceof FrameLayout) {
                JSS jss = this.A01;
                jss.A01.post(new KQZ(jss));
                if (!this.A03) {
                    A00(this);
                }
                InterfaceC44385Kvo interfaceC44385Kvo = this.A02;
                C36860HeV c36860HeV = new C36860HeV(runnable, 1);
                C24750yX.A0H(context, 1, interfaceC44385Kvo);
                new C36859HeU(context, c36860HeV, interfaceC44385Kvo, new KL6(context)).A00((FrameLayout) viewA0B, false, true);
            }
        }
    }
}
