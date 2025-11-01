package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsActivity;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsParams;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodWithBalance;
import com.facebook.payments.paymentmethods.picker.protocol.GetPaymentMethodsInfoParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46350Lxg extends N3y {
    public Context A00;
    public C62082rd A01;
    public C58462jc A02;
    public MYY A03;
    public P2pPaymentConfig A04;
    public P2pPaymentData A05;
    public C48275MyS A06;
    public N1Y A07;
    public PaymentMethod A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ListenableFuture A0C;
    public ListenableFuture A0D;
    public SettableFuture A0E;
    public SettableFuture A0F;
    public SettableFuture A0G;
    public C58462jc A0K;
    public final Resources A0M;
    public final NjN A0T;
    public final Executor A0U;
    public final C6UO A0S = AbstractC36440HSv.A0Q();
    public final C0M4 A0O = C271818c.A00(132096);
    public final C0M4 A0P = C271818c.A00(101306);
    public final C0M4 A0N = C271818c.A00(131448);
    public final ND2 A0R = (ND2) AbstractC272018e.A05(132213);
    public final C47805MoY A0Q = new C47805MoY(this);
    public final DialogInterface.OnCancelListener A0L = new Jv5(this, 2);
    public boolean A0H = false;
    public boolean A0J = false;
    public boolean A0I = false;

    public C46350Lxg() {
        NjN njNA0b = AbstractC44814L6t.A0b();
        Context contextA00 = FbInjector.A00();
        Executor executorA17 = ECH.A17();
        this.A0T = njNA0b;
        this.A0M = contextA00.getResources();
        this.A0U = executorA17;
    }

    public static Intent A00(C46350Lxg c46350Lxg, PayPalBillingAgreement payPalBillingAgreement) {
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = PaymentsDecoratorParams.A00();
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = paymentsDecoratorParamsA00.paymentsDecoratorAnimation;
        PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParamsA00.paymentsTitleBarStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParamsA00.paymentsTitleBarTitleStyle;
        String str = paymentsDecoratorParamsA00.paymentsTitleBarButtonText;
        Optional optional = paymentsDecoratorParamsA00.A00;
        String str2 = paymentsDecoratorParamsA00.paymentsPayBarButtonText;
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str2 != null ? str2 : null, str, false);
        Context context = c46350Lxg.A00;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        CurrencyAmount currencyAmountA00 = c46350Lxg.A05.A00();
        C2N6.A07(currencyAmountA00, "currencyAmount");
        String str3 = payPalBillingAgreement.f3805id;
        C2N6.A07(str3, "paypalBaId");
        HashSet hashSetA0e = AbstractC93764aE.A0e("paymentsDecoratorParams", hashSetA0x, hashSetA0x);
        P2pPaypalFundingOptionsParams p2pPaypalFundingOptionsParams = new P2pPaypalFundingOptionsParams();
        C2N6.A07(currencyAmountA00, "currencyAmount");
        p2pPaypalFundingOptionsParams.A00 = currencyAmountA00;
        p2pPaypalFundingOptionsParams.A01 = paymentsDecoratorParams;
        C2N6.A07(str3, "paypalBaId");
        p2pPaypalFundingOptionsParams.A02 = str3;
        p2pPaypalFundingOptionsParams.A03 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA0E = C18N.A0E(context, P2pPaypalFundingOptionsActivity.class);
        intentA0E.putExtra("extra_paypal_funding_options_param", p2pPaypalFundingOptionsParams);
        return intentA0E;
    }

    public static ArrayList A01(C46350Lxg c46350Lxg) {
        String string;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList immutableList = c46350Lxg.A0B;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(((PaymentMethod) it.next()).AkG(c46350Lxg.A0M));
            }
        }
        ImmutableList immutableList2 = c46350Lxg.A09;
        if (immutableList2 != null) {
            C4GG it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                if (AnonymousClass001.A0h(it2).equals("DEBIT_CARD") && (string = c46350Lxg.A0M.getString(2132032867)) != null) {
                    arrayListA0t.add(string);
                }
            }
        }
        return arrayListA0t;
    }

    public static void A02(FbUserSession fbUserSession, C46350Lxg c46350Lxg) {
        ListenableFuture listenableFutureA00;
        if (c46350Lxg.A0A != null) {
            if (c46350Lxg.A0J) {
                A04(fbUserSession, c46350Lxg, c46350Lxg.A0B);
                return;
            }
            QuickPerformanceLogger quickPerformanceLogger = ((C47954Mr5) c46350Lxg.A0O.get()).A00.A00.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(319422465, AbstractC10760Rg.A0Z("fetch_payment_methods", "_start"));
            }
            NjN njN = c46350Lxg.A0T;
            if (AbstractC85763z2.A02(njN.A00)) {
                listenableFutureA00 = njN.A00;
            } else {
                C46913MWb c46913MWb = (C46913MWb) C1C7.A04(fbUserSession, 132223);
                PaymentItemType paymentItemType = PaymentItemType.A0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = new GetPaymentMethodsInfoParams();
                getPaymentMethodsInfoParams.A01 = paymentItemType;
                N6H.A00(paymentItemType, ConstantsKt.CAMERA_ID_FRONT);
                getPaymentMethodsInfoParams.A02 = ConstantsKt.CAMERA_ID_FRONT;
                getPaymentMethodsInfoParams.A03 = null;
                getPaymentMethodsInfoParams.A05 = null;
                getPaymentMethodsInfoParams.A00 = null;
                getPaymentMethodsInfoParams.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ME0 me0 = c46913MWb.A00;
                me0.BUV(getPaymentMethodsInfoParams);
                Object objAsH = me0.A02().AsH(getPaymentMethodsInfoParams);
                listenableFutureA00 = L7T.A00(objAsH != null ? new C1FJ(objAsH) : L7R.A00(me0.A03, getPaymentMethodsInfoParams, me0, 23), njN, 32);
                njN.A00 = listenableFutureA00;
            }
            c46350Lxg.A0D = listenableFutureA00;
            C1E6.A0E(L9u.A00(fbUserSession, c46350Lxg, 30), listenableFutureA00, c46350Lxg.A0U);
            c46350Lxg.A07.A00.A06.A07.A00();
        }
    }

    public static void A03(FbUserSession fbUserSession, C46350Lxg c46350Lxg, PaymentMethod paymentMethod) {
        c46350Lxg.A08 = paymentMethod;
        PaymentMethod paymentMethod2 = c46350Lxg.A05.A04;
        if (paymentMethod2 == null || !paymentMethod2.getId().equals(paymentMethod.getId())) {
            c46350Lxg.A07.A01();
            c46350Lxg.A03.A01(paymentMethod);
        }
        if (c46350Lxg.A08 == null || c46350Lxg.A05.A06.isEmpty() || AbstractC85763z2.A02(c46350Lxg.A0C) || AbstractC85763z2.A02(c46350Lxg.A0D)) {
            return;
        }
        if (c46350Lxg.A0I) {
            A05(c46350Lxg.A02, c46350Lxg);
            return;
        }
        c46350Lxg.A0H = true;
        NjN njN = c46350Lxg.A0T;
        String str = ((User) C18N.A0p(c46350Lxg.A05.A06)).A0n.f3830id;
        PaymentMethod paymentMethod3 = c46350Lxg.A05.A04;
        C2AH c2ahA00 = L7T.A00(NjN.A03(fbUserSession, njN, str, paymentMethod3 != null ? paymentMethod3.getId() : ""), njN, 36);
        c46350Lxg.A0C = c2ahA00;
        C1E6.A0E(L9u.A00(fbUserSession, c46350Lxg, 31), c2ahA00, c46350Lxg.A0U);
    }

    public static void A04(FbUserSession fbUserSession, C46350Lxg c46350Lxg, ImmutableList immutableList) {
        c46350Lxg.A0B = immutableList;
        c46350Lxg.A0J = true;
        if (immutableList == null) {
            N1Y n1y = c46350Lxg.A07;
            AbstractC44810L6p.A1P("Null result from payment method fetch");
            n1y.A00();
        } else if (immutableList.isEmpty()) {
            c46350Lxg.A07.A01();
        } else {
            PaymentMethod paymentMethod = c46350Lxg.A05.A04;
            if (paymentMethod != null || (paymentMethod = (PaymentMethod) C18N.A0p(immutableList)) != null) {
                A03(fbUserSession, c46350Lxg, paymentMethod);
                c46350Lxg.A07.A01();
            }
        }
        c46350Lxg.A07.A00.A06.A07.A00();
    }

    public static void A05(C58462jc c58462jc, C46350Lxg c46350Lxg) {
        c46350Lxg.A0I = true;
        c46350Lxg.A02 = c58462jc;
        if (c58462jc != null) {
            ImmutableList immutableListA1K = c58462jc.A1K(241352577, 646499151);
            if (immutableListA1K.size() > 3) {
                C18960nH.A02(C46350Lxg.class, "Invalid dialog buttons provided");
            }
            if (c46350Lxg.A0K == null) {
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(c46350Lxg.A00);
                String strA0q = c58462jc.A0q();
                if (strA0q != null) {
                    c37893HzjA0T.A0B(strA0q);
                }
                String strA0j = c58462jc.A0j();
                if (strA0j != null) {
                    c37893HzjA0T.A0A(strA0j);
                }
                if (immutableListA1K.size() >= 1) {
                    String strA0k = AbstractC165607oQ.A0G(immutableListA1K, 0).A0k();
                    String strA0t = AbstractC165607oQ.A0G(immutableListA1K, 0).A0t(3321850);
                    c37893HzjA0T.A08(strA0t == null ? null : new NQa(strA0t, c46350Lxg, 2), strA0k);
                }
                if (immutableListA1K.size() >= 2) {
                    String strA0k2 = AbstractC165607oQ.A0G(immutableListA1K, 1).A0k();
                    String strA0t2 = AbstractC165607oQ.A0G(immutableListA1K, 1).A0t(3321850);
                    c37893HzjA0T.A07(strA0t2 == null ? null : new NQa(strA0t2, c46350Lxg, 2), strA0k2);
                }
                if (immutableListA1K.size() >= 3) {
                    String strA0k3 = AbstractC165607oQ.A0G(immutableListA1K, 2).A0k();
                    String strA0t3 = AbstractC165607oQ.A0G(immutableListA1K, 2).A0t(3321850);
                    c37893HzjA0T.A06(strA0t3 == null ? null : new NQa(strA0t3, c46350Lxg, 2), strA0k3);
                }
                c37893HzjA0T.A0C(false);
                AbstractC44810L6p.A1E(c37893HzjA0T);
            }
            c46350Lxg.A0K = c58462jc;
        } else {
            c46350Lxg.A0H = false;
        }
        c46350Lxg.A07.A01();
        c46350Lxg.A07.A00.A06.A07.A00();
    }

    public static void A06(C46350Lxg c46350Lxg, PayPalBillingAgreement payPalBillingAgreement) {
        if (BigDecimal.ZERO.compareTo(c46350Lxg.A05.A00().A01.setScale(2, 6)) != 0) {
            AbstractC10200Or.A04(A00(c46350Lxg, payPalBillingAgreement), c46350Lxg.A01, 53);
        }
    }

    public static boolean A07(C46350Lxg c46350Lxg) {
        PaymentMethod paymentMethod = c46350Lxg.A08;
        if (!(paymentMethod instanceof PaymentMethodWithBalance)) {
            return false;
        }
        try {
            CurrencyAmount currencyAmountA00 = c46350Lxg.A05.A00();
            CallerContext callerContext = NjI.A01;
            return ((PaymentMethodWithBalance) paymentMethod).Ab3().compareTo(currencyAmountA00) < 0;
        } catch (IllegalArgumentException e) {
            C18960nH.A05(C46350Lxg.class, "Exception thrown on currency compare", e);
            c46350Lxg.A07.A00();
            return true;
        }
    }

    public void A0I(FbUserSession fbUserSession, PaymentMethod paymentMethod) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList = this.A0B;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                builderA0x.add(it.next());
            }
        }
        this.A0B = ECF.A14(builderA0x, paymentMethod);
        A03(fbUserSession, this, paymentMethod);
        if (paymentMethod instanceof PayPalBillingAgreement) {
            A06(this, (PayPalBillingAgreement) paymentMethod);
            return;
        }
        SettableFuture settableFuture = this.A0G;
        if (settableFuture != null) {
            settableFuture.set(MG4.SUCCESS);
            this.A0G = null;
        }
    }
}
