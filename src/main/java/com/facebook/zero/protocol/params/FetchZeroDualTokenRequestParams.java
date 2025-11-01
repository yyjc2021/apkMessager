package com.facebook.zero.protocol.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class FetchZeroDualTokenRequestParams extends ZeroRequestBaseParams {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(90);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroDualTokenRequestParams)) {
            return false;
        }
        FetchZeroDualTokenRequestParams fetchZeroDualTokenRequestParams = (FetchZeroDualTokenRequestParams) obj;
        return Objects.equal(super.A00, ((ZeroRequestBaseParams) fetchZeroDualTokenRequestParams).A00) && Objects.equal(super.A01, ((ZeroRequestBaseParams) fetchZeroDualTokenRequestParams).A01) && this.A03 == fetchZeroDualTokenRequestParams.A03 && this.A04 == fetchZeroDualTokenRequestParams.A04 && Objects.equal(this.A00, fetchZeroDualTokenRequestParams.A00) && Objects.equal(this.A01, fetchZeroDualTokenRequestParams.A01) && Objects.equal(this.A02, fetchZeroDualTokenRequestParams.A02);
    }

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams
    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, (((this.A04 ? 1 : 0) * 31) + (this.A03 ? 1 : 0)) * 31)));
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperA00 = ZeroRequestBaseParams.A00(this, FetchZeroTokenRequestParams.class);
        toStringHelperA00.add("dialtoneFetchBackupRewriteRules", String.valueOf(this.A03));
        toStringHelperA00.add("normalFetchBackupRewriteRules", String.valueOf(this.A04));
        toStringHelperA00.add(AbstractC93724aA.A00(1656), this.A02);
        return toStringHelperA00.toString();
    }

    @Override // com.facebook.zero.protocol.params.ZeroRequestBaseParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.A03 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
