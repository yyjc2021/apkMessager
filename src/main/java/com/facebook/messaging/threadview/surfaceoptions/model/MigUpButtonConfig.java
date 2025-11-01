package com.facebook.messaging.threadview.surfaceoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C61592qo;
import p000X.EnumC34121dP;

/* loaded from: classes2.dex */
public final class MigUpButtonConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(59);
    public final EnumC34121dP A00;

    public MigUpButtonConfig(EnumC34121dP enumC34121dP) {
        this.A00 = enumC34121dP;
    }

    @NeverInline
    public MigUpButtonConfig(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = EnumC34121dP.values()[parcel.readInt()];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MigUpButtonConfig) && this.A00 == ((MigUpButtonConfig) obj).A00);
    }

    public int hashCode() {
        EnumC34121dP enumC34121dP = this.A00;
        return (enumC34121dP == null ? -1 : enumC34121dP.ordinal()) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00.ordinal());
    }
}
