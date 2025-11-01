package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;

/* loaded from: classes9.dex */
public abstract class MFD extends Enum {
    public static final MFD A03 = new C46324Lwk(0);
    public static final MFD A01 = new C46324Lwk(1);
    public static final MFD A02 = new C46324Lwk(2);
    public static final MFD A00 = new C46324Lwk(3);
    public static final MFD A04 = new C46324Lwk(4);
    public static final MFD A05 = new C46324Lwk(5);

    public MFD(String str, int i) {
        super(str, i);
    }

    public static Bundle A00(String str, String str2, int i) {
        AnonymousClass066.A00(str);
        Bundle bundle = new Bundle();
        bundle.putInt("page_id", i);
        bundle.putString("savedTitleText", str);
        bundle.putString("savedSubtitleText", str2);
        return bundle;
    }

    public Fragment A01(Resources resources, PaymentPinParams paymentPinParams, MIE mie, int i) throws Resources.NotFoundException {
        switch (((C46324Lwk) this).f2773$t) {
            case 0:
                int i2 = mie.mPageId;
                String string = resources.getString(mie.mActionBarTitleResId);
                String string2 = resources.getString(mie.mHeaderTextResId);
                int i3 = mie.mExplanationTextResId;
                String string3 = i3 != 0 ? resources.getString(i3) : null;
                boolean z = mie.mShowForgotLink;
                boolean z2 = mie.mShowSkipLink;
                boolean z3 = mie.mIsNuxFlow;
                String str = mie.mAuthFlowStepType;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("page_id", i2);
                bundleA0G.putString("savedHeaderTitle", string);
                bundleA0G.putString("savedHeaderSubtitle", string2);
                bundleA0G.putString("savedActionText", string3);
                bundleA0G.putBoolean("savedShowForgetPinButton", z);
                bundleA0G.putBoolean("savedShowSkipButton", z2);
                bundleA0G.putBoolean("savedIsNuxFlow", z3);
                bundleA0G.putInt("savedTag", i);
                bundleA0G.putParcelable("savedPaymentParams", paymentPinParams);
                if (!TextUtils.isEmpty(paymentPinParams.A0B)) {
                    bundleA0G.putBundle("savedAuthContentParams", AbstractC47306Mft.A00(paymentPinParams, str));
                }
                LTU ltu = new LTU();
                ltu.setArguments(bundleA0G);
                return ltu;
            case 1:
                int i4 = mie.mPageId;
                String string4 = resources.getString(mie.mActionBarTitleResId);
                String string5 = resources.getString(mie.mHeaderTextResId);
                String string6 = resources.getString(mie.mExplanationTextResId);
                Bundle bundleA00 = A00(string4, string5, i4);
                bundleA00.putString("savedActionButtonText", string6);
                bundleA00.putInt("savedTag", i);
                bundleA00.putParcelable("savedPaymentParams", paymentPinParams);
                LTV ltv = new LTV();
                ltv.setArguments(bundleA00);
                return ltv;
            case 2:
                int i5 = mie.mPageId;
                String string7 = resources.getString(mie.mActionBarTitleResId);
                String string8 = resources.getString(mie.mHeaderTextResId);
                String string9 = resources.getString(mie.mExplanationTextResId);
                Bundle bundleA002 = A00(string7, string8, i5);
                bundleA002.putString("savedActionButtonText", string9);
                bundleA002.putInt("savedTag", i);
                bundleA002.putParcelable("savedPaymentParams", paymentPinParams);
                if (TextUtils.isEmpty(paymentPinParams.A0B)) {
                    C48205Mvu c48205MvuA00 = paymentPinParams.A00();
                    c48205MvuA00.A0B = "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB";
                    paymentPinParams = new PaymentPinParams(c48205MvuA00);
                }
                bundleA002.putBundle("savedAuthContentParams", AbstractC47306Mft.A00(paymentPinParams, "RECOVER_PIN"));
                LTW ltw = new LTW();
                ltw.setArguments(bundleA002);
                return ltw;
            case 3:
                int i6 = mie.mPageId;
                String string10 = resources.getString(mie.mActionBarTitleResId);
                String string11 = resources.getString(mie.mHeaderTextResId);
                String string12 = resources.getString(mie.mExplanationTextResId);
                Bundle bundleA003 = A00(string10, string11, i6);
                bundleA003.putString("savedConfirmationText", string12);
                bundleA003.putInt("savedTag", i);
                bundleA003.putParcelable("savedPaymentParams", paymentPinParams);
                LTB ltb = new LTB();
                ltb.setArguments(bundleA003);
                return ltb;
            case 4:
                Bundle bundleA004 = A00(resources.getString(mie.mActionBarTitleResId), resources.getString(mie.mHeaderTextResId), mie.mPageId);
                bundleA004.putInt("savedPinLockedFragment", i);
                LSy lSy = new LSy();
                lSy.setArguments(bundleA004);
                return lSy;
            default:
                N3L n3lA09 = C95914eP.A09();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("AUTH_PURPOSE", "PIN_RECOVERY");
                bundleA0G2.putString("PAYMENT_TYPE", paymentPinParams.A0A.mValue);
                AbstractC47407Mhc.A00(bundleA0G2);
                return n3lA09.A08.A00(bundleA0G2, "PIN_RESET_BY_CVV_PAYPAL");
        }
    }
}
