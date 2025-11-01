package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class ColorAdjustments implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(98);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public float A0F;
    public float A0G;

    public ColorAdjustments(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.A01 = f;
        this.A03 = f2;
        this.A09 = f3;
        this.A0C = f4;
        this.A05 = f5;
        this.A0F = f6;
        this.A07 = f7;
        this.A0A = f8;
        this.A0B = f9;
        this.A0D = f10;
        this.A04 = f11;
        this.A00 = f12;
        this.A0G = f13;
        this.A02 = f14;
        this.A0E = f15;
        this.A08 = f16;
        this.A06 = f17;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ColorAdjustments) {
                ColorAdjustments colorAdjustments = (ColorAdjustments) obj;
                if (Float.compare(this.A01, colorAdjustments.A01) != 0 || Float.compare(this.A03, colorAdjustments.A03) != 0 || Float.compare(this.A09, colorAdjustments.A09) != 0 || Float.compare(this.A0C, colorAdjustments.A0C) != 0 || Float.compare(this.A05, colorAdjustments.A05) != 0 || Float.compare(this.A0F, colorAdjustments.A0F) != 0 || Float.compare(this.A07, colorAdjustments.A07) != 0 || Float.compare(this.A0A, colorAdjustments.A0A) != 0 || Float.compare(this.A0B, colorAdjustments.A0B) != 0 || Float.compare(this.A0D, colorAdjustments.A0D) != 0 || Float.compare(this.A04, colorAdjustments.A04) != 0 || Float.compare(this.A00, colorAdjustments.A00) != 0 || Float.compare(this.A0G, colorAdjustments.A0G) != 0 || Float.compare(this.A02, colorAdjustments.A02) != 0 || Float.compare(this.A0E, colorAdjustments.A0E) != 0 || Float.compare(this.A08, colorAdjustments.A08) != 0 || Float.compare(this.A06, colorAdjustments.A06) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A01) * 31, this.A03), this.A09), this.A0C), this.A05), this.A0F), this.A07), this.A0A), this.A0B), this.A0D), this.A04), this.A00), this.A0G), this.A02), this.A0E), this.A08) + Float.floatToIntBits(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColorAdjustments(brightness=");
        sbA0k.append(this.A01);
        sbA0k.append(", contrast=");
        sbA0k.append(this.A03);
        sbA0k.append(", saturation=");
        sbA0k.append(this.A09);
        sbA0k.append(", temperature=");
        sbA0k.append(this.A0C);
        sbA0k.append(", fade=");
        sbA0k.append(this.A05);
        sbA0k.append(", vignette=");
        sbA0k.append(this.A0F);
        sbA0k.append(", highlights=");
        sbA0k.append(this.A07);
        sbA0k.append(", shadows=");
        sbA0k.append(this.A0A);
        sbA0k.append(", sharpen=");
        sbA0k.append(this.A0B);
        sbA0k.append(", tint=");
        sbA0k.append(this.A0D);
        sbA0k.append(", exposure=");
        sbA0k.append(this.A04);
        sbA0k.append(", blackPoint=");
        sbA0k.append(this.A00);
        sbA0k.append(", whitePoint=");
        sbA0k.append(this.A0G);
        sbA0k.append(", clarity=");
        sbA0k.append(this.A02);
        sbA0k.append(", vibrance=");
        sbA0k.append(this.A0E);
        sbA0k.append(", noiseReduction=");
        sbA0k.append(this.A08);
        sbA0k.append(", grain=");
        sbA0k.append(this.A06);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A09);
        parcel.writeFloat(this.A0C);
        parcel.writeFloat(this.A05);
        parcel.writeFloat(this.A0F);
        parcel.writeFloat(this.A07);
        parcel.writeFloat(this.A0A);
        parcel.writeFloat(this.A0B);
        parcel.writeFloat(this.A0D);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A0G);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A0E);
        parcel.writeFloat(this.A08);
        parcel.writeFloat(this.A06);
    }

    public ColorAdjustments() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }
}
