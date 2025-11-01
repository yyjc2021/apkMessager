package com.facebook.xapp.messaging.composer.send.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;
import p000X.InterfaceC118405he;

/* loaded from: classes5.dex */
public final class AiBotMessageQPLLogMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C186168pY(13);
    public final boolean A00;

    public AiBotMessageQPLLogMetadata(boolean z) {
        this.A00 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AiBotMessageQPLLogMetadata) && this.A00 == ((AiBotMessageQPLLogMetadata) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00 ? 1 : 0);
    }

    public AiBotMessageQPLLogMetadata() {
        this(false);
    }
}
