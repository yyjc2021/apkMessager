package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class SubjectCutout implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(3);
    public final int A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final boolean A05;
    public final String A06;
    public final List A07;

    public SubjectCutout(String str, String str2, String str3, List list, List list2, List list3, int i, boolean z) {
        C24750yX.A0G(str, 2);
        this.A00 = i;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = list;
        this.A04 = list2;
        this.A05 = z;
        this.A07 = list3;
        this.A06 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SubjectCutout) {
                SubjectCutout subjectCutout = (SubjectCutout) obj;
                if (this.A00 != subjectCutout.A00 || !C24750yX.areEqual(this.A01, subjectCutout.A01) || !C24750yX.areEqual(this.A02, subjectCutout.A02) || !C24750yX.areEqual(this.A03, subjectCutout.A03) || !C24750yX.areEqual(this.A04, subjectCutout.A04) || this.A05 != subjectCutout.A05 || !C24750yX.areEqual(this.A07, subjectCutout.A07) || !C24750yX.areEqual(this.A06, subjectCutout.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A07, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, (AnonymousClass001.A04(this.A01, this.A00 * 31) + C18P.A05(this.A02)) * 31)), this.A05)) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SubjectCutout(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", color=");
        sbA0k.append(this.A01);
        sbA0k.append(", thumbnail=");
        sbA0k.append(this.A02);
        sbA0k.append(", boundingBox=");
        sbA0k.append(this.A03);
        sbA0k.append(", center=");
        sbA0k.append(this.A04);
        sbA0k.append(", isSelected=");
        sbA0k.append(this.A05);
        sbA0k.append(", keyframes=");
        sbA0k.append(this.A07);
        sbA0k.append(", tag=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A03);
        while (itA12.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA12);
        }
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A04);
        while (itA122.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA122);
        }
        parcel.writeInt(this.A05 ? 1 : 0);
        Iterator itA123 = AbstractC22359AkK.A12(parcel, this.A07);
        while (itA123.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA123, i);
        }
        parcel.writeString(this.A06);
    }
}
