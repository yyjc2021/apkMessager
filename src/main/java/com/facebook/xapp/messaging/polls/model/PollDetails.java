package com.facebook.xapp.messaging.polls.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class PollDetails implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(49);
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public Long A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    public PollDetails(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Long l, String str, String str2, int i, int i2, long j, long j2, boolean z, boolean z2) {
        this.A0A = z;
        this.A0B = z2;
        this.A02 = j;
        C2N6.A07(str, "optionText");
        this.A08 = str;
        this.A07 = l;
        this.A09 = str2;
        this.A03 = j2;
        this.A00 = i;
        this.A01 = i2;
        C2N6.A07(immutableList, "voterIds");
        this.A04 = immutableList;
        C2N6.A07(immutableList2, "voterNames");
        this.A05 = immutableList2;
        C2N6.A07(immutableList3, "voterUris");
        this.A06 = immutableList3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollDetails) {
                PollDetails pollDetails = (PollDetails) obj;
                if (this.A0A != pollDetails.A0A || this.A0B != pollDetails.A0B || this.A02 != pollDetails.A02 || !C24750yX.areEqual(this.A08, pollDetails.A08) || !C24750yX.areEqual(this.A07, pollDetails.A07) || !C24750yX.areEqual(this.A09, pollDetails.A09) || this.A03 != pollDetails.A03 || this.A00 != pollDetails.A00 || this.A01 != pollDetails.A01 || !C24750yX.areEqual(this.A04, pollDetails.A04) || !C24750yX.areEqual(this.A05, pollDetails.A05) || !C24750yX.areEqual(this.A06, pollDetails.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, (((C2N6.A01(C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A04(this.A08, C2N6.A01(C2N6.A02(C2N6.A05(this.A0A), this.A0B), this.A02)))), this.A03) * 31) + this.A00) * 31) + this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A08);
        C18P.A0z(parcel, this.A07);
        C18P.A10(parcel, this.A09);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A04);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A06);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((Uri) c4ggA0a3.next(), i);
        }
    }
}
