package com.facebook.messaging.sharing.broadcastflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C34093G4m;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BroadcastFlowRealTimeFetchParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(62);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public BroadcastFlowRealTimeFetchParam(C34093G4m c34093G4m) {
        this.A00 = c34093G4m.A00;
        this.A01 = c34093G4m.A01;
        this.A02 = c34093G4m.A02;
        this.A03 = c34093G4m.A03;
        this.A04 = c34093G4m.A04;
        this.A05 = c34093G4m.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BroadcastFlowRealTimeFetchParam) {
                BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = (BroadcastFlowRealTimeFetchParam) obj;
                if (!C24750yX.areEqual(this.A00, broadcastFlowRealTimeFetchParam.A00) || !C24750yX.areEqual(this.A01, broadcastFlowRealTimeFetchParam.A01) || !C24750yX.areEqual(this.A02, broadcastFlowRealTimeFetchParam.A02) || !C24750yX.areEqual(this.A03, broadcastFlowRealTimeFetchParam.A03) || !C24750yX.areEqual(this.A04, broadcastFlowRealTimeFetchParam.A04) || !C24750yX.areEqual(this.A05, broadcastFlowRealTimeFetchParam.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BroadcastFlowRealTimeFetchParam{originalContentFbid=");
        sbA0k.append(this.A00);
        sbA0k.append(", originalContentOwnerFbid=");
        sbA0k.append(this.A01);
        sbA0k.append(", shareContentType=");
        sbA0k.append(this.A02);
        sbA0k.append(", shareSource=");
        sbA0k.append(this.A03);
        sbA0k.append(", topLevelContentFbid=");
        sbA0k.append(this.A04);
        sbA0k.append(", topLevelContentOwnerFbid=");
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
