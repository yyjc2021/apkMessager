package com.facebook.bugreporter.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class BugReportExtraData implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(72);
    public BugReportExtraDataInternal A00;

    public BugReportExtraData(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        BugReportExtraDataInternal bugReportExtraDataInternal = new BugReportExtraDataInternal();
        bugReportExtraDataInternal.A00 = bool3;
        bugReportExtraDataInternal.A01 = bool2;
        bugReportExtraDataInternal.A02 = bool;
        bugReportExtraDataInternal.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = bugReportExtraDataInternal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((BugReportExtraData) obj).A00);
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BugReportExtraData{mExtraDataInternal=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
