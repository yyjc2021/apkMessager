package com.facebook.messaging.aibot.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MessengerRichResponseNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(40);
    public ThreadKey A00;
    public PushProperty A01;
    public String A02;
    public String A03;
    public Map A04;
    public boolean A05;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        mapA03.putAll(this.A04);
        return mapA03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        Map map = this.A04;
        parcel.writeInt(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            parcel.writeString(AnonymousClass001.A0j(entry));
            parcel.writeString(AnonymousClass001.A0i(entry));
        }
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
