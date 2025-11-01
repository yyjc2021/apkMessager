package com.facebook.messaging.notify.replyreminder.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ECH;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MessengerE2EEUnopenedXmaReminderNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(86);
    public ThreadKey A00;
    public PushProperty A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Map A07;
    public boolean A08;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        Map map = this.A07;
        if (map != null) {
            ArrayList arrayListA11 = ECH.A11(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                MessagingNotification.A00(arrayListA11, mapA03, itA12);
            }
        }
        return mapA03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A04);
    }
}
