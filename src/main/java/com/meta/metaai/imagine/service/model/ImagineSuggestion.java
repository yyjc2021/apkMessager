package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39826IvX;
import p000X.EnumC39849Ivu;
import p000X.EnumC39996IyL;
import p000X.InterfaceC44182KsQ;

/* loaded from: classes8.dex */
public final class ImagineSuggestion implements Parcelable, InterfaceC44182KsQ {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(55);
    public EnumC39826IvX A00;
    public EnumC39996IyL A01;
    public CreatorAttribution A02;
    public EnumC39849Ivu A03;
    public SuggestionsPromptMetadata A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineSuggestion) {
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) obj;
                if (!C24750yX.areEqual(this.A08, imagineSuggestion.A08) || !C24750yX.areEqual(this.A05, imagineSuggestion.A05) || !C24750yX.areEqual(this.A07, imagineSuggestion.A07) || this.A03 != imagineSuggestion.A03 || this.A00 != imagineSuggestion.A00 || this.A0D != imagineSuggestion.A0D || !C24750yX.areEqual(this.A0A, imagineSuggestion.A0A) || !C24750yX.areEqual(this.A0B, imagineSuggestion.A0B) || !C24750yX.areEqual(this.A02, imagineSuggestion.A02) || !C24750yX.areEqual(this.A04, imagineSuggestion.A04) || this.A0C != imagineSuggestion.A0C || !C24750yX.areEqual(this.A06, imagineSuggestion.A06) || this.A01 != imagineSuggestion.A01 || !C24750yX.areEqual(this.A09, imagineSuggestion.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A06, AbstractC56782gY.A01((((((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A03, (AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A08)) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31, this.A0D) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A0C))) + AbstractC93734aB.A04(this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineSuggestion(prompt=");
        sbA0k.append(this.A08);
        sbA0k.append(", displayPrompt=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC22351AkC.A00(32));
        sbA0k.append(this.A07);
        sbA0k.append(", intent=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaType=");
        sbA0k.append(this.A00);
        sbA0k.append(", isMediaPersonalized=");
        sbA0k.append(this.A0D);
        sbA0k.append(", requestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A0A);
        sbA0k.append(this.A0B);
        sbA0k.append(", creatorAttribution=");
        sbA0k.append(this.A02);
        sbA0k.append(", suggestionsPromptMetadata=");
        sbA0k.append(this.A04);
        sbA0k.append(", disablePromptEdit=");
        sbA0k.append(this.A0C);
        sbA0k.append(", id=");
        sbA0k.append(this.A06);
        sbA0k.append(", promptSource=");
        sbA0k.append(this.A01);
        sbA0k.append(", promptId=");
        return AbstractC22360AkL.A0t(this.A09, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        C18N.A1D(parcel, this.A03);
        AbstractC36441HSw.A0P(parcel, this.A00);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        CreatorAttribution creatorAttribution = this.A02;
        if (creatorAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creatorAttribution.writeToParcel(parcel, i);
        }
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        if (suggestionsPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionsPromptMetadata.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeString(this.A06);
        C18N.A1D(parcel, this.A01);
        parcel.writeString(this.A09);
    }
}
