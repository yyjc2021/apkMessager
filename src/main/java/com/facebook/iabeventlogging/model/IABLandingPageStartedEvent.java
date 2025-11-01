package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class IABLandingPageStartedEvent extends IABEvent {
    public long A00;
    public IabCommonTrait A01;
    public ZonedValue A02;
    public List A03;
    public boolean A04;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABLandingPageStartedEvent{");
        sbA0o.append("isCookieLoadComplete=");
        sbA0o.append(this.A04);
        IABEvent.A02(this, ", type=", sbA0o);
        IABEvent.A01(this.A00, sbA0o);
        sbA0o.append(this.A01);
        sbA0o.append(", postClickEligibleExperienceTypes=");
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
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A03);
    }
}
