package com.facebook.push.constants;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.HashMap;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.EnumC110885Ia;

/* loaded from: classes4.dex */
public final class PushProperty implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(77);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final EnumC110885Ia A04;
    public final Integer A05;
    public final Integer A06;
    public final Long A07;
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
    public final String A0I;
    public final boolean A0J;

    public PushProperty(Parcel parcel) {
        Serializable serializable = parcel.readSerializable();
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.push.constants.PushSource");
        this.A04 = (EnumC110885Ia) serializable;
        this.A0C = parcel.readString();
        this.A02 = parcel.readLong();
        this.A0A = parcel.readString();
        this.A0D = parcel.readString();
        this.A0H = parcel.readString();
        this.A0G = parcel.readString();
        this.A03 = parcel.readLong();
        this.A0J = AbstractC93754aD.A1V(parcel);
        this.A08 = parcel.readString();
        this.A0E = parcel.readString();
        this.A0B = parcel.readString();
        this.A09 = parcel.readString();
        this.A0I = parcel.readString();
        this.A0F = parcel.readString();
        this.A00 = parcel.readInt();
        Class cls = Integer.TYPE;
        this.A05 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        this.A06 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        this.A01 = parcel.readLong();
        long j = parcel.readLong();
        this.A07 = j == -1 ? null : Long.valueOf(j);
    }

    public final HashMap A00() {
        String string;
        String string2;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, this.A04.toString());
        String str = this.A0D;
        if (str != null) {
            mapA0w.put("notif_type", str);
        }
        String str2 = this.A0C;
        if (str2 != null) {
            mapA0w.put("push_id", str2);
        }
        String str3 = this.A0A;
        if (str3 != null) {
            mapA0w.put("message_id", str3);
        }
        String str4 = this.A0H;
        if (str4 != null) {
            mapA0w.put("sender_id", str4);
        }
        String str5 = this.A0G;
        if (str5 != null) {
            mapA0w.put("recipient_id", str5);
        }
        String str6 = this.A08;
        if (str6 != null) {
            mapA0w.put("delivery_id", str6);
        }
        String str7 = this.A0E;
        if (str7 != null) {
            mapA0w.put("pnid", str7);
        }
        String str8 = this.A0B;
        if (str8 != null) {
            mapA0w.put("mtr_id", str8);
        }
        String str9 = this.A09;
        if (str9 != null) {
            mapA0w.put("message_type_id", str9);
        }
        String str10 = this.A0I;
        if (str10 != null) {
            mapA0w.put("unified_notif_type", str10);
        }
        String str11 = this.A0F;
        if (str11 != null) {
            mapA0w.put("push_infra_notif_id", str11);
        }
        if (str2 != null) {
            mapA0w.put("notif_id", str2);
        }
        Integer num = this.A05;
        String str12 = StrictModeDI.empty;
        if (num == null || (string = num.toString()) == null) {
            string = StrictModeDI.empty;
        }
        mapA0w.put("priority", string);
        Integer num2 = this.A06;
        if (num2 != null && (string2 = num2.toString()) != null) {
            str12 = string2;
        }
        mapA0w.put("priority_diff", str12);
        mapA0w.put("received_bytes", String.valueOf(this.A01));
        Long l = this.A07;
        if (l != null) {
            AbstractC93744aC.A1M(l, "consistent_thread_fbid", mapA0w);
        }
        return mapA0w;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PushProperty{source=");
        sbA0k.append(this.A04);
        sbA0k.append(", notifId='");
        sbA0k.append(this.A0C);
        sbA0k.append("', deliveryId='");
        sbA0k.append(this.A08);
        sbA0k.append("', receivedTime=");
        sbA0k.append(this.A02);
        sbA0k.append(", msgId='");
        sbA0k.append(this.A0A);
        sbA0k.append("', notifType='");
        sbA0k.append(this.A0D);
        sbA0k.append("', senderId='");
        sbA0k.append(this.A0H);
        sbA0k.append("',  recipientId='");
        sbA0k.append(this.A0G);
        sbA0k.append("', serverPushTime=");
        sbA0k.append(this.A03);
        sbA0k.append(", isLoggedOutPush=");
        sbA0k.append(this.A0J);
        sbA0k.append(", pnid='");
        sbA0k.append(this.A0E);
        sbA0k.append("', priorityDiff='");
        sbA0k.append(this.A06);
        return AnonymousClass001.A0e("'}", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A04);
        parcel.writeString(this.A0C);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0G);
        parcel.writeLong(this.A03);
        parcel.writeByte(this.A0J ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0F);
        parcel.writeInt(this.A00);
        parcel.writeValue(this.A05);
        parcel.writeValue(this.A06);
        parcel.writeLong(this.A01);
        parcel.writeLong(AbstractC93754aD.A09(this.A07));
    }

    public PushProperty(EnumC110885Ia enumC110885Ia) {
        this(enumC110885Ia, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
    }

    public PushProperty(EnumC110885Ia enumC110885Ia, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, long j, long j2, long j3, boolean z) {
        C24750yX.A0G(enumC110885Ia, 1);
        this.A04 = enumC110885Ia;
        this.A0C = str;
        this.A02 = j;
        this.A0A = str2;
        this.A0D = str3;
        this.A0H = str4;
        this.A0G = str5;
        this.A03 = j2;
        this.A0J = z;
        this.A08 = str6;
        this.A0E = str7;
        this.A0B = str8;
        this.A09 = str9;
        this.A0I = str10;
        this.A0F = str11;
        this.A00 = i;
        this.A05 = num;
        this.A06 = num2;
        this.A01 = j3;
        this.A07 = l;
    }
}
