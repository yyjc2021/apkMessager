package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes9.dex */
public final class IABRefreshEvent extends IABEvent {
    public String A00;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABRefreshEvent{");
        sbA0o.append("refreshFromType='");
        IABEvent.A03(this, sbA0o, AbstractC44814L6t.A00(this.A00, sbA0o));
        return AnonymousClass002.A09(sbA0o, super.A00);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
    }
}
