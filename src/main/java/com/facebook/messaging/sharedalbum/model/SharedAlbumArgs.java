package com.facebook.messaging.sharedalbum.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class SharedAlbumArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(36);
    public final long A00;
    public final ThreadKey A01;
    public final Integer A02;
    public final String A03;

    @NeverInline
    public SharedAlbumArgs(ThreadKey threadKey, Integer num, String str, long j) {
        AbstractC22360AkL.A1O(threadKey, num);
        this.A00 = j;
        this.A03 = str;
        this.A01 = threadKey;
        this.A02 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharedAlbumArgs) {
                SharedAlbumArgs sharedAlbumArgs = (SharedAlbumArgs) obj;
                if (this.A00 != sharedAlbumArgs.A00 || !C24750yX.areEqual(this.A03, sharedAlbumArgs.A03) || !C24750yX.areEqual(this.A01, sharedAlbumArgs.A01) || this.A02 != sharedAlbumArgs.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A01, (AbstractC22358AkJ.A03(this.A00) + C18P.A05(this.A03)) * 31);
        int iIntValue = this.A02.intValue();
        return iA03 + AbstractC22353AkE.A04(1 != iIntValue ? "BACK" : "CLOSE", iIntValue);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(1 - this.A02.intValue() != 0 ? "BACK" : "CLOSE");
    }
}
