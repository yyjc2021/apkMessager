package com.facebook.xapp.messaging.threadview.model.xma.citations;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class AISearchSource extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(82);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    @NeverInline
    public AISearchSource(String str, String str2, String str3, String str4, String str5) {
        C18P.A1J(str, str3);
        this.A04 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A00 = str4;
        this.A01 = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AISearchSource) {
                AISearchSource aISearchSource = (AISearchSource) obj;
                if (!C24750yX.areEqual(this.A04, aISearchSource.A04) || !C24750yX.areEqual(this.A03, aISearchSource.A03) || !C24750yX.areEqual(this.A02, aISearchSource.A02) || !C24750yX.areEqual(this.A00, aISearchSource.A00) || !C24750yX.areEqual(this.A01, aISearchSource.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A02, (AbstractC93734aB.A03(this.A04) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
