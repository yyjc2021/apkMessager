package com.facebook.payments.auth;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class BioPromptContent implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(44);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public BioPromptContent(String str, String str2, String str3) {
        C2N6.A07(str, "actionButtonText");
        this.A00 = str;
        C2N6.A07(str2, "description");
        this.A01 = str2;
        this.A02 = "";
        ECF.A1Y(str3);
        this.A03 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BioPromptContent) {
                BioPromptContent bioPromptContent = (BioPromptContent) obj;
                if (!C24750yX.areEqual(this.A00, bioPromptContent.A00) || !C24750yX.areEqual(this.A01, bioPromptContent.A01) || !C24750yX.areEqual(this.A02, bioPromptContent.A02) || !C24750yX.areEqual(this.A03, bioPromptContent.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
