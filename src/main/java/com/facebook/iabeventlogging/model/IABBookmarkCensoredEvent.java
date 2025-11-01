package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class IABBookmarkCensoredEvent extends IABEvent {
    public int A00;
    public long A01;
    public long A02;
    public Boolean A03;
    public Boolean A04;
    public Boolean A05;
    public Boolean A06;
    public Boolean A07;
    public Boolean A08;
    public Boolean A09;
    public Integer A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABBookmarkCensoredEvent{");
        sbA0o.append("eventTs=");
        sbA0o.append(this.A02);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", url='");
        char cA00 = AbstractC44814L6t.A00(this.A0M, sbA0o);
        sbA0o.append(", domain='");
        sbA0o.append(this.A0G);
        sbA0o.append(cA00);
        sbA0o.append(", scrollAttempt=");
        sbA0o.append(this.A00);
        sbA0o.append(", scrollResult='");
        sbA0o.append(this.A0K);
        sbA0o.append(cA00);
        sbA0o.append(", trackingToken='");
        sbA0o.append(this.A0C);
        sbA0o.append(cA00);
        sbA0o.append(", scrollErrorReason='");
        sbA0o.append(this.A0I);
        sbA0o.append(cA00);
        sbA0o.append(", scrollErrorMessage='");
        sbA0o.append(this.A0H);
        sbA0o.append(cA00);
        sbA0o.append(", scrollMethodUsed='");
        sbA0o.append(this.A0J);
        sbA0o.append(cA00);
        sbA0o.append(", selectorType='");
        sbA0o.append(this.A0L);
        sbA0o.append(cA00);
        sbA0o.append(", elementPositionInViewport=");
        sbA0o.append(this.A0A);
        sbA0o.append(", isInViewport=");
        sbA0o.append(this.A06);
        sbA0o.append(", isTargetElementHighlighted=");
        sbA0o.append(this.A07);
        sbA0o.append(", hasUrlFragment=");
        sbA0o.append(this.A04);
        sbA0o.append(", hasTextFragmentInUrl=");
        sbA0o.append(this.A03);
        sbA0o.append(", bookmarkId='");
        sbA0o.append(this.A0D);
        sbA0o.append(cA00);
        sbA0o.append(", bookmarkSource='");
        sbA0o.append(this.A0F);
        sbA0o.append(cA00);
        sbA0o.append(", bookmarkScrollType'");
        sbA0o.append(cA00);
        sbA0o.append(", highlightSucceeded=");
        sbA0o.append(this.A05);
        sbA0o.append(", landingOffsetAccuracy=");
        sbA0o.append(this.A0B);
        sbA0o.append(", landedOnTargetZone=");
        sbA0o.append(this.A08);
        sbA0o.append(", targetBehindAnotherElement=");
        sbA0o.append(this.A09);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0L);
        parcel.writeValue(this.A0A);
        parcel.writeValue(this.A06);
        parcel.writeValue(this.A07);
        parcel.writeValue(this.A04);
        parcel.writeValue(this.A03);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0E);
        parcel.writeValue(this.A05);
        parcel.writeValue(this.A0B);
        parcel.writeValue(this.A08);
        parcel.writeValue(this.A09);
    }
}
