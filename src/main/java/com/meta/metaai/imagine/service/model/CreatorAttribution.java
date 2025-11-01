package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class CreatorAttribution implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(44);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreatorAttribution) {
                CreatorAttribution creatorAttribution = (CreatorAttribution) obj;
                if (!C24750yX.areEqual(this.A00, creatorAttribution.A00) || !C24750yX.areEqual(this.A01, creatorAttribution.A01) || !C24750yX.areEqual(this.A02, creatorAttribution.A02) || this.A03 != creatorAttribution.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)) + C18P.A05(this.A02)) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreatorAttribution(id=");
        AbstractC36440HSv.A1G(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", profilePicUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", isVerified=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
