package com.facebook.smartcapture.p109ui;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.C39017Iep;
import p000X.C44839L7x;
import p000X.C51817P4b;
import p000X.P4f;

/* loaded from: classes10.dex */
public class DefaultIdCaptureUi implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(92);

    public Class A00() {
        return C39017Iep.class;
    }

    public Class A01() {
        return C51817P4b.class;
    }

    public Class A02() {
        return P4f.class;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
