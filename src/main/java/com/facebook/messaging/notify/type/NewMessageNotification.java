package com.facebook.messaging.notify.type;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.push.constants.PushProperty;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1074452w;
import p000X.C1074652y;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1Y5;
import p000X.C4MI;
import p000X.C51T;
import p000X.EnumC110885Ia;
import p000X.EnumC83273tb;
import p000X.EnumC89274Ei;
import p000X.InterfaceC163677kq;
import p000X.InterfaceC164737mg;

/* loaded from: classes4.dex */
public final class NewMessageNotification extends MessagingNotification implements InterfaceC164737mg, InterfaceC163677kq {
    public MessengerAccountType A00;
    public ThreadSummary A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Map A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final int A0H;
    public final Message A0I;
    public final C4MI A0J;
    public final EnumC89274Ei A0K;
    public final ServerMessageAlertFlags A0L;
    public final String A0M;
    public final boolean A0N;
    public static final int[] A0P = {10072, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS};
    public static final C1074652y A0O = new C1074652y((C1074452w) C1Y5.A00("com_facebook_messaging_notify_plugins_interfaces_notificationbuilder_NewMessageNotificationBuilderSpec", "All", new Object[0]));
    public static final Parcelable.Creator CREATOR = new C186178pZ(57);

    public NewMessageNotification(Parcel parcel) {
        super(parcel);
        this.A08 = AnonymousClass001.A0w();
        Parcelable parcelableA07 = C18O.A07(parcel, Message.class);
        Preconditions.checkNotNull(parcelableA07);
        this.A0I = (Message) parcelableA07;
        Serializable serializable = parcel.readSerializable();
        Preconditions.checkNotNull(serializable);
        this.A0K = (EnumC89274Ei) serializable;
        Parcelable parcelableA072 = C18O.A07(parcel, ServerMessageAlertFlags.class);
        Preconditions.checkNotNull(parcelableA072);
        this.A0L = (ServerMessageAlertFlags) parcelableA072;
        this.A0J = null;
        this.A0N = C51T.A0L(parcel);
        this.A0D = C51T.A0L(parcel);
        this.A0F = C51T.A0L(parcel);
        this.A0H = parcel.readInt();
        this.A0M = parcel.readString();
        this.A07 = parcel.readString();
        this.A06 = parcel.readString();
        this.A05 = parcel.readString();
        this.A04 = parcel.readString();
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public C4MI A02() {
        return this.A0J;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        mapA03.putAll(this.A08);
        return mapA03;
    }

    public ThreadKey A04() {
        Message message = this.A0I;
        if (message == null) {
            return null;
        }
        return message.A0V;
    }

    public String A05() {
        Message message = this.A0I;
        if (message == null) {
            return null;
        }
        return message.A1f;
    }

    public boolean A06() {
        EnumC110885Ia enumC110885Ia;
        PushProperty pushProperty = super.A03;
        if (pushProperty != null && (enumC110885Ia = pushProperty.A04) != EnumC110885Ia.A0D && enumC110885Ia != EnumC110885Ia.A0M) {
            return true;
        }
        ServerMessageAlertFlags serverMessageAlertFlags = this.A0L;
        return serverMessageAlertFlags != null && serverMessageAlertFlags.A03;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean A9P() {
        return this.A0N;
    }

    @Override // p000X.InterfaceC164737mg
    public Message Az3() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC163677kq
    public Long B9d() {
        return this.A02;
    }

    @Override // p000X.InterfaceC164737mg
    public String BI1() {
        return this.A07;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BVZ() {
        return this.A09;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BZ9() {
        ThreadKey threadKey = this.A0I.A0V;
        return threadKey != null && ThreadKey.A0q(threadKey) && threadKey.A02 == 389917088531093L;
    }

    @Override // p000X.InterfaceC164737mg
    public boolean BZC() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC163677kq
    public boolean Bbi() {
        return this.A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NewMessageNotification newMessageNotification = (NewMessageNotification) obj;
        if (this.A0N == newMessageNotification.A0N && this.A0D == newMessageNotification.A0D && this.A0F == newMessageNotification.A0F && this.A0H == newMessageNotification.A0H && Objects.equal(this.A0M, newMessageNotification.A0M) && this.A0I.equals(newMessageNotification.A0I) && this.A0K == newMessageNotification.A0K && Objects.equal(this.A07, newMessageNotification.A07) && Objects.equal(this.A0J, newMessageNotification.A0J) && Objects.equal(this.A06, newMessageNotification.A06) && Objects.equal(this.A05, newMessageNotification.A05) && Objects.equal(this.A04, newMessageNotification.A04)) {
            return this.A0L.equals(newMessageNotification.A0L);
        }
        return false;
    }

    public int hashCode() {
        int iA03 = (((((((((((AnonymousClass002.A03(this.A0L, (((AnonymousClass002.A03(this.A0K, C18N.A06(this.A0I)) + AnonymousClass001.A03(this.A0J)) * 31) + (this.A0N ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31) + this.A0H) * 31) + C18P.A06(this.A0M)) * 31) + C18P.A06(this.A07)) * 31) + C18P.A06(this.A06)) * 31) + C18P.A06(this.A05)) * 31;
        String str = this.A04;
        return ((iA03 + (str != null ? str.hashCode() : 0)) * 31) + (this.A0F ? 1 : 0);
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.checkState(AnonymousClass001.A1T(this.A0J));
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A0I, i);
        parcel.writeSerializable(this.A0K);
        parcel.writeParcelable(this.A0L, i);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0H);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewMessageNotification(MessengerAccountType messengerAccountType, Message message, ThreadSummary threadSummary, C4MI c4mi, EnumC89274Ei enumC89274Ei, ServerMessageAlertFlags serverMessageAlertFlags, PushProperty pushProperty, Long l, String str, String str2, String str3, String str4, Map map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        EnumC83273tb enumC83273tb;
        String strA0z;
        if (z2) {
            enumC83273tb = EnumC83273tb.A1n;
        } else {
            enumC83273tb = EnumC83273tb.A3T;
        }
        super(enumC83273tb, pushProperty);
        this.A08 = AnonymousClass001.A0w();
        this.A0I = message;
        this.A0K = enumC89274Ei;
        this.A0J = c4mi;
        this.A0N = z;
        this.A0L = serverMessageAlertFlags;
        this.A0D = z2;
        this.A0F = z3;
        ThreadKey threadKey = message.A0V;
        this.A0H = A0O.A00(threadKey);
        if (threadKey != null) {
            strA0z = threadKey.A0z();
        } else {
            strA0z = null;
        }
        this.A0M = strA0z;
        this.A07 = str;
        this.A01 = threadSummary;
        this.A0G = z4;
        this.A0C = z5;
        this.A06 = str2;
        this.A04 = str4;
        this.A09 = z6;
        this.A00 = messengerAccountType;
        this.A05 = str3;
        this.A0A = z7;
        this.A03 = l;
        this.A08 = map;
    }
}
