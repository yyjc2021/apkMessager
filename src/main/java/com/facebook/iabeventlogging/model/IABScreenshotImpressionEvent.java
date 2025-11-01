package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.C18N;
import p000X.C24750yX;
import p000X.PiZ;

/* loaded from: classes10.dex */
public final class IABScreenshotImpressionEvent extends IABEvent {
    public PiZ A00;
    public String A01;
    public String A02;

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A01);
    }
}
