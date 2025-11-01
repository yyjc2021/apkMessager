package com.facebook.messaging.communitymessaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerCommunityChatMentionsAndRepliesNotification extends CommunityMessagingNotification {
    public static final Parcelable.Creator CREATOR = new C22441Alg(46);
    public final int A00;
    public final ThreadKey A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final PushProperty A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerCommunityChatMentionsAndRepliesNotification(ThreadKey threadKey, PushProperty pushProperty, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(EnumC83273tb.A28, pushProperty);
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A1V(str2, str3, str4, threadKey, str5);
        AbstractC22360AkL.A1Q(str6, str7);
        ((CommunityMessagingNotification) this).A01 = threadKey;
        ((CommunityMessagingNotification) this).A02 = pushProperty;
        ((CommunityMessagingNotification) this).A04 = str7;
        ((CommunityMessagingNotification) this).A03 = null;
        super.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = str;
        this.A0C = str2;
        this.A0A = str3;
        this.A06 = str4;
        this.A01 = threadKey;
        this.A02 = str5;
        this.A04 = str6;
        this.A07 = str7;
        this.A0F = pushProperty;
        this.A0H = z;
        this.A05 = str8;
        this.A03 = str9;
        this.A09 = str10;
        this.A0E = z2;
        this.A0G = z3;
        this.A0B = str11;
        this.A0D = z4;
        this.A00 = i;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A0F, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
