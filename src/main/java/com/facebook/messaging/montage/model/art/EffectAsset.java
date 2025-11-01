package com.facebook.messaging.montage.model.art;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.google.common.base.Objects;
import p000X.AbstractC93744aC;
import p000X.C51T;
import p000X.EDQ;

/* loaded from: classes9.dex */
public final class EffectAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(93);
    public int A00;
    public long A01;
    public long A02;
    public ARRequestAsset.CompressionMethod A03;
    public VersionedCapability A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof EffectAsset) {
            if (obj != this) {
                EffectAsset effectAsset = (EffectAsset) obj;
                if (!Objects.equal(this.A09, effectAsset.A09) || !Objects.equal(this.A08, effectAsset.A08)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A09, this.A08);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C51T.A0F(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A00);
        C51T.A0F(parcel, this.A03);
        parcel.writeString(this.A06);
    }
}
