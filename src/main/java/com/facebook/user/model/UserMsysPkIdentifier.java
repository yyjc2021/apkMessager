package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18O;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class UserMsysPkIdentifier implements Parcelable, UserIdentifier {
    public static final Parcelable.Creator CREATOR = new C61592qo(77);
    public final Long A00;

    public UserMsysPkIdentifier(long j) {
        this.A00 = Long.valueOf(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserMsysPkIdentifier) {
                Long l = this.A00;
                Long l2 = ((UserMsysPkIdentifier) obj).A00;
                if (l == null ? l2 != null : !l.equals(l2)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.user.model.UserIdentifier
    public String getId() {
        return String.valueOf(this.A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00.longValue());
    }

    @NeverInline
    public UserMsysPkIdentifier(Parcel parcel) {
        this.A00 = C18O.A0a(parcel);
    }
}
