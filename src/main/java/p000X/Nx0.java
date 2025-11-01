package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.addresspicker.ShippingCoreClientData;
import com.facebook.payments.shipping.addresspicker.ShippingPickerScreenConfig;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingSource;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nx0 implements OUS {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    private PaymentsDecoratorParams A00() {
        return NOr.A04(this.A01) ? new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, PaymentsTitleBarStyle.A05, PaymentsTitleBarTitleStyle.A03, null, null, null, true) : PaymentsDecoratorParams.A01();
    }

    @Override // p000X.OUS
    public /* bridge */ /* synthetic */ ImmutableList BBM(PickerRunTimeData pickerRunTimeData, ImmutableList immutableList) {
        OUU nxO;
        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) pickerRunTimeData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MLF mlf = (MLF) it.next();
            int iOrdinal = mlf.ordinal();
            if (iOrdinal == 0) {
                CoreClientData coreClientData = simplePickerRunTimeData.A00;
                Preconditions.checkNotNull(coreClientData);
                ShippingPickerScreenConfig shippingPickerScreenConfig = (ShippingPickerScreenConfig) simplePickerRunTimeData.A01;
                ShippingCoreClientData shippingCoreClientData = (ShippingCoreClientData) coreClientData;
                ImmutableList immutableList2 = shippingCoreClientData.A01;
                int size = immutableList2.size();
                AddressFormConfig addressFormConfig = shippingCoreClientData.A00;
                C4GG it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    MailingAddress mailingAddress = (MailingAddress) it2.next();
                    ShippingCommonParams shippingCommonParams = (ShippingCommonParams) shippingPickerScreenConfig.shippingParams;
                    ShippingSource shippingSource = shippingCommonParams.shippingSource;
                    Context context = this.A00;
                    ShippingStyle shippingStyle = shippingCommonParams.shippingStyle;
                    Country country = shippingCommonParams.A00;
                    FormFieldProperty formFieldProperty = shippingCommonParams.zipFieldProperty;
                    ImmutableList<MailingAddress> immutableList3 = shippingCommonParams.mailingAddresses;
                    MailingAddress mailingAddress2 = shippingCommonParams.selectedMailingAddress;
                    PaymentsDecoratorParams paymentsDecoratorParamsA00 = A00();
                    PickerScreenCommonConfig pickerScreenCommonConfig = shippingPickerScreenConfig.pickerScreenCommonParams;
                    ShippingCommonParams shippingCommonParams2 = new ShippingCommonParams(country, paymentsDecoratorParamsA00, PaymentsFlowStep.A0p, pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData, formFieldProperty, pickerScreenCommonConfig.paymentItemType, addressFormConfig, mailingAddress, mailingAddress2, shippingSource, shippingStyle, immutableList3, size);
                    Preconditions.checkNotNull(context);
                    Intent intentA0E = C18N.A0E(context, ShippingAddressActivity.class);
                    intentA0E.putExtra("extra_shipping_address_params", shippingCommonParams2);
                    SimpleMailingAddress simpleMailingAddress = (SimpleMailingAddress) mailingAddress;
                    String strA02 = LocaleMember.A02(simpleMailingAddress, simpleMailingAddress.mAddressee, simpleMailingAddress.mStreet, AbstractC47326MgE.A00(mailingAddress));
                    String str = simpleMailingAddress.mLabel;
                    boolean zEquals = simpleMailingAddress.mId.equals(simplePickerRunTimeData.A03.get(MLF.SHIPPING_ADDRESSES));
                    PaymentsLoggingSessionData paymentsLoggingSessionData = simplePickerRunTimeData.A01.B5Y().analyticsParams.paymentsLoggingSessionData;
                    NxN nxN = new NxN();
                    nxN.A04 = shippingSource;
                    nxN.A01 = intentA0E;
                    nxN.A00 = 102;
                    nxN.A05 = strA02;
                    nxN.A06 = str;
                    nxN.A07 = zEquals;
                    nxN.A03 = mailingAddress;
                    Preconditions.checkNotNull(paymentsLoggingSessionData);
                    nxN.A02 = paymentsLoggingSessionData;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) nxN);
                }
                ShippingCommonParams shippingCommonParams3 = (ShippingCommonParams) shippingPickerScreenConfig.shippingParams;
                ShippingStyle shippingStyle2 = shippingCommonParams3.shippingStyle;
                Country country2 = shippingCommonParams3.A00;
                FormFieldProperty formFieldProperty2 = shippingCommonParams3.zipFieldProperty;
                MailingAddress mailingAddress3 = shippingCommonParams3.mailingAddress;
                ShippingSource shippingSource2 = shippingCommonParams3.shippingSource;
                ImmutableList<MailingAddress> immutableList4 = shippingCommonParams3.mailingAddresses;
                MailingAddress mailingAddress4 = shippingCommonParams3.selectedMailingAddress;
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = simplePickerRunTimeData.A01.B5Y().analyticsParams.paymentsLoggingSessionData;
                ShippingCommonParams shippingCommonParams4 = new ShippingCommonParams(country2, A00(), PaymentsFlowStep.A08, paymentsLoggingSessionData2, formFieldProperty2, shippingPickerScreenConfig.pickerScreenCommonParams.paymentItemType, addressFormConfig, mailingAddress3, mailingAddress4, shippingSource2, shippingStyle2, immutableList4, size);
                NxF nxF = new NxF();
                nxF.A00 = shippingCommonParams4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) nxF);
                if (!NOr.A04(this.A01)) {
                    nxO = new NxO();
                }
            } else {
                if (iOrdinal != 1) {
                    throw AnonymousClass002.A05(mlf, "Unhandled section type ", AnonymousClass001.A0k());
                }
                String string = this.A00.getString(2132033129);
                Integer num = C0RG.A01;
                NxH nxH = new NxH();
                AbstractC44814L6t.A1P(string);
                nxH.A01 = string;
                Preconditions.checkNotNull(num);
                nxH.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nxO = nxH;
            }
            builderA0x.add((Object) nxO);
        }
        return builderA0x.build();
    }
}
