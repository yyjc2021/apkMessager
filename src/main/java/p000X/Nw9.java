package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.payments.p2p.model.Address;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nw9 implements InterfaceC50842OfC {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public NjN A03;
    public NwB A04;
    public AbstractC48678NGv A05;
    public Executor A06;

    public static void A00(FbUserSession fbUserSession, Nw9 nw9, AddPaymentCardResult addPaymentCardResult, C48200Mvp c48200Mvp, CardFormParams cardFormParams) {
        ((C47815Moi) C1C7.A03(nw9.A02, fbUserSession, 132005)).A00.put(addPaymentCardResult.credentialId, c48200Mvp.A0A);
        CardFormAnalyticsParams cardFormAnalyticsParams = cardFormParams.AeC().cardFormAnalyticsParams;
        nw9.A04.A08.A04(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_success");
        if (nw9.A05 != null) {
            String str = c48200Mvp.A08;
            Preconditions.checkNotNull(str);
            String str2 = addPaymentCardResult.credentialId;
            int length = str.length();
            String strSubstring = str.substring(length - 4, length);
            int i = c48200Mvp.A00;
            int i2 = c48200Mvp.A01 + 2000;
            String str3 = c48200Mvp.A07;
            Address address = new Address();
            address.mPostalCode = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbPaymentCardType fbPaymentCardType = c48200Mvp.A03;
            PartialPaymentCard partialPaymentCard = new PartialPaymentCard(address, null, null, fbPaymentCardType == null ? null : fbPaymentCardType.mPaymentCardType.humanReadableName, "CARTE_BANACAIRE", str2, strSubstring, i, i2, false, false, true);
            String str4 = addPaymentCardResult.followUpActionType;
            String str5 = addPaymentCardResult.followUpActionText;
            String str6 = addPaymentCardResult.followUpActionUrl;
            String str7 = addPaymentCardResult.followUpActionButtonText;
            VerificationFollowUpAction verificationFollowUpAction = new VerificationFollowUpAction();
            verificationFollowUpAction.A02 = str4;
            verificationFollowUpAction.A01 = str5;
            verificationFollowUpAction.A03 = str6;
            verificationFollowUpAction.A00 = str7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("encoded_credential_id", addPaymentCardResult.encodedCredentialId);
            intentA03.putExtra("partial_payment_card", partialPaymentCard);
            intentA03.putExtra("verification_follow_up_action", verificationFollowUpAction);
            nw9.A05.A05(new C47959MrA(AbstractC44812L6r.A0F(intentA03), C0RG.A00));
        }
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture CXW(FbUserSession fbUserSession, C48200Mvp c48200Mvp, CardFormParams cardFormParams) {
        Context context = this.A00;
        if (AbstractC272018e.A07(context, 69404) == null) {
            return AbstractC76803hP.A0E(false);
        }
        NjN njN = this.A03;
        Country country = c48200Mvp.A02;
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        SettableFuture settableFutureA00 = AbstractC47322MgA.A00(context, fbUserSession, njN, c48200Mvp, country != null ? LocaleMember.A01(country) : "", ((User) AbstractC272018e.A07(context, 69404)).A17, p2pCardFormParams.A05 ? "commerce" : "p2p", p2pCardFormParams.A04);
        C1E6.A0E(new C45193LWo(3, cardFormParams, c48200Mvp, fbUserSession, this), settableFutureA00, this.A06);
        return settableFutureA00;
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture Ch6(CardFormParams cardFormParams, C47959MrA c47959MrA) {
        return this.A04.Ch6(cardFormParams, c47959MrA);
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A05 = abstractC48678NGv;
        this.A04.A0C = abstractC48678NGv;
    }
}
