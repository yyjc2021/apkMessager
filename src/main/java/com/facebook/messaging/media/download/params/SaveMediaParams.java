package com.facebook.messaging.media.download.params;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.file.FileLocationScopeParcelable;
import p000X.AbstractC209789yZ;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class SaveMediaParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(87);
    public Uri A00;
    public FileLocationScopeParcelable A01 = null;
    public Integer A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    public SaveMediaParams(Uri uri, Integer num, String str, String str2, boolean z, boolean z2) {
        this.A02 = num;
        this.A00 = uri;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = str2;
        this.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SaveMediaParams) {
                SaveMediaParams saveMediaParams = (SaveMediaParams) obj;
                if (this.A02 != saveMediaParams.A02 || !C24750yX.areEqual(this.A00, saveMediaParams.A00) || !C24750yX.areEqual(this.A01, saveMediaParams.A01) || this.A05 != saveMediaParams.A05 || this.A06 != saveMediaParams.A06 || !C24750yX.areEqual(this.A04, saveMediaParams.A04) || !C24750yX.areEqual(this.A03, saveMediaParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A02;
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01((((((num == null ? 0 : C18Q.A03(num, AbstractC209789yZ.A01(num))) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A05), this.A06) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Integer num = this.A02;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(AbstractC209789yZ.A01(num));
        }
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
