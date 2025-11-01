package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC44810L6p;

/* loaded from: classes9.dex */
public final class UploadFriendFinderContactsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(64);
    public ImmutableList A00;
    public Integer A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        switch (this.A01.intValue()) {
            case 1:
                str = "CONTINUOUS_SYNC";
                break;
            case 2:
                str = "QUICK_PROMOTION";
                break;
            default:
                str = "CONTACT_IMPORTER";
                break;
        }
        parcel.writeString(str);
        parcel.writeString(this.A03);
        parcel.writeList(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A02);
    }
}
