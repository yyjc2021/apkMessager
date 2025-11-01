package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class SpotlightItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(56);
    public final String A00;
    public final String A01;
    public final List A02;
    public final List A03;
    public final boolean A04;

    public SpotlightItem(String str, String str2, List list, List list2, boolean z) {
        C18P.A1K(list, list2);
        this.A01 = str;
        this.A00 = str2;
        this.A04 = z;
        this.A02 = list;
        this.A03 = list2;
    }

    public final boolean A00() {
        List list = this.A02;
        if (list.isEmpty()) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!C24750yX.areEqual(((ImagineSuggestion) it.next()).A08, ((ImagineSuggestion) AbstractC12100Xa.A0U(list)).A08)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SpotlightItem) {
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                if (!C24750yX.areEqual(this.A01, spotlightItem.A01) || !C24750yX.areEqual(this.A00, spotlightItem.A00) || this.A04 != spotlightItem.A04 || !C24750yX.areEqual(this.A02, spotlightItem.A02) || !C24750yX.areEqual(this.A03, spotlightItem.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(((C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A04)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpotlightItem(title=");
        sbA0k.append(this.A01);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A00);
        sbA0k.append(", showProfilePic=");
        sbA0k.append(this.A04);
        sbA0k.append(", imagineSuggestions=");
        sbA0k.append(this.A02);
        sbA0k.append(", supplementalIcebreakers=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A02);
        while (itA12.hasNext()) {
            ((ImagineSuggestion) itA12.next()).writeToParcel(parcel, i);
        }
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A03);
        while (itA122.hasNext()) {
            ((ImagineSuggestion) itA122.next()).writeToParcel(parcel, i);
        }
    }
}
