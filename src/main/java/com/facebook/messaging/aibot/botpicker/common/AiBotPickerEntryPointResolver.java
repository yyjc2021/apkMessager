package com.facebook.messaging.aibot.botpicker.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2ON;
import p000X.CKX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class AiBotPickerEntryPointResolver implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(30);
    public final C2ON A00;
    public final C2ON A01;
    public final CKX A02;

    public AiBotPickerEntryPointResolver(C2ON c2on, CKX ckx) {
        this.A00 = c2on;
        this.A02 = ckx;
        this.A01 = ckx == CKX.A0G ? C2ON.A0d : c2on;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C2ON c2on = this.A00;
        if (c2on == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, c2on);
        }
        CKX ckx = this.A02;
        if (ckx == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, ckx);
        }
    }

    public AiBotPickerEntryPointResolver() {
        this(null, null);
    }
}
