package com.facebook.payments.shipping.addresspicker;

import android.content.Intent;
import android.os.Parcelable;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC76803hP;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.MLF;

/* loaded from: classes9.dex */
public final class ShippingAddressPickerRunTimeData extends SimplePickerRunTimeData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(35);

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public Intent BAy() {
        Parcelable parcelable;
        Intent intentA03;
        Optional optionalM407of;
        CoreClientData coreClientData = this.A00;
        if (coreClientData == null) {
            return null;
        }
        if (((ShippingCommonParams) ((ShippingPickerScreenConfig) this.A01).shippingParams).shippingSource.ordinal() == 0) {
            Object obj = this.A03.get(MLF.SHIPPING_ADDRESSES);
            C4GG it = ((ShippingCoreClientData) this.A00).A01.iterator();
            while (it.hasNext()) {
                parcelable = (MailingAddress) it.next();
                if (((SimpleMailingAddress) parcelable).mId.equals(obj)) {
                    intentA03 = AbstractC76803hP.A03();
                }
            }
            return null;
        }
        ImmutableList immutableList = ((ShippingCoreClientData) coreClientData).A01;
        C4GG it2 = immutableList.iterator();
        while (true) {
            if (it2.hasNext()) {
                MailingAddress mailingAddress = (MailingAddress) it2.next();
                if (((SimpleMailingAddress) mailingAddress).mIsDefault) {
                    optionalM407of = new Present(mailingAddress);
                    break;
                }
            } else {
                optionalM407of = immutableList.isEmpty() ? Absent.INSTANCE : Optional.m407of(immutableList.get(0));
            }
        }
        intentA03 = AbstractC76803hP.A03();
        if (optionalM407of.isPresent()) {
            parcelable = (Parcelable) optionalM407of.get();
        }
        return intentA03;
        intentA03.putExtra("shipping_address", parcelable);
        return intentA03;
    }

    @Override // com.facebook.payments.picker.model.PickerRunTimeData
    public boolean BWN() {
        return this.A00 == null;
    }
}
