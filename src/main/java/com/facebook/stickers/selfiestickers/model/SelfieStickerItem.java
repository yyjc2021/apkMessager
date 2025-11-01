package com.facebook.stickers.selfiestickers.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class SelfieStickerItem implements Parcelable {
    public static volatile Uri A03;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(9);
    public Uri A00;
    public String A01;
    public Set A02;

    private Uri A00() {
        if (this.A02.contains("previewImageUri")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    A03 = uri;
                }
            }
        }
        return A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SelfieStickerItem) {
                SelfieStickerItem selfieStickerItem = (SelfieStickerItem) obj;
                if (!C24750yX.areEqual(this.A01, selfieStickerItem.A01) || !C24750yX.areEqual(A00(), selfieStickerItem.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        AbstractC44815L6u.A0w(parcel, this.A00, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
