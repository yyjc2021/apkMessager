package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.auth.reauth.ReauthActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionPaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxf */
/* loaded from: classes9.dex */
public final class C46349Lxf extends N3y {
    public Context A00;
    public C49Y A01;
    public C62082rd A02;
    public HTL A03;
    public InterfaceC76673fl A04;
    public NEb A05;
    public MYY A06;
    public P2pPaymentData A07;
    public N1Y A08;
    public NjN A09;
    public SettableFuture A0A;
    public String A0B;
    public Executor A0C;
    public boolean A0D;
    public boolean A0E;
    public ListenableFuture A0F;
    public String A0G;

    public static ListenableFuture A00(FbUserSession fbUserSession, C46349Lxf c46349Lxf) {
        PaymentMethod paymentMethod;
        if (!AbstractC85763z2.A02(c46349Lxf.A0F) && (paymentMethod = c46349Lxf.A07.A04) != null && paymentMethod.getId() != null && c46349Lxf.A07.A06.size() == 1 && !c46349Lxf.A07.A04.getId().equals(c46349Lxf.A0G)) {
            c46349Lxf.A0G = c46349Lxf.A07.A04.getId();
            if (!c46349Lxf.A0D) {
                NjN njN = c46349Lxf.A09;
                ListenableFuture listenableFutureA03 = NjN.A03(fbUserSession, njN, ((User) C18N.A0p(c46349Lxf.A07.A06)).A0n.f3830id, c46349Lxf.A07.A04.getId());
                L7T l7t = new L7T(njN, 43);
                C1E5 c1e5 = C1E5.A01;
                C2XC c2xcA02 = C1E6.A02(C2AA.A02(l7t, listenableFutureA03, c1e5));
                c46349Lxf.A0F = c2xcA02;
                C1E6.A0E(LFk.A00(c46349Lxf, 33), c2xcA02, c1e5);
            }
        }
        return c46349Lxf.A0F;
    }

    /* JADX WARN: Finally extract failed */
    public static void A01(FbUserSession fbUserSession, C46349Lxf c46349Lxf) {
        NEb nEb = c46349Lxf.A05;
        C62082rd c62082rd = c46349Lxf.A02;
        boolean z = c46349Lxf.A0E;
        String str = c46349Lxf.A0B;
        if (!z) {
            str = null;
        }
        PaymentItemType paymentItemType = PaymentItemType.A0C;
        PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = NDK.A00(PaymentsFlowName.P2P_SEND_OR_REQUEST);
        HashMap mapA0w = AnonymousClass001.A0w();
        CurrencyAmount currencyAmountA00 = c46349Lxf.A07.A00();
        if (currencyAmountA00 != null) {
            mapA0w.put("amount", Integer.toString(CurrencyAmount.A02.multiply(currencyAmountA00.A01).intValue()));
            mapA0w.put("currency", c46349Lxf.A07.A00().A00);
        }
        PaymentMethod paymentMethod = c46349Lxf.A07.A04;
        if (paymentMethod != null) {
            String id = paymentMethod.BLQ() == ML4.A06 ? ((PaypalFundingOptionPaymentMethod) paymentMethod).A01.f3805id : paymentMethod.getId();
            if (!TextUtils.isEmpty(id) && !TextUtils.isDigitsOnly(id)) {
                id = new String(Base64.decode(id, 2)).replaceAll("[^0-9]", "");
            }
            mapA0w.put("cred_id", id);
        }
        MR4 mr4 = new MR4();
        mr4.A01 = "SEND_MONEY";
        mr4.A00 = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MV9 mv9 = new MV9();
        Preconditions.checkNotNull(c62082rd);
        mv9.A00 = c62082rd;
        Preconditions.checkNotNull(nEb);
        mv9.A04 = nEb;
        mv9.A05 = str;
        mv9.A02 = paymentsLoggingSessionDataA00;
        mv9.A03 = paymentItemType;
        mv9.A01 = mr4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HTL htl = c46349Lxf.A03;
        Context contextA0A = ECF.A0A(c46349Lxf.A04);
        AbstractC272018e.A0F(htl);
        try {
            NOm nOm = new NOm();
            nOm.A09 = new C49678Ntn(nOm, 1);
            nOm.A02 = new C45182LWc(nOm, 2);
            nOm.A04 = new C45182LWc(nOm, 3);
            FBPayMessengerConfig fBPayMessengerConfig = (FBPayMessengerConfig) C272118f.A01(132011);
            nOm.A05 = fBPayMessengerConfig;
            nOm.A0N = new AtomicBoolean();
            nOm.A01 = fbUserSession;
            nOm.A00 = contextA0A;
            nOm.A03 = new LWb(fbUserSession, nOm);
            C5LB c5lbA0d = AbstractC44814L6t.A0d();
            N2D n2d = (N2D) AbstractC272018e.A07(contextA0A, 131997);
            C46974MYt c46974MYt = (C46974MYt) AbstractC272018e.A07(contextA0A, 132012);
            N2O n2o = (N2O) AbstractC272018e.A07(contextA0A, 132013);
            C47307Mfu c47307Mfu = (C47307Mfu) C272118f.A01(131448);
            C06I c06i = (C06I) C272118f.A01(3);
            NOr nOrA0W = AbstractC44814L6t.A0W();
            NNb nNbA0T = AbstractC44814L6t.A0T();
            NLQ nlq = (NLQ) AbstractC272018e.A07(contextA0A, 132035);
            C48685NKi c48685NKi = (C48685NKi) AbstractC272018e.A05(132324);
            C49192Niz c49192Niz = (C49192Niz) AbstractC272018e.A05(132009);
            NM9 nm9 = (NM9) AbstractC44811L6q.A0S(131985);
            Executor executorA17 = ECH.A17();
            nOm.A0B = n2d;
            nOm.A0A = c46974MYt;
            nOm.A0C = n2o;
            nOm.A0G = c47307Mfu;
            nOm.A0K = c06i;
            nOm.A0E = (NG5) AbstractC44811L6q.A0S(132032);
            nOm.A07 = mv9;
            nOm.A0I = c48685NKi;
            nOm.A0J = nOrA0W;
            nOm.A06 = nNbA0T;
            nOm.A08 = nlq;
            nOm.A0H = c49192Niz;
            nOm.A0L = c5lbA0d;
            nOm.A0F = nm9;
            nOm.A0M = executorA17;
            fBPayMessengerConfig.A01();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            MV9 mv92 = nOm.A07;
            C62082rd c62082rd2 = mv92.A00;
            c62082rd2.A1U(nOm.A03);
            AbstractC90684La abstractC90684La = nOm.A02;
            c62082rd2.A1U(abstractC90684La);
            if (mv92.A05 != null) {
                C46828MRt c46828MRt = (C46828MRt) C1C7.A04(fbUserSession, 131922);
                String str2 = mv92.A05;
                LFk lFkA00 = LFk.A00(nOm, 29);
                C49188Niv c49188Niv = c46828MRt.A00;
                L9u l9uA00 = L9u.A00(lFkA00, c46828MRt, 2);
                Context context = c49188Niv.A00;
                c49188Niv.A06 = l9uA00;
                Intent intentA0E = C18N.A0E(context, ReauthActivity.class);
                intentA0E.putExtra("message", str2);
                AbstractC44814L6t.A10(intentA0E, context);
                return;
            }
            c62082rd2.A1T(abstractC90684La);
            C6UO c6uo = (C6UO) nOm.A06.A00.get();
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A01(MLA.A0a);
            mZpA04.A05("pin_pay_auth_init");
            c6uo.A06(mZpA04);
            NNb nNb = nOm.A06;
            MV9 mv93 = nOm.A07;
            nNb.A05(PaymentsFlowStep.A1K, mv93.A02, mv93.A03);
            nOm.A0L.A05(new C45184LWe(fbUserSession, nOm, 9), nOm.A0F.A03(fbUserSession), "FETCH_PIN_API_FOR_P2P_PAYMENT", nOm.A0M);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
