package com.facebook.messaging.reels.unreadviewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes4.dex */
public final class UnreadReelsViewerModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(47);
    public final List A00;
    public final boolean A01;

    public UnreadReelsViewerModel(List list, boolean z) {
        this.A00 = list;
        this.A01 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        List list = this.A00;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) it.next(), i);
        }
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
