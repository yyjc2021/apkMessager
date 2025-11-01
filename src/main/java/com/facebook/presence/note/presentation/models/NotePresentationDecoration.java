package com.facebook.presence.note.presentation.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC18130li;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C31769EsM;
import p000X.C44839L7x;
import p000X.EnumC32444FKl;
import p000X.EnumC32445FKm;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NotePresentationDecoration extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(9);
    public final float A00;
    public final float A01;
    public final float A02;
    public final EnumC32444FKl A03;
    public final EnumC32445FKm A04;
    public final Float A05;
    public final Float A06;
    public final Integer A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final float A0B;
    public final float A0C;
    public final Integer A0D;

    public NotePresentationDecoration(EnumC32444FKl enumC32444FKl, EnumC32445FKm enumC32445FKm, Float f, Float f2, Integer num, Integer num2, String str, String str2, String str3, float f3, float f4, float f5, float f6, float f7) {
        C18P.A1I(enumC32444FKl, enumC32445FKm);
        this.A03 = enumC32444FKl;
        this.A04 = enumC32445FKm;
        this.A0B = f3;
        this.A0C = f4;
        this.A00 = f5;
        this.A01 = f6;
        this.A02 = f7;
        this.A08 = str;
        this.A0A = str2;
        this.A06 = f;
        this.A05 = f2;
        this.A07 = num;
        this.A09 = str3;
        this.A0D = num2;
    }

    public final C31769EsM A00() {
        EnumC32444FKl enumC32444FKl = this.A03;
        EnumC32445FKm enumC32445FKm = this.A04;
        Float fValueOf = Float.valueOf(this.A0B);
        Float fValueOf2 = Float.valueOf(this.A0C);
        Float fValueOf3 = Float.valueOf(this.A00);
        Float fValueOf4 = Float.valueOf(this.A01);
        Float fValueOf5 = Float.valueOf(this.A02);
        String str = this.A08;
        String str2 = this.A0A;
        Float f = this.A06;
        Float f2 = this.A05;
        Integer num = this.A07;
        String str3 = this.A09;
        Integer num2 = this.A0D;
        C31769EsM c31769EsM = new C31769EsM();
        c31769EsM.A00 = enumC32444FKl;
        c31769EsM.A01 = enumC32445FKm;
        c31769EsM.A02 = fValueOf;
        c31769EsM.A03 = fValueOf2;
        c31769EsM.A05 = fValueOf3;
        c31769EsM.A06 = fValueOf4;
        c31769EsM.A07 = fValueOf5;
        c31769EsM.A0B = str;
        c31769EsM.A0D = str2;
        c31769EsM.A08 = f;
        c31769EsM.A04 = f2;
        c31769EsM.A09 = num;
        c31769EsM.A0C = str3;
        c31769EsM.A0A = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31769EsM;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01() {
        String str;
        boolean z;
        int iOrdinal = this.A03.ordinal();
        if (iOrdinal == 2 || iOrdinal == 0) {
            String str2 = this.A08;
            return (str2 == null || AbstractC18130li.A0Q(str2) || (str = this.A0A) == null || AbstractC18130li.A0Q(str)) ? false : true;
        }
        if (iOrdinal != 1) {
            throw C18N.A16();
        }
        String str3 = this.A09;
        if (str3 != null) {
            z = AbstractC18130li.A0Q(str3);
        }
        return !z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePresentationDecoration) {
                NotePresentationDecoration notePresentationDecoration = (NotePresentationDecoration) obj;
                if (this.A03 != notePresentationDecoration.A03 || this.A04 != notePresentationDecoration.A04 || Float.compare(this.A0B, notePresentationDecoration.A0B) != 0 || Float.compare(this.A0C, notePresentationDecoration.A0C) != 0 || Float.compare(this.A00, notePresentationDecoration.A00) != 0 || Float.compare(this.A01, notePresentationDecoration.A01) != 0 || Float.compare(this.A02, notePresentationDecoration.A02) != 0 || !C24750yX.areEqual(this.A08, notePresentationDecoration.A08) || !C24750yX.areEqual(this.A0A, notePresentationDecoration.A0A) || !C24750yX.areEqual(this.A06, notePresentationDecoration.A06) || !C24750yX.areEqual(this.A05, notePresentationDecoration.A05) || !C24750yX.areEqual(this.A07, notePresentationDecoration.A07) || !C24750yX.areEqual(this.A09, notePresentationDecoration.A09) || !C24750yX.areEqual(this.A0D, notePresentationDecoration.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AnonymousClass002.A03(this.A04, C18N.A06(this.A03)), this.A0B), this.A0C), this.A00), this.A01), this.A02) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A09)) * 31) + AbstractC93734aB.A02(this.A0D);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A03);
        C18N.A1D(parcel, this.A04);
        parcel.writeFloat(this.A0B);
        parcel.writeFloat(this.A0C);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0A);
        Float f = this.A06;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        Float f2 = this.A05;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f2.floatValue());
        }
        C18P.A0y(parcel, this.A07);
        parcel.writeString(this.A09);
        Integer num = this.A0D;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }
}
