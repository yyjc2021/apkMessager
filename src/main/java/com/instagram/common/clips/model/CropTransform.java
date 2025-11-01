package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.NRw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CropTransform implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(99);
    public float A03 = 1.0f;
    public float A01 = 0.0f;
    public float A04 = 0.0f;
    public float A02 = 0.0f;
    public float A00 = 0.0f;

    public CropTransform() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CropTransform) {
                CropTransform cropTransform = (CropTransform) obj;
                if (Float.compare(this.A03, cropTransform.A03) != 0 || Float.compare(this.A01, cropTransform.A01) != 0 || Float.compare(this.A04, cropTransform.A04) != 0 || Float.compare(this.A02, cropTransform.A02) != 0 || Float.compare(this.A00, cropTransform.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A03) * 31, this.A01), this.A04), this.A02) + Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CropTransform(scale=");
        sbA0k.append(this.A03);
        sbA0k.append(", leftPercentage=");
        sbA0k.append(this.A01);
        sbA0k.append(", topPercentage=");
        sbA0k.append(this.A04);
        sbA0k.append(", rotationDegrees=");
        sbA0k.append(this.A02);
        sbA0k.append(", cropAspectRatio=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A00);
    }
}
