package com.facebook.messaging.business.inboxads.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class InboxAdsQuickReply implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(83);
    public String A00;
    public String A01;

    public InboxAdsQuickReply(String str, String str2) {
        C2N6.A07(str, "contentType");
        this.A00 = str;
        C2N6.A07(str2, "text");
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsQuickReply) {
                InboxAdsQuickReply inboxAdsQuickReply = (InboxAdsQuickReply) obj;
                if (!C24750yX.areEqual(this.A00, inboxAdsQuickReply.A00) || !C24750yX.areEqual(this.A01, inboxAdsQuickReply.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
