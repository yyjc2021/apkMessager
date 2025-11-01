package com.facebook.smartcapture.camera.sizesetter;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes10.dex */
public final class FixedSizes implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(73);
    public final Size A00;
    public final Size A01;
    public final boolean A02;

    public FixedSizes(Size size, Size size2, boolean z) {
        C18P.A1I(size, size2);
        this.A00 = size;
        this.A01 = size2;
        this.A02 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FixedSizes) {
                FixedSizes fixedSizes = (FixedSizes) obj;
                if (!C24750yX.areEqual(this.A00, fixedSizes.A00) || !C24750yX.areEqual(this.A01, fixedSizes.A01) || this.A02 != fixedSizes.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + AbstractC56782gY.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FixedSizes(photoSize=");
        sbA0k.append(this.A00);
        sbA0k.append(", previewSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", autoCapture=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
        this.A01.writeToParcel(parcel, i);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
