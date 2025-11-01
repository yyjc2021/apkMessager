package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class IABAdsStateRestorationDataExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(11);
    public String A01 = null;
    public C066307b A04 = null;
    public List A02 = null;
    public List A03 = null;
    public Integer A00 = null;

    public IABAdsStateRestorationDataExtension() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABAdsStateRestorationDataExtension) {
                IABAdsStateRestorationDataExtension iABAdsStateRestorationDataExtension = (IABAdsStateRestorationDataExtension) obj;
                if (!C24750yX.areEqual(this.A01, iABAdsStateRestorationDataExtension.A01) || !C24750yX.areEqual(this.A04, iABAdsStateRestorationDataExtension.A04) || !C24750yX.areEqual(this.A02, iABAdsStateRestorationDataExtension.A02) || !C24750yX.areEqual(this.A03, iABAdsStateRestorationDataExtension.A03) || !C24750yX.areEqual(this.A00, iABAdsStateRestorationDataExtension.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C18P.A05(this.A01) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABAdsStateRestorationDataExtension(adId=");
        sbA0k.append(this.A01);
        sbA0k.append(", resetToFeedTimerOverrideRange=");
        sbA0k.append(this.A04);
        sbA0k.append(", resetToFeedEligibleSurfaces=");
        sbA0k.append(this.A02);
        sbA0k.append(", resetToFeedOverrideTriggers=");
        sbA0k.append(this.A03);
        sbA0k.append(", minDwellTimeToAvoidResetToFeed=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        C066307b c066307b = this.A04;
        if (c066307b == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(c066307b.A00);
            parcel.writeInt(c066307b.A01);
        }
        parcel.writeStringList(this.A02);
        parcel.writeStringList(this.A03);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC44814L6t.A16(parcel, num);
        }
    }
}
