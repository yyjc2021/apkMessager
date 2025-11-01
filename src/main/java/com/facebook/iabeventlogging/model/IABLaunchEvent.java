package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.NN9;

/* loaded from: classes9.dex */
public final class IABLaunchEvent extends IABEvent {
    public long A00;
    public long A01;
    public IabCommonTrait A02;
    public ZonedValue A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABLaunchEvent{");
        sbA0o.append("userClickTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", clickSource='");
        char cA00 = AbstractC44814L6t.A00(this.A04, sbA0o);
        sbA0o.append(", flags=");
        sbA0o.append(this.A00);
        IABEvent.A03(this, sbA0o, cA00);
        sbA0o.append(super.A00);
        sbA0o.append(", eligibleExperiences=");
        IABEvent.A04(sbA0o, this.A07);
        sbA0o.append(", iabViewModeLaunchConfig=");
        sbA0o.append((Object) null);
        sbA0o.append(", iabContext=");
        sbA0o.append(this.A02);
        sbA0o.append(", extraInfo=");
        sbA0o.append(this.A05);
        sbA0o.append(", heliumStartupClass=");
        sbA0o.append(this.A06);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeStringArray(NN9.A01(this.A07));
        parcel.writeParcelable(null, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
    }
}
