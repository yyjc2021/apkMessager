package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class IABLandingPageViewEndedEvent extends IABEvent {
    public long A00;
    public IabCommonTrait A01;
    public ZonedValue A02;
    public Double A03;
    public Long A04;
    public List A05;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABLandingPageViewEndedEvent{");
        IABEvent.A02(this, "type=", sbA0o);
        IABEvent.A01(this.A00, sbA0o);
        sbA0o.append(this.A01);
        sbA0o.append(", postClickEligibleExperienceTypes=");
        sbA0o.append(this.A05);
        sbA0o.append(", maxLongtaskMs=");
        sbA0o.append(this.A04);
        sbA0o.append(", cumulativeLayoutShiftScore=");
        sbA0o.append(this.A03);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A05);
        parcel.writeValue(this.A04);
        parcel.writeValue(this.A03);
    }
}
