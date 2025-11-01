package com.facebook.messaging.sharing.contentdiscovery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECF;
import p000X.ECK;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LifeEvent implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(69);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public Long A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;

    public LifeEvent(ImmutableList immutableList, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2) {
        this.A05 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A00 = i;
        C2N6.A07(str4, "contextLine");
        this.A08 = str4;
        this.A02 = immutableList;
        this.A09 = str5;
        C2N6.A07(str6, "displayName");
        this.A0A = str6;
        this.A03 = l;
        this.A04 = l2;
        this.A01 = i2;
        ECF.A1W(str7);
        this.A0B = str7;
        C2N6.A07(str8, "profilePicUrl");
        this.A0C = str8;
        this.A0D = str9;
        this.A0E = str10;
        C2N6.A07(str11, "userId");
        this.A0F = str11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LifeEvent) {
                LifeEvent lifeEvent = (LifeEvent) obj;
                if (!C24750yX.areEqual(this.A05, lifeEvent.A05) || !C24750yX.areEqual(this.A06, lifeEvent.A06) || !C24750yX.areEqual(this.A07, lifeEvent.A07) || this.A00 != lifeEvent.A00 || !C24750yX.areEqual(this.A08, lifeEvent.A08) || !C24750yX.areEqual(this.A02, lifeEvent.A02) || !C24750yX.areEqual(this.A09, lifeEvent.A09) || !C24750yX.areEqual(this.A0A, lifeEvent.A0A) || !C24750yX.areEqual(this.A03, lifeEvent.A03) || !C24750yX.areEqual(this.A04, lifeEvent.A04) || this.A01 != lifeEvent.A01 || !C24750yX.areEqual(this.A0B, lifeEvent.A0B) || !C24750yX.areEqual(this.A0C, lifeEvent.A0C) || !C24750yX.areEqual(this.A0D, lifeEvent.A0D) || !C24750yX.areEqual(this.A0E, lifeEvent.A0E) || !C24750yX.areEqual(this.A0F, lifeEvent.A0F)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A02, C2N6.A04(this.A08, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A03(this.A05))) * 31) + this.A00)))))) * 31) + this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A08);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeInt(C18P.A08(c4ggA16));
            }
        }
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        C18P.A0z(parcel, this.A03);
        C18P.A0z(parcel, this.A04);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        parcel.writeString(this.A0F);
    }
}
