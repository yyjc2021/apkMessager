package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class NOF {
    public final Integer A01 = (Integer) AbstractC272018e.A05(100730);
    public final C0M4 A00 = C271918d.A00(147625);

    public static final NOF A00() {
        return new NOF();
    }

    public static void A01(Activity activity, PaymentsDecoratorAnimation paymentsDecoratorAnimation) {
        int i;
        int i2;
        int iOrdinal = paymentsDecoratorAnimation.ordinal();
        if (iOrdinal == 0) {
            i = R.anim._name_removed__res_0x7f01007e;
            i2 = R.anim._name_removed__res_0x7f010033;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw AnonymousClass002.A05(paymentsDecoratorAnimation, "Illegal animation seen: ", AnonymousClass001.A0k());
                }
                activity.overridePendingTransition(0, 0);
                return;
            }
            i = R.anim._name_removed__res_0x7f01007e;
            i2 = R.anim._name_removed__res_0x7f010033;
        } else {
            i = R.anim._name_removed__res_0x7f01007e;
            i2 = R.anim._name_removed__res_0x7f010035;
        }
        activity.overridePendingTransition(i, i2);
    }

    public static void A02(Activity activity, PaymentsDecoratorAnimation paymentsDecoratorAnimation) {
        int i;
        int iOrdinal = paymentsDecoratorAnimation.ordinal();
        if (iOrdinal == 0) {
            i = R.anim._name_removed__res_0x7f010030;
        } else {
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw AnonymousClass002.A05(paymentsDecoratorAnimation, "Illegal animation seen: ", AnonymousClass001.A0k());
                }
                activity.overridePendingTransition(0, 0);
                return;
            }
            i = R.anim._name_removed__res_0x7f010032;
        }
        activity.overridePendingTransition(i, R.anim._name_removed__res_0x7f01007f);
    }

    public static void A03(Activity activity, PaymentsTitleBarStyle paymentsTitleBarStyle, boolean z) {
        if (z || paymentsTitleBarStyle != PaymentsTitleBarStyle.A05) {
            return;
        }
        View viewFindViewById = activity.findViewById(R.id._name_removed__res_0x7f0b08f6);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        viewFindViewById.setLayoutParams(layoutParams);
    }

    public void A04(Activity activity, FbUserSession fbUserSession, PaymentsTitleBarStyle paymentsTitleBarStyle, boolean z) {
        int i;
        this.A00.get();
        C24750yX.A0G(fbUserSession, 2);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67005);
        Resources.Theme theme = activity.getTheme();
        int iIntValue = this.A01.intValue();
        C24750yX.A0G(theme, 0);
        theme.applyStyle(iIntValue, true);
        C0M4 c0m4 = c273418wA02.A00;
        if (((C32371Zp) c0m4.get()).A06() && ((C32371Zp) c0m4.get()).A05()) {
            theme.applyStyle(AbstractC33391bv.A00(true), true);
        }
        if (paymentsTitleBarStyle == PaymentsTitleBarStyle.A05) {
            if (z) {
                i = C01872._name_removed__res_0x7f18026a;
            } else {
                Window window = activity.getWindow();
                Preconditions.checkNotNull(window);
                AbstractC44811L6q.A0w(window, 0);
                window.setFlags(2, 2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.6f;
                window.setAttributes(attributes);
                i = android.R.color.transparent;
            }
            Window window2 = activity.getWindow();
            Preconditions.checkNotNull(window2);
            C43411vV.A02(window2, activity.getColor(i));
        }
    }

    public void A05(Activity activity, PaymentsTitleBarStyle paymentsTitleBarStyle) {
        A04(activity, AbstractC93754aD.A0N(activity), paymentsTitleBarStyle, true);
    }
}
