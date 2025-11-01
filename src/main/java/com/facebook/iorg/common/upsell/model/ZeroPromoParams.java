package com.facebook.iorg.common.upsell.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.AbstractC50865Og0;
import p000X.AbstractC57475So8;
import p000X.AnonymousClass001;
import p000X.C0RG;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class ZeroPromoParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(7);
    public String A01 = "";
    public String A02 = "";
    public Integer A00 = C0RG.A00;

    public ZeroPromoParams() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ZeroPromoParams{mEncodedPhone='");
        sbA0k.append(this.A01);
        sbA0k.append('\'');
        sbA0k.append(", mPromoId='");
        sbA0k.append(this.A02);
        sbA0k.append('\'');
        sbA0k.append(", mLocation=");
        Integer num = this.A00;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "INTERSTITIAL" : StrictModeDI.empty);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(AbstractC57475So8.A00(this.A00));
    }
}
