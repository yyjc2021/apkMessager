package com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165597oP;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC56782gY;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L8J;

/* loaded from: classes6.dex */
public final class RestrictUserBottomSheetUserModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(1);
    public final long A00;
    public final User A01;
    public final UserKey A02;
    public final String A03;
    public final boolean A04;

    public RestrictUserBottomSheetUserModel(User user, UserKey userKey, String str, long j, boolean z) {
        C24750yX.A0J(userKey, str);
        this.A00 = j;
        this.A02 = userKey;
        this.A03 = str;
        this.A04 = z;
        this.A01 = user;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RestrictUserBottomSheetUserModel) {
                RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = (RestrictUserBottomSheetUserModel) obj;
                if (this.A00 != restrictUserBottomSheetUserModel.A00 || !C24750yX.areEqual(this.A02, restrictUserBottomSheetUserModel.A02) || !C24750yX.areEqual(this.A03, restrictUserBottomSheetUserModel.A03) || this.A04 != restrictUserBottomSheetUserModel.A04 || !C24750yX.areEqual(this.A01, restrictUserBottomSheetUserModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A02, AbstractC22358AkJ.A03(this.A00))), this.A04) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RestrictUserBottomSheetUserModel(id=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(53));
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC165597oP.A00(58));
        sbA0k.append(this.A03);
        sbA0k.append(", isRestrictedByViewer=");
        sbA0k.append(this.A04);
        sbA0k.append(", user=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeParcelable(this.A01, i);
    }
}
