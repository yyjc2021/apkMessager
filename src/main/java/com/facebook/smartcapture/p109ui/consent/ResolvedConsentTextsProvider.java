package com.facebook.smartcapture.p109ui.consent;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C40242J6f;
import p000X.C44839L7x;

/* loaded from: classes8.dex */
public final class ResolvedConsentTextsProvider implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(97);
    public C40242J6f A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C40242J6f c40242J6f = this.A00;
        parcel.writeString(c40242J6f.A07);
        parcel.writeString(c40242J6f.A06);
        parcel.writeString(c40242J6f.A09);
        parcel.writeString(c40242J6f.A08);
        parcel.writeString(c40242J6f.A04);
        parcel.writeString(c40242J6f.A00);
        parcel.writeString(c40242J6f.A01);
        parcel.writeString(c40242J6f.A02);
        parcel.writeString(c40242J6f.A05);
        parcel.writeString(c40242J6f.A03);
        parcel.writeString(c40242J6f.A0G);
        parcel.writeString(c40242J6f.A0A);
        parcel.writeString(c40242J6f.A0D);
        parcel.writeString(c40242J6f.A0B);
        parcel.writeString(c40242J6f.A0C);
        parcel.writeString(c40242J6f.A0F);
        parcel.writeString(c40242J6f.A0E);
    }
}
