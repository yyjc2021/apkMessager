package com.facebook.p116ui.emoji.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC681738u;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class EmojiSet implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(56);
    public int A00;
    public int A01;
    public int A02;
    public Metadata A03;

    public final class Metadata implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C51248OoS(57);
        public EnumC681738u A00;
        public List A01;

        @NeverInline
        public Metadata(EnumC681738u enumC681738u, List list) {
            C18P.A1I(enumC681738u, list);
            this.A00 = enumC681738u;
            this.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00.value);
            parcel.writeList(this.A01);
        }
    }

    @NeverInline
    public EmojiSet(Metadata metadata, int i, int i2, int i3) {
        this.A03 = metadata;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public final boolean A00() {
        return this.A03.A00 == EnumC681738u.A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02);
    }
}
