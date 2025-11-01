package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.pages.bizapp.config.model.additional.BizAppAdditionalConfigNode;
import com.facebook.payments.cart.PaymentsCartActivity;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.invoice.protocol.InvoiceCartScreenConfigFetchParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import java.util.List;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nqc */
/* loaded from: classes9.dex */
public final class C49561Nqc implements InterfaceC36336HOl {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0051  */
    @Override // p000X.InterfaceC36336HOl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        Object obj;
        String str;
        C24750yX.A0G(context, 0);
        C18O.A1L(fbUserSession, 1, callToActionContextParams);
        if (!C1CL.A02(fbUserSession).mIsPageContext) {
            throw C18N.A0k();
        }
        long jA09 = AbstractC93734aB.A09(C1CL.A02(fbUserSession).mUserId);
        Object objA01 = AbstractC47588Mks.A01.A01(AbstractC47588Mks.A00);
        C24750yX.A0C(objA01);
        C46310LwA c46310LwA = (C46310LwA) objA01;
        try {
            Lock lock = c46310LwA.A02;
            lock.lock();
            Integer num = (Integer) c46310LwA.A00.get(Long.valueOf(jA09));
            if (num != null) {
                int iIntValue = num.intValue();
                List list = c46310LwA.A01;
                obj = iIntValue < list.size() ? list.get(iIntValue) : null;
            }
            lock.unlock();
            BizAppAdditionalConfigNode bizAppAdditionalConfigNode = (BizAppAdditionalConfigNode) obj;
            if (bizAppAdditionalConfigNode == null || (str = bizAppAdditionalConfigNode.A0D) == null) {
                str = "";
            }
            SY0 sy0A00 = SY0.A00(((EnumC56786SVu) EnumHelper.A00(str, EnumC56786SVu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).name());
            C24750yX.A0C(sy0A00);
            if (sy0A00.paymentItemType == null) {
                return false;
            }
            PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = NDK.A00(PaymentsFlowName.INVOICE);
            ((NMB) C273418w.A0D(this.A02)).A03(null, PaymentsFlowStep.A1G, paymentsLoggingSessionDataA00, sy0A00.paymentItemType);
            ThreadKey threadKey = callToActionContextParams.A06;
            if (threadKey != null) {
                C070909i c070909iA0c = AbstractC93754aD.A0c(this.A03);
                Context context2 = (Context) C273418w.A0D(this.A01);
                PaymentItemType paymentItemType = sy0A00.paymentItemType;
                long j = threadKey.A02;
                InvoiceCartScreenConfigFetchParams invoiceCartScreenConfigFetchParams = new InvoiceCartScreenConfigFetchParams();
                invoiceCartScreenConfigFetchParams.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, PaymentsTitleBarStyle.A05, null, null, null, null, false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                PaymentsCartParams paymentsCartParams = new PaymentsCartParams();
                paymentsCartParams.A03 = paymentItemType;
                paymentsCartParams.A02 = paymentsLoggingSessionDataA00;
                paymentsCartParams.A01 = invoiceCartScreenConfigFetchParams;
                paymentsCartParams.A06 = null;
                paymentsCartParams.A00 = paymentsDecoratorParams;
                paymentsCartParams.A05 = null;
                paymentsCartParams.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ViewerContext viewerContext = (ViewerContext) C273418w.A0D(this.A04);
                Intent intentA0E = C18N.A0E(context2, PaymentsCartActivity.class);
                intentA0E.putExtra("payments_cart_params", paymentsCartParams);
                intentA0E.putExtra(C18M.A00(7), viewerContext);
                c070909iA0c.A0B(context, intentA0E);
            }
            return true;
        } catch (Throwable th) {
            c46310LwA.A02.unlock();
            throw th;
        }
    }
}
