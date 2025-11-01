package com.facebook.messaging.business.montageads.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECF;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SingleMontageAd implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(92);
    public int A00;
    public Uri A01;
    public Uri A02;
    public Uri A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public SingleMontageAd(Uri uri, Uri uri2, Uri uri3, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, boolean z, boolean z2, boolean z3) {
        this.A07 = str;
        C2N6.A07(str2, "clientToken");
        this.A08 = str2;
        this.A09 = str3;
        this.A0E = z;
        this.A01 = uri;
        ECF.A1W(str4);
        this.A0A = str4;
        this.A00 = i;
        this.A0F = z2;
        this.A0G = z3;
        C2N6.A07(immutableList, "mediaInfos");
        this.A04 = immutableList;
        C2N6.A07(str5, "pageId");
        this.A0B = str5;
        this.A02 = uri2;
        C2N6.A07(immutableList2, "productTypes");
        this.A05 = immutableList2;
        C2N6.A07(str6, "profilePictureUrl");
        this.A0C = str6;
        C2N6.A07(immutableList3, "quickReplies");
        this.A06 = immutableList3;
        this.A03 = uri3;
        ECF.A1Y(str7);
        this.A0D = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SingleMontageAd) {
                SingleMontageAd singleMontageAd = (SingleMontageAd) obj;
                if (!C24750yX.areEqual(this.A07, singleMontageAd.A07) || !C24750yX.areEqual(this.A08, singleMontageAd.A08) || !C24750yX.areEqual(this.A09, singleMontageAd.A09) || this.A0E != singleMontageAd.A0E || !C24750yX.areEqual(this.A01, singleMontageAd.A01) || !C24750yX.areEqual(this.A0A, singleMontageAd.A0A) || this.A00 != singleMontageAd.A00 || this.A0F != singleMontageAd.A0F || this.A0G != singleMontageAd.A0G || !C24750yX.areEqual(this.A04, singleMontageAd.A04) || !C24750yX.areEqual(this.A0B, singleMontageAd.A0B) || !C24750yX.areEqual(this.A02, singleMontageAd.A02) || !C24750yX.areEqual(this.A05, singleMontageAd.A05) || !C24750yX.areEqual(this.A0C, singleMontageAd.A0C) || !C24750yX.areEqual(this.A06, singleMontageAd.A06) || !C24750yX.areEqual(this.A03, singleMontageAd.A03) || !C24750yX.areEqual(this.A0D, singleMontageAd.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0D, C2N6.A04(this.A03, C2N6.A04(this.A06, C2N6.A04(this.A0C, C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A0B, C2N6.A04(this.A04, C2N6.A02(C2N6.A02((C2N6.A04(this.A0A, C2N6.A04(this.A01, C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A03(this.A07))), this.A0E))) * 31) + this.A00, this.A0F), this.A0G)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A04);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((MontageAdsMediaInfo) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A0B);
        C18P.A0w(parcel, this.A02, i);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeString(this.A0C);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A06);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C18P.A0w(parcel, this.A03, i);
        parcel.writeString(this.A0D);
    }
}
