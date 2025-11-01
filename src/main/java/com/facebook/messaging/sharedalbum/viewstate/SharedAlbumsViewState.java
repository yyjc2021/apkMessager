package com.facebook.messaging.sharedalbum.viewstate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC33339Fnu;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class SharedAlbumsViewState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(43);
    public Integer A00;
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharedAlbumsViewState) {
                SharedAlbumsViewState sharedAlbumsViewState = (SharedAlbumsViewState) obj;
                if (this.A00 != sharedAlbumsViewState.A00 || !C24750yX.areEqual(this.A01, sharedAlbumsViewState.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18N.A07(this.A01, C18Q.A03(num, AbstractC33339Fnu.A00(num)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(AbstractC33339Fnu.A00(this.A00));
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A01);
        while (itA12.hasNext()) {
            ((SharedAlbumViewState) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
