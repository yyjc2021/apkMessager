package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class ThreadJoinRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(54);
    public int A00;
    public long A01;
    public UserKey A02;
    public UserKey A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                ThreadJoinRequest threadJoinRequest = (ThreadJoinRequest) obj;
                if (this.A01 != threadJoinRequest.A01 || !C24750yX.areEqual(this.A03, threadJoinRequest.A03) || !C24750yX.areEqual(this.A02, threadJoinRequest.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, Long.valueOf(this.A01), this.A02, Integer.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeLong(this.A01);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A00);
    }
}
