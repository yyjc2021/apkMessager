package com.facebook.presence.note.music.musicpicker.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC165617oR;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.C47R;

@Serializable(with = MusicDataSerializer.class)
/* loaded from: classes7.dex */
public final class MusicData extends C0JW implements Parcelable {
    public final long A00;
    public final long A01;
    public final Long A02;
    public final Long A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C44839L7x(6);

    public final class Companion {
        public final C47R serializer() {
            return MusicDataSerializer.A00;
        }
    }

    public MusicData(Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, long j2, boolean z, boolean z2, boolean z3) {
        AbstractC93764aE.A0k(2, str, str2, str3);
        AbstractC165617oR.A1V(str5, 6, str6);
        this.A01 = j;
        this.A0C = str;
        this.A0B = str2;
        this.A09 = str3;
        this.A08 = str4;
        this.A0A = str5;
        this.A02 = l;
        this.A03 = l2;
        this.A04 = l3;
        this.A00 = j2;
        this.A07 = str6;
        this.A0E = z;
        this.A0D = z2;
        this.A05 = str7;
        this.A0F = z3;
        this.A06 = str8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof MusicData)) {
                return false;
            }
            MusicData musicData = (MusicData) obj;
            if (this.A01 != musicData.A01 || !C24750yX.areEqual(this.A0C, musicData.A0C) || !C24750yX.areEqual(this.A0B, musicData.A0B) || !C24750yX.areEqual(this.A09, musicData.A09) || !C24750yX.areEqual(this.A08, musicData.A08) || !C24750yX.areEqual(this.A0A, musicData.A0A) || !C24750yX.areEqual(this.A02, musicData.A02) || !C24750yX.areEqual(this.A03, musicData.A03) || !C24750yX.areEqual(this.A04, musicData.A04) || this.A00 != musicData.A00 || this.A0E != musicData.A0E || this.A0D != musicData.A0D || !C24750yX.areEqual(this.A05, musicData.A05) || this.A0F != musicData.A0F || !C24750yX.areEqual(this.A06, musicData.A06)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        return AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A04(this.A07, AnonymousClass002.A01(this.A00, (((((AnonymousClass001.A04(this.A0A, (AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A0B, AnonymousClass001.A04(this.A0C, ((int) (j ^ (j >>> 32))) * 31))) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31)), this.A0E), this.A0D) + C18P.A05(this.A05)) * 31, this.A0F) + AbstractC93734aB.A04(this.A06);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0A);
        C18P.A0z(parcel, this.A02);
        C18P.A0z(parcel, this.A03);
        C18P.A0z(parcel, this.A04);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeString(this.A06);
    }
}
