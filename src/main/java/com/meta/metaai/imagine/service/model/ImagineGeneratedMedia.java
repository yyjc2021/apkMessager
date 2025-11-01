package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22362AkN;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C03R;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39826IvX;
import p000X.EnumC40013Iyc;

/* loaded from: classes8.dex */
public final class ImagineGeneratedMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(54);
    public final EnumC39826IvX A00;
    public final EnumC40013Iyc A01;
    public final PromptSummaryData A02;
    public final MediaEditE2eeParams A03;
    public final SuggestionsPromptMetadata A04;
    public final Boolean A05;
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
    public final List A0I;
    public final C03R A0J;
    public final boolean A0K;
    public final boolean A0L;

    public ImagineGeneratedMedia(EnumC39826IvX enumC39826IvX, EnumC40013Iyc enumC40013Iyc, PromptSummaryData promptSummaryData, MediaEditE2eeParams mediaEditE2eeParams, SuggestionsPromptMetadata suggestionsPromptMetadata, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list, C03R c03r, boolean z, boolean z2) {
        C18Q.A0W(str, str2, str3);
        AbstractC22362AkN.A1U(enumC39826IvX, c03r, enumC40013Iyc);
        this.A0F = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A07 = str4;
        this.A0D = str5;
        this.A0C = str6;
        this.A00 = enumC39826IvX;
        this.A0J = c03r;
        this.A01 = enumC40013Iyc;
        this.A0E = str7;
        this.A0G = str8;
        this.A02 = promptSummaryData;
        this.A04 = suggestionsPromptMetadata;
        this.A0L = z;
        this.A0H = str9;
        this.A06 = str10;
        this.A05 = bool;
        this.A0I = list;
        this.A0K = z2;
        this.A03 = mediaEditE2eeParams;
        this.A0B = str11;
        this.A0A = str12;
    }

    public static /* synthetic */ ImagineGeneratedMedia A00(PromptSummaryData promptSummaryData, ImagineGeneratedMedia imagineGeneratedMedia, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, List list, C03R c03r, int i) {
        List list2 = list;
        SuggestionsPromptMetadata suggestionsPromptMetadata2 = suggestionsPromptMetadata;
        PromptSummaryData promptSummaryData2 = promptSummaryData;
        C03R c03r2 = c03r;
        String str2 = str;
        String str3 = imagineGeneratedMedia.A0F;
        if ((i & 2) != 0) {
            str2 = imagineGeneratedMedia.A08;
        }
        String str4 = imagineGeneratedMedia.A09;
        String str5 = imagineGeneratedMedia.A07;
        String str6 = imagineGeneratedMedia.A0D;
        String str7 = imagineGeneratedMedia.A0C;
        EnumC39826IvX enumC39826IvX = imagineGeneratedMedia.A00;
        if ((i & 128) != 0) {
            c03r2 = imagineGeneratedMedia.A0J;
        }
        EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia.A01;
        String str8 = imagineGeneratedMedia.A0E;
        String str9 = imagineGeneratedMedia.A0G;
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            promptSummaryData2 = imagineGeneratedMedia.A02;
        }
        if ((i & 4096) != 0) {
            suggestionsPromptMetadata2 = imagineGeneratedMedia.A04;
        }
        boolean z = imagineGeneratedMedia.A0L;
        String str10 = imagineGeneratedMedia.A0H;
        String str11 = imagineGeneratedMedia.A06;
        Boolean bool = imagineGeneratedMedia.A05;
        if ((i & 131072) != 0) {
            list2 = imagineGeneratedMedia.A0I;
        }
        boolean z2 = imagineGeneratedMedia.A0K;
        MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia.A03;
        String str12 = imagineGeneratedMedia.A0B;
        String str13 = imagineGeneratedMedia.A0A;
        C18O.A1P(str2, 1, c03r2);
        C24750yX.A0G(list2, 17);
        return new ImagineGeneratedMedia(enumC39826IvX, enumC40013Iyc, promptSummaryData2, mediaEditE2eeParams, suggestionsPromptMetadata2, bool, str3, str2, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, list2, c03r2, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineGeneratedMedia) {
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                if (!C24750yX.areEqual(this.A0F, imagineGeneratedMedia.A0F) || !C24750yX.areEqual(this.A08, imagineGeneratedMedia.A08) || !C24750yX.areEqual(this.A09, imagineGeneratedMedia.A09) || !C24750yX.areEqual(this.A07, imagineGeneratedMedia.A07) || !C24750yX.areEqual(this.A0D, imagineGeneratedMedia.A0D) || !C24750yX.areEqual(this.A0C, imagineGeneratedMedia.A0C) || this.A00 != imagineGeneratedMedia.A00 || !C24750yX.areEqual(this.A0J, imagineGeneratedMedia.A0J) || this.A01 != imagineGeneratedMedia.A01 || !C24750yX.areEqual(this.A0E, imagineGeneratedMedia.A0E) || !C24750yX.areEqual(this.A0G, imagineGeneratedMedia.A0G) || !C24750yX.areEqual(this.A02, imagineGeneratedMedia.A02) || !C24750yX.areEqual(this.A04, imagineGeneratedMedia.A04) || this.A0L != imagineGeneratedMedia.A0L || !C24750yX.areEqual(this.A0H, imagineGeneratedMedia.A0H) || !C24750yX.areEqual(this.A06, imagineGeneratedMedia.A06) || !C24750yX.areEqual(this.A05, imagineGeneratedMedia.A05) || !C24750yX.areEqual(this.A0I, imagineGeneratedMedia.A0I) || this.A0K != imagineGeneratedMedia.A0K || !C24750yX.areEqual(this.A03, imagineGeneratedMedia.A03) || !C24750yX.areEqual(this.A0B, imagineGeneratedMedia.A0B) || !C24750yX.areEqual(this.A0A, imagineGeneratedMedia.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A0I, (((((AbstractC56782gY.A01((((((((AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A0J, AnonymousClass002.A03(this.A00, (((((AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A08, AbstractC93734aB.A03(this.A0F))) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0C)) * 31))) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0G)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A0L) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31), this.A0K) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A0A);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineGeneratedMedia(uri=");
        sbA0k.append(this.A0F);
        sbA0k.append(", id=");
        AbstractC36440HSv.A1H(sbA0k, this.A08);
        sbA0k.append(this.A09);
        sbA0k.append(", displayPrompt=");
        AbstractC36440HSv.A1N(sbA0k, this.A07);
        AbstractC36440HSv.A1M(sbA0k, this.A0D);
        AbstractC36440HSv.A1L(sbA0k, this.A0C);
        sbA0k.append(this.A00);
        sbA0k.append(", mediaResolution=");
        sbA0k.append(this.A0J);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A01);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A0E);
        sbA0k.append(", userInteractionInfoId=");
        sbA0k.append(this.A0G);
        sbA0k.append(", promptSummaryData=");
        sbA0k.append(this.A02);
        sbA0k.append(", suggestionsPromptMetadata=");
        sbA0k.append(this.A04);
        sbA0k.append(", isMediaPersonalized=");
        sbA0k.append(this.A0L);
        sbA0k.append(", userVisibleMessage=");
        sbA0k.append(this.A0H);
        sbA0k.append(", backgroundId=");
        sbA0k.append(this.A06);
        sbA0k.append(", isFinalStreamingImage=");
        sbA0k.append(this.A05);
        sbA0k.append(", editSuggestions=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isExistingMedia=");
        sbA0k.append(this.A0K);
        sbA0k.append(", editE2eeParams=");
        sbA0k.append(this.A03);
        sbA0k.append(", promptSubmissionEventId=");
        AbstractC36440HSv.A1K(sbA0k, this.A0B);
        return AbstractC22360AkL.A0t(this.A0A, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        C18N.A1D(parcel, this.A00);
        parcel.writeSerializable(this.A0J);
        C18N.A1D(parcel, this.A01);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0G);
        parcel.writeParcelable(this.A02, i);
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        if (suggestionsPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionsPromptMetadata.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A06);
        AbstractC93764aE.A0o(parcel, this.A05);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A0I);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
    }
}
