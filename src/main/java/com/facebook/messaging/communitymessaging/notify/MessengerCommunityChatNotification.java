package com.facebook.messaging.communitymessaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC93764aE;
import p000X.C18N;
import p000X.C18Q;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2A9;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MessengerCommunityChatNotification extends CommunityMessagingNotification {
    public static final Parcelable.Creator CREATOR = new C22441Alg(47);
    public final int A00;
    public final Message A01;
    public final C2A9 A02;
    public final ThreadKey A03;
    public final PushProperty A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerCommunityChatNotification(Message message, C2A9 c2a9, ThreadKey threadKey, PushProperty pushProperty, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        super(EnumC83273tb.A20, pushProperty);
        C18Q.A0J(1, str, str2, str3, str4);
        AbstractC93764aE.A14(threadKey, str5, str6);
        C24750yX.A0G(str7, 8);
        C24750yX.A0G(c2a9, 23);
        ((CommunityMessagingNotification) this).A01 = threadKey;
        ((CommunityMessagingNotification) this).A02 = pushProperty;
        ((CommunityMessagingNotification) this).A04 = str7;
        ((CommunityMessagingNotification) this).A03 = null;
        super.A05 = str11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = str;
        this.A0H = str2;
        this.A0F = str3;
        this.A0A = str4;
        this.A03 = threadKey;
        this.A05 = str5;
        this.A08 = str6;
        this.A0B = str7;
        this.A04 = pushProperty;
        this.A0R = z;
        this.A09 = str8;
        this.A06 = str9;
        this.A0D = str10;
        this.A0M = str11;
        this.A0P = z2;
        this.A0Q = z3;
        this.A0N = str12;
        this.A0C = str13;
        this.A0E = str14;
        this.A0O = z4;
        this.A0G = str15;
        this.A0I = z5;
        this.A02 = c2a9;
        this.A01 = message;
        this.A0J = z6;
        this.A00 = i;
        this.A0K = z7;
        this.A07 = str16;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public ThreadKey A04() {
        return this.A03;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A06() {
        return this.A05;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A07() {
        return this.A06;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A08() {
        return this.A08;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A09() {
        return this.A09;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0A() {
        return this.A0A;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0B() {
        return this.A0L;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0C() {
        return this.A0M;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0D() {
        return this.A0D;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0E() {
        return this.A0F;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0F() {
        return this.A0N;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0G() {
        return this.A0H;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public boolean A0H() {
        return this.A0P;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0A);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0B);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0M);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0I ? 1 : 0);
        C18N.A1D(parcel, this.A02);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A07);
    }
}
