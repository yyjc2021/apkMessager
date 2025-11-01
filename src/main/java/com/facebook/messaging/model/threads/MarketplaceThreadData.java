package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MarketplaceThreadData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(40);
    public MarketplaceThreadUserData A00;
    public MarketplaceThreadUserData A01;
    public ProfileSellingInvoice A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MarketplaceThreadData) {
                MarketplaceThreadData marketplaceThreadData = (MarketplaceThreadData) obj;
                if (!C24750yX.areEqual(this.A02, marketplaceThreadData.A02) || !C24750yX.areEqual(this.A00, marketplaceThreadData.A00) || this.A06 != marketplaceThreadData.A06 || !C24750yX.areEqual(this.A04, marketplaceThreadData.A04) || !C24750yX.areEqual(this.A05, marketplaceThreadData.A05) || this.A07 != marketplaceThreadData.A07 || this.A08 != marketplaceThreadData.A08 || this.A09 != marketplaceThreadData.A09 || this.A0A != marketplaceThreadData.A0A || this.A0B != marketplaceThreadData.A0B || this.A0C != marketplaceThreadData.A0C || this.A0D != marketplaceThreadData.A0D || !C24750yX.areEqual(this.A01, marketplaceThreadData.A01) || !C24750yX.areEqual(this.A03, marketplaceThreadData.A03) || this.A0E != marketplaceThreadData.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A00, C2N6.A03(this.A02)), this.A06))), this.A07), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D))), this.A0E);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A06 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        C18P.A0w(parcel, this.A01, i);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((MarketplaceThreadLabel) c4ggA16.next(), i);
            }
        }
        parcel.writeInt(this.A0E ? 1 : 0);
    }
}
