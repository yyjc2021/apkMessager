package com.facebook.payments.picker.model;

import android.os.Parcel;
import com.google.common.collect.ImmutableMap;
import p000X.C18O;
import p000X.C51T;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class SimplePickerRunTimeData implements PickerRunTimeData {
    public CoreClientData A00;
    public PickerScreenConfig A01;
    public PickerScreenFetcherParams A02;
    public ImmutableMap A03;

    public SimplePickerRunTimeData(Parcel parcel) {
        this.A01 = (PickerScreenConfig) C18O.A07(parcel, PickerScreenConfig.class);
        this.A02 = (PickerScreenFetcherParams) C18O.A07(parcel, PickerScreenFetcherParams.class);
        this.A00 = (CoreClientData) C18O.A07(parcel, CoreClientData.class);
        this.A03 = C51T.A04(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeMap(this.A03);
    }

    public SimplePickerRunTimeData(PickerScreenConfig pickerScreenConfig) {
        this.A01 = pickerScreenConfig;
        PickerScreenCommonConfig pickerScreenCommonConfigB5Y = pickerScreenConfig.B5Y();
        this.A02 = pickerScreenCommonConfigB5Y.pickerScreenFetcherParams;
        this.A00 = null;
        this.A03 = pickerScreenCommonConfigB5Y.styleParams.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
