package com.facebook.messaging.rtc.groupcall.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class GroupCallUpdateNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EGL.A00(56);
    public ThreadKey A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        mapA03.put("client_notif_type", AbstractC10760Rg.A0b(super.A02.stringValue, AbstractC93754aD.A0t(this.A05), '_'));
        return mapA03;
    }

    public final String A04(boolean z) {
        String str;
        if (!z && (str = this.A03) != null && str.length() != 0) {
            return str;
        }
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            return AbstractC165617oR.A0j(threadKey).toString();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
    }
}
