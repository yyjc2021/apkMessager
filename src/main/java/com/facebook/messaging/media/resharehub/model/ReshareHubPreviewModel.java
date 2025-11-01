package com.facebook.messaging.media.resharehub.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;
import p000X.FLJ;

/* loaded from: classes7.dex */
public final class ReshareHubPreviewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(99);
    public int A00;
    public int A01;
    public int A02;
    public FLJ A03;
    public ThreadKey A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReshareHubPreviewModel) {
                ReshareHubPreviewModel reshareHubPreviewModel = (ReshareHubPreviewModel) obj;
                if (!C24750yX.areEqual(this.A05, reshareHubPreviewModel.A05) || this.A00 != reshareHubPreviewModel.A00 || !C24750yX.areEqual(this.A06, reshareHubPreviewModel.A06) || !C24750yX.areEqual(this.A07, reshareHubPreviewModel.A07) || !C24750yX.areEqual(this.A08, reshareHubPreviewModel.A08) || this.A01 != reshareHubPreviewModel.A01 || !C24750yX.areEqual(this.A09, reshareHubPreviewModel.A09) || !C24750yX.areEqual(this.A0A, reshareHubPreviewModel.A0A) || this.A02 != reshareHubPreviewModel.A02 || !C24750yX.areEqual(this.A0B, reshareHubPreviewModel.A0B) || !C24750yX.areEqual(this.A0C, reshareHubPreviewModel.A0C) || this.A03 != reshareHubPreviewModel.A03 || !C24750yX.areEqual(this.A04, reshareHubPreviewModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A03(this.A05) * 31) + this.A00))) * 31) + this.A01)) * 31) + this.A02)) * 31) + AbstractC165647oU.A08(this.A03));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        AbstractC93734aB.A1J(parcel, this.A03);
        ThreadKey threadKey = this.A04;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
    }
}
