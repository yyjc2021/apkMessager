package com.meta.metaai.imagine.video.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.AbstractC165617oR;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39955Ixc;
import p000X.EnumC40066Izg;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class ImagineVideoParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(59);
    public final EnumC39955Ixc A00;
    public final ImagineSource A01;
    public final StartingAsset A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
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
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final String A0O;

    public interface StartingAsset extends Parcelable {

        public final class UserImage implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C42123Jvq.A00(60);
            public Uri A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof UserImage) && C24750yX.areEqual(this.A00, ((UserImage) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("UserImage(imageUrl=");
                return AnonymousClass001.A0a(this.A00, sbA0k);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                parcel.writeParcelable(this.A00, i);
            }
        }

        public final class UserVideo implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C42123Jvq.A00(61);
            public Uri A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof UserVideo) && C24750yX.areEqual(this.A00, ((UserVideo) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("UserVideo(untrimmedVideo=");
                return AnonymousClass001.A0a(this.A00, sbA0k);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                parcel.writeParcelable(this.A00, i);
            }
        }

        public final class VideoGenEnt implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C42123Jvq.A00(62);
            public String A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof VideoGenEnt) && C24750yX.areEqual(this.A00, ((VideoGenEnt) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                return AbstractC93764aE.A0b("VideoGenEnt(id=", this.A00);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                C24750yX.A0G(parcel, 0);
                parcel.writeString(this.A00);
            }
        }
    }

    public ImagineVideoParams(EnumC39955Ixc enumC39955Ixc, ImagineSource imagineSource, StartingAsset startingAsset, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        AbstractC93764aE.A0k(1, imagineSource, str2, str3);
        AbstractC165617oR.A1W(startingAsset, 6, str10);
        C24750yX.A0G(enumC39955Ixc, 16);
        this.A01 = imagineSource;
        this.A0E = str;
        this.A05 = str2;
        this.A0F = str3;
        this.A0O = str4;
        this.A02 = startingAsset;
        this.A0B = str5;
        this.A0A = str6;
        this.A07 = str7;
        this.A0C = str8;
        this.A06 = str9;
        this.A08 = str10;
        this.A0D = str11;
        this.A0G = str12;
        this.A0H = z;
        this.A00 = enumC39955Ixc;
        this.A0I = z2;
        this.A09 = str13;
        this.A03 = num;
        this.A04 = num2;
        this.A0N = z3;
        this.A0M = z4;
        this.A0J = z5;
        this.A0K = z6;
        this.A0L = z7;
        new MetaAILoggingParams(EnumC40066Izg.MISC, null, str2, str3, str4, null, null, null, null, null, null);
        if (imagineSource == ImagineSource.A02 && str == null) {
            throw AnonymousClass001.A0L("sourceStringOverride must be set if source is BLOKS");
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineVideoParams) {
                ImagineVideoParams imagineVideoParams = (ImagineVideoParams) obj;
                if (this.A01 != imagineVideoParams.A01 || !C24750yX.areEqual(this.A0E, imagineVideoParams.A0E) || !C24750yX.areEqual(this.A05, imagineVideoParams.A05) || !C24750yX.areEqual(this.A0F, imagineVideoParams.A0F) || !C24750yX.areEqual(this.A0O, imagineVideoParams.A0O) || !C24750yX.areEqual(this.A02, imagineVideoParams.A02) || !C24750yX.areEqual(this.A0B, imagineVideoParams.A0B) || !C24750yX.areEqual(this.A0A, imagineVideoParams.A0A) || !C24750yX.areEqual(this.A07, imagineVideoParams.A07) || !C24750yX.areEqual(this.A0C, imagineVideoParams.A0C) || !C24750yX.areEqual(this.A06, imagineVideoParams.A06) || !C24750yX.areEqual(this.A08, imagineVideoParams.A08) || !C24750yX.areEqual(this.A0D, imagineVideoParams.A0D) || !C24750yX.areEqual(this.A0G, imagineVideoParams.A0G) || this.A0H != imagineVideoParams.A0H || this.A00 != imagineVideoParams.A00 || this.A0I != imagineVideoParams.A0I || !C24750yX.areEqual(this.A09, imagineVideoParams.A09) || !C24750yX.areEqual(this.A03, imagineVideoParams.A03) || !C24750yX.areEqual(this.A04, imagineVideoParams.A04) || this.A0N != imagineVideoParams.A0N || this.A0M != imagineVideoParams.A0M || this.A0J != imagineVideoParams.A0J || this.A0K != imagineVideoParams.A0K || this.A0L != imagineVideoParams.A0L) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01((((AnonymousClass001.A04(this.A08, (((((((((AnonymousClass002.A03(this.A02, (AnonymousClass001.A04(this.A0F, AnonymousClass001.A04(this.A05, (C18N.A06(this.A01) + C18P.A05(this.A0E)) * 31)) + C18P.A05(this.A0O)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0G)) * 31, this.A0H)), this.A0I) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A04)) * 31, this.A0N), this.A0M), this.A0J), this.A0K), this.A0L);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineVideoParams(source=");
        sbA0k.append(this.A01);
        sbA0k.append(", sourceStringOverride=");
        AbstractC36440HSv.A1Q(sbA0k, this.A0E);
        AbstractC36440HSv.A1O(sbA0k, this.A05);
        sbA0k.append(this.A0F);
        sbA0k.append(", appSessionId=");
        sbA0k.append(this.A0O);
        sbA0k.append(", startingAsset=");
        sbA0k.append(this.A02);
        sbA0k.append(", preselectedPromptPieceId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", prefilledPrompt=");
        sbA0k.append(this.A0A);
        sbA0k.append(", deeplinkEntrypoint=");
        sbA0k.append(this.A07);
        sbA0k.append(", sceneId=");
        sbA0k.append(this.A0C);
        sbA0k.append(", conversationId=");
        sbA0k.append(this.A06);
        sbA0k.append(", externalConversationId=");
        sbA0k.append(this.A08);
        sbA0k.append(", sourceRemixPostId=");
        sbA0k.append(this.A0D);
        sbA0k.append(", videoId=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isAudioPassthrough=");
        sbA0k.append(this.A0H);
        sbA0k.append(", darkModeConfig=");
        sbA0k.append(this.A00);
        sbA0k.append(", isLaunchedInMetaAiThread=");
        sbA0k.append(this.A0I);
        sbA0k.append(", navChain=");
        sbA0k.append(this.A09);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A04);
        sbA0k.append(", trimVideoOnly=");
        sbA0k.append(this.A0N);
        sbA0k.append(", selectPromptPieceOnly=");
        sbA0k.append(this.A0M);
        sbA0k.append(", isSourceVideoI2VResult=");
        sbA0k.append(this.A0J);
        sbA0k.append(", persistSession=");
        sbA0k.append(this.A0K);
        sbA0k.append(", restoreSession=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0L);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A05);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0O);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0H ? 1 : 0);
        C18N.A1D(parcel, this.A00);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A03);
        C18P.A0y(parcel, this.A04);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
    }
}
