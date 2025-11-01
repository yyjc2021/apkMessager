package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.PeL;

/* loaded from: classes9.dex */
public final class LayoutTransform implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(1);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final int A04;
    public final int A05;
    public final PeL A06;
    public final boolean A07;

    public LayoutTransform(PeL peL, float f, float f2, float f3, float f4, int i, int i2, boolean z) {
        C24750yX.A0G(peL, 6);
        this.A07 = z;
        this.A02 = f;
        this.A00 = f2;
        this.A03 = f3;
        this.A01 = f4;
        this.A06 = peL;
        this.A04 = i;
        this.A05 = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LayoutTransform) {
                LayoutTransform layoutTransform = (LayoutTransform) obj;
                if (this.A07 != layoutTransform.A07 || Float.compare(this.A02, layoutTransform.A02) != 0 || Float.compare(this.A00, layoutTransform.A00) != 0 || Float.compare(this.A03, layoutTransform.A03) != 0 || Float.compare(this.A01, layoutTransform.A01) != 0 || this.A06 != layoutTransform.A06 || this.A04 != layoutTransform.A04 || this.A05 != layoutTransform.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A06, C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC93734aB.A06(this.A07), this.A02), this.A00), this.A03), this.A01)) + this.A04) * 31) + this.A05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LayoutTransform(hflip=");
        sbA0k.append(this.A07);
        sbA0k.append(", scale=");
        sbA0k.append(this.A02);
        sbA0k.append(", leftPercentage=");
        sbA0k.append(this.A00);
        sbA0k.append(", topPercentage=");
        sbA0k.append(this.A03);
        sbA0k.append(", rotationDegrees=");
        sbA0k.append(this.A01);
        sbA0k.append(", cropType=");
        sbA0k.append(this.A06);
        sbA0k.append(", underlayGradientBottomColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", underlayGradientTopColor=");
        return AbstractC36440HSv.A0h(sbA0k, this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A01);
        C18N.A1D(parcel, this.A06);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A05);
    }

    public LayoutTransform() {
        this(PeL.A03, 1.0f, 0.0f, 0.0f, 0.0f, 0, 0, false);
    }
}
