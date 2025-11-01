package com.facebook.messaging.business.inboxads.renderstate;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class InboxAdsPostclickRenderState implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(85);
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsPostclickRenderState) {
                InboxAdsPostclickRenderState inboxAdsPostclickRenderState = (InboxAdsPostclickRenderState) obj;
                if (this.A01 != inboxAdsPostclickRenderState.A01 || this.A02 != inboxAdsPostclickRenderState.A02 || this.A03 != inboxAdsPostclickRenderState.A03 || this.A04 != inboxAdsPostclickRenderState.A04 || this.A05 != inboxAdsPostclickRenderState.A05 || this.A06 != inboxAdsPostclickRenderState.A06 || this.A07 != inboxAdsPostclickRenderState.A07 || this.A08 != inboxAdsPostclickRenderState.A08 || this.A09 != inboxAdsPostclickRenderState.A09 || this.A00 != inboxAdsPostclickRenderState.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(((((this.A01 + 31) * 31) + this.A02) * 31) + this.A03, this.A04), this.A05), this.A06), this.A07), this.A08), this.A09));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeDouble(this.A00);
    }
}
