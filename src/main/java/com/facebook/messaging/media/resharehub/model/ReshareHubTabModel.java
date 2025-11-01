package com.facebook.messaging.media.resharehub.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECJ;
import p000X.EDQ;
import p000X.EnumC34131dQ;
import p000X.FLJ;

/* loaded from: classes7.dex */
public final class ReshareHubTabModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(0);
    public int A00;
    public int A01;
    public EnumC34131dQ A02;
    public FLJ A03;
    public ThreadKey A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReshareHubTabModel) {
                ReshareHubTabModel reshareHubTabModel = (ReshareHubTabModel) obj;
                if (!C24750yX.areEqual(this.A05, reshareHubTabModel.A05) || this.A02 != reshareHubTabModel.A02 || !C24750yX.areEqual(this.A06, reshareHubTabModel.A06) || !C24750yX.areEqual(this.A07, reshareHubTabModel.A07) || this.A00 != reshareHubTabModel.A00 || !C24750yX.areEqual(this.A08, reshareHubTabModel.A08) || !C24750yX.areEqual(this.A04, reshareHubTabModel.A04) || this.A01 != reshareHubTabModel.A01 || this.A03 != reshareHubTabModel.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A04, C2N6.A04(this.A08, (C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A03(this.A05) * 31) + AbstractC165647oU.A08(this.A02))) * 31) + this.A00)) * 31) + this.A01;
        return (iA04 * 31) + ECJ.A01(this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        AbstractC93734aB.A1J(parcel, this.A02);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A08);
        ThreadKey threadKey = this.A04;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        AbstractC93734aB.A1J(parcel, this.A03);
    }
}
