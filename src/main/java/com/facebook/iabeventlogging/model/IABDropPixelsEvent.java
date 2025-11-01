package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class IABDropPixelsEvent extends IABEvent {
    public String A00;
    public String A01;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o(AbstractC44809L6o.A00(235));
        sbA0o.append("initialUrl='");
        char cA00 = AbstractC44814L6t.A00(this.A01, sbA0o);
        sbA0o.append(", clickSource='");
        sbA0o.append(this.A00);
        sbA0o.append(cA00);
        IABEvent.A03(this, sbA0o, cA00);
        sbA0o.append(super.A00);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
