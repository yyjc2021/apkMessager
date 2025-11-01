package com.facebook.graphql.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SponsoredImpression implements Parcelable {
    public static final SponsoredImpression A09 = new SponsoredImpression();
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(93);

    @JsonIgnore
    public int A00;

    @JsonIgnore
    public int A01;

    @JsonIgnore
    public int A02;

    @JsonIgnore
    public List A03;

    @JsonIgnore
    public boolean A04;

    @JsonIgnore
    public boolean A05;

    @JsonIgnore
    public boolean A06;

    @JsonIgnore
    public boolean A07;

    @JsonIgnore
    public boolean A08;

    public SponsoredImpression(int i) {
        this.A07 = false;
        this.A08 = false;
        this.A01 = 0;
        this.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeList(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }

    public SponsoredImpression() {
        this(0);
        this.A03 = AnonymousClass001.A0t();
        this.A04 = false;
        this.A05 = false;
        this.A02 = 0;
        this.A06 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
