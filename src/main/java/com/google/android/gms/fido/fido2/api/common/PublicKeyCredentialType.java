package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C46683MLn;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialType extends Enum implements Parcelable {
    public static final /* synthetic */ PublicKeyCredentialType[] A00;
    public static final PublicKeyCredentialType A01;
    public static final Parcelable.Creator CREATOR;
    public final String zzb = "public-key";

    static {
        PublicKeyCredentialType publicKeyCredentialType = new PublicKeyCredentialType();
        A01 = publicKeyCredentialType;
        A00 = new PublicKeyCredentialType[]{publicKeyCredentialType};
        CREATOR = C48761NRv.A01(93);
    }

    public PublicKeyCredentialType() {
        super("PUBLIC_KEY", 0);
        this.zzb = "public-key";
    }

    public static PublicKeyCredentialType A00(String str) {
        for (PublicKeyCredentialType publicKeyCredentialType : values()) {
            if (str.equals(publicKeyCredentialType.zzb)) {
                return publicKeyCredentialType;
            }
        }
        throw new C46683MLn(String.format("PublicKeyCredentialType %s not supported", str));
    }

    public static PublicKeyCredentialType valueOf(String str) {
        return (PublicKeyCredentialType) Enum.valueOf(PublicKeyCredentialType.class, str);
    }

    public static PublicKeyCredentialType[] values() {
        return (PublicKeyCredentialType[]) A00.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzb);
    }
}
