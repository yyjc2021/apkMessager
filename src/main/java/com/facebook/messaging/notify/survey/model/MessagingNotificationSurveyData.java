package com.facebook.messaging.notify.survey.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EIV;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MessagingNotificationSurveyData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(89);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03 = false;
    public boolean A04 = false;

    public MessagingNotificationSurveyData(String str, String str2, String str3) {
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessagingNotificationSurveyData) {
                MessagingNotificationSurveyData messagingNotificationSurveyData = (MessagingNotificationSurveyData) obj;
                if (!C24750yX.areEqual(this.A02, messagingNotificationSurveyData.A02) || !C24750yX.areEqual(this.A00, messagingNotificationSurveyData.A00) || !C24750yX.areEqual(this.A01, messagingNotificationSurveyData.A01) || this.A03 != messagingNotificationSurveyData.A03 || this.A04 != messagingNotificationSurveyData.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A01)) * 31, this.A03), this.A04);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
