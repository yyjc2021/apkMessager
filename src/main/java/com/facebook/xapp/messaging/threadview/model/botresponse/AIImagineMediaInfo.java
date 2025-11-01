package com.facebook.xapp.messaging.threadview.model.botresponse;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.EnumC198359Yq;

/* loaded from: classes5.dex */
public final class AIImagineMediaInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(64);
    public final EnumC198359Yq A00;
    public final Long A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    public AIImagineMediaInfo(EnumC198359Yq enumC198359Yq, Long l, String str, boolean z, boolean z2) {
        C24750yX.A0G(enumC198359Yq, 4);
        this.A01 = l;
        this.A04 = z;
        this.A03 = z2;
        this.A00 = enumC198359Yq;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AIImagineMediaInfo) {
                AIImagineMediaInfo aIImagineMediaInfo = (AIImagineMediaInfo) obj;
                if (!C24750yX.areEqual(this.A01, aIImagineMediaInfo.A01) || this.A04 != aIImagineMediaInfo.A04 || this.A03 != aIImagineMediaInfo.A03 || this.A00 != aIImagineMediaInfo.A00 || !C24750yX.areEqual(this.A02, aIImagineMediaInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A00(this.A01) * 31, this.A04), this.A03)) + AbstractC93734aB.A04(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A02);
    }
}
