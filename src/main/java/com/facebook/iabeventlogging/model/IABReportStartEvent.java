package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.privacy.zone.api.ZonedValue;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes9.dex */
public final class IABReportStartEvent extends IABEvent {
    public ZonedValue A00;
    public String A01;
    public String A02;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABReportStartEvent{");
        sbA0o.append("targetUrl='");
        char cA00 = AbstractC44814L6t.A00(this.A02, sbA0o);
        sbA0o.append(", clickSource='");
        sbA0o.append(this.A01);
        sbA0o.append(cA00);
        IABEvent.A03(this, sbA0o, cA00);
        return AnonymousClass002.A09(sbA0o, super.A00);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
