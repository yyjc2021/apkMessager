package com.facebook.messaging.blocking.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import p000X.AbstractC93724aA;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECK;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockUnblockParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(53);
    public UserKey A00;
    public String A01;
    public String A02;
    public String A03;

    public BlockUnblockParams(UserKey userKey, String str, String str2) {
        C2N6.A07(str, AbstractC93724aA.A00(1108));
        this.A01 = str;
        C2N6.A07(str2, AbstractC93724aA.A00(1588));
        this.A02 = str2;
        this.A03 = null;
        C2N6.A07(userKey, "userKey");
        this.A00 = userKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockUnblockParams) {
                BlockUnblockParams blockUnblockParams = (BlockUnblockParams) obj;
                if (!C24750yX.areEqual(this.A01, blockUnblockParams.A01) || !C24750yX.areEqual(this.A02, blockUnblockParams.A02) || !C24750yX.areEqual(this.A03, blockUnblockParams.A03) || !C24750yX.areEqual(this.A00, blockUnblockParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        ECK.A1N(parcel, this.A03);
        parcel.writeParcelable(this.A00, i);
    }
}
