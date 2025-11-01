package com.facebook.xapp.messaging.commmunitymessaging.category.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class CommunityCategory implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(35);
    public long A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityCategory) {
                CommunityCategory communityCategory = (CommunityCategory) obj;
                if (this.A00 != communityCategory.A00 || !C24750yX.areEqual(this.A01, communityCategory.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C18O.A00(this.A00) + 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
    }
}
