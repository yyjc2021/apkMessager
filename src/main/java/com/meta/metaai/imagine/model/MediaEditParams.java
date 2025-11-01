package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MediaEditParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(41);
    public final MediaEditE2eeParams A00;
    public final Boolean A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final String A0F;

    public MediaEditParams(MediaEditE2eeParams mediaEditE2eeParams, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, boolean z, boolean z2) {
        C18Q.A0W(str, str2, list);
        AbstractC165617oR.A1V(num3, 10, num4);
        this.A06 = str;
        this.A07 = str2;
        this.A0C = list;
        this.A0E = z;
        this.A08 = str3;
        this.A01 = bool;
        this.A0F = str4;
        this.A05 = num;
        this.A04 = num2;
        this.A03 = num3;
        this.A02 = num4;
        this.A0D = z2;
        this.A00 = mediaEditE2eeParams;
        this.A09 = str5;
        this.A0A = str6;
        this.A0B = str7;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "EDIT_BACKDROP_PREGEN_IMAGE";
            case 1:
                return "EDIT_BACKDROP_INITIAL_PROMPT";
            case 2:
                return "V2V";
            default:
                return "OTHER";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "IMAGINE";
            case 1:
                return "MEMU";
            default:
                return "OTHER";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaEditParams) {
                MediaEditParams mediaEditParams = (MediaEditParams) obj;
                if (!C24750yX.areEqual(this.A06, mediaEditParams.A06) || !C24750yX.areEqual(this.A07, mediaEditParams.A07) || !C24750yX.areEqual(this.A0C, mediaEditParams.A0C) || this.A0E != mediaEditParams.A0E || !C24750yX.areEqual(this.A08, mediaEditParams.A08) || !C24750yX.areEqual(this.A01, mediaEditParams.A01) || !C24750yX.areEqual(this.A0F, mediaEditParams.A0F) || !C24750yX.areEqual(this.A05, mediaEditParams.A05) || !C24750yX.areEqual(this.A04, mediaEditParams.A04) || this.A03 != mediaEditParams.A03 || this.A02 != mediaEditParams.A02 || this.A0D != mediaEditParams.A0D || !C24750yX.areEqual(this.A00, mediaEditParams.A00) || !C24750yX.areEqual(this.A09, mediaEditParams.A09) || !C24750yX.areEqual(this.A0A, mediaEditParams.A0A) || !C24750yX.areEqual(this.A0B, mediaEditParams.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((((((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A0C, AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A06))), this.A0E) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A0F)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31;
        Integer num = this.A03;
        int iA0A = AbstractC36440HSv.A0A(num, A00(num), iA01);
        Integer num2 = this.A02;
        return ((((((AbstractC56782gY.A01(AbstractC36440HSv.A0A(num2, A01(num2), iA0A), this.A0D) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A0B);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaEditParams(imagineMediaId=");
        sbA0k.append(this.A06);
        sbA0k.append(", mediaUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", historyMediaUrls=");
        sbA0k.append(this.A0C);
        sbA0k.append(", primaryActionIsSave=");
        sbA0k.append(this.A0E);
        sbA0k.append(", prompt=");
        sbA0k.append(this.A08);
        sbA0k.append(", isAnimatable=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaEverstoreHandle=");
        sbA0k.append(this.A0F);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A05);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A04);
        sbA0k.append(", editType=");
        sbA0k.append(A00(this.A03));
        sbA0k.append(", editImageType=");
        sbA0k.append(A01(this.A02));
        sbA0k.append(", isSuggestionsEnabled=");
        sbA0k.append(this.A0D);
        sbA0k.append(", editE2eeParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", promptId=");
        AbstractC36440HSv.A1M(sbA0k, this.A09);
        AbstractC36440HSv.A1N(sbA0k, this.A0A);
        return AbstractC22360AkL.A0t(this.A0B, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeStringList(this.A0C);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A08);
        AbstractC93764aE.A0o(parcel, this.A01);
        parcel.writeString(this.A0F);
        C18P.A0y(parcel, this.A05);
        C18P.A0y(parcel, this.A04);
        parcel.writeString(A00(this.A03));
        parcel.writeString(A01(this.A02));
        parcel.writeInt(this.A0D ? 1 : 0);
        MediaEditE2eeParams mediaEditE2eeParams = this.A00;
        if (mediaEditE2eeParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaEditE2eeParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
    }
}
