package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.NRw;
import p000X.QTh;

/* loaded from: classes9.dex */
public final class ClipsMaskKeyframe implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(95);
    public final int A00;
    public final ClipsMask A01;
    public final Integer A02;

    public ClipsMaskKeyframe(ClipsMask clipsMask, Integer num, int i) {
        C24750yX.A0J(num, clipsMask);
        this.A00 = i;
        this.A02 = num;
        this.A01 = clipsMask;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsMaskKeyframe) {
                ClipsMaskKeyframe clipsMaskKeyframe = (ClipsMaskKeyframe) obj;
                if (this.A00 != clipsMaskKeyframe.A00 || this.A02 != clipsMaskKeyframe.A02 || !C24750yX.areEqual(this.A01, clipsMaskKeyframe.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 * 31;
        Integer num = this.A02;
        return C18N.A07(this.A01, AbstractC36440HSv.A0A(num, QTh.A01(num), i));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClipsMaskKeyframe(timestampMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", curveType=");
        sbA0k.append(QTh.A01(this.A02));
        sbA0k.append(AbstractC56223RyW.A00(18));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(QTh.A01(this.A02));
        this.A01.writeToParcel(parcel, i);
    }

    public ClipsMaskKeyframe() {
        this(ClipsMask.A09, C0RG.A00, 0);
    }
}
