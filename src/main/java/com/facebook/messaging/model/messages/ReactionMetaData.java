package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes5.dex */
public final class ReactionMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(31);
    public final UserKey A00;
    public final Integer A01;
    public final Long A02;
    public final String A03;

    public ReactionMetaData(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        this.A01 = C0RG.A00(4)[parcel.readInt()];
        this.A02 = C18O.A0a(parcel);
        this.A03 = parcel.readString();
        this.A00 = (UserKey) parcel.readParcelable(classLoader);
    }

    public ReactionMetaData(UserKey userKey, Integer num, Long l, String str) {
        this.A01 = num;
        this.A02 = l;
        this.A03 = str;
        if (userKey != null) {
            this.A00 = userKey;
        } else {
            C2N6.A07(userKey, "userKey");
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReactionMetaData) {
                ReactionMetaData reactionMetaData = (ReactionMetaData) obj;
                if (this.A01 != reactionMetaData.A01 || !C24750yX.areEqual(this.A02, reactionMetaData.A02) || !C24750yX.areEqual(this.A03, reactionMetaData.A03) || !C24750yX.areEqual(this.A00, reactionMetaData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, (num == null ? -1 : num.intValue()) + 31)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01.intValue());
        parcel.writeLong(this.A02.longValue());
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
    }
}
