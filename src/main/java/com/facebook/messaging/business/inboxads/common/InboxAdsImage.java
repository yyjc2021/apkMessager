package com.facebook.messaging.business.inboxads.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C7ZP;

/* loaded from: classes4.dex */
public final class InboxAdsImage implements Parcelable {
    public static volatile Uri A04;
    public static final Parcelable.Creator CREATOR = new C186178pZ(16);
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Set A03;

    public InboxAdsImage(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A00 = parcel.readInt();
        this.A02 = parcel.readInt() == 0 ? null : (Uri) parcel.readParcelable(classLoaderA0Q);
        this.A01 = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        int iA02 = 0;
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A03 = Collections.unmodifiableSet(hashSetA0x);
    }

    public Uri A00() {
        if (this.A03.contains(TraceFieldType.Uri)) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    A04 = uri;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsImage) {
                InboxAdsImage inboxAdsImage = (InboxAdsImage) obj;
                if (this.A00 != inboxAdsImage.A00 || !C24750yX.areEqual(A00(), inboxAdsImage.A00()) || this.A01 != inboxAdsImage.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(A00(), this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        Uri uri = this.A02;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public InboxAdsImage(C7ZP c7zp) {
        this.A00 = c7zp.A00;
        this.A02 = c7zp.A02;
        this.A01 = c7zp.A01;
        this.A03 = Collections.unmodifiableSet(c7zp.A03);
    }
}
