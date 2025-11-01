package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.NRw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ClipsCropKeyframe implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(93);
    public int A04 = 0;
    public float A00 = 0.0f;
    public float A01 = 0.0f;
    public float A02 = 0.0f;
    public float A03 = 1.0f;

    public ClipsCropKeyframe() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsCropKeyframe) {
                ClipsCropKeyframe clipsCropKeyframe = (ClipsCropKeyframe) obj;
                if (this.A04 != clipsCropKeyframe.A04 || Float.compare(this.A00, clipsCropKeyframe.A00) != 0 || Float.compare(this.A01, clipsCropKeyframe.A01) != 0 || Float.compare(this.A02, clipsCropKeyframe.A02) != 0 || Float.compare(this.A03, clipsCropKeyframe.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(this.A04 * 31, this.A00), this.A01), this.A02) + Float.floatToIntBits(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClipsCropKeyframe(timestampMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", positionX=");
        sbA0k.append(this.A00);
        sbA0k.append(", positionY=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC50862Ofx.A00(2));
        sbA0k.append(this.A02);
        sbA0k.append(", scale=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }
}
