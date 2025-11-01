package com.facebook.payments.p2m.invoicecreation.config.shared;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class P2mPaymentConfig implements Parcelable, P2pPaymentCustomConfig {
    public static final Parcelable.Creator CREATOR = new C48759NRt(28);
    public ImmutableList A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2mPaymentConfig) {
                P2mPaymentConfig p2mPaymentConfig = (P2mPaymentConfig) obj;
                if (this.A02 != p2mPaymentConfig.A02 || this.A03 != p2mPaymentConfig.A03 || this.A04 != p2mPaymentConfig.A04 || !C24750yX.areEqual(this.A01, p2mPaymentConfig.A01) || !C24750yX.areEqual(this.A00, p2mPaymentConfig.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A05(this.A02), this.A03), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA16 = ECK.A16(parcel, immutableList);
        while (c4ggA16.hasNext()) {
            C18O.A0z(parcel, c4ggA16);
        }
    }
}
