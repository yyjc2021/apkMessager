package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

@Deprecated(message = "Do not use this class, it may cause crash issue when sharing post from FB to MSG, please check D35292822. Use Bundle instead.", replaceWith = @ReplaceWith(expression = "Bundle", imports = {"android.os.Bundle"}))
/* loaded from: classes7.dex */
public final class SendTamXMAMessageParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(36);
    public final int A00;
    public final int A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final List A0M;
    public final boolean A0N;

    public SendTamXMAMessageParams(Integer num, Integer num2, Integer num3, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, List list, int i, int i2, boolean z) {
        C24750yX.A0G(str, 3);
        this.A01 = i;
        this.A00 = i2;
        this.A0K = str;
        this.A0N = z;
        this.A0F = str2;
        this.A0M = list;
        this.A05 = l;
        this.A07 = str3;
        this.A08 = str4;
        this.A09 = str5;
        this.A02 = num;
        this.A0J = str6;
        this.A0I = str7;
        this.A0L = str8;
        this.A03 = num2;
        this.A04 = num3;
        this.A0H = str9;
        this.A0G = str10;
        this.A0A = str11;
        this.A06 = str12;
        this.A0E = str13;
        this.A0D = str14;
        this.A0B = str15;
        this.A0C = str16;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SendTamXMAMessageParams) {
                SendTamXMAMessageParams sendTamXMAMessageParams = (SendTamXMAMessageParams) obj;
                if (this.A01 != sendTamXMAMessageParams.A01 || this.A00 != sendTamXMAMessageParams.A00 || !C24750yX.areEqual(this.A0K, sendTamXMAMessageParams.A0K) || this.A0N != sendTamXMAMessageParams.A0N || !C24750yX.areEqual(this.A0F, sendTamXMAMessageParams.A0F) || !C24750yX.areEqual(this.A0M, sendTamXMAMessageParams.A0M) || !C24750yX.areEqual(this.A05, sendTamXMAMessageParams.A05) || !C24750yX.areEqual(this.A07, sendTamXMAMessageParams.A07) || !C24750yX.areEqual(this.A08, sendTamXMAMessageParams.A08) || !C24750yX.areEqual(this.A09, sendTamXMAMessageParams.A09) || !C24750yX.areEqual(this.A02, sendTamXMAMessageParams.A02) || !C24750yX.areEqual(this.A0J, sendTamXMAMessageParams.A0J) || !C24750yX.areEqual(this.A0I, sendTamXMAMessageParams.A0I) || !C24750yX.areEqual(this.A0L, sendTamXMAMessageParams.A0L) || !C24750yX.areEqual(this.A03, sendTamXMAMessageParams.A03) || !C24750yX.areEqual(this.A04, sendTamXMAMessageParams.A04) || !C24750yX.areEqual(this.A0H, sendTamXMAMessageParams.A0H) || !C24750yX.areEqual(this.A0G, sendTamXMAMessageParams.A0G) || !C24750yX.areEqual(this.A0A, sendTamXMAMessageParams.A0A) || !C24750yX.areEqual(this.A06, sendTamXMAMessageParams.A06) || !C24750yX.areEqual(this.A0E, sendTamXMAMessageParams.A0E) || !C24750yX.areEqual(this.A0D, sendTamXMAMessageParams.A0D) || !C24750yX.areEqual(this.A0B, sendTamXMAMessageParams.A0B) || !C24750yX.areEqual(this.A0C, sendTamXMAMessageParams.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.A0K, ((this.A01 * 31) + this.A00) * 31), this.A0N) + C18P.A05(this.A0F)) * 31) + AnonymousClass001.A00(this.A0M)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0L)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A0C);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SendTamXMAMessageParams(xmaLayoutType=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC76793hO.A00(MinidumpReader.MODULE_FULL_SIZE));
        sbA0k.append(this.A00);
        sbA0k.append(", xmaShareSurface=");
        sbA0k.append(this.A0K);
        sbA0k.append(", xmaIsPrivate=");
        sbA0k.append(this.A0N);
        sbA0k.append(", xmaDefaultCTA=");
        sbA0k.append(this.A0F);
        sbA0k.append(", xmaStyleList=");
        sbA0k.append(this.A0M);
        sbA0k.append(", xmaExpiryTimestamp=");
        sbA0k.append(this.A05);
        sbA0k.append(", xmaContentCreator=");
        sbA0k.append(this.A07);
        sbA0k.append(", xmaContentCreatorId=");
        sbA0k.append(this.A08);
        sbA0k.append(", xmaContentId=");
        sbA0k.append(this.A09);
        sbA0k.append(", xmaContentAttributionId=");
        sbA0k.append(this.A02);
        sbA0k.append(", xmaPreviewUri=");
        sbA0k.append(this.A0J);
        sbA0k.append(", xmaMainTitle=");
        sbA0k.append(this.A0I);
        sbA0k.append(", xmaSubTitle=");
        sbA0k.append(this.A0L);
        sbA0k.append(", xmaMaxMainTitleLines=");
        sbA0k.append(this.A03);
        sbA0k.append(", xmaMaxSubTitleLines=");
        sbA0k.append(this.A04);
        sbA0k.append(", xmaHeaderTitle=");
        sbA0k.append(this.A0H);
        sbA0k.append(", xmaHeaderAttributionUri=");
        sbA0k.append(this.A0G);
        sbA0k.append(", xmaContentUri=");
        sbA0k.append(this.A0A);
        sbA0k.append(", xmaCollapsibleId=");
        sbA0k.append(this.A06);
        sbA0k.append(", xmaCta1Type=");
        sbA0k.append(this.A0E);
        sbA0k.append(", xmaCta1Title=");
        sbA0k.append(this.A0D);
        sbA0k.append(", xmaCta1ActionUrl=");
        sbA0k.append(this.A0B);
        sbA0k.append(", xmaCta1NativeUrl=");
        return AbstractC22360AkL.A0t(this.A0C, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0K);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeString(this.A0F);
        parcel.writeStringList(this.A0M);
        C18P.A0z(parcel, this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0L);
        C18P.A0y(parcel, this.A03);
        C18P.A0y(parcel, this.A04);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
    }
}
