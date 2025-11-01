package com.facebook.xapp.messaging.threadview.model.photo;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RefreshableMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(79);
    public Long A00;
    public String A01;
    public String A02;

    public RefreshableMedia(Long l, String str, String str2) {
        this.A00 = l;
        this.A01 = str;
        this.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RefreshableMedia) {
                RefreshableMedia refreshableMedia = (RefreshableMedia) obj;
                if (!C24750yX.areEqual(this.A00, refreshableMedia.A00) || !C24750yX.areEqual(this.A01, refreshableMedia.A01) || !C24750yX.areEqual(this.A02, refreshableMedia.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RefreshableMedia{expirationTimeInMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", fallbackUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", url=");
        return AbstractC165647oU.A0b(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0z(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
