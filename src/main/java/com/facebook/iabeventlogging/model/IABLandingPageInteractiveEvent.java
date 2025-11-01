package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C24750yX;
import p000X.NN9;

/* loaded from: classes9.dex */
public final class IABLandingPageInteractiveEvent extends IABEvent {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public IabCommonTrait A04;
    public ZonedValue A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public boolean A0A;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABLandingPageInteractiveEvent{");
        sbA0o.append(", initialLandUrl='");
        char cA00 = AbstractC44814L6t.A00(this.A07, sbA0o);
        sbA0o.append(", screenWidth=");
        sbA0o.append(this.A01);
        sbA0o.append(", pageContentWidth=");
        sbA0o.append(this.A00);
        sbA0o.append(", isCookieLoadComplete=");
        sbA0o.append(this.A0A);
        IABEvent.A03(this, sbA0o, cA00);
        sbA0o.append(this.A02);
        sbA0o.append(", clickSource=");
        sbA0o.append(this.A06);
        sbA0o.append(", userClickTs=");
        IABEvent.A01(this.A03, sbA0o);
        sbA0o.append(this.A04);
        sbA0o.append(", eligibleExperiences=");
        IABEvent.A04(sbA0o, this.A09);
        sbA0o.append(C18M.A00(651));
        sbA0o.append(this.A08);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A03);
        parcel.writeParcelable(this.A04, i);
        parcel.writeStringArray(NN9.A01(this.A09));
        parcel.writeString(this.A08);
    }
}
