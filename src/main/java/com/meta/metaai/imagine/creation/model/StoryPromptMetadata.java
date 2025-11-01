package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class StoryPromptMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(30);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryPromptMetadata) {
                StoryPromptMetadata storyPromptMetadata = (StoryPromptMetadata) obj;
                if (!C24750yX.areEqual(this.A03, storyPromptMetadata.A03) || this.A00 != storyPromptMetadata.A00 || !C24750yX.areEqual(this.A01, storyPromptMetadata.A01) || !C24750yX.areEqual(this.A04, storyPromptMetadata.A04) || this.A05 != storyPromptMetadata.A05 || !C24750yX.areEqual(this.A02, storyPromptMetadata.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AnonymousClass001.A04(this.A01, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A03))) + C18P.A05(this.A04)) * 31, this.A05) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StoryPromptMetadata(id=");
        sbA0k.append(this.A03);
        sbA0k.append(", participantCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", attributionUserId=");
        sbA0k.append(this.A01);
        sbA0k.append(", promptSummaryText=");
        sbA0k.append(this.A04);
        sbA0k.append(", attributionUserIsVerified=");
        sbA0k.append(this.A05);
        sbA0k.append(", attributionUserProfilePicUri=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A02);
    }
}
