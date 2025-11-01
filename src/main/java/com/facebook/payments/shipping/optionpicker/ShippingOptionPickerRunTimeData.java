package com.facebook.payments.shipping.optionpicker;

import android.content.Intent;
import android.os.Parcelable;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import p000X.AbstractC165607oQ;
import p000X.AbstractC76803hP;
import p000X.C44888LAh;
import p000X.MLE;

@Deprecated
/* loaded from: classes9.dex */
public final class ShippingOptionPickerRunTimeData extends SimplePickerRunTimeData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(46);

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public Intent BAy() {
        String strA1A = AbstractC165607oQ.A1A(this.A03, MLE.A01);
        if (strA1A == null) {
            return null;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_shipping_option_id", strA1A);
        return intentA03;
    }

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public boolean BWN() {
        return false;
    }
}
