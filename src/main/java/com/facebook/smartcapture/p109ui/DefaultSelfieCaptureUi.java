package com.facebook.smartcapture.p109ui;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.C32372FDh;
import p000X.C32373FDj;
import p000X.C32377FDn;
import p000X.C32379FDp;
import p000X.C32380FDq;
import p000X.C32381FDr;
import p000X.C44839L7x;

/* loaded from: classes7.dex */
public class DefaultSelfieCaptureUi implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(93);

    public Class A00() {
        return this instanceof XMDSSelfieCaptureUi ? C32377FDn.class : C32372FDh.class;
    }

    public Class A01() {
        return this instanceof XMDSSelfieCaptureUi ? C32379FDp.class : C32380FDq.class;
    }

    public Class A02() {
        return this instanceof XMDSSelfieCaptureUi ? C32373FDj.class : C32381FDr.class;
    }

    public boolean A03() {
        return this instanceof XMDSSelfieCaptureUi;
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
