package com.facebook.drawingview.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.LinkedList;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class Stroke implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(73);
    public LinkedList mDrawPoints;
    public boolean mIsCancelled;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(AnonymousClass001.A0v(this.mDrawPoints));
    }
}
