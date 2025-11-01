package com.facebook.xapp.messaging.threadview.model.aibotforwarded;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC56782gY;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class AiForwardedMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C186168pY(26);
    public final boolean A00;
    public final boolean A01;

    @NeverInline
    public AiForwardedMetadata(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiForwardedMetadata) {
                AiForwardedMetadata aiForwardedMetadata = (AiForwardedMetadata) obj;
                if (this.A00 != aiForwardedMetadata.A00 || this.A01 != aiForwardedMetadata.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A02(this.A00) * 31) + AbstractC56782gY.A02(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
