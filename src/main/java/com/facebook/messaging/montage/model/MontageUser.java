package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class MontageUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(50);
    public final long A00;
    public final UserKey A01;
    public final String A02;

    @NeverInline
    public MontageUser(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A00 = parcel.readLong();
        this.A01 = (UserKey) parcel.readParcelable(classLoaderA0Q);
        this.A02 = parcel.readString();
    }

    public MontageUser(UserKey userKey, String str, long j) {
        this.A00 = j;
        if (userKey == null) {
            C2N6.A07(userKey, "userKey");
            throw C0RU.createAndThrow();
        }
        this.A01 = userKey;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageUser) {
                MontageUser montageUser = (MontageUser) obj;
                if (this.A00 != montageUser.A00 || !C24750yX.areEqual(this.A01, montageUser.A01) || !C24750yX.areEqual(this.A02, montageUser.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        return C2N6.A04(this.A02, C2N6.A04(this.A01, ((int) (j ^ (j >>> 32))) + 31));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A02);
    }
}
