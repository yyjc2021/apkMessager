package p000X;

import com.facebook.common.locale.Country;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;
import com.facebook.payments.paymentmethods.picker.protocol.GetPaymentMethodsInfoParams;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwi */
/* loaded from: classes9.dex */
public final class C49746Nwi implements InterfaceC50536OXk {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public MZG A03;
    public InterfaceC12750aj A04;
    public ListenableFuture A05;

    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0 A[PHI: r1
      0x00a0: PHI (r1v6 java.lang.Object) = (r1v4 java.lang.Object), (r1v8 java.lang.Object) binds: [B:43:0x0095, B:38:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC50536OXk
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DC6(PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData, OUQ ouq) {
        boolean z;
        Object objAsH;
        ListenableFuture listenableFutureA00;
        ListenableFuture listenableFuture = this.A05;
        if (listenableFuture == null || listenableFuture.isDone()) {
            this.A03.A01();
            PickerScreenConfig pickerScreenConfig = paymentMethodsPickerRunTimeData.A01;
            PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) pickerScreenConfig;
            PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = (PaymentMethodsPickerScreenFetcherParams) paymentMethodsPickerRunTimeData.A02;
            String str = pickerScreenConfig.B5Y().analyticsParams.paymentsLoggingSessionData.sessionId;
            PaymentItemType paymentItemType = paymentMethodsPickerScreenConfig.A00.paymentItemType;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str2 = paymentMethodsPickerScreenConfig.A02;
            JSONObject jSONObject = paymentMethodsPickerScreenFetcherParams.A02;
            String str3 = paymentMethodsPickerScreenFetcherParams.A01;
            Country country = paymentMethodsPickerScreenFetcherParams.A00;
            GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = new GetPaymentMethodsInfoParams();
            if (paymentItemType == PaymentItemType.A02) {
                z = country != null;
            }
            Preconditions.checkArgument(z);
            getPaymentMethodsInfoParams.A01 = paymentItemType;
            N6H.A00(paymentItemType, str2);
            getPaymentMethodsInfoParams.A02 = str2;
            getPaymentMethodsInfoParams.A03 = str3;
            getPaymentMethodsInfoParams.A05 = jSONObject;
            getPaymentMethodsInfoParams.A00 = country;
            getPaymentMethodsInfoParams.A04 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean z2 = paymentMethodsPickerScreenFetcherParams.A03;
            ME0 me0 = ((C46913MWb) this.A04.get()).A00;
            if (z2) {
                me0.BUV(getPaymentMethodsInfoParams);
                objAsH = me0.A02().AsH(getPaymentMethodsInfoParams);
                listenableFutureA00 = objAsH == null ? L7R.A00(me0.A03, getPaymentMethodsInfoParams, me0, 23) : new C1FJ(objAsH);
            } else {
                objAsH = me0.A02().AsH(getPaymentMethodsInfoParams);
                if (objAsH == null) {
                    listenableFutureA00 = L7R.A00(me0.A03, getPaymentMethodsInfoParams, me0, 23);
                }
            }
            this.A05 = listenableFutureA00;
            AbstractC36439HSu.A0b(this.A01).A03(new C45190LWk(4, ouq, paymentMethodsPickerRunTimeData, this), this.A05, "fetch_payment_methods");
        }
    }

    @Override // p000X.InterfaceC50536OXk
    public void AE5() {
        AbstractC44814L6t.A1E(this.A01);
    }

    @Override // p000X.InterfaceC50536OXk
    public void D2f(MZG mzg) {
        this.A03 = mzg;
    }
}
