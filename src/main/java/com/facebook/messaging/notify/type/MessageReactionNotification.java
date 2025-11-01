package com.facebook.messaging.notify.type;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.messages.Message;
import p000X.C4MI;
import p000X.EIV;
import p000X.EnumC89274Ei;
import p000X.InterfaceC163677kq;
import p000X.InterfaceC164737mg;

/* loaded from: classes4.dex */
public final class MessageReactionNotification extends MessagingNotification implements InterfaceC164737mg, InterfaceC163677kq {
    public static final Parcelable.Creator CREATOR = new EIV(90);
    public FbUserSession A00;
    public MessengerAccountType A01;
    public Message A02;
    public C4MI A03;
    public EnumC89274Ei A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public C4MI A02() {
        return this.A03;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean A9P() {
        return false;
    }

    @Override // p000X.InterfaceC164737mg
    public Message Az3() {
        return this.A02;
    }

    @Override // p000X.InterfaceC163677kq
    public Long B9d() {
        return 1L;
    }

    @Override // p000X.InterfaceC164737mg
    public String BI1() {
        return this.A08;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BVZ() {
        return this.A08 != null;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BZ9() {
        return false;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BZC() {
        return false;
    }

    @Override // p000X.InterfaceC163677kq
    public boolean Bbi() {
        return this.A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        parcel.writeParcelable(this.A01, i);
    }
}
