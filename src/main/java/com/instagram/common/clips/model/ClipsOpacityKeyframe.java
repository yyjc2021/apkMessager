package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.NRw;
import p000X.QTh;

/* loaded from: classes9.dex */
public final class ClipsOpacityKeyframe implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(96);
    public final float A00;
    public final int A01;
    public final Integer A02;

    public ClipsOpacityKeyframe(Integer num, float f, int i) {
        C24750yX.A0G(num, 3);
        this.A01 = i;
        this.A00 = f;
        this.A02 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsOpacityKeyframe) {
                ClipsOpacityKeyframe clipsOpacityKeyframe = (ClipsOpacityKeyframe) obj;
                if (this.A01 != clipsOpacityKeyframe.A01 || Float.compare(this.A00, clipsOpacityKeyframe.A00) != 0 || this.A02 != clipsOpacityKeyframe.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C18N.A01(this.A01 * 31, this.A00);
        Integer num = this.A02;
        return iA01 + C18Q.A03(num, QTh.A01(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClipsOpacityKeyframe(timestampMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", opacity=");
        sbA0k.append(this.A00);
        sbA0k.append(", curveType=");
        return AbstractC22360AkL.A0t(QTh.A01(this.A02), sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
        parcel.writeString(QTh.A01(this.A02));
    }

    public ClipsOpacityKeyframe() {
        this(C0RG.A00, 1.0f, 0);
    }
}
