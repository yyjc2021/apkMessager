package com.facebook.messaging.media.download.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC209789yZ;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class DownloadPhotosParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(84);
    public final ImmutableList A00;
    public final Integer A01;
    public final boolean A02;
    public final boolean A03;

    public DownloadPhotosParams(ImmutableList immutableList, Integer num, boolean z, boolean z2) {
        C24750yX.A0G(num, 2);
        this.A00 = immutableList;
        this.A01 = num;
        this.A03 = z;
        this.A02 = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DownloadPhotosParams) {
                DownloadPhotosParams downloadPhotosParams = (DownloadPhotosParams) obj;
                if (!C24750yX.areEqual(this.A00, downloadPhotosParams.A00) || this.A01 != downloadPhotosParams.A01 || this.A03 != downloadPhotosParams.A03 || this.A02 != downloadPhotosParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass001.A00(this.A00) * 31;
        Integer num = this.A01;
        return AbstractC93734aB.A00(AbstractC56782gY.A01((iA00 + C18Q.A03(num, AbstractC209789yZ.A01(num))) * 31, this.A03), this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
        parcel.writeString(AbstractC209789yZ.A01(this.A01));
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
