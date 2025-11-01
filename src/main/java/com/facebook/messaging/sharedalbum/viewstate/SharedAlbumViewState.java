package com.facebook.messaging.sharedalbum.viewstate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class SharedAlbumViewState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(42);
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public String A05;
    public List A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharedAlbumViewState) {
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj;
                if (!C24750yX.areEqual(this.A05, sharedAlbumViewState.A05) || this.A02 != sharedAlbumViewState.A02 || this.A04 != sharedAlbumViewState.A04 || this.A01 != sharedAlbumViewState.A01 || this.A03 != sharedAlbumViewState.A03 || !C24750yX.areEqual(this.A06, sharedAlbumViewState.A06) || this.A00 != sharedAlbumViewState.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A06, AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A02, AbstractC93734aB.A03(this.A05)))))) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A03);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A06);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeInt(this.A00);
    }
}
