package com.facebook.messaging.games.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.C52V;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GamesStartConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(28);
    public C52V A00;
    public ThreadKey A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;

    public GamesStartConfig(C52V c52v, ThreadKey threadKey, ImmutableList immutableList, ImmutableMap immutableMap, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z, boolean z2) {
        this.A0C = str9;
        this.A01 = threadKey;
        this.A0G = str13;
        this.A0E = str11;
        this.A09 = str6;
        this.A0M = z2;
        this.A0L = z;
        this.A00 = c52v;
        this.A0K = str17;
        this.A0J = str16;
        this.A03 = immutableMap;
        this.A02 = immutableList;
        this.A0D = str10;
        this.A0F = str12;
        this.A0H = str14;
        this.A06 = str3;
        this.A07 = str4;
        this.A08 = str5;
        this.A05 = str2;
        this.A04 = str;
        this.A0A = str7;
        this.A0B = str8;
        this.A0I = str15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GamesStartConfig) {
                GamesStartConfig gamesStartConfig = (GamesStartConfig) obj;
                if (this.A0M != gamesStartConfig.A0M || this.A0L != gamesStartConfig.A0L || !C24750yX.areEqual(this.A0C, gamesStartConfig.A0C) || !C24750yX.areEqual(this.A0D, gamesStartConfig.A0D) || !C24750yX.areEqual(this.A01, gamesStartConfig.A01) || !C24750yX.areEqual(this.A0G, gamesStartConfig.A0G) || !C24750yX.areEqual(this.A0E, gamesStartConfig.A0E) || !C24750yX.areEqual(this.A09, gamesStartConfig.A09) || !C24750yX.areEqual(this.A0K, gamesStartConfig.A0K) || !C24750yX.areEqual(this.A0J, gamesStartConfig.A0J) || !C24750yX.areEqual(this.A03, gamesStartConfig.A03) || !C24750yX.areEqual(this.A02, gamesStartConfig.A02) || !C24750yX.areEqual(this.A0F, gamesStartConfig.A0F) || !C24750yX.areEqual(this.A0H, gamesStartConfig.A0H) || !C24750yX.areEqual(this.A06, gamesStartConfig.A06) || !C24750yX.areEqual(this.A07, gamesStartConfig.A07) || !C24750yX.areEqual(this.A08, gamesStartConfig.A08) || !C24750yX.areEqual(this.A05, gamesStartConfig.A05) || !C24750yX.areEqual(this.A04, gamesStartConfig.A04) || !C24750yX.areEqual(this.A0A, gamesStartConfig.A0A) || !C24750yX.areEqual(this.A0B, gamesStartConfig.A0B) || !C24750yX.areEqual(this.A0I, gamesStartConfig.A0I)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0C, this.A0D, this.A01, this.A0G, this.A0E, this.A09, Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0L), this.A0K, this.A0J, this.A03, this.A02, this.A0F, this.A0H, this.A06, this.A07, this.A08, this.A05, this.A04, this.A0A, this.A0B, this.A0I});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0C);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A09);
        parcel.writeByte(this.A0M ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0L ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeMap(this.A03);
        parcel.writeList(this.A02);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0I);
    }
}
