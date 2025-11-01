package com.facebook.zero.protocol.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import p000X.C186168pY;

/* loaded from: classes4.dex */
public final class FetchZeroTokenRequestParams extends ZeroRequestBaseParams {
    public static final Parcelable.Creator CREATOR = new C186168pY(38);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams
    public String A01() {
        return "fetchZeroTokenRequestParams";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroTokenRequestParams)) {
            return false;
        }
        FetchZeroTokenRequestParams fetchZeroTokenRequestParams = (FetchZeroTokenRequestParams) obj;
        return Objects.equal(super.A00, ((ZeroRequestBaseParams) fetchZeroTokenRequestParams).A00) && Objects.equal(super.A01, ((ZeroRequestBaseParams) fetchZeroTokenRequestParams).A01) && this.A04 == fetchZeroTokenRequestParams.A04 && this.A03 == fetchZeroTokenRequestParams.A03 && Objects.equal(this.A01, fetchZeroTokenRequestParams.A01) && Objects.equal(this.A02, fetchZeroTokenRequestParams.A02) && Objects.equal(this.A00, fetchZeroTokenRequestParams.A00);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(FetchZeroTokenRequestParams.class);
        stringHelper.add("carrierAndSimMccMnc", super.A00);
        stringHelper.add("networkType", super.A01);
        stringHelper.add("isDialtoneEnabled", String.valueOf(this.A04));
        stringHelper.add("fetchBackupRewriteRules", String.valueOf(this.A03));
        stringHelper.add("tokenRequestReason", this.A02);
        stringHelper.add("eligibilityHash", this.A00);
        return stringHelper.toString();
    }

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A03 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }
}
