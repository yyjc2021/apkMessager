package com.facebook.messaging.nativepagereply.orders.threadsettings.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECE;
import p000X.EIV;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BusinessInboxPlacedOrder implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(36);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public BusinessInboxPlacedOrder(long j, String str, String str2, String str3) {
        String strA00 = ECE.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
        this.A01 = str;
        this.A02 = null;
        this.A03 = str2;
        this.A04 = strA00;
        this.A05 = null;
        this.A06 = str3;
        this.A00 = j;
        this.A07 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BusinessInboxPlacedOrder) {
                BusinessInboxPlacedOrder businessInboxPlacedOrder = (BusinessInboxPlacedOrder) obj;
                if (!C24750yX.areEqual(this.A01, businessInboxPlacedOrder.A01) || !C24750yX.areEqual(this.A02, businessInboxPlacedOrder.A02) || !C24750yX.areEqual(this.A03, businessInboxPlacedOrder.A03) || !C24750yX.areEqual(this.A04, businessInboxPlacedOrder.A04) || !C24750yX.areEqual(this.A05, businessInboxPlacedOrder.A05) || !C24750yX.areEqual(this.A06, businessInboxPlacedOrder.A06) || this.A00 != businessInboxPlacedOrder.A00 || !C24750yX.areEqual(this.A07, businessInboxPlacedOrder.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A01(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))))), this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BusinessInboxPlacedOrder{description=");
        sbA0k.append(this.A01);
        sbA0k.append(", formattedAmount=");
        sbA0k.append(this.A02);
        sbA0k.append(", invoiceId=");
        sbA0k.append(this.A03);
        sbA0k.append(", orderBehavior=");
        sbA0k.append(this.A04);
        sbA0k.append(", orderUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", status=");
        sbA0k.append(this.A06);
        sbA0k.append(", timestamp=");
        sbA0k.append(this.A00);
        sbA0k.append(", uri=");
        return AbstractC165647oU.A0b(this.A07, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A00);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
