package com.facebook.oxygen.preloads.integration.install.profile;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.profilepic.PicSquare;
import p000X.AbstractC165597oP;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.L8J;

/* loaded from: classes6.dex */
public final class ProfileData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(27);
    public final PicSquare A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public ProfileData(PicSquare picSquare, String str, String str2, String str3) {
        C18P.A1J(str, str2);
        this.A02 = str;
        this.A00 = picSquare;
        this.A01 = str2;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileData) {
                ProfileData profileData = (ProfileData) obj;
                if (!C24750yX.areEqual(this.A02, profileData.A02) || !C24750yX.areEqual(this.A00, profileData.A00) || !C24750yX.areEqual(this.A01, profileData.A01) || !C24750yX.areEqual(this.A03, profileData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, (AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProfileData(profileId=");
        sbA0k.append(this.A02);
        sbA0k.append(", profilePicSquare=");
        sbA0k.append(this.A00);
        sbA0k.append(", profileName=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC165597oP.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
    }
}
