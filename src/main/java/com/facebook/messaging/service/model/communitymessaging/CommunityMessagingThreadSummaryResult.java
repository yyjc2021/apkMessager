package com.facebook.messaging.service.model.communitymessaging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class CommunityMessagingThreadSummaryResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(30);
    public Boolean A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingThreadSummaryResult) {
                CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult = (CommunityMessagingThreadSummaryResult) obj;
                if (!C24750yX.areEqual(this.A01, communityMessagingThreadSummaryResult.A01) || !C24750yX.areEqual(this.A02, communityMessagingThreadSummaryResult.A02) || !C24750yX.areEqual(this.A03, communityMessagingThreadSummaryResult.A03) || !C24750yX.areEqual(this.A00, communityMessagingThreadSummaryResult.A00) || !C24750yX.areEqual(this.A04, communityMessagingThreadSummaryResult.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityMessagingThreadSummaryResult{errorCode=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(90));
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(205));
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC22351AkC.A00(218));
        sbA0k.append(this.A00);
        sbA0k.append(", threadId=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        AbstractC93764aE.A0o(parcel, this.A00);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
