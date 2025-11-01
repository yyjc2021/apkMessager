package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MontageBirthdayBucketPreview extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(80);
    public final User A00;
    public final String A01;
    public final String A02;

    public MontageBirthdayBucketPreview(User user, String str, String str2) {
        C18P.A1I(user, str);
        this.A00 = user;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageBirthdayBucketPreview) {
                MontageBirthdayBucketPreview montageBirthdayBucketPreview = (MontageBirthdayBucketPreview) obj;
                if (!C24750yX.areEqual(this.A00, montageBirthdayBucketPreview.A00) || !C24750yX.areEqual(this.A02, montageBirthdayBucketPreview.A02) || !C24750yX.areEqual(this.A01, montageBirthdayBucketPreview.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, C18N.A06(this.A00)) + C18P.A05(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
