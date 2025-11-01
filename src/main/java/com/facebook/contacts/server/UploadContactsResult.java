package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC44810L6p;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class UploadContactsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(63);
    public ImmutableList A00;
    public String A01;

    public UploadContactsResult(String str, List list) {
        this.A01 = str;
        this.A00 = ImmutableList.copyOf((Collection) list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeTypedList(this.A00);
    }
}
