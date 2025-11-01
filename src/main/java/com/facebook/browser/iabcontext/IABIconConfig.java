package com.facebook.browser.iabcontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class IABIconConfig extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(56);
    public Integer A00;
    public Integer A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABIconConfig) {
                IABIconConfig iABIconConfig = (IABIconConfig) obj;
                if (this.A02 != iABIconConfig.A02 || this.A01 != iABIconConfig.A01 || this.A00 != iABIconConfig.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A06(this.A02) + 1768159004 + this.A01.intValue()) * 31) + (-576440674) + this.A00.intValue();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABIconConfig(enabled=");
        sbA0k.append(this.A02);
        sbA0k.append(", iconType=");
        sbA0k.append(this.A01 != null ? "LEFT_SECONDARY" : StrictModeDI.empty);
        sbA0k.append(", iconCategory=");
        return AbstractC22360AkL.A0t(this.A00 != null ? "MINIMIZE" : StrictModeDI.empty, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString("LEFT_SECONDARY");
        parcel.writeString("MINIMIZE");
    }
}
