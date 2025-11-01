package com.facebook.zero.protocol.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import p000X.AbstractC36437HSs;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class FetchZeroIndicatorRequestParams extends ZeroRequestBaseParams {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(91);
    public String A00;

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroIndicatorRequestParams)) {
            return false;
        }
        FetchZeroIndicatorRequestParams fetchZeroIndicatorRequestParams = (FetchZeroIndicatorRequestParams) obj;
        return Objects.equal(super.A00, ((ZeroRequestBaseParams) fetchZeroIndicatorRequestParams).A00) && Objects.equal(this.A01, fetchZeroIndicatorRequestParams.A01) && Objects.equal(this.A00, fetchZeroIndicatorRequestParams.A00);
    }

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams
    public int hashCode() {
        return AbstractC36437HSs.A0M(super.A00, this.A01, this.A00);
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperA00 = ZeroRequestBaseParams.A00(this, FetchZeroInterstitialContentParams.class);
        toStringHelperA00.add("screenScale", this.A00);
        return toStringHelperA00.toString();
    }

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
    }
}
