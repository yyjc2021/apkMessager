package com.facebook.payments.invoice.creation.p087v2.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;

/* loaded from: classes9.dex */
public final class SourcedImagesData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(17);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SourcedImagesData) {
                SourcedImagesData sourcedImagesData = (SourcedImagesData) obj;
                if (!C24750yX.areEqual(this.A00, sourcedImagesData.A00) || !C24750yX.areEqual(this.A01, sourcedImagesData.A01) || !C24750yX.areEqual(this.A02, sourcedImagesData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ImageData) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((ImageData) c4ggA0a2.next(), i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((ImageData) c4ggA0a3.next(), i);
        }
    }
}
