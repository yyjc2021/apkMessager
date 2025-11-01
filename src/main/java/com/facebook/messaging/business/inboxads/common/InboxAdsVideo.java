package com.facebook.messaging.business.inboxads.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes4.dex */
public final class InboxAdsVideo implements Parcelable {
    public static volatile Uri A0G;
    public static final Parcelable.Creator CREATOR = new HVy(84);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Uri A05;
    public Uri A06;
    public InboxAdsImage A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Set A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public Uri A00() {
        if (this.A0C.contains(TraceFieldType.Uri)) {
            return this.A06;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = Uri.EMPTY;
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsVideo) {
                InboxAdsVideo inboxAdsVideo = (InboxAdsVideo) obj;
                if (this.A00 != inboxAdsVideo.A00 || !C24750yX.areEqual(this.A08, inboxAdsVideo.A08) || !C24750yX.areEqual(this.A09, inboxAdsVideo.A09) || this.A01 != inboxAdsVideo.A01 || this.A0D != inboxAdsVideo.A0D || this.A0E != inboxAdsVideo.A0E || !C24750yX.areEqual(this.A07, inboxAdsVideo.A07) || !C24750yX.areEqual(this.A0A, inboxAdsVideo.A0A) || this.A02 != inboxAdsVideo.A02 || this.A03 != inboxAdsVideo.A03 || !C24750yX.areEqual(this.A05, inboxAdsVideo.A05) || !C24750yX.areEqual(this.A0B, inboxAdsVideo.A0B) || this.A0F != inboxAdsVideo.A0F || this.A04 != inboxAdsVideo.A04 || !C24750yX.areEqual(A00(), inboxAdsVideo.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A02(C2N6.A04(this.A0B, C2N6.A04(this.A05, (((C2N6.A04(this.A0A, C2N6.A04(this.A07, C2N6.A02(C2N6.A02((C2N6.A04(this.A09, C2N6.A04(this.A08, this.A00 + 31)) * 31) + this.A01, this.A0D), this.A0E))) * 31) + this.A02) * 31) + this.A03)), this.A0F) * 31) + this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0w(parcel, this.A07, i);
        C18P.A10(parcel, this.A0A);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A04);
        C18P.A0w(parcel, this.A06, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0C);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
