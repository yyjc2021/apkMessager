package com.facebook.messaging.publicchats.memberlist.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;

/* loaded from: classes6.dex */
public final class Member implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(30);
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Member) {
                Member member = (Member) obj;
                if (this.A00 != member.A00 || !C24750yX.areEqual(this.A02, member.A02) || this.A08 != member.A08 || this.A09 != member.A09 || !C24750yX.areEqual(this.A03, member.A03) || !C24750yX.areEqual(this.A04, member.A04) || !C24750yX.areEqual(this.A05, member.A05) || this.A01 != member.A01 || !C24750yX.areEqual(this.A06, member.A06) || !C24750yX.areEqual(this.A07, member.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A01(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C18O.A00(this.A00) + 31), this.A08), this.A09)))), this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Member{contactId=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(59));
        sbA0k.append(this.A02);
        sbA0k.append(", isAdmin=");
        sbA0k.append(this.A08);
        sbA0k.append(", isBlocked=");
        sbA0k.append(this.A09);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(", nickname=");
        sbA0k.append(this.A04);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", profilePictureUrlExpirationTimestampMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", profilePictureUrlFallback=");
        sbA0k.append(this.A06);
        sbA0k.append(", subtitle=");
        return AbstractC165647oU.A0b(this.A07, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
    }
}
