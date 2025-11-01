package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C41638Jku;
import p000X.C4GG;
import p000X.ECE;
import p000X.HVy;
import p000X.InterfaceC44624Kzi;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LocationSharingPresenterState implements Parcelable, InterfaceC44624Kzi {
    public static final Parcelable.Creator CREATOR = HVy.A00(8);
    public int A00;
    public long A01;
    public Address A02;
    public LiveLocationSession A03;
    public Location A04;
    public Location A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public LocationSharingPresenterState(C41638Jku c41638Jku) {
        ImmutableList immutableList = c41638Jku.A06;
        C2N6.A07(immutableList, "addedSharerIds");
        this.A06 = immutableList;
        this.A04 = c41638Jku.A04;
        this.A01 = c41638Jku.A01;
        this.A03 = c41638Jku.A03;
        this.A02 = c41638Jku.A02;
        this.A0D = c41638Jku.A0D;
        this.A05 = c41638Jku.A05;
        ImmutableList immutableList2 = c41638Jku.A07;
        C2N6.A07(immutableList2, "pointsOfInterest");
        this.A07 = immutableList2;
        ImmutableList immutableList3 = c41638Jku.A08;
        C2N6.A07(immutableList3, "removedSharerIds");
        this.A08 = immutableList3;
        this.A00 = c41638Jku.A00;
        this.A0B = c41638Jku.A0B;
        ImmutableList immutableList4 = c41638Jku.A09;
        C2N6.A07(immutableList4, "sharers");
        this.A09 = immutableList4;
        ImmutableList immutableList5 = c41638Jku.A0A;
        C2N6.A07(immutableList5, "updatedSharerIds");
        this.A0A = immutableList5;
        String str = c41638Jku.A0C;
        C2N6.A07(str, "userId");
        this.A0C = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LocationSharingPresenterState) {
                LocationSharingPresenterState locationSharingPresenterState = (LocationSharingPresenterState) obj;
                if (!C24750yX.areEqual(this.A06, locationSharingPresenterState.A06) || !C24750yX.areEqual(this.A04, locationSharingPresenterState.A04) || this.A01 != locationSharingPresenterState.A01 || !C24750yX.areEqual(this.A03, locationSharingPresenterState.A03) || !C24750yX.areEqual(this.A02, locationSharingPresenterState.A02) || this.A0D != locationSharingPresenterState.A0D || !C24750yX.areEqual(this.A05, locationSharingPresenterState.A05) || !C24750yX.areEqual(this.A07, locationSharingPresenterState.A07) || !C24750yX.areEqual(this.A08, locationSharingPresenterState.A08) || this.A00 != locationSharingPresenterState.A00 || !C24750yX.areEqual(this.A0B, locationSharingPresenterState.A0B) || !C24750yX.areEqual(this.A09, locationSharingPresenterState.A09) || !C24750yX.areEqual(this.A0A, locationSharingPresenterState.A0A) || !C24750yX.areEqual(this.A0C, locationSharingPresenterState.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A0B, (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A04, C2N6.A03(this.A06)), this.A01))), this.A0D)))) * 31) + this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationSharingPresenterState{addedSharerIds=");
        sbA0k.append(this.A06);
        sbA0k.append(", currentLocation=");
        sbA0k.append(this.A04);
        sbA0k.append(", currentTimeMillis=");
        sbA0k.append(this.A01);
        sbA0k.append(", liveLocationSession=");
        sbA0k.append(this.A03);
        sbA0k.append(", mapAddress=");
        sbA0k.append(this.A02);
        sbA0k.append(", mapDragging=");
        sbA0k.append(this.A0D);
        sbA0k.append(", mapLocation=");
        sbA0k.append(this.A05);
        sbA0k.append(", pointsOfInterest=");
        sbA0k.append(this.A07);
        sbA0k.append(", removedSharerIds=");
        sbA0k.append(this.A08);
        sbA0k.append(", selectedPointOfInterestIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", selectedSharerId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", sharers=");
        sbA0k.append(this.A09);
        sbA0k.append(", updatedSharerIds=");
        sbA0k.append(this.A0A);
        sbA0k.append(ECE.A00(95));
        return AbstractC165647oU.A0b(this.A0C, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A06);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A0w(parcel, this.A04, i);
        parcel.writeLong(this.A01);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A0D ? 1 : 0);
        C18P.A0w(parcel, this.A05, i);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A07);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((PointOfInterest) c4ggA0a2.next(), i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A08);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A0B);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A09);
        while (c4ggA0a4.hasNext()) {
            parcel.writeParcelable((LiveLocationSharer) c4ggA0a4.next(), i);
        }
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a5.hasNext()) {
            C18O.A0z(parcel, c4ggA0a5);
        }
        parcel.writeString(this.A0C);
    }
}
