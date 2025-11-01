package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.fbpay.auth.models.AuthTicketType;
import com.google.common.base.Preconditions;
import java.security.KeyStoreException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class NOm {
    public Context A00;
    public FbUserSession A01;
    public AbstractC90684La A02;
    public AbstractC90684La A03;
    public AbstractC90684La A04;
    public FBPayMessengerConfig A05;
    public NNb A06;
    public MV9 A07;
    public NLQ A08;
    public OY7 A09;
    public C46974MYt A0A;
    public N2D A0B;
    public N2O A0C;
    public FbpayPin A0D;
    public NG5 A0E;
    public NM9 A0F;
    public C47307Mfu A0G;
    public C49192Niz A0H;
    public C48685NKi A0I;
    public NOr A0J;
    public C06I A0K;
    public C5LB A0L;
    public Executor A0M;
    public AtomicBoolean A0N;

    public static Bundle A00(NOm nOm) {
        String str;
        Bundle bundleA0G = C18N.A0G();
        PaymentItemType paymentItemType = nOm.A07.A03;
        if (paymentItemType != null && (str = paymentItemType.mValue) != null) {
            bundleA0G.putString("payment_type", str);
        }
        return bundleA0G;
    }

    public static void A01(NOm nOm) {
        if (nOm.A0N.getAndSet(false)) {
            return;
        }
        C18960nH.A02(NOm.class, "authentication not in progress, but we finish the auth!!");
    }

    public static void A02(NOm nOm, String str) {
        A01(nOm);
        NEb nEb = nOm.A07.A04;
        AbstractC47941Mqs c46340Lx1 = nOm.A0J.A06(str) ? new C46340Lx1(MGQ.CLIENT_AUTH_TOKEN, str) : new C46341Lx2(MGQ.FINGERPRINT, str);
        MGQ mgq = c46340Lx1.A00;
        C46349Lxf c46349Lxf = nEb.A00;
        c46349Lxf.A06.A00(mgq, c46340Lx1.A01);
        c46349Lxf.A0A.set(MG4.SUCCESS);
    }

    public static void A03(NOm nOm, String str) {
        MV9 mv9 = nOm.A07;
        C62082rd c62082rd = mv9.A00;
        c62082rd.A1T(nOm.A03);
        Context context = c62082rd.getContext();
        EnumC46577MGe enumC46577MGe = EnumC46577MGe.A08;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false);
        PaymentsLoggingSessionData paymentsLoggingSessionData = mv9.A02;
        Resources resources = nOm.A00.getResources();
        nOm.A0K.A06().A0D(PaymentPinV2Activity.A1A(context, new PaymentPinParams(A00(nOm), enumC46577MGe, paymentsDecoratorParams, paymentsLoggingSessionData, mv9.A03, str, AbstractC47305Mfs.A00(resources), null, -1.0f)), c62082rd, 5001);
    }

    public static void A04(NOm nOm, String str, int i) {
        MV9 mv9 = nOm.A07;
        C62082rd c62082rd = mv9.A00;
        c62082rd.A1T(nOm.A03);
        float dimension = AbstractC93744aC.A05(c62082rd).getDimension(C01882._name_removed__res_0x7f1900c6);
        Context context = c62082rd.getContext();
        EnumC46577MGe enumC46577MGe = EnumC46577MGe.A08;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        PaymentsLoggingSessionData paymentsLoggingSessionData = mv9.A02;
        nOm.A0K.A06().A0D(PaymentPinV2Activity.A1A(context, new PaymentPinParams(A00(nOm), enumC46577MGe, new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false), paymentsLoggingSessionData, mv9.A03, "VERIFY_PIN_TO_PAY", null, str, dimension)), c62082rd, i);
    }

    public static boolean A05(NOm nOm, @AuthTicketType FbUserSession fbUserSession, String str) {
        if (nOm.A07.A03 == null) {
            C18960nH.A0E("AuthenticationManager", "PaymentItemType should not be null!!");
        }
        if (!NOr.A01()) {
            return false;
        }
        if (!C18N.A1W(C18N.A0Q(nOm.A0B.A00), C18N.A0S(N2D.A04, ((FbUserSessionImpl) fbUserSession).A00)) && nOm.A0B.A01(fbUserSession) && nOm.A0A.A00(fbUserSession, nOm.A0C) == C0RG.A0N) {
            try {
                if (C48685NKi.A01(nOm.A0I, fbUserSession)) {
                    return false;
                }
            } catch (KeyStoreException unused) {
            }
        }
        MV9 mv9 = nOm.A07;
        MR4 mr4 = mv9.A01;
        if (mr4 == null) {
            nOm.A06.A08(PaymentsFlowStep.A1j, mv9.A02, mv9.A03, AnonymousClass001.A0L("mAuthParams.getPttParams() is not provided from call site, these are mandatory params for e2e based authentication"));
            nOm.A07.A04.A00();
            A01(nOm);
            return true;
        }
        String str2 = mr4.A01;
        List listSingletonList = Collections.singletonList(str2);
        PaymentItemType paymentItemType = mv9.A03;
        String str3 = paymentItemType != null ? paymentItemType.mValue : "MOR_P2P_TRANSFER";
        PaymentsLoggingSessionData paymentsLoggingSessionData = mv9.A02;
        Preconditions.checkNotNull(paymentsLoggingSessionData);
        MPX mpxA01 = N6W.A01(str, str3, paymentsLoggingSessionData.sessionId, listSingletonList);
        N3L n3lA09 = C95914eP.A09();
        C62082rd c62082rd = mv9.A00;
        MediatorLiveData mediatorLiveDataA02 = n3lA09.A02(c62082rd).A02(mpxA01, mr4.A00, str2);
        mediatorLiveDataA02.observe(c62082rd, new C48897Nct((LiveData) mediatorLiveDataA02, (Observer) LBf.A00(nOm, 16), 18));
        return true;
    }
}
