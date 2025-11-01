package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC123145qx;
import p000X.AbstractC36435HSq;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class VideoCropParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(5);
    public double A00;
    public float A01;
    public float A02;
    public float A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoCropParams) {
                VideoCropParams videoCropParams = (VideoCropParams) obj;
                if (Double.compare(this.A00, videoCropParams.A00) != 0 || Float.compare(this.A01, videoCropParams.A01) != 0 || Float.compare(this.A03, videoCropParams.A03) != 0 || Float.compare(this.A02, videoCropParams.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC123145qx.A00(this.A00) * 31, this.A01), this.A03), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoCropParams(timestampUs=");
        sbA0k.append(this.A00);
        sbA0k.append(", leftPercent=");
        sbA0k.append(this.A01);
        sbA0k.append(", topPercent=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC44809L6o.A00(79));
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeDouble(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A02);
    }
}
