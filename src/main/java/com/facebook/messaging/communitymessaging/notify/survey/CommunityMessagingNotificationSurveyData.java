package com.facebook.messaging.communitymessaging.notify.survey;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CommunityMessagingNotificationSurveyData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(53);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingNotificationSurveyData) {
                CommunityMessagingNotificationSurveyData communityMessagingNotificationSurveyData = (CommunityMessagingNotificationSurveyData) obj;
                if (!C24750yX.areEqual(this.A04, communityMessagingNotificationSurveyData.A04) || this.A05 != communityMessagingNotificationSurveyData.A05 || this.A06 != communityMessagingNotificationSurveyData.A06 || this.A03 != communityMessagingNotificationSurveyData.A03 || this.A01 != communityMessagingNotificationSurveyData.A01 || this.A00 != communityMessagingNotificationSurveyData.A00 || this.A02 != communityMessagingNotificationSurveyData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A03(this.A04), this.A05), this.A06) + this.A03) * 31) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02);
    }
}
