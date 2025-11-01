package com.facebook.messaging.rtc.callstatus.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import p000X.C24750yX;
import p000X.C4MI;
import p000X.EGL;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MissedCallNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = new EGL(53);
    public long A00;
    public MessengerAccountType A01;
    public ThreadKey A02;
    public C4MI A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public ArrayList A0E;
    public boolean A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissedCallNotification(MessengerAccountType messengerAccountType, ThreadKey threadKey, C4MI c4mi, PushProperty pushProperty, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ArrayList arrayList, long j, boolean z) {
        super(EnumC83273tb.A34, pushProperty);
        C24750yX.A0G(num, 14);
        this.A0D = str;
        this.A0C = str2;
        this.A07 = str3;
        this.A0B = str4;
        this.A08 = str5;
        this.A09 = str6;
        this.A06 = str7;
        this.A0A = str8;
        this.A0E = arrayList;
        this.A00 = j;
        this.A0F = z;
        this.A05 = str9;
        this.A03 = c4mi;
        this.A04 = num;
        this.A02 = threadKey;
        this.A01 = messengerAccountType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public C4MI A02() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0A);
        parcel.writeStringList(this.A0E);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A04.intValue());
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
    }
}
