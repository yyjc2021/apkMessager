package com.facebook.messaging.search.lists.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class SearchViewerThreadModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(76);
    public Uri A00;
    public ThreadKey A01;
    public ImmutableList A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeTypedList(this.A02);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
    }
}
