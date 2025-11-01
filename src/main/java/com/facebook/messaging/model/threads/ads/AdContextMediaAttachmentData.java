package com.facebook.messaging.model.threads.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AdContextMediaAttachmentData implements Parcelable {
    public static volatile String A03;
    public static final Parcelable.Creator CREATOR = EDQ.A00(62);
    public String A00;
    public String A01;
    public Set A02;

    public AdContextMediaAttachmentData(String str, String str2, Set set) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A02.contains("graphQLAdContextMediaType")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = "PHOTO";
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
            if (obj instanceof AdContextMediaAttachmentData) {
                AdContextMediaAttachmentData adContextMediaAttachmentData = (AdContextMediaAttachmentData) obj;
                if (!C24750yX.areEqual(A00(), adContextMediaAttachmentData.A00()) || !C24750yX.areEqual(this.A01, adContextMediaAttachmentData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
