package com.facebook.messaging.communitymessaging.events.extension;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Calendar;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.Pi7;

/* loaded from: classes6.dex */
public final class LegacyCommunityEventExtensionParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(22);
    public long A00;
    public Pi7 A01;
    public ThreadKey A02;
    public String A03;
    public String A04;
    public Calendar A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LegacyCommunityEventExtensionParams) {
                LegacyCommunityEventExtensionParams legacyCommunityEventExtensionParams = (LegacyCommunityEventExtensionParams) obj;
                if (this.A00 != legacyCommunityEventExtensionParams.A00 || !C24750yX.areEqual(this.A02, legacyCommunityEventExtensionParams.A02) || this.A01 != legacyCommunityEventExtensionParams.A01 || !C24750yX.areEqual(this.A05, legacyCommunityEventExtensionParams.A05) || !C24750yX.areEqual(this.A03, legacyCommunityEventExtensionParams.A03) || !C24750yX.areEqual(this.A04, legacyCommunityEventExtensionParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AbstractC22358AkJ.A03(this.A00))) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A04);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A02, i);
        C18N.A1D(parcel, this.A01);
        parcel.writeSerializable(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
