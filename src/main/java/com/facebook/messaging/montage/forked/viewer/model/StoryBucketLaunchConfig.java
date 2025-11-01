package com.facebook.messaging.montage.forked.viewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECI;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class StoryBucketLaunchConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(72);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public StoryBucketLaunchConfig(Parcel parcel) {
        this.A00 = ECI.A0x(parcel, this);
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        this.A02 = parcel.readString();
        this.A05 = ECI.A1X(parcel);
        this.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A04 = C18P.A0j(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryBucketLaunchConfig) {
                StoryBucketLaunchConfig storyBucketLaunchConfig = (StoryBucketLaunchConfig) obj;
                if (!C24750yX.areEqual(this.A00, storyBucketLaunchConfig.A00) || !C24750yX.areEqual(this.A01, storyBucketLaunchConfig.A01) || !C24750yX.areEqual(this.A02, storyBucketLaunchConfig.A02) || this.A05 != storyBucketLaunchConfig.A05 || !C24750yX.areEqual(this.A03, storyBucketLaunchConfig.A03) || !C24750yX.areEqual(this.A04, storyBucketLaunchConfig.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A05)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StoryBucketLaunchConfig{bucketId=");
        sbA0k.append(this.A00);
        sbA0k.append(", initialStoryId=");
        sbA0k.append(this.A01);
        sbA0k.append(", launchSource=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldOpenToLastPostedThread=");
        sbA0k.append(this.A05);
        sbA0k.append(", targetMentionId=");
        sbA0k.append(this.A03);
        sbA0k.append(", viewerSessionId=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public StoryBucketLaunchConfig(String str) {
        this.A00 = str;
        this.A01 = null;
        this.A02 = "";
        this.A05 = false;
        this.A03 = null;
        this.A04 = null;
        if (str.length() == 0) {
            throw C18N.A0k();
        }
    }
}
