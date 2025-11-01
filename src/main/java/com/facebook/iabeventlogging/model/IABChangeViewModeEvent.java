package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.MKE;
import p000X.Pid;

/* loaded from: classes10.dex */
public final class IABChangeViewModeEvent extends IABEvent {
    public long A00;
    public long A01;
    public Pid A02;
    public MKE A03;
    public MKE A04;
    public Double A05;
    public Long A06;
    public String A07;
    public boolean A08;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABChangeViewModeEvent{");
        sbA0o.append("fromMode='");
        AnonymousClass001.A1H(sbA0o, this.A03);
        sbA0o.append('\'');
        sbA0o.append(", toMode='");
        AnonymousClass001.A1H(sbA0o, this.A04);
        sbA0o.append('\'');
        sbA0o.append(", reason='");
        AnonymousClass001.A1H(sbA0o, this.A02);
        sbA0o.append('\'');
        sbA0o.append(", type=");
        sbA0o.append(super.A02);
        sbA0o.append(", iabSessionId='");
        sbA0o.append(super.A03);
        sbA0o.append('\'');
        sbA0o.append(", eventTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A00);
        sbA0o.append(", clickSource='");
        sbA0o.append(this.A07);
        sbA0o.append('\'');
        sbA0o.append(", didBounce='");
        sbA0o.append(this.A08);
        sbA0o.append('\'');
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        C18N.A1D(parcel, this.A03);
        C18N.A1D(parcel, this.A04);
        C18N.A1D(parcel, this.A02);
        parcel.writeString(this.A07);
        Double d = this.A05;
        parcel.writeDouble(d != null ? d.doubleValue() : 0.0d);
        parcel.writeLong(AbstractC93754aD.A0A(this.A06));
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
    }
}
