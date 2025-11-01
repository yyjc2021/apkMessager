package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class NotificationSetting implements Parcelable {
    public final long A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public static final NotificationSetting A06 = new NotificationSetting(0, true, false, false);
    public static final NotificationSetting A05 = new NotificationSetting(-1, false, false, false);
    public static final NotificationSetting A04 = new NotificationSetting(0, true, false, true);
    public static final Parcelable.Creator CREATOR = new C61592qo(40);

    @NeverInline
    public NotificationSetting(Parcel parcel) {
        this.A03 = AnonymousClass001.A1N(parcel.readInt());
        this.A00 = parcel.readLong();
        this.A01 = C18P.A1S(parcel);
        this.A02 = parcel.readInt() != 0;
    }

    @NeverInline
    public final long A00() {
        if (!this.A03) {
            return -1L;
        }
        if (this.A02) {
            return -2L;
        }
        return this.A00;
    }

    public final Integer A01() {
        return !this.A03 ? C0RG.A01 : this.A00 > System.currentTimeMillis() / 1000 ? C0RG.A0C : C0RG.A00;
    }

    public final boolean A02() {
        return A01() == C0RG.A00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                NotificationSetting notificationSetting = (NotificationSetting) obj;
                if (this.A01 != notificationSetting.A01 || this.A03 != notificationSetting.A03 || this.A00 != notificationSetting.A00 || this.A02 != notificationSetting.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = (this.A03 ? 1 : 0) * 31;
        long j = this.A00;
        return ((((i + ((int) (j ^ (j >>> 32)))) * 31) + (this.A01 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("enabled", this.A03);
        stringHelper.add("mutedUntilSeconds", this.A00);
        stringHelper.add("automaticallyMuted", this.A01);
        stringHelper.add("chatheadDisabled", this.A02);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }

    public NotificationSetting(long j, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A00 = j;
        this.A01 = z2;
        this.A02 = z3;
    }
}
