package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class ThreadGameData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(53);
    public int A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || !C24750yX.A0T(this, obj)) {
                return false;
            }
            ThreadGameData threadGameData = (ThreadGameData) obj;
            if (this.A00 != threadGameData.A00) {
                return false;
            }
            String str = this.A01;
            String str2 = threadGameData.A01;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A06(this.A01) * 31) + this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("highScoreUserId", this.A01);
        stringHelper.add("highScore", this.A00);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
