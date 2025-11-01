package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.MoreObjects;
import p000X.AbstractC56782gY;
import p000X.C0FU;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ThreadRtcCallInfoData implements Parcelable {
    public static final ThreadRtcCallInfoData A05 = new ThreadRtcCallInfoData(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, (String) null, (String) null, true, (Long) null);
    public static final Parcelable.Creator CREATOR = new C61592qo(43);
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    public ThreadRtcCallInfoData(Parcel parcel) {
        this.A01 = parcel.readString();
        this.A03 = parcel.readString();
        this.A02 = parcel.readString();
        this.A04 = C51T.A0L(parcel);
        this.A00 = parcel.readInt() == 1 ? C18O.A0a(parcel) : null;
    }

    public ThreadRtcCallInfoData(Long l, String str, String str2, String str3, boolean z) {
        this.A01 = str;
        this.A03 = str3;
        this.A02 = str2;
        this.A04 = z;
        this.A00 = l;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                ThreadRtcCallInfoData threadRtcCallInfoData = (ThreadRtcCallInfoData) obj;
                if (this.A01 != threadRtcCallInfoData.A01 || !C24750yX.areEqual(this.A03, threadRtcCallInfoData.A03) || !C24750yX.areEqual(this.A02, threadRtcCallInfoData.A02) || this.A04 != threadRtcCallInfoData.A04 || !C0FU.A00(this.A00, threadRtcCallInfoData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A01;
        int iHashCode = str != null ? 0 + str.hashCode() : 0;
        String str2 = this.A03;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.A02;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        Long l = this.A00;
        if (l != null) {
            iHashCode = C18N.A07(l, iHashCode * 31);
        }
        return (iHashCode * 31) + AbstractC56782gY.A02(this.A04);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("callState", this.A01);
        stringHelper.add("serverInfo", this.A03);
        stringHelper.add("initiatorId", this.A02);
        stringHelper.add("willExpandToNewThread", this.A04);
        stringHelper.add("lastUpdateTimestamp", this.A00);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A04 ? 1 : 0);
        C51T.A0H(parcel, this.A00);
    }

    public ThreadRtcCallInfoData(String str, String str2, String str3, boolean z, Long l) {
        this.A01 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        this.A03 = null;
        this.A02 = null;
        this.A04 = true;
        this.A00 = null;
    }
}
