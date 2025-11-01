package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class SuggestionsPromptMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(57);
    public Long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public SuggestionsPromptMetadata() {
        Long lA0Z = C18O.A0Z();
        this.A04 = null;
        this.A00 = lA0Z;
        this.A02 = null;
        this.A05 = null;
        this.A01 = null;
        this.A06 = false;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final StoryPromptMetadata A00() {
        String str;
        String str2 = this.A04;
        if (str2 == null || (str = this.A02) == null) {
            return null;
        }
        String str3 = this.A01;
        long jA0A = AbstractC93754aD.A0A(this.A00);
        boolean z = this.A06;
        String str4 = this.A03;
        StoryPromptMetadata storyPromptMetadata = new StoryPromptMetadata();
        storyPromptMetadata.A03 = str2;
        storyPromptMetadata.A00 = jA0A;
        storyPromptMetadata.A01 = str;
        storyPromptMetadata.A04 = str3;
        storyPromptMetadata.A05 = z;
        storyPromptMetadata.A02 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return storyPromptMetadata;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestionsPromptMetadata) {
                SuggestionsPromptMetadata suggestionsPromptMetadata = (SuggestionsPromptMetadata) obj;
                if (!C24750yX.areEqual(this.A04, suggestionsPromptMetadata.A04) || !C24750yX.areEqual(this.A00, suggestionsPromptMetadata.A00) || !C24750yX.areEqual(this.A02, suggestionsPromptMetadata.A02) || !C24750yX.areEqual(this.A05, suggestionsPromptMetadata.A05) || !C24750yX.areEqual(this.A01, suggestionsPromptMetadata.A01) || this.A06 != suggestionsPromptMetadata.A06 || !C24750yX.areEqual(this.A03, suggestionsPromptMetadata.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(((((((((C18P.A05(this.A04) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A01)) * 31, this.A06) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionsPromptMetadata(id=");
        sbA0k.append(this.A04);
        sbA0k.append(", participantCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", attributionUserId=");
        sbA0k.append(this.A02);
        sbA0k.append(", suggestionPromptSummary=");
        sbA0k.append(this.A05);
        sbA0k.append(", attributionPromptSummaryText=");
        sbA0k.append(this.A01);
        sbA0k.append(", attributionUserIsVerified=");
        sbA0k.append(this.A06);
        sbA0k.append(", attributionUserProfilePicUri=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
