package com.facebook.messaging.media.resharehub.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165647oU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReshareHubExtensionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(98);
    public ThreadKey A00;
    public Integer A01;
    public String A02;

    @NeverInline
    public ReshareHubExtensionParams(ThreadKey threadKey, Integer num, String str) {
        C2N6.A07(num, "entry");
        this.A01 = num;
        C2N6.A07(str, "sessionId");
        this.A02 = str;
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReshareHubExtensionParams) {
                ReshareHubExtensionParams reshareHubExtensionParams = (ReshareHubExtensionParams) obj;
                if (this.A01 != reshareHubExtensionParams.A01 || !C24750yX.areEqual(this.A02, reshareHubExtensionParams.A02) || !C24750yX.areEqual(this.A00, reshareHubExtensionParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, AbstractC165647oU.A09(this.A01) + 31));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01.intValue());
        parcel.writeString(this.A02);
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
    }
}
