package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECE;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class LiveLocationSession implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(5);
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public LiveLocationSession(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, boolean z) {
        this.A03 = str;
        this.A04 = str2;
        this.A01 = j;
        C2N6.A07(str3, ECE.A00(167));
        this.A05 = str3;
        this.A06 = str4;
        this.A0A = z;
        this.A07 = str5;
        C2N6.A07(str6, "sessionId");
        this.A08 = str6;
        this.A02 = j2;
        this.A00 = i;
        C2N6.A07(str7, "userAliasId");
        this.A09 = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveLocationSession) {
                LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
                if (!C24750yX.areEqual(this.A03, liveLocationSession.A03) || !C24750yX.areEqual(this.A04, liveLocationSession.A04) || this.A01 != liveLocationSession.A01 || !C24750yX.areEqual(this.A05, liveLocationSession.A05) || !C24750yX.areEqual(this.A06, liveLocationSession.A06) || this.A0A != liveLocationSession.A0A || !C24750yX.areEqual(this.A07, liveLocationSession.A07) || !C24750yX.areEqual(this.A08, liveLocationSession.A08) || this.A02 != liveLocationSession.A02 || this.A00 != liveLocationSession.A00 || !C24750yX.areEqual(this.A09, liveLocationSession.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, (C2N6.A01(C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A01(C2N6.A04(this.A04, C2N6.A03(this.A03)), this.A01))), this.A0A))), this.A02) * 31) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveLocationSession{encryptedLocationString=");
        sbA0k.append(this.A03);
        sbA0k.append(", encryptionKey=");
        sbA0k.append(this.A04);
        sbA0k.append(", expirationTimeMillis=");
        sbA0k.append(this.A01);
        sbA0k.append(", groupishId=");
        sbA0k.append(this.A05);
        sbA0k.append(ECE.A00(1));
        sbA0k.append(this.A06);
        sbA0k.append(", optimisticSessionId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", serverThreadKey=");
        sbA0k.append(this.A07);
        sbA0k.append(", sessionId=");
        sbA0k.append(this.A08);
        sbA0k.append(", startTimeMillis=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(71));
        sbA0k.append(this.A00);
        sbA0k.append(", userAliasId=");
        sbA0k.append(this.A09);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A09);
    }
}
