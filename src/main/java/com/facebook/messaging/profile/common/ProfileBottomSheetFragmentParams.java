package com.facebook.messaging.profile.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.ECJ;
import p000X.EGL;
import p000X.EnumC131656Hr;
import p000X.EnumC28011By;

/* loaded from: classes7.dex */
public final class ProfileBottomSheetFragmentParams implements Parcelable {
    public static volatile User A08;
    public static final Parcelable.Creator CREATOR = EGL.A00(23);
    public EnumC131656Hr A00;
    public EnumC28011By A01;
    public MigColorScheme A02;
    public User A03;
    public ParcelableSecondaryData A04;
    public String A05;
    public String A06;
    public Set A07;

    public User A00() {
        if (this.A07.contains("user")) {
            return this.A03;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = ECF.A11(AbstractC22352AkD.A0g());
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileBottomSheetFragmentParams) {
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = (ProfileBottomSheetFragmentParams) obj;
                if (!C24750yX.areEqual(this.A02, profileBottomSheetFragmentParams.A02) || !C24750yX.areEqual(this.A05, profileBottomSheetFragmentParams.A05) || !C24750yX.areEqual(this.A04, profileBottomSheetFragmentParams.A04) || this.A01 != profileBottomSheetFragmentParams.A01 || this.A00 != profileBottomSheetFragmentParams.A00 || !C24750yX.areEqual(this.A06, profileBottomSheetFragmentParams.A06) || !C24750yX.areEqual(A00(), profileBottomSheetFragmentParams.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A06, (((C2N6.A04(this.A04, C2N6.A04(this.A05, C2N6.A03(this.A02))) * 31) + AbstractC165647oU.A08(this.A01)) * 31) + ECJ.A01(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        parcel.writeString(this.A05);
        ParcelableSecondaryData parcelableSecondaryData = this.A04;
        if (parcelableSecondaryData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelableSecondaryData.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A06);
        C18P.A0w(parcel, this.A03, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
