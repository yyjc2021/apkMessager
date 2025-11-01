package com.facebook.messaging.communitymessaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC22363AkO;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerCommunityTrendingNotification extends CommunityMessagingNotification {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(52);
    public final ThreadKey A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final PushProperty A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerCommunityTrendingNotification(ThreadKey threadKey, PushProperty pushProperty, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, boolean z2, boolean z3) {
        super(EnumC83273tb.A2P, pushProperty);
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A0u(2, str2, str4, threadKey, str5);
        C24750yX.A0G(str6, 7);
        ((CommunityMessagingNotification) this).A01 = threadKey;
        ((CommunityMessagingNotification) this).A02 = pushProperty;
        ((CommunityMessagingNotification) this).A04 = str7;
        ((CommunityMessagingNotification) this).A03 = num;
        super.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = str;
        this.A0E = str2;
        this.A0C = str3;
        this.A09 = str4;
        this.A00 = threadKey;
        this.A02 = str5;
        this.A03 = str6;
        this.A04 = str7;
        this.A05 = pushProperty;
        this.A0H = z;
        this.A08 = str8;
        this.A07 = str9;
        this.A0B = str10;
        this.A06 = num;
        this.A01 = num2;
        this.A0F = z2;
        this.A0G = z3;
        this.A0D = str11;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public ThreadKey A04() {
        return this.A00;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public Integer A05() {
        return this.A06;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A06() {
        return this.A02;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A07() {
        return this.A07;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A08() {
        return this.A03;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A09() {
        return this.A08;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0A() {
        return this.A09;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0B() {
        return this.A0A;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0D() {
        return this.A0B;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0E() {
        return this.A0C;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0F() {
        return this.A0D;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public String A0G() {
        return this.A0E;
    }

    @Override // com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification
    public boolean A0H() {
        return this.A0F;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A05, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0B);
        C18P.A0y(parcel, this.A06);
        C18P.A0y(parcel, this.A01);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeString(this.A0D);
    }
}
