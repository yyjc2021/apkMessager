package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import p000X.AbstractC22359AkK;
import p000X.AbstractC44814L6t;
import p000X.L85;

/* loaded from: classes9.dex */
public class PasswordCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(22);
    public int A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public PasswordCredentials(Parcel parcel) {
        String string = parcel.readString();
        Preconditions.checkNotNull(string, "identifier should NOT be null at this point");
        this.A02 = string;
        String string2 = parcel.readString();
        Preconditions.checkNotNull(string2, "password should NOT be null at this point");
        this.A03 = string2;
        this.A01 = AbstractC22359AkK.A0u(parcel, 32);
        this.A04 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        AbstractC44814L6t.A16(parcel, this.A01);
        parcel.writeString(this.A04);
    }

    public PasswordCredentials(String str, Integer num, String str2) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = num;
        this.A04 = null;
    }

    public PasswordCredentials(Integer num, String str, String str2, String str3, int i) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = num;
        this.A04 = str3;
        this.A00 = i;
    }

    public PasswordCredentials(String str, String str2, Integer num, String str3) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = num;
        this.A04 = str3;
    }
}
