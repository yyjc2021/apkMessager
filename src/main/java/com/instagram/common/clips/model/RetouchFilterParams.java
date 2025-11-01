package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class RetouchFilterParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(2);
    public final float A00;
    public final String A01;

    public RetouchFilterParams(String str, float f) {
        this.A01 = str;
        this.A00 = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RetouchFilterParams) {
                RetouchFilterParams retouchFilterParams = (RetouchFilterParams) obj;
                if (!C24750yX.areEqual(this.A01, retouchFilterParams.A01) || Float.compare(this.A00, retouchFilterParams.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18P.A05(this.A01) * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RetouchFilterParams(retouchFilterId=");
        sbA0k.append(this.A01);
        sbA0k.append(", strength=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeFloat(this.A00);
    }

    public RetouchFilterParams() {
        this(null, 1.0f);
    }
}
