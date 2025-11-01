package com.facebook.payments.p2p.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable;
import com.facebook.payments.p2p.model.P2pPromotionScreenInfoParcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import p000X.ECK;

/* loaded from: classes9.dex */
public final class GeneralP2pPaymentCustomConfig implements Parcelable, P2pPaymentCustomConfig {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(32);
    public Country A00;
    public CurrencyAmount A01;
    public CurrencyAmount A02;
    public MarketplaceTransactionDisclaimerScreenDataParcelable A03;
    public P2pPromotionScreenInfoParcelable A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GeneralP2pPaymentCustomConfig) {
                GeneralP2pPaymentCustomConfig generalP2pPaymentCustomConfig = (GeneralP2pPaymentCustomConfig) obj;
                if (!C24750yX.areEqual(this.A00, generalP2pPaymentCustomConfig.A00) || !C24750yX.areEqual(this.A07, generalP2pPaymentCustomConfig.A07) || !C24750yX.areEqual(this.A08, generalP2pPaymentCustomConfig.A08) || !C24750yX.areEqual(this.A05, generalP2pPaymentCustomConfig.A05) || !C24750yX.areEqual(this.A01, generalP2pPaymentCustomConfig.A01) || !C24750yX.areEqual(this.A02, generalP2pPaymentCustomConfig.A02) || !C24750yX.areEqual(this.A03, generalP2pPaymentCustomConfig.A03) || !C24750yX.areEqual(this.A04, generalP2pPaymentCustomConfig.A04) || !C24750yX.areEqual(this.A06, generalP2pPaymentCustomConfig.A06) || this.A09 != generalP2pPaymentCustomConfig.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A00))))))))), this.A09);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        ImmutableList immutableList2 = this.A06;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        parcel.writeInt(this.A09 ? 1 : 0);
    }
}
