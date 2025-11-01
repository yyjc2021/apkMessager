package com.facebook.messaging.pagesurface.about.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C24750yX;
import p000X.EIV;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PageAboutInputParams implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public ThreadKey A00;
    public String A01;
    public String A02;

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CREATOR = EIV.A00(96);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
