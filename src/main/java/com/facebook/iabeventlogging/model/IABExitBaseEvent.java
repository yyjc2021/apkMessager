package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import java.util.ArrayList;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public abstract class IABExitBaseEvent extends IABEvent {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public IabCommonTrait A0D;
    public ZonedValue A0E;
    public Long A0F;
    public String A0G;
    public String A0H;
    public ArrayList A0I;
    public boolean A0J;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o(this.A0G);
        sbA0o.append(", iabSessionId='");
        sbA0o.append(super.A03);
        sbA0o.append('\'');
        sbA0o.append(", createdAtTs=");
        sbA0o.append(super.A00);
        sbA0o.append(", landingPageDomContentLoadedTs=");
        sbA0o.append(this.A05);
        sbA0o.append(", browserOpenTs=");
        sbA0o.append(this.A03);
        sbA0o.append(", flags=");
        sbA0o.append(this.A04);
        sbA0o.append(", webRequestStartedTs=");
        sbA0o.append(this.A0C);
        sbA0o.append(", userClickTs=");
        sbA0o.append(this.A0B);
        sbA0o.append(", backgroundTimePairs=");
        sbA0o.append(this.A0I);
        sbA0o.append(", scrollReadyTs=");
        sbA0o.append(this.A0A);
        sbA0o.append(", landingPageFirstContentfulPaintTs=");
        sbA0o.append(this.A06);
        sbA0o.append(", landingPageLargestContentfulPaintTs=");
        sbA0o.append(this.A07);
        sbA0o.append(", landingPageLoadedTs=");
        sbA0o.append(this.A08);
        sbA0o.append(", landingPageViewEndedTs=");
        sbA0o.append(this.A09);
        sbA0o.append(", interactionCount=");
        sbA0o.append(this.A00);
        sbA0o.append(", initialUrlErrorDomain=");
        sbA0o.append(this.A0H);
        sbA0o.append(", initialUrlErrorCode=");
        sbA0o.append(this.A0F);
        sbA0o.append(", landingPageStatusCode=");
        sbA0o.append(this.A01);
        sbA0o.append(", isInitialUrlIsOpenApp=");
        sbA0o.append(this.A0J);
        sbA0o.append(", sslErrorCode=");
        sbA0o.append(this.A02);
        sbA0o.append(", iabContext=");
        sbA0o.append(this.A0D);
        sbA0o.append(", eventTs=");
        sbA0o.append(super.A01);
        sbA0o.append(", type=");
        sbA0o.append(super.A02);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A03);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A0C);
        parcel.writeLong(this.A0B);
        parcel.writeList(this.A0I);
        parcel.writeParcelable(this.A0E, i);
        parcel.writeLong(this.A0A);
        parcel.writeLong(this.A06);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A08);
        parcel.writeLong(this.A09);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0H);
        parcel.writeValue(this.A0F);
        parcel.writeInt(this.A01);
        parcel.writeByte(this.A0J ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.A02);
        parcel.writeParcelable(this.A0D, i);
    }
}
