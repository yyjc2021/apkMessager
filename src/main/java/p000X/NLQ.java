package p000X;

import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebookpay.logging.FBPayLoggerData;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NLQ {
    public LifecycleOwner A00;
    public LiveData A01;
    public InterfaceC76673fl A02;
    public MWA A03;
    public NOr A04;

    public static AuthenticationParams A00(MTW mtw, AuthenticationParams authenticationParams) {
        C2N6.A06(authenticationParams);
        Bundle bundle = authenticationParams.A00;
        Bundle bundle2 = authenticationParams.A01;
        String str = authenticationParams.A06;
        boolean z = authenticationParams.A08;
        boolean z2 = authenticationParams.A09;
        String str2 = authenticationParams.A07;
        PaymentItemType paymentItemType = authenticationParams.A04;
        PaymentsLoggingSessionData paymentsLoggingSessionData = authenticationParams.A03;
        Boolean bool = authenticationParams.A05;
        String str3 = mtw.A03;
        ECF.A1Y(str3);
        String str4 = mtw.A02;
        C2N6.A07(str4, "description");
        String str5 = mtw.A00;
        C2N6.A07(str5, "actionButtonText");
        return new AuthenticationParams(bundle, bundle2, new BioPromptContent(str5, str4, str3), paymentsLoggingSessionData, paymentItemType, bool, str, str2, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Fragment fragment, FragmentActivity fragmentActivity, AuthenticationParams authenticationParams, NLQ nlq, OY7 oy7, boolean z) {
        boolean z2;
        MWA mwa = nlq.A03;
        C49680Ntp c49680Ntp = new C49680Ntp(nlq, oy7);
        if (fragmentActivity == null) {
            z2 = fragment != null;
        }
        Preconditions.checkState(z2, "Either activity or fragment is mandatory");
        mwa.A03 = fragment;
        mwa.A04 = fragmentActivity;
        mwa.A09 = c49680Ntp;
        mwa.A0E = z;
        Preconditions.checkNotNull(authenticationParams);
        mwa.A08 = authenticationParams;
        CancellationSignal cancellationSignal = new CancellationSignal();
        mwa.A01 = cancellationSignal;
        cancellationSignal.setOnCancelListener(new NRP(mwa));
        C48376N0u c48376N0u = (C48376N0u) mwa.A0B.A02.get();
        MR5 mr5 = c48376N0u.A02;
        Optional optionalFromNullable = Optional.fromNullable(mr5.A00.BGI(C18N.A0S(mr5.A01, "nonce_key/"), null));
        if (optionalFromNullable.isPresent()) {
            C48376N0u.A00(mwa, c48376N0u, (String) optionalFromNullable.get(), 1);
            return;
        }
        CancellationSignal cancellationSignal2 = mwa.A01;
        if (cancellationSignal2 != null) {
            cancellationSignal2.cancel();
            mwa.A01 = null;
        }
    }

    public static void A02(LifecycleOwner lifecycleOwner, Observer observer, C46754MOi c46754MOi, NLQ nlq, PaymentsLoggingSessionData paymentsLoggingSessionData) {
        FBPayLoggerData fBPayLoggerData;
        C45046LLo c45046LLo = (C45046LLo) N3L.A00((ViewModelStoreOwner) lifecycleOwner).get(C45046LLo.class);
        if (paymentsLoggingSessionData != null) {
            fBPayLoggerData = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            fBPayLoggerData = new FBPayLoggerData(null, c46754MOi.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"), AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
        }
        C24750yX.A0G(fBPayLoggerData, 0);
        c45046LLo.A01 = fBPayLoggerData;
        LiveData liveDataA00 = c45046LLo.A00(c46754MOi);
        nlq.A01 = liveDataA00;
        liveDataA00.observe(lifecycleOwner, observer);
    }

    public void A03(Fragment fragment, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AuthenticationParams authenticationParams, OY7 oy7, boolean z) {
        Bundle bundle;
        this.A00 = lifecycleOwner;
        if (!NOr.A02() || (bundle = authenticationParams.A01) == null) {
            A01(fragment, null, authenticationParams, this, oy7, z);
        } else {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A02(lifecycleOwner, new C48887Ncj(fragment, fbUserSession, authenticationParams, this, oy7, z), AbstractC47144Md4.A00(bundle), this, authenticationParams.A03);
        }
    }
}
