package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.NRw;
import p000X.QTh;

/* loaded from: classes9.dex */
public final class ClipsTransformKeyframe implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(97);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final int A04;
    public final Integer A05;

    public ClipsTransformKeyframe(Integer num, float f, float f2, float f3, float f4, int i) {
        C24750yX.A0G(num, 6);
        this.A04 = i;
        this.A00 = f;
        this.A03 = f2;
        this.A01 = f3;
        this.A02 = f4;
        this.A05 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsTransformKeyframe) {
                ClipsTransformKeyframe clipsTransformKeyframe = (ClipsTransformKeyframe) obj;
                if (this.A04 != clipsTransformKeyframe.A04 || Float.compare(this.A00, clipsTransformKeyframe.A00) != 0 || Float.compare(this.A03, clipsTransformKeyframe.A03) != 0 || Float.compare(this.A01, clipsTransformKeyframe.A01) != 0 || Float.compare(this.A02, clipsTransformKeyframe.A02) != 0 || this.A05 != clipsTransformKeyframe.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C18N.A01(C18N.A01(C18N.A01(C18N.A01(this.A04 * 31, this.A00), this.A03), this.A01), this.A02);
        Integer num = this.A05;
        return iA01 + C18Q.A03(num, QTh.A01(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClipsTransformKeyframe(timestampMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", leftPercentage=");
        sbA0k.append(this.A00);
        sbA0k.append(", topPercentage=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC50862Ofx.A00(2));
        sbA0k.append(this.A01);
        sbA0k.append(", scale=");
        sbA0k.append(this.A02);
        sbA0k.append(", curveType=");
        return AbstractC22360AkL.A0t(QTh.A01(this.A05), sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeString(QTh.A01(this.A05));
    }

    public ClipsTransformKeyframe() {
        this(C0RG.A00, 0.0f, 0.0f, 0.0f, 1.0f, 0);
    }
}
