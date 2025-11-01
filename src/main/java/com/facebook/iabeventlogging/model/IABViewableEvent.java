package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.privacy.zone.api.ZonedValue;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.MKT;

/* loaded from: classes10.dex */
public final class IABViewableEvent extends IABEvent {
    public long A00;
    public long A01;
    public long A02;
    public MKT A03;
    public ZonedValue A04;
    public String A05;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABViewableEvent{");
        sbA0o.append("userClickTs=");
        sbA0o.append(this.A02);
        sbA0o.append(", type=");
        sbA0o.append(super.A02);
        sbA0o.append(", iabSessionId='");
        AbstractC50866Og1.A1T(sbA0o, super.A03);
        sbA0o.append(", eventTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A00);
        sbA0o.append(", clickId=");
        sbA0o.append(this.A05);
        sbA0o.append(", nvSource=");
        MKT mkt = this.A03;
        sbA0o.append(mkt != null ? Long.valueOf(mkt.mValue) : null);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeToParcel(Parcel parcel, int i) {
        long j;
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A05);
        MKT mkt = this.A03;
        if (mkt != null) {
            j = mkt.mValue;
            if (Long.valueOf(j) == null) {
                j = -1;
            }
        }
        parcel.writeLong(j);
    }
}
