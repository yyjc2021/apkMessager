package com.facebook.messaging.service.model.communitymessaging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27341Ct0;
import p000X.C2N6;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CommunityMessagingThreadSummary implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(29);
    public Boolean A00 = null;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public CommunityMessagingThreadSummary(C27341Ct0 c27341Ct0) {
        this.A01 = c27341Ct0.A00;
        this.A02 = c27341Ct0.A01;
        this.A03 = c27341Ct0.A02;
        this.A04 = c27341Ct0.A03;
        this.A06 = c27341Ct0.A05;
        this.A07 = c27341Ct0.A06;
        this.A05 = c27341Ct0.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingThreadSummary) {
                CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
                if (!C24750yX.areEqual(this.A01, communityMessagingThreadSummary.A01) || !C24750yX.areEqual(this.A02, communityMessagingThreadSummary.A02) || !C24750yX.areEqual(this.A03, communityMessagingThreadSummary.A03) || !C24750yX.areEqual(this.A04, communityMessagingThreadSummary.A04) || !C24750yX.areEqual(this.A00, communityMessagingThreadSummary.A00) || this.A06 != communityMessagingThreadSummary.A06 || this.A07 != communityMessagingThreadSummary.A07 || !C24750yX.areEqual(this.A05, communityMessagingThreadSummary.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))), this.A06), this.A07));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityMessagingThreadSummary{errorCode=");
        sbA0k.append(this.A01);
        sbA0k.append(", errorDescription=");
        sbA0k.append(this.A02);
        sbA0k.append(", errorDetailExtra=");
        sbA0k.append(this.A03);
        sbA0k.append(", errorSummary=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldShowBlockedUserWarning=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldShowErrorDialog=");
        sbA0k.append(this.A06);
        sbA0k.append(", status=");
        sbA0k.append(this.A07);
        sbA0k.append(", threadId=");
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        AbstractC93764aE.A0o(parcel, this.A00);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
