package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36434HSp;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.NRw;
import p000X.T8G;

/* loaded from: classes9.dex */
public final class ClipsMask implements Parcelable {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final Float A04;
    public final Float A05;
    public final Float A06;
    public final String A07;
    public final boolean A08;
    public static final Parcelable.Creator CREATOR = NRw.A01(94);
    public static final ClipsMask A09 = new ClipsMask(null, null, null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0.0f, 0.0f, 0.0f, 0.0f, false);

    public ClipsMask(Float f, Float f2, Float f3, String str, float f4, float f5, float f6, float f7, boolean z) {
        C24750yX.A0G(str, 1);
        this.A07 = str;
        this.A00 = f4;
        this.A01 = f5;
        this.A03 = f6;
        this.A02 = f7;
        this.A08 = z;
        this.A06 = f;
        this.A05 = f2;
        this.A04 = f3;
        if (!T8G.A00.contains(str)) {
            throw AbstractC10760Rg.A04("Invalid shapeType: ", str);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsMask) {
                ClipsMask clipsMask = (ClipsMask) obj;
                if (!C24750yX.areEqual(this.A07, clipsMask.A07) || Float.compare(this.A00, clipsMask.A00) != 0 || Float.compare(this.A01, clipsMask.A01) != 0 || Float.compare(this.A03, clipsMask.A03) != 0 || Float.compare(this.A02, clipsMask.A02) != 0 || this.A08 != clipsMask.A08 || !C24750yX.areEqual(this.A06, clipsMask.A06) || !C24750yX.areEqual(this.A05, clipsMask.A05) || !C24750yX.areEqual(this.A04, clipsMask.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC93734aB.A03(this.A07), this.A00), this.A01), this.A03), this.A02), this.A08) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClipsMask(shapeType=");
        sbA0k.append(this.A07);
        sbA0k.append(", centerX=");
        sbA0k.append(this.A00);
        sbA0k.append(", centerY=");
        sbA0k.append(this.A01);
        sbA0k.append(", rotationDegrees=");
        sbA0k.append(this.A03);
        sbA0k.append(", featherAlpha=");
        sbA0k.append(this.A02);
        sbA0k.append(", inverted=");
        sbA0k.append(this.A08);
        sbA0k.append(", widthPercentage=");
        sbA0k.append(this.A06);
        sbA0k.append(", heightPercentage=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC36434HSp.A00(11));
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        Float f = this.A06;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        Float f2 = this.A05;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f2.floatValue());
        }
        Float f3 = this.A04;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f3.floatValue());
        }
    }

    public ClipsMask() {
        this(null, null, null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0.0f, 0.0f, 0.0f, 0.0f, false);
    }
}
