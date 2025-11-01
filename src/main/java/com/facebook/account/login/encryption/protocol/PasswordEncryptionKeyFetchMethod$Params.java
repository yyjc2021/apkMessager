package com.facebook.account.login.encryption.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C48760NRu;
import p000X.MHU;

/* loaded from: classes9.dex */
public final class PasswordEncryptionKeyFetchMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(53);
    public int A00;
    public MHU A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18N.A1D(parcel, this.A01);
    }
}
