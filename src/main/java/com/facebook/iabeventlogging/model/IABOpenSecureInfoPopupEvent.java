package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class IABOpenSecureInfoPopupEvent extends IABEvent {
    public boolean A00;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABOpenSecureInfoPopupEvent{");
        IABEvent.A02(this, "type=", sbA0o);
        sbA0o.append(super.A00);
        sbA0o.append(", isSecure=");
        sbA0o.append(this.A00);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
    }
}
