package com.facebook.zero.protocol.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.google.common.base.MoreObjects;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.C18O;

/* loaded from: classes8.dex */
public abstract class ZeroRequestBaseParams implements Parcelable {
    public final CarrierAndSimMccMnc A00;
    public final String A01;

    public ZeroRequestBaseParams(CarrierAndSimMccMnc carrierAndSimMccMnc, String str) {
        this.A00 = carrierAndSimMccMnc;
        this.A01 = str;
    }

    public static MoreObjects.ToStringHelper A00(ZeroRequestBaseParams zeroRequestBaseParams, Class cls) {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(cls);
        stringHelper.add(AbstractC93724aA.A00(1016), zeroRequestBaseParams.A00);
        stringHelper.add("networkType", zeroRequestBaseParams.A01);
        return stringHelper;
    }

    public String A01() {
        int i;
        if (this instanceof ZeroOptoutParams) {
            i = 718;
        } else if (this instanceof ZeroOptinParams) {
            i = 717;
        } else if (this instanceof FetchZeroOptinContentRequestParams) {
            i = 489;
        } else if (this instanceof FetchZeroInterstitialEligibilityParams) {
            i = 488;
        } else if (this instanceof FetchZeroInterstitialContentParams) {
            i = 487;
        } else {
            if (!(this instanceof FetchZeroIndicatorRequestParams)) {
                return "fetchZeroDualTokenRequestParams";
            }
            i = 486;
        }
        return AbstractC76793hO.A00(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }

    public ZeroRequestBaseParams(Parcel parcel) {
        this.A00 = (CarrierAndSimMccMnc) C18O.A07(parcel, CarrierAndSimMccMnc.class);
        this.A01 = parcel.readString();
    }
}
