package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ELt;
import p000X.HR0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FRXPage implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(63);
    public int A00;
    public AdditionalActionsPage A01;
    public BlockPage A02;
    public EvidencePage A03;
    public EvidenceSearchPage A04;
    public FeedbackPage A05;
    public GroupMembersPage A06;
    public MarketplaceFeedbackPage A07;
    public String A08;

    public FRXPage(int i, String str) {
        this.A00 = i;
        this.A08 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final Object A00(FbUserSession fbUserSession, HR0 hr0) {
        FeedbackPage feedbackPage = this.A05;
        if (feedbackPage != null) {
            return hr0.DKX(fbUserSession, feedbackPage);
        }
        MarketplaceFeedbackPage marketplaceFeedbackPage = this.A07;
        if (marketplaceFeedbackPage != null) {
            return hr0.DKZ(fbUserSession, marketplaceFeedbackPage);
        }
        AdditionalActionsPage additionalActionsPage = this.A01;
        if (additionalActionsPage != null) {
            return hr0.DKU(fbUserSession, additionalActionsPage);
        }
        BlockPage blockPage = this.A02;
        if (blockPage != null) {
            return hr0.DKV(fbUserSession, blockPage);
        }
        GroupMembersPage groupMembersPage = this.A06;
        if (groupMembersPage != null) {
            return hr0.DKY(fbUserSession, groupMembersPage);
        }
        EvidencePage evidencePage = this.A03;
        if (evidencePage != null) {
            return hr0.DKW(fbUserSession, evidencePage);
        }
        EvidenceSearchPage evidenceSearchPage = this.A04;
        if (evidenceSearchPage != null) {
            return hr0.DLA(evidenceSearchPage);
        }
        throw AnonymousClass001.A0P("No valid page to visit!");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FRXPage)) {
            return false;
        }
        FRXPage fRXPage = (FRXPage) obj;
        return C24750yX.areEqual(this.A05, fRXPage.A05) && C24750yX.areEqual(this.A07, fRXPage.A07) && C24750yX.areEqual(this.A01, fRXPage.A01) && C24750yX.areEqual(this.A02, fRXPage.A02) && C24750yX.areEqual(this.A06, fRXPage.A06) && C24750yX.areEqual(this.A03, fRXPage.A03) && C24750yX.areEqual(this.A04, fRXPage.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A07, this.A01, this.A02, this.A06, this.A03, this.A04});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A08);
    }
}
