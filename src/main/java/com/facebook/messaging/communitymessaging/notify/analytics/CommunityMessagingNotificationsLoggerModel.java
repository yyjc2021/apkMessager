package com.facebook.messaging.communitymessaging.notify.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass793;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4M6;
import p000X.CNC;
import p000X.CNX;
import p000X.ECE;

/* loaded from: classes3.dex */
public final class CommunityMessagingNotificationsLoggerModel extends C0JW implements Parcelable {
    public static final AnonymousClass793 A0E = new AnonymousClass793();
    public static final Parcelable.Creator CREATOR = new C4M6(6);
    public Map A00;
    public final CNC A01;
    public final CNX A02;
    public final Integer A03;
    public final Long A04;
    public final Long A05;
    public final Long A06;
    public final Long A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;

    public CommunityMessagingNotificationsLoggerModel(CNC cnc, CNX cnx, Integer num, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        C18O.A1P(cnx, 5, cnc);
        this.A04 = l;
        this.A07 = l2;
        this.A05 = l3;
        this.A09 = str;
        this.A02 = cnx;
        this.A0D = str2;
        this.A01 = cnc;
        this.A0B = str3;
        this.A06 = l4;
        this.A08 = str4;
        this.A0C = str5;
        this.A0A = str6;
        this.A03 = num;
        this.A00 = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingNotificationsLoggerModel) {
                CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) obj;
                if (!C24750yX.areEqual(this.A04, communityMessagingNotificationsLoggerModel.A04) || !C24750yX.areEqual(this.A07, communityMessagingNotificationsLoggerModel.A07) || !C24750yX.areEqual(this.A05, communityMessagingNotificationsLoggerModel.A05) || !C24750yX.areEqual(this.A09, communityMessagingNotificationsLoggerModel.A09) || this.A02 != communityMessagingNotificationsLoggerModel.A02 || !C24750yX.areEqual(this.A0D, communityMessagingNotificationsLoggerModel.A0D) || this.A01 != communityMessagingNotificationsLoggerModel.A01 || !C24750yX.areEqual(this.A0B, communityMessagingNotificationsLoggerModel.A0B) || !C24750yX.areEqual(this.A06, communityMessagingNotificationsLoggerModel.A06) || !C24750yX.areEqual(this.A08, communityMessagingNotificationsLoggerModel.A08) || !C24750yX.areEqual(this.A0C, communityMessagingNotificationsLoggerModel.A0C) || !C24750yX.areEqual(this.A0A, communityMessagingNotificationsLoggerModel.A0A) || !C24750yX.areEqual(this.A03, communityMessagingNotificationsLoggerModel.A03) || !C24750yX.areEqual(this.A00, communityMessagingNotificationsLoggerModel.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((((((((((((((((((((((((AnonymousClass001.A00(this.A04) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A09)) * 31) + this.A02.hashCode()) * 31) + C18P.A05(this.A0D)) * 31) + this.A01.hashCode()) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A03)) * 31;
        Map map = this.A00;
        return iA00 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityMessagingNotificationsLoggerModel(communityId=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC22351AkC.A00(93));
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC22351AkC.A00(18));
        sbA0k.append(this.A05);
        sbA0k.append(", event=");
        sbA0k.append(this.A09);
        sbA0k.append(AbstractC36434HSp.A00(29));
        sbA0k.append(this.A02);
        sbA0k.append(AnonymousClass000.A00(88));
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC93724aA.A00(52));
        sbA0k.append(this.A01);
        sbA0k.append(", notificationType=");
        sbA0k.append(this.A0B);
        sbA0k.append(", senderId=");
        sbA0k.append(this.A06);
        sbA0k.append(", communityNotifId=");
        sbA0k.append(this.A08);
        sbA0k.append(", pushNotifId=");
        sbA0k.append(this.A0C);
        sbA0k.append(ECE.A00(1));
        sbA0k.append(this.A0A);
        sbA0k.append(", joinBehavior=");
        sbA0k.append(this.A03);
        sbA0k.append(", extra=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0z(parcel, this.A04);
        C18P.A0z(parcel, this.A07);
        C18P.A0z(parcel, this.A05);
        parcel.writeString(this.A09);
        C18N.A1D(parcel, this.A02);
        parcel.writeString(this.A0D);
        C18N.A1D(parcel, this.A01);
        parcel.writeString(this.A0B);
        C18P.A0z(parcel, this.A06);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0A);
        C18P.A0y(parcel, this.A03);
        Map map = this.A00;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            parcel.writeString(AnonymousClass001.A0j(entry));
            parcel.writeString((String) entry.getValue());
        }
    }

    public CommunityMessagingNotificationsLoggerModel() {
        this(CNC.TAP, CNX.MESSENGER, null, null, null, null, null, null, "notification", null, null, null, null, null);
    }
}
