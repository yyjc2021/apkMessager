package com.facebook.messaging.communitymessaging.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.CO8;
import p000X.ECE;
import p000X.Pj8;

/* loaded from: classes6.dex */
public final class CommunityMessagingLoggerModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(6);
    public CO8 A00;
    public Pj8 A01;
    public Map A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;

    @NeverInline
    public CommunityMessagingLoggerModel(CO8 co8, Pj8 pj8, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map map) {
        this.A03 = str;
        this.A05 = str2;
        this.A0B = str3;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A04 = str7;
        this.A02 = map;
        this.A07 = str8;
        this.A00 = co8;
        this.A01 = pj8;
        this.A06 = str9;
        this.A01 = pj8 == null ? Pj8.A0u : pj8;
        this.A00 = co8 == null ? CO8.A0n : co8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingLoggerModel) {
                CommunityMessagingLoggerModel communityMessagingLoggerModel = (CommunityMessagingLoggerModel) obj;
                if (!C24750yX.areEqual(this.A03, communityMessagingLoggerModel.A03) || !C24750yX.areEqual(this.A05, communityMessagingLoggerModel.A05) || !C24750yX.areEqual(this.A0B, communityMessagingLoggerModel.A0B) || !C24750yX.areEqual(this.A08, communityMessagingLoggerModel.A08) || !C24750yX.areEqual(this.A09, communityMessagingLoggerModel.A09) || !C24750yX.areEqual(this.A0A, communityMessagingLoggerModel.A0A) || !C24750yX.areEqual(this.A04, communityMessagingLoggerModel.A04) || !C24750yX.areEqual(this.A02, communityMessagingLoggerModel.A02) || !C24750yX.areEqual(this.A07, communityMessagingLoggerModel.A07) || this.A00 != communityMessagingLoggerModel.A00 || this.A01 != communityMessagingLoggerModel.A01 || !C24750yX.areEqual(this.A06, communityMessagingLoggerModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((C18P.A05(this.A03) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityMessagingLoggerModel(communityId=");
        sbA0k.append(this.A03);
        sbA0k.append(", groupId=");
        sbA0k.append(this.A05);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", recipientId=");
        sbA0k.append(this.A08);
        sbA0k.append(", source=");
        sbA0k.append(this.A09);
        sbA0k.append(AbstractC36434HSp.A00(29));
        sbA0k.append(this.A0A);
        sbA0k.append(", eventType=");
        sbA0k.append(this.A04);
        sbA0k.append(", extrasMap=");
        sbA0k.append(this.A02);
        sbA0k.append(", parentSurface=");
        sbA0k.append(this.A07);
        sbA0k.append(", parentSurfaceEnum=");
        sbA0k.append(this.A00);
        sbA0k.append(", entrypoint=");
        sbA0k.append(this.A01);
        sbA0k.append(ECE.A00(1));
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A04);
        Map map = this.A02;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                parcel.writeString(AnonymousClass001.A0j(entry));
                parcel.writeString(AnonymousClass001.A0i(entry));
            }
        }
        parcel.writeString(this.A07);
        CO8 co8 = this.A00;
        if (co8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, co8);
        }
        Pj8 pj8 = this.A01;
        if (pj8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, pj8);
        }
        parcel.writeString(this.A06);
    }

    public CommunityMessagingLoggerModel() {
        this(null, null, null, null, null, null, null, "messenger", null, null, null, null);
    }
}
