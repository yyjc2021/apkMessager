package com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ForwardRateLimitInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(94);
    public final int A00;
    public final String A01;
    public final String A02;

    public ForwardRateLimitInfo(int i, String str, String str2) {
        C24750yX.A0J(str, str2);
        this.A00 = i;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ForwardRateLimitInfo) {
                ForwardRateLimitInfo forwardRateLimitInfo = (ForwardRateLimitInfo) obj;
                if (this.A00 != forwardRateLimitInfo.A00 || !C24750yX.areEqual(this.A01, forwardRateLimitInfo.A01) || !C24750yX.areEqual(this.A02, forwardRateLimitInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, this.A00 * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ForwardRateLimitInfo(forwardLimit=");
        sbA0k.append(this.A00);
        sbA0k.append(", dialogDescription=");
        sbA0k.append(this.A01);
        sbA0k.append(", dialogLearnMoreUrl=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
