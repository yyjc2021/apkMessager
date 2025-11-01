package com.facebook.messaging.msys.thread.componentcreator.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import p000X.AbstractC165597oP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C74E;
import p000X.EnumC28021Bz;

/* loaded from: classes4.dex */
public final class ThreadViewAiBotParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A10;
    public static final Parcelable.Creator CREATOR = new C186178pZ(52);
    public final C74E A00;
    public final ThreadThemeInfo A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final Long A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final EnumC28021Bz A0h;
    public final Integer A0i;
    public final Integer A0j;
    public final Integer A0k;
    public final Long A0l;
    public final String A0m;
    public final String A0n;
    public final ArrayList A0o;
    public final boolean A0p;
    public final boolean A0q;
    public final boolean A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean A0u;
    public final boolean A0v;
    public final boolean A0w;
    public final boolean A0x;
    public final boolean A0y;
    public final boolean A0z;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A10 = new AnonymousClass289(ThreadViewAiBotParamsMetadata.class, null);
    }

    public ThreadViewAiBotParamsMetadata(EnumC28021Bz enumC28021Bz, C74E c74e, ThreadThemeInfo threadThemeInfo, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38) {
        C24750yX.A0G(c74e, 6);
        this.A0U = z;
        this.A0e = z2;
        this.A0T = z3;
        this.A0c = z4;
        this.A0h = enumC28021Bz;
        this.A00 = c74e;
        this.A0I = z5;
        this.A05 = num;
        this.A0N = z6;
        this.A0W = z7;
        this.A0L = z8;
        this.A0M = z9;
        this.A0X = z10;
        this.A06 = l;
        this.A0v = z11;
        this.A0w = z12;
        this.A0n = str;
        this.A0F = str2;
        this.A0E = str3;
        this.A0m = str4;
        this.A0u = z13;
        this.A0H = z14;
        this.A0r = z15;
        this.A0q = z16;
        this.A0y = z17;
        this.A0t = z18;
        this.A0z = z19;
        this.A0K = z20;
        this.A0k = num2;
        this.A0i = num3;
        this.A0l = l2;
        this.A0A = str5;
        this.A0C = str6;
        this.A0s = z21;
        this.A0j = num4;
        this.A0p = z22;
        this.A0o = arrayList;
        this.A0x = z23;
        this.A0P = z24;
        this.A0d = z25;
        this.A0Q = z26;
        this.A0g = z27;
        this.A0b = z28;
        this.A0R = z29;
        this.A0D = str7;
        this.A0Z = z30;
        this.A0a = z31;
        this.A0f = z32;
        this.A04 = num5;
        this.A01 = threadThemeInfo;
        this.A0S = z33;
        this.A0J = z34;
        this.A07 = str8;
        this.A08 = str9;
        this.A09 = str10;
        this.A02 = num6;
        this.A03 = num7;
        this.A0G = z35;
        this.A0O = z36;
        this.A0Y = z37;
        this.A0V = z38;
        this.A0B = str11;
    }

    public static String A00(Integer num) {
        int i;
        switch (num.intValue()) {
            case 1:
                return "META_AI_FAB";
            case 2:
                return "META_AI_TAB";
            case 3:
                i = 345;
                break;
            case 4:
                i = 338;
                break;
            default:
                i = 351;
                break;
        }
        return AbstractC165597oP.A00(i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadViewAiBotParamsMetadata) {
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) obj;
                if (this.A0U != threadViewAiBotParamsMetadata.A0U || this.A0e != threadViewAiBotParamsMetadata.A0e || this.A0T != threadViewAiBotParamsMetadata.A0T || this.A0c != threadViewAiBotParamsMetadata.A0c || this.A0h != threadViewAiBotParamsMetadata.A0h || this.A00 != threadViewAiBotParamsMetadata.A00 || this.A0I != threadViewAiBotParamsMetadata.A0I || this.A05 != threadViewAiBotParamsMetadata.A05 || this.A0N != threadViewAiBotParamsMetadata.A0N || this.A0W != threadViewAiBotParamsMetadata.A0W || this.A0L != threadViewAiBotParamsMetadata.A0L || this.A0M != threadViewAiBotParamsMetadata.A0M || this.A0X != threadViewAiBotParamsMetadata.A0X || !C24750yX.areEqual(this.A06, threadViewAiBotParamsMetadata.A06) || this.A0v != threadViewAiBotParamsMetadata.A0v || this.A0w != threadViewAiBotParamsMetadata.A0w || !C24750yX.areEqual(this.A0n, threadViewAiBotParamsMetadata.A0n) || !C24750yX.areEqual(this.A0F, threadViewAiBotParamsMetadata.A0F) || !C24750yX.areEqual(this.A0E, threadViewAiBotParamsMetadata.A0E) || !C24750yX.areEqual(this.A0m, threadViewAiBotParamsMetadata.A0m) || this.A0u != threadViewAiBotParamsMetadata.A0u || this.A0H != threadViewAiBotParamsMetadata.A0H || this.A0r != threadViewAiBotParamsMetadata.A0r || this.A0q != threadViewAiBotParamsMetadata.A0q || this.A0y != threadViewAiBotParamsMetadata.A0y || this.A0t != threadViewAiBotParamsMetadata.A0t || this.A0z != threadViewAiBotParamsMetadata.A0z || this.A0K != threadViewAiBotParamsMetadata.A0K || this.A0k != threadViewAiBotParamsMetadata.A0k || !C24750yX.areEqual(this.A0i, threadViewAiBotParamsMetadata.A0i) || !C24750yX.areEqual(this.A0l, threadViewAiBotParamsMetadata.A0l) || !C24750yX.areEqual(this.A0A, threadViewAiBotParamsMetadata.A0A) || !C24750yX.areEqual(this.A0C, threadViewAiBotParamsMetadata.A0C) || this.A0s != threadViewAiBotParamsMetadata.A0s || !C24750yX.areEqual(this.A0j, threadViewAiBotParamsMetadata.A0j) || this.A0p != threadViewAiBotParamsMetadata.A0p || !C24750yX.areEqual(this.A0o, threadViewAiBotParamsMetadata.A0o) || this.A0x != threadViewAiBotParamsMetadata.A0x || this.A0P != threadViewAiBotParamsMetadata.A0P || this.A0d != threadViewAiBotParamsMetadata.A0d || this.A0Q != threadViewAiBotParamsMetadata.A0Q || this.A0g != threadViewAiBotParamsMetadata.A0g || this.A0b != threadViewAiBotParamsMetadata.A0b || this.A0R != threadViewAiBotParamsMetadata.A0R || !C24750yX.areEqual(this.A0D, threadViewAiBotParamsMetadata.A0D) || this.A0Z != threadViewAiBotParamsMetadata.A0Z || this.A0a != threadViewAiBotParamsMetadata.A0a || this.A0f != threadViewAiBotParamsMetadata.A0f || !C24750yX.areEqual(this.A04, threadViewAiBotParamsMetadata.A04) || !C24750yX.areEqual(this.A01, threadViewAiBotParamsMetadata.A01) || this.A0S != threadViewAiBotParamsMetadata.A0S || this.A0J != threadViewAiBotParamsMetadata.A0J || !C24750yX.areEqual(this.A07, threadViewAiBotParamsMetadata.A07) || !C24750yX.areEqual(this.A08, threadViewAiBotParamsMetadata.A08) || !C24750yX.areEqual(this.A09, threadViewAiBotParamsMetadata.A09) || !C24750yX.areEqual(this.A02, threadViewAiBotParamsMetadata.A02) || !C24750yX.areEqual(this.A03, threadViewAiBotParamsMetadata.A03) || this.A0G != threadViewAiBotParamsMetadata.A0G || this.A0O != threadViewAiBotParamsMetadata.A0O || this.A0Y != threadViewAiBotParamsMetadata.A0Y || this.A0V != threadViewAiBotParamsMetadata.A0V || !C24750yX.areEqual(this.A0B, threadViewAiBotParamsMetadata.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0U), this.A0e), this.A0T), this.A0c) + AnonymousClass001.A00(this.A0h)) * 31), this.A0I);
        Integer num = this.A05;
        int iA012 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((iA01 + (num == null ? 0 : C18Q.A03(num, A00(num)))) * 31, this.A0N), this.A0W), this.A0L), this.A0M), this.A0X) + AnonymousClass001.A00(this.A06)) * 31, this.A0v), this.A0w) + C18P.A05(this.A0n)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0m)) * 31, this.A0u), this.A0H), this.A0r), this.A0q), this.A0y), this.A0t), this.A0z), this.A0K);
        Integer num2 = this.A0k;
        if (num2 == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num2.intValue();
            iHashCode = (1 != iIntValue ? "LINE_TRUNCATE_STRATEGY" : "CHAR_TRUNCATE_STRATEGY").hashCode() + iIntValue;
        }
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01((AbstractC56782gY.A01((((((((((iA012 + iHashCode) * 31) + AnonymousClass001.A00(this.A0i)) * 31) + AnonymousClass001.A00(this.A0l)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0C)) * 31, this.A0s) + AnonymousClass001.A00(this.A0j)) * 31, this.A0p) + AnonymousClass001.A00(this.A0o)) * 31, this.A0x), this.A0P), this.A0d), this.A0Q), this.A0g), this.A0b), this.A0R) + C18P.A05(this.A0D)) * 31, this.A0Z), this.A0a), this.A0f) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A0S), this.A0J) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0G), this.A0O), this.A0Y), this.A0V) + AbstractC93734aB.A04(this.A0B);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        EnumC28021Bz enumC28021Bz = this.A0h;
        if (enumC28021Bz == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC28021Bz);
        }
        C18N.A1D(parcel, this.A00);
        parcel.writeInt(this.A0I ? 1 : 0);
        Integer num = this.A05;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A0z(parcel, this.A06);
        parcel.writeInt(this.A0v ? 1 : 0);
        parcel.writeInt(this.A0w ? 1 : 0);
        parcel.writeString(this.A0n);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0m);
        parcel.writeInt(this.A0u ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0q ? 1 : 0);
        parcel.writeInt(this.A0y ? 1 : 0);
        parcel.writeInt(this.A0t ? 1 : 0);
        parcel.writeInt(this.A0z ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        Integer num2 = this.A0k;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(1 - num2.intValue() != 0 ? "LINE_TRUNCATE_STRATEGY" : "CHAR_TRUNCATE_STRATEGY");
        }
        C18P.A0y(parcel, this.A0i);
        C18P.A0z(parcel, this.A0l);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A0s ? 1 : 0);
        C18P.A0y(parcel, this.A0j);
        parcel.writeInt(this.A0p ? 1 : 0);
        parcel.writeStringList(this.A0o);
        parcel.writeInt(this.A0x ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        C18P.A0y(parcel, this.A04);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A02);
        C18P.A0y(parcel, this.A03);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeString(this.A0B);
    }

    public ThreadViewAiBotParamsMetadata() {
        this(null, C74E.A02, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, true, false, false, false, false, false, false);
    }
}
