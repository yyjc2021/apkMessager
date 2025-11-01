package com.facebook.messaging.encryptedbackups.utils.lce;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class MaybeRetryableError extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(18);
    public final String A00;
    public final boolean A01;

    public MaybeRetryableError(String str, boolean z) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MaybeRetryableError) {
                MaybeRetryableError maybeRetryableError = (MaybeRetryableError) obj;
                if (!C24750yX.areEqual(this.A00, maybeRetryableError.A00) || this.A01 != maybeRetryableError.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
