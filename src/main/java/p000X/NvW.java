package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionPaymentMethod;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NvW implements InterfaceC50841OfB {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public InterfaceC76673fl A08;
    public OUF A09;
    public N2Z A0A;

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6K(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        if (p2pPaymentData.A06.isEmpty()) {
            return AbstractC165617oR.A0h(ECF.A1I("No recipient"));
        }
        PaymentMethod paymentMethod = p2pPaymentData.A04;
        C47815Moi c47815Moi = (C47815Moi) C1C7.A03(this.A08, fbUserSession, 132005);
        C48209Mvy c48209Mvy = new C48209Mvy();
        String str = null;
        c48209Mvy.A06 = AnonymousClass001.A0c(paymentMethod != null ? paymentMethod.getId() : null, c47815Moi.A00);
        c48209Mvy.A00 = p2pPaymentData.A00();
        c48209Mvy.A07 = p2pPaymentData.A0A;
        c48209Mvy.A04 = p2pPaymentData.A08;
        c48209Mvy.A0E = p2pPaymentData.A0D;
        c48209Mvy.A08 = (paymentMethod == null || paymentMethod.BLQ() != ML4.A06) ? null : ((PaypalFundingOptionPaymentMethod) paymentMethod).A00.A02;
        c48209Mvy.A03 = p2pPaymentData.A05;
        c48209Mvy.A0B = p2pPaymentData.A0B;
        String strA0j = p2pPaymentConfig.A0N;
        if (TextUtils.isEmpty(strA0j)) {
            this.A07.get();
            strA0j = AbstractC93744aC.A0j();
        }
        c48209Mvy.A0C = strA0j;
        c48209Mvy.A01 = LBG.A0N;
        c48209Mvy.A0D = p2pPaymentData.A0C;
        c48209Mvy.A0F = p2pPaymentData.A0E;
        c48209Mvy.A0G = ((User) C18N.A0p(p2pPaymentData.A06)).A17;
        c48209Mvy.A0I = paymentMethod == null ? null : paymentMethod.BLQ() == ML4.A06 ? ((PaypalFundingOptionPaymentMethod) paymentMethod).A01.f3805id : paymentMethod.getId();
        P2pThemeOrGiftWrap p2pThemeOrGiftWrap = p2pPaymentData.A03;
        c48209Mvy.A0J = p2pThemeOrGiftWrap != null ? p2pThemeOrGiftWrap.A06 : null;
        c48209Mvy.A0K = p2pThemeOrGiftWrap != null ? p2pThemeOrGiftWrap.A07 : null;
        if (p2pThemeOrGiftWrap != null && p2pThemeOrGiftWrap.A05 == MFR.GIFT_WRAP) {
            str = p2pThemeOrGiftWrap.A07;
        }
        c48209Mvy.A09 = str;
        c48209Mvy.A05 = p2pPaymentData.A09;
        this.A09.Byg(p2pPaymentConfig, c48209Mvy);
        SendPaymentMessageParams sendPaymentMessageParams = new SendPaymentMessageParams(c48209Mvy);
        NjN njN = (NjN) this.A04.get();
        ListenableFuture listenableFutureA00 = L7R.A00((AnonymousClass469) njN.A0B.get(), sendPaymentMessageParams, njN, 24);
        C6UO c6uo = (C6UO) this.A03.get();
        MZp mZpA00 = NEc.A00(this.A0A, "init");
        mZpA00.A01(MLA.A0J);
        mZpA00.A03(p2pPaymentData.A04);
        c6uo.A06(mZpA00);
        C1E6.A0D(new C49933O4s(4, p2pPaymentData, sendPaymentMessageParams, this, p2pPaymentConfig, fbUserSession), listenableFutureA00);
        return ECI.A0n(this.A05, new O4T(7, fbUserSession, sendPaymentMessageParams, this), listenableFutureA00);
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6L(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        String str = p2pPaymentConfig.A0H;
        if ("house_ads_incentive_campaign_2020".equals(str)) {
            AbstractC22359AkK.A1Q(C18P.A0V(this.A02), NjN.A0H);
        }
        return L7T.A00(((NjN) this.A04.get()).A07(fbUserSession, str), this, 23);
    }

    @Override // p000X.OUG
    public void D12(N2Z n2z) {
        this.A0A = n2z;
    }
}
