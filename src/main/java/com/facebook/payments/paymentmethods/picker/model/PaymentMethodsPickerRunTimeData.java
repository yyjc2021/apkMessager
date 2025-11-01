package com.facebook.payments.paymentmethods.picker.model;

import android.content.Intent;
import android.os.Parcelable;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import p000X.AbstractC165607oQ;
import p000X.AbstractC76803hP;
import p000X.C44888LAh;
import p000X.MLH;

/* loaded from: classes9.dex */
public final class PaymentMethodsPickerRunTimeData extends SimplePickerRunTimeData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(26);

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public Intent BAy() {
        CoreClientData coreClientData = this.A00;
        if (coreClientData == null) {
            return null;
        }
        String strA1A = AbstractC165607oQ.A1A(this.A03, MLH.SELECT_PAYMENT_METHOD);
        if (strA1A == null) {
            return null;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("selected_payment_method", ((PaymentMethodsCoreClientData) coreClientData).A00.A00(strA1A));
        return intentA03;
    }

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public boolean BWN() {
        return this.A00 == null;
    }
}
