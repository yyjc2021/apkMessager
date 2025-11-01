package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes9.dex */
public final class IABHistoryDataWriterEvent extends IABEvent {
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABDropPixelsEvent{");
        sbA0o.append("url='");
        char cA00 = AbstractC44814L6t.A00(this.A04, sbA0o);
        sbA0o.append(", startTs='");
        sbA0o.append(this.A01);
        sbA0o.append(cA00);
        sbA0o.append(", endTs='");
        sbA0o.append(this.A00);
        sbA0o.append(cA00);
        sbA0o.append(", title='");
        sbA0o.append(this.A03);
        sbA0o.append(cA00);
        sbA0o.append(", tabId='");
        sbA0o.append(this.A02);
        sbA0o.append(cA00);
        IABEvent.A03(this, sbA0o, cA00);
        return AnonymousClass002.A09(sbA0o, super.A00);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
    }
}
