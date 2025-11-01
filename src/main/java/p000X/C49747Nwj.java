package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.picker.model.SimplePickerScreenFetcherParams;
import com.facebook.payments.shipping.addresspicker.ShippingAddressPickerRunTimeData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Nwj */
/* loaded from: classes9.dex */
public final class C49747Nwj implements InterfaceC50536OXk {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public NMB A03;
    public C47957Mr8 A04;
    public C47958Mr9 A05;
    public MZG A06;

    @Override // p000X.InterfaceC50536OXk
    /* renamed from: A00 */
    public void DC6(OUQ ouq, ShippingAddressPickerRunTimeData shippingAddressPickerRunTimeData) {
        this.A06.A01();
        C45190LWk c45190LWk = new C45190LWk(6, ouq, shippingAddressPickerRunTimeData, this);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A02);
        C47958Mr9 c47958Mr9 = this.A05;
        boolean z = ((SimplePickerScreenFetcherParams) shippingAddressPickerRunTimeData.A02).forceFetchData;
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45702Lii.class, null, "FetchMailingAddressesQuery", null, "fbandroid", null, 252263481, 0, 3504501276L, 3504501276L, false, true));
        c84793wtA0F.A0C(600L);
        if (!z) {
            c84793wtA0F.A0B(600L);
        }
        C1OB c1obA02 = C1O9.A02(fbUserSessionA0F);
        AbstractC93734aB.A1N(c84793wtA0F, 515262072463507L);
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA0F);
        builderA0x.add((Object) ECI.A0o(c47958Mr9.A01, new L7T(c47958Mr9, 55), settableFutureA06));
        C47957Mr8 c47957Mr8 = this.A04;
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String string = PaymentItemType.A0W.toString();
        C06T c06tA02 = anonymousClass067.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, string, "payment_type");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "query_params");
        C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C45696Lic.class, null, "FBPaymentsAddressFormConfigQuery", null, "fbandroid", null, 2136490816, 0, 4012393483L, 4012393483L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F2, false);
        C1OB c1obA022 = C1O9.A02(fbUserSessionA0F);
        AbstractC93734aB.A1N(c84793wtA0F2, 515262072463507L);
        SettableFuture settableFutureA062 = c1obA022.A06(c84793wtA0F2);
        AbstractC36439HSu.A0b(this.A01).A03(c45190LWk, C1E6.A00(ECF.A14(builderA0x, ECI.A0o(c47957Mr8.A01, new L7T(c47957Mr8, 54), settableFutureA062))), "fetch_shipping_addresses");
        PickerScreenConfig pickerScreenConfig = shippingAddressPickerRunTimeData.A01;
        this.A03.A04(PaymentsFlowStep.A27, pickerScreenConfig.B5Y().analyticsParams.paymentsLoggingSessionData, "payflows_api_init");
    }

    @Override // p000X.InterfaceC50536OXk
    public void AE5() {
        AbstractC44814L6t.A1E(this.A01);
    }

    @Override // p000X.InterfaceC50536OXk
    public void D2f(MZG mzg) {
        this.A06 = mzg;
    }
}
