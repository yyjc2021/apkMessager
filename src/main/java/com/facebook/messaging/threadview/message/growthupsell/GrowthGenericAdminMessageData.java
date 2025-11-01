package com.facebook.messaging.threadview.message.growthupsell;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class GrowthGenericAdminMessageData implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(78);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GrowthGenericAdminMessageData) {
                GrowthGenericAdminMessageData growthGenericAdminMessageData = (GrowthGenericAdminMessageData) obj;
                if (!C24750yX.areEqual(this.A02, growthGenericAdminMessageData.A02) || !C24750yX.areEqual(this.A00, growthGenericAdminMessageData.A00) || !C24750yX.areEqual(this.A03, growthGenericAdminMessageData.A03) || !C24750yX.areEqual(this.A04, growthGenericAdminMessageData.A04) || !C24750yX.areEqual(this.A05, growthGenericAdminMessageData.A05) || !C24750yX.areEqual(this.A01, growthGenericAdminMessageData.A01) || !C24750yX.areEqual(this.A06, growthGenericAdminMessageData.A06) || !C24750yX.areEqual(this.A07, growthGenericAdminMessageData.A07) || this.A09 != growthGenericAdminMessageData.A09 || !C24750yX.areEqual(this.A08, growthGenericAdminMessageData.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A03(this.A02)))))))), this.A09));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A09 ? 1 : 0);
        String str = this.A08;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
