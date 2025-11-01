package p000X;

import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.picker.model.PickerScreenFetcherParams;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.addresspicker.ShippingAddressPickerRunTimeData;
import com.facebook.payments.shipping.optionpicker.ShippingOptionPickerRunTimeData;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.MYb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46957MYb {
    public C47818Mol A00;

    public PickerRunTimeData A00(CoreClientData coreClientData, PickerScreenConfig pickerScreenConfig, PickerScreenFetcherParams pickerScreenFetcherParams, ImmutableMap immutableMap) {
        if (this instanceof LyL) {
            ShippingOptionPickerRunTimeData shippingOptionPickerRunTimeData = new ShippingOptionPickerRunTimeData();
            shippingOptionPickerRunTimeData.A01 = pickerScreenConfig;
            shippingOptionPickerRunTimeData.A02 = pickerScreenFetcherParams;
            shippingOptionPickerRunTimeData.A00 = coreClientData;
            shippingOptionPickerRunTimeData.A03 = immutableMap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return shippingOptionPickerRunTimeData;
        }
        if (this instanceof LyK) {
            ShippingAddressPickerRunTimeData shippingAddressPickerRunTimeData = new ShippingAddressPickerRunTimeData();
            shippingAddressPickerRunTimeData.A01 = pickerScreenConfig;
            shippingAddressPickerRunTimeData.A02 = pickerScreenFetcherParams;
            shippingAddressPickerRunTimeData.A00 = coreClientData;
            shippingAddressPickerRunTimeData.A03 = immutableMap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return shippingAddressPickerRunTimeData;
        }
        if (this instanceof LyJ) {
            throw AnonymousClass001.A0p();
        }
        PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData = new PaymentMethodsPickerRunTimeData();
        paymentMethodsPickerRunTimeData.A01 = pickerScreenConfig;
        paymentMethodsPickerRunTimeData.A02 = pickerScreenFetcherParams;
        paymentMethodsPickerRunTimeData.A00 = coreClientData;
        paymentMethodsPickerRunTimeData.A03 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentMethodsPickerRunTimeData;
    }

    public void A01(PickerScreenFetcherParams pickerScreenFetcherParams, OS2 os2, SimplePickerRunTimeData simplePickerRunTimeData, String str) {
        C47818Mol c47818Mol = this.A00;
        PickerScreenConfig pickerScreenConfig = simplePickerRunTimeData.A01;
        CoreClientData coreClientData = simplePickerRunTimeData.A00;
        ImmutableMap immutableMap = simplePickerRunTimeData.A03;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(immutableMap);
        mapA0w.put(os2, str);
        PickerRunTimeData pickerRunTimeDataA00 = A00(coreClientData, pickerScreenConfig, pickerScreenFetcherParams, ImmutableMap.copyOf((Map) mapA0w));
        C45149LTd c45149LTd = c47818Mol.A00;
        c45149LTd.A0A = pickerRunTimeDataA00;
        c45149LTd.A04.DC6(c45149LTd.A0J, pickerRunTimeDataA00);
    }
}
