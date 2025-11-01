package com.facebook.messaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.util.HashMap;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C24750yX;
import p000X.C51T;
import p000X.EIV;
import p000X.EnumC32484FMc;

/* loaded from: classes7.dex */
public final class MessengerMessageReminderNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(73);
    public ThreadKey A00;
    public EnumC32484FMc A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        mapA03.put("extra_survey_shown", String.valueOf(this.A06));
        mapA03.put("extra_rr_sender_id", this.A04);
        String str = this.A02;
        if (str != null) {
            mapA03.put("extra_data", str);
        }
        return mapA03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessengerMessageReminderNotification)) {
            return false;
        }
        MessengerMessageReminderNotification messengerMessageReminderNotification = (MessengerMessageReminderNotification) obj;
        if (this.A07 == messengerMessageReminderNotification.A07 && C24750yX.areEqual(this.A05, messengerMessageReminderNotification.A05) && C24750yX.areEqual(this.A03, messengerMessageReminderNotification.A03) && this.A01 == messengerMessageReminderNotification.A01 && this.A06 == messengerMessageReminderNotification.A06 && C24750yX.areEqual(this.A04, messengerMessageReminderNotification.A04) && C24750yX.areEqual(this.A02, messengerMessageReminderNotification.A02)) {
            return C24750yX.areEqual(this.A00, messengerMessageReminderNotification.A00);
        }
        return false;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A04, (AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A05))) + (this.A06 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0);
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        C51T.A0F(parcel, this.A01);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
    }
}
