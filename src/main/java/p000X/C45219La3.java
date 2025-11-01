package p000X;

import com.facebook.auth.component.ReauthResult;
import com.facebook.auth.reauth.ReauthActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.La3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45219La3 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f2751$t;
    public final Object A00;
    public final Object A01;

    public C45219La3(Object obj, Object obj2, int i) {
        this.f2751$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        switch (this.f2751$t) {
            case 0:
                ((FbFragmentActivity) this.A01).finish();
                String str = ((ReauthResult) ((OperationResult) obj).A0B(ReauthResult.class)).A02;
                C49188Niv c49188Niv = (C49188Niv) this.A00;
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) c49188Niv.A04.get();
                MQ1 mq1 = new MQ1();
                mq1.A01 = str;
                mq1.A00 = interfaceC17960lN;
                c49188Niv.A06.onSuccess(mq1);
                break;
            case 1:
                OperationResult operationResult = (OperationResult) obj;
                if (!operationResult.success) {
                    A05(new ServiceException(operationResult));
                    break;
                } else {
                    LT5 lt5 = (LT5) this.A00;
                    AbstractC44811L6q.A0K(lt5).A06((PaymentsFlowStep) this.A01, lt5.A0A, PaymentItemType.A0W);
                    break;
                }
            case 2:
                NwA nwA = (NwA) this.A00;
                if (nwA.A05 != null) {
                    nwA.A05.A05(new C47959MrA(null, C0RG.A00));
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        String localizedMessage;
        switch (this.f2751$t) {
            case 0:
                ReauthActivity reauthActivity = (ReauthActivity) this.A01;
                LT6 lt6 = reauthActivity.A00;
                String str = "";
                lt6.A02.setText("");
                lt6.A01.setVisibility(0);
                lt6.A00.setVisibility(8);
                Throwable cause = serviceException.getCause();
                if (cause instanceof C79183m8) {
                    ApiErrorResult apiErrorResult = ((C79183m8) cause).result;
                    str = apiErrorResult.mErrorUserTitle;
                    localizedMessage = apiErrorResult.A04();
                } else {
                    localizedMessage = cause.getLocalizedMessage();
                }
                C41804Jnv c41804Jnv = new C41804Jnv(reauthActivity);
                c41804Jnv.A0B(str);
                c41804Jnv.A0A(localizedMessage);
                DialogInterfaceOnClickListenerC48749NQv.A03(c41804Jnv, this, 2, 2132031427);
                AbstractC44810L6p.A1E(c41804Jnv);
                break;
            case 1:
                LT5 lt5 = (LT5) this.A00;
                AbstractC44811L6q.A0K(lt5).A08((PaymentsFlowStep) this.A01, lt5.A0A, PaymentItemType.A0W, serviceException);
                C18960nH.A0H(LT5.A0j, "Failed to disable nonce", serviceException);
                break;
            case 2:
                C18960nH.A05(NwA.class, "Card failed to set to be primary", serviceException);
                NwA nwA = (NwA) this.A00;
                nwA.A01.softReport("P2P_PAYMENT_CARD_SET_PRIMARY_FAILED", "Attempted to set a paymentcard as primary, but received a response with an error", serviceException);
                AbstractC48732NOf.A01(nwA.A00, (FbUserSession) this.A01, new LxX(this, serviceException), serviceException);
                break;
            default:
                C18960nH.A05(C48388N2b.class, "Card failed to set to be primary", serviceException);
                C48388N2b c48388N2b = (C48388N2b) this.A00;
                c48388N2b.A03.softReport("P2P_PAYMENT_CARD_SET_PRIMARY_FAILED", "Attempted to set a paymentcard as primary, but received a response with an error", serviceException);
                if (serviceException.errorCode != EnumC37701k2.API_ERROR) {
                    AbstractC48732NOf.A04((FbUserSession) this.A01, serviceException, c48388N2b.A01);
                    break;
                }
                break;
        }
    }
}
