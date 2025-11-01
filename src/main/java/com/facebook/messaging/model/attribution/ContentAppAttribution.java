package com.facebook.messaging.model.attribution;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import p000X.C51T;
import p000X.EDQ;
import p000X.FNC;
import p000X.GBV;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ContentAppAttribution implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(23);
    public CallToAction A00;
    public AttributionVisibility A01;
    public FNC A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public ContentAppAttribution(GBV gbv) {
        this.A08 = gbv.A08;
        String str = gbv.A04;
        Preconditions.checkNotNull(str);
        this.A04 = str;
        this.A06 = gbv.A06;
        String str2 = gbv.A05;
        this.A05 = str2 != null ? str2.trim() : null;
        this.A07 = gbv.A07;
        this.A0A = gbv.A0A;
        ImmutableMap immutableMap = gbv.A03;
        Preconditions.checkNotNull(immutableMap);
        this.A03 = immutableMap;
        AttributionVisibility attributionVisibility = gbv.A01;
        Preconditions.checkNotNull(attributionVisibility);
        this.A01 = attributionVisibility;
        FNC fnc = gbv.A02;
        this.A02 = fnc == null ? FNC.UNRECOGNIZED : fnc;
        this.A09 = gbv.A09;
        this.A00 = gbv.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ContentAppAttribution)) {
            return false;
        }
        ContentAppAttribution contentAppAttribution = (ContentAppAttribution) obj;
        return Objects.equal(this.A08, contentAppAttribution.A08) && Objects.equal(this.A04, contentAppAttribution.A04) && Objects.equal(this.A06, contentAppAttribution.A06) && Objects.equal(this.A05, contentAppAttribution.A05) && Objects.equal(this.A07, contentAppAttribution.A07) && Objects.equal(this.A0A, contentAppAttribution.A0A) && Objects.equal(this.A03, contentAppAttribution.A03) && Objects.equal(this.A01, contentAppAttribution.A01) && Objects.equal(this.A02, contentAppAttribution.A02) && Objects.equal(this.A09, contentAppAttribution.A09) && Objects.equal(this.A00, contentAppAttribution.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, this.A04, this.A06, this.A05, this.A07, this.A0A, this.A03, this.A01, this.A02, this.A09, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0A);
        C51T.A0J(parcel, this.A03);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A02.mValue);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A00, i);
    }
}
