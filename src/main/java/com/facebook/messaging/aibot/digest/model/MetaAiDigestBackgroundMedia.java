package com.facebook.messaging.aibot.digest.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class MetaAiDigestBackgroundMedia extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(33);
    public String A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MetaAiDigestBackgroundMedia) && C24750yX.areEqual(this.A00, ((MetaAiDigestBackgroundMedia) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
