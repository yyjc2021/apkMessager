package com.facebook.payments.p2p.service.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.p2p.model.PaymentCard;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FetchPaymentCardsResult implements Parcelable {
    public static final FetchPaymentCardsResult A02;
    public static final Parcelable.Creator CREATOR;
    public PaymentCard A00;
    public ImmutableList A01;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        FetchPaymentCardsResult fetchPaymentCardsResult = new FetchPaymentCardsResult();
        fetchPaymentCardsResult.A00 = null;
        fetchPaymentCardsResult.A01 = ImmutableList.copyOf((Collection) immutableListM410of);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = fetchPaymentCardsResult;
        CREATOR = C48759NRt.A00(67);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeList(this.A01);
    }
}
