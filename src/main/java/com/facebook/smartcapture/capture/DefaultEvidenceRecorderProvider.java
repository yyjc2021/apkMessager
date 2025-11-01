package com.facebook.smartcapture.capture;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class DefaultEvidenceRecorderProvider implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(75);
    public long A01;
    public RectF A02;
    public String A04;
    public String A05;
    public final ArrayList A06 = AnonymousClass001.A0t();
    public int A00 = 224;
    public Integer A03 = C0RG.A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A05);
        parcel.writeStringList(this.A06);
        parcel.writeInt(this.A00);
        AbstractC44814L6t.A16(parcel, this.A03);
        parcel.writeParcelable(this.A02, i);
    }
}
