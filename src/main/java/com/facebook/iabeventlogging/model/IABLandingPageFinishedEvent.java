package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class IABLandingPageFinishedEvent extends IABEvent {
    public long A00;
    public IabCommonTrait A01;
    public ZonedValue A02;
    public String A03;
    public List A04;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABLandingPageFinishedEvent{");
        sbA0o.append("zonedInitialUrl='");
        char cA00 = AbstractC44814L6t.A00("--zone_wrapped_value--", sbA0o);
        sbA0o.append(", initialLandUrl='");
        sbA0o.append(this.A03);
        sbA0o.append(cA00);
        IABEvent.A03(this, sbA0o, cA00);
        IABEvent.A01(this.A00, sbA0o);
        sbA0o.append(this.A01);
        sbA0o.append(", postClickEligibleExperienceTypes=");
        sbA0o.append(this.A04);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A04);
    }
}
