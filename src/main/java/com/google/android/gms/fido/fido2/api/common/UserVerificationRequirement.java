package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C46686MLq;
import p000X.NRw;

/* loaded from: classes9.dex */
public enum UserVerificationRequirement implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_REQUIRED("required"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_PREFERRED("preferred"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator CREATOR = NRw.A01(1);
    public final String zze;

    /* renamed from: EF7 */
    UserVerificationRequirement USER_VERIFICATION_REQUIRED;

    /* renamed from: EF17 */
    UserVerificationRequirement USER_VERIFICATION_PREFERRED;

    /* renamed from: EF27 */
    UserVerificationRequirement USER_VERIFICATION_DISCOURAGED;

    UserVerificationRequirement(String str) {
        this.zze = str;
    }

    public static UserVerificationRequirement A00(String str) {
        for (UserVerificationRequirement userVerificationRequirement : values()) {
            if (str.equals(userVerificationRequirement.zze)) {
                return userVerificationRequirement;
            }
        }
        throw new C46686MLq(String.format("User verification requirement %s not supported", str));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zze);
    }
}
