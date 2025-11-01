package com.facebook.xapp.messaging.reactions.multi.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0RU;
import p000X.C186168pY;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes5.dex */
public final class MessageReactionCount implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(19);
    public final int A00;
    public final long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public MessageReactionCount(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = parcel.readInt();
        this.A02 = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        this.A01 = parcel.readLong();
        this.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A05 = parcel.readInt() == 1;
    }

    public MessageReactionCount(String str, String str2, String str3, int i, long j, boolean z) {
        this.A00 = i;
        if (str == null) {
            C2N6.A07(str, "reaction");
            throw C0RU.createAndThrow();
        }
        this.A02 = str;
        this.A03 = str2;
        this.A01 = j;
        this.A04 = str3;
        this.A05 = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageReactionCount) {
                MessageReactionCount messageReactionCount = (MessageReactionCount) obj;
                if (this.A00 != messageReactionCount.A00 || !C24750yX.areEqual(this.A02, messageReactionCount.A02) || !C24750yX.areEqual(this.A03, messageReactionCount.A03) || this.A01 != messageReactionCount.A01 || !C24750yX.areEqual(this.A04, messageReactionCount.A04) || this.A05 != messageReactionCount.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A04, C2N6.A01(C2N6.A04(this.A03, C2N6.A04(this.A02, this.A00 + 31)), this.A01)), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeLong(this.A01);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
