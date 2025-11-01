package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48761NRv;
import p000X.MLj;

/* loaded from: classes9.dex */
public enum Attachment implements Parcelable {
    PLATFORM("platform"),
    /* JADX INFO: Fake field, exist only in values array */
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator CREATOR = C48761NRv.A01(79);
    public final String zzb;

    /* renamed from: EF19 */
    Attachment CROSS_PLATFORM;

    Attachment(String str) {
        this.zzb = str;
    }

    public static Attachment A00(String str) {
        for (Attachment attachment : values()) {
            if (str.equals(attachment.zzb)) {
                return attachment;
            }
        }
        throw new MLj(String.format("Attachment %s not supported", str));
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
