package com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.responsiveness;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AbstractC123145qx;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class MarketplaceBuyerResponsivenessMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A02;
    public static final Parcelable.Creator CREATOR = new C61592qo(89);
    public double A00;
    public int A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(MarketplaceBuyerResponsivenessMetadata.class, null);
    }

    public MarketplaceBuyerResponsivenessMetadata(int i, double d) {
        this.A00 = d;
        this.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MarketplaceBuyerResponsivenessMetadata) {
                MarketplaceBuyerResponsivenessMetadata marketplaceBuyerResponsivenessMetadata = (MarketplaceBuyerResponsivenessMetadata) obj;
                if (Double.compare(this.A00, marketplaceBuyerResponsivenessMetadata.A00) != 0 || this.A01 != marketplaceBuyerResponsivenessMetadata.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC123145qx.A00(this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeDouble(this.A00);
        parcel.writeInt(this.A01);
    }
}
