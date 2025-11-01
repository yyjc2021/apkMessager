package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39826IvX;
import p000X.EnumC40013Iyc;

/* loaded from: classes8.dex */
public final class ImagineCanvasImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(25);
    public final int A00;
    public final int A01;
    public final EnumC39826IvX A02;
    public final EnumC40013Iyc A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final String A0E;

    public ImagineCanvasImage(EnumC39826IvX enumC39826IvX, EnumC40013Iyc enumC40013Iyc, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, boolean z) {
        C18P.A1I(str, str2);
        AbstractC93754aD.A1M(enumC39826IvX, enumC40013Iyc);
        this.A04 = str;
        this.A06 = str2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = enumC39826IvX;
        this.A03 = enumC40013Iyc;
        this.A0A = str3;
        this.A0B = str4;
        this.A07 = str5;
        this.A09 = str6;
        this.A08 = str7;
        this.A05 = str8;
        this.A0D = z;
        this.A0E = str9;
        this.A0C = str10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCanvasImage) {
                ImagineCanvasImage imagineCanvasImage = (ImagineCanvasImage) obj;
                if (!C24750yX.areEqual(this.A04, imagineCanvasImage.A04) || !C24750yX.areEqual(this.A06, imagineCanvasImage.A06) || this.A01 != imagineCanvasImage.A01 || this.A00 != imagineCanvasImage.A00 || this.A02 != imagineCanvasImage.A02 || this.A03 != imagineCanvasImage.A03 || !C24750yX.areEqual(this.A0A, imagineCanvasImage.A0A) || !C24750yX.areEqual(this.A0B, imagineCanvasImage.A0B) || !C24750yX.areEqual(this.A07, imagineCanvasImage.A07) || !C24750yX.areEqual(this.A09, imagineCanvasImage.A09) || !C24750yX.areEqual(this.A08, imagineCanvasImage.A08) || !C24750yX.areEqual(this.A05, imagineCanvasImage.A05) || this.A0D != imagineCanvasImage.A0D || !C24750yX.areEqual(this.A0E, imagineCanvasImage.A0E) || !C24750yX.areEqual(this.A0C, imagineCanvasImage.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((((((((((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, (((AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A04)) + this.A01) * 31) + this.A00) * 31)) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A05)) * 31, this.A0D) + C18P.A05(this.A0E)) * 31) + AbstractC93734aB.A04(this.A0C);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasImage(imageId=");
        AbstractC36440HSv.A1J(sbA0k, this.A04);
        sbA0k.append(this.A06);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaType=");
        sbA0k.append(this.A02);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A03);
        sbA0k.append(", requestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A0A);
        AbstractC36440HSv.A1H(sbA0k, this.A0B);
        sbA0k.append(this.A07);
        sbA0k.append(", promptSubmissionEventId=");
        AbstractC36440HSv.A1K(sbA0k, this.A09);
        sbA0k.append(this.A08);
        sbA0k.append(", imageRemoteUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", hasBeenEdited=");
        sbA0k.append(this.A0D);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A0E);
        sbA0k.append(", userInteractionInfoId=");
        return AbstractC22360AkL.A0t(this.A0C, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        C18N.A1D(parcel, this.A02);
        C18N.A1D(parcel, this.A03);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0C);
    }
}
