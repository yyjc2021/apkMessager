package com.facebook.messaging.quicksnap.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.EGL;
import p000X.HHS;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapAudience extends C0JW implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = EGL.A00(40);

    public final class Companion {
        public final C47R serializer() {
            return HHS.A00;
        }
    }

    public MsgrQuicksnapAudience(String str, String str2, String str3, String str4, boolean z) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A05 = z;
        this.A03 = str4;
        this.A04 = str4 != null ? str4 : str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapAudience) {
                MsgrQuicksnapAudience msgrQuicksnapAudience = (MsgrQuicksnapAudience) obj;
                if (!C24750yX.areEqual(this.A00, msgrQuicksnapAudience.A00) || !C24750yX.areEqual(this.A01, msgrQuicksnapAudience.A01) || !C24750yX.areEqual(this.A02, msgrQuicksnapAudience.A02) || this.A05 != msgrQuicksnapAudience.A05 || !C24750yX.areEqual(this.A03, msgrQuicksnapAudience.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((((AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31, this.A05) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
