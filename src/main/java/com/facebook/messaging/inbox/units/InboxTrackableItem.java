package com.facebook.messaging.inbox.units;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29I;
import p000X.C29L;
import p000X.C51T;
import p000X.C61592qo;
import p000X.InterfaceC88884Cl;

/* loaded from: classes2.dex */
public final class InboxTrackableItem implements Parcelable, InterfaceC88884Cl {
    public static final Parcelable.Creator CREATOR = new C61592qo(24);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final long A04;
    public final Bundle A05;
    public final C29L A06;
    public final InboxLoggingExtra A07;
    public final ImmutableMap A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;

    public InboxTrackableItem(Parcel parcel) {
        this.A02 = -1;
        this.A03 = -1;
        this.A01 = -1;
        this.A00 = -1;
        this.A04 = parcel.readLong();
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A0B = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A0A = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A0D = string3;
        C29L c29l = (C29L) parcel.readSerializable();
        if (c29l == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A06 = c29l;
        this.A0C = parcel.readString();
        this.A09 = parcel.readString();
        this.A08 = C51T.A04(parcel);
        this.A05 = parcel.readBundle(InboxTrackableItem.class.getClassLoader());
        this.A0E = C51T.A0L(parcel);
        this.A02 = parcel.readInt();
        this.A03 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A00 = parcel.readInt();
        this.A07 = (InboxLoggingExtra) C18O.A07(parcel, InboxLoggingExtra.class);
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A04);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeSerializable(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A09);
        parcel.writeMap(this.A08);
        parcel.writeBundle(this.A05);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A07, i);
    }

    public InboxTrackableItem(C29I c29i) {
        this.A02 = -1;
        this.A03 = -1;
        this.A01 = -1;
        this.A00 = -1;
        Long l = c29i.A05;
        if (l != null) {
            this.A04 = l.longValue();
            String str = c29i.A08;
            if (str != null) {
                this.A0B = str;
                String str2 = c29i.A07;
                if (str2 != null) {
                    this.A0A = str2;
                    String str3 = c29i.A0A;
                    if (str3 != null) {
                        this.A0D = str3;
                        C29L c29l = c29i.A01;
                        if (c29l != null) {
                            this.A06 = c29l;
                            this.A0C = c29i.A09;
                            this.A09 = c29i.A06;
                            ImmutableMap immutableMap = c29i.A03;
                            if (immutableMap == null) {
                                immutableMap = RegularImmutableMap.A03;
                                C24750yX.A0C(immutableMap);
                            }
                            this.A08 = immutableMap;
                            this.A05 = c29i.A00;
                            Boolean bool = c29i.A04;
                            if (bool != null) {
                                this.A0E = bool.booleanValue();
                                this.A07 = c29i.A02;
                                return;
                            }
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
