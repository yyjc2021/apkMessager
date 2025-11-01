package com.facebook.payments.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import java.util.Currency;
import org.json.JSONObject;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93754aD;
import p000X.C2L6;
import p000X.C51T;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutCommonParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(84);
    public Parcelable A00;
    public Parcelable A01;
    public CheckoutCommonParamsCore A02;
    public C2L6 A03;
    public ImmutableSet A04;
    public ImmutableSet A05;
    public Currency A06;
    public JSONObject A07;
    public JSONObject A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0K(parcel, this.A05);
        parcel.writeSerializable(this.A06);
        parcel.writeString(AbstractC93754aD.A0s(this.A07));
        parcel.writeString(AbstractC93754aD.A0s(this.A08));
        C51T.A0K(parcel, this.A04);
        parcel.writeString(AbstractC44814L6t.A0r(this.A03));
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
    }
}
