package com.facebook.messaging.notify.type;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.C24750yX;
import p000X.EIV;
import p000X.EnumC83273tb;
import p000X.InterfaceC163677kq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessageRequestNotification extends MessagingNotification implements InterfaceC163677kq {
    public static final Parcelable.Creator CREATOR = EIV.A00(91);
    public ThreadKey A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    public MessageRequestNotification(ThreadKey threadKey, PushProperty pushProperty, String str, String str2, boolean z) {
        super(EnumC83273tb.A1q, pushProperty);
        this.A06 = str;
        this.A02 = str2;
        this.A00 = threadKey;
        this.A01 = null;
        this.A04 = null;
        this.A05 = null;
        this.A03 = null;
        this.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC163677kq
    public Long B9d() {
        return 6L;
    }

    @Override // p000X.InterfaceC163677kq
    public boolean Bbi() {
        return this.A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A06);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
    }
}
