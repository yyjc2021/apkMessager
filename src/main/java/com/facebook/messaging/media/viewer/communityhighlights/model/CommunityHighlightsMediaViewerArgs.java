package com.facebook.messaging.media.viewer.communityhighlights.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes6.dex */
public final class CommunityHighlightsMediaViewerArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(4);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityHighlightsMediaViewerArgs) {
                CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs = (CommunityHighlightsMediaViewerArgs) obj;
                if (!C24750yX.areEqual(this.A04, communityHighlightsMediaViewerArgs.A04) || !C24750yX.areEqual(this.A05, communityHighlightsMediaViewerArgs.A05) || !C24750yX.areEqual(this.A01, communityHighlightsMediaViewerArgs.A01) || !C24750yX.areEqual(this.A02, communityHighlightsMediaViewerArgs.A02) || !C24750yX.areEqual(this.A00, communityHighlightsMediaViewerArgs.A00) || !C24750yX.areEqual(this.A03, communityHighlightsMediaViewerArgs.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
    }
}
