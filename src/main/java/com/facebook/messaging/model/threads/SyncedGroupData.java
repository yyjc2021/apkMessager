package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECK;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SyncedGroupData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(49);
    public long A00;
    public String A01;
    public boolean A02;

    public SyncedGroupData(long j, String str, boolean z) {
        this.A00 = j;
        this.A01 = str;
        this.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SyncedGroupData) {
                SyncedGroupData syncedGroupData = (SyncedGroupData) obj;
                if (this.A00 != syncedGroupData.A00 || !C24750yX.areEqual(this.A01, syncedGroupData.A01) || this.A02 != syncedGroupData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A01, C18O.A00(this.A00) + 31), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        ECK.A1N(parcel, this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
