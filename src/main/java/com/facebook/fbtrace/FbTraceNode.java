package com.facebook.fbtrace;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass066;
import p000X.C0RU;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class FbTraceNode implements Parcelable {
    public static final FbTraceNode A03 = new FbTraceNode("invalid_id", "invalid_id", "invalid_id");
    public static final Parcelable.Creator CREATOR = new C4M6(1);
    public final String A00;
    public final String A01;
    public final String A02;

    public FbTraceNode(String str, String str2, String str3) {
        if (str == null) {
            AnonymousClass066.A00(str);
        } else {
            if (str2 != null) {
                this.A02 = str;
                this.A00 = str2;
                this.A01 = str3;
                return;
            }
            AnonymousClass066.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public String A00() {
        return AbstractC10760Rg.A0Z(this.A02, this.A00);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
