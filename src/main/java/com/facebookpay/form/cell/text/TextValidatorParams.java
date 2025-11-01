package com.facebookpay.form.cell.text;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class TextValidatorParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(15);
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        switch (this.A02.intValue()) {
            case 1:
                str = "MAX_LENGTH";
                break;
            case 2:
                str = "EXACT_LENGTH";
                break;
            case 3:
                str = "REGEX";
                break;
            case 4:
                str = "EMPTY";
                break;
            case 5:
                str = "US_STATE";
                break;
            case 6:
                str = "DATE";
                break;
            case 7:
                str = "CARD";
                break;
            case 8:
                str = "CARD_TYPE";
                break;
            case 9:
                str = "US_PHONE";
                break;
            case 10:
                str = "PHONE";
                break;
            default:
                str = "MIN_LENGTH";
                break;
        }
        parcel.writeString(str);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
