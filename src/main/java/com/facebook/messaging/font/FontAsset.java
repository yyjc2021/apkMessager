package com.facebook.messaging.font;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class FontAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(25);
    public String A00;
    public String A01;
    public String A02;

    @NeverInline
    public FontAsset(String str, String str2, String str3) {
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
