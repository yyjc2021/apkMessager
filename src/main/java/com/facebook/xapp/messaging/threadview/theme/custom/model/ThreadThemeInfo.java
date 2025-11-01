package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C56772gW;
import p000X.C61592qo;
import p000X.InterfaceC56752gU;

/* loaded from: classes2.dex */
public final class ThreadThemeInfo implements Parcelable, InterfaceC56752gU {
    public static volatile String A0p;
    public static volatile String A0q;
    public static volatile String A0r;
    public static final Parcelable.Creator CREATOR = new C61592qo(95);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final int A0M;
    public final int A0N;
    public final int A0O;
    public final int A0P;
    public final int A0Q;
    public final int A0R;
    public final long A0S;
    public final long A0T;
    public final Uri A0U;
    public final Uri A0V;
    public final Uri A0W;
    public final Uri A0X;
    public final Uri A0Y;
    public final Uri A0Z;
    public final ImmutableList A0a;
    public final ImmutableList A0b;
    public final ImmutableList A0c;
    public final ImmutableList A0d;
    public final ImmutableList A0e;
    public final String A0f;
    public final String A0g;
    public final String A0h;
    public final String A0i;
    public final String A0j;
    public final String A0k;
    public final String A0l;
    public final Set A0m;
    public final boolean A0n;
    public final boolean A0o;

    public ThreadThemeInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A0f = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0U = null;
        } else {
            this.A0U = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0V = null;
        } else {
            this.A0V = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0g = null;
        } else {
            this.A0g = parcel.readString();
        }
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA02 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            AnonymousClass001.A1J(arrayListA0u, parcel.readInt());
        }
        this.A0a = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A02 = parcel.readInt();
        this.A03 = parcel.readInt();
        this.A04 = parcel.readInt();
        this.A05 = parcel.readInt();
        this.A06 = parcel.readInt();
        this.A07 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0h = null;
        } else {
            this.A0h = parcel.readString();
        }
        this.A08 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0i = null;
        } else {
            this.A0i = parcel.readString();
        }
        int i3 = parcel.readInt();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            AnonymousClass001.A1J(arrayListA0u2, parcel.readInt());
        }
        this.A0b = ImmutableList.copyOf((Collection) arrayListA0u2);
        int i5 = parcel.readInt();
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            AnonymousClass001.A1J(arrayListA0u3, parcel.readInt());
        }
        this.A0c = ImmutableList.copyOf((Collection) arrayListA0u3);
        this.A09 = parcel.readInt();
        this.A0A = parcel.readInt();
        this.A0B = parcel.readInt();
        int i7 = parcel.readInt();
        ArrayList arrayListA0u4 = AnonymousClass001.A0u(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            AnonymousClass001.A1J(arrayListA0u4, parcel.readInt());
        }
        this.A0d = ImmutableList.copyOf((Collection) arrayListA0u4);
        this.A0C = parcel.readInt();
        this.A0D = parcel.readInt();
        this.A0E = parcel.readInt();
        this.A0n = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0o = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0W = null;
        } else {
            this.A0W = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0X = null;
        } else {
            this.A0X = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0F = parcel.readInt();
        this.A0G = parcel.readInt();
        this.A0H = parcel.readInt();
        this.A0I = parcel.readInt();
        this.A0J = parcel.readInt();
        this.A0S = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0Y = null;
        } else {
            this.A0Y = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0K = parcel.readInt();
        int i9 = parcel.readInt();
        ArrayList arrayListA0u5 = AnonymousClass001.A0u(i9);
        int iA01 = 0;
        while (iA01 < i9) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u5, iA01);
        }
        this.A0e = ImmutableList.copyOf((Collection) arrayListA0u5);
        this.A0L = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0Z = null;
        } else {
            this.A0Z = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0M = parcel.readInt();
        this.A0T = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0j = null;
        } else {
            this.A0j = parcel.readString();
        }
        this.A0N = parcel.readInt();
        this.A0O = parcel.readInt();
        this.A0P = parcel.readInt();
        this.A0Q = parcel.readInt();
        this.A0k = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A0l = C18P.A0j(parcel);
        this.A0R = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i10 = parcel.readInt();
        while (iA02 < i10) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0m = Collections.unmodifiableSet(hashSetA0x);
    }

    @Override // p000X.InterfaceC56752gU
    public String AZN() {
        if (this.A0m.contains("appColorMode")) {
            return this.A0g;
        }
        if (A0p == null) {
            synchronized (this) {
                if (A0p == null) {
                    A0p = "NORMAL";
                }
            }
        }
        return A0p;
    }

    @Override // p000X.InterfaceC56752gU
    public String BJH() {
        if (this.A0m.contains("threadViewMode")) {
            return this.A0j;
        }
        if (A0q == null) {
            synchronized (this) {
                if (A0q == null) {
                    A0q = "DEFAULT";
                }
            }
        }
        return A0q;
    }

    @Override // p000X.InterfaceC56752gU
    public String BLV() {
        if (this.A0m.contains("type")) {
            return this.A0k;
        }
        if (A0r == null) {
            synchronized (this) {
                if (A0r == null) {
                    A0r = "COLOR_GRADIENT";
                }
            }
        }
        return A0r;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadThemeInfo) {
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) obj;
                if (!C24750yX.areEqual(this.A0f, threadThemeInfo.A0f) || !C24750yX.areEqual(this.A0U, threadThemeInfo.A0U) || !C24750yX.areEqual(this.A0V, threadThemeInfo.A0V) || !C24750yX.areEqual(AZN(), threadThemeInfo.AZN()) || !C24750yX.areEqual(this.A0a, threadThemeInfo.A0a) || this.A00 != threadThemeInfo.A00 || this.A01 != threadThemeInfo.A01 || this.A02 != threadThemeInfo.A02 || this.A03 != threadThemeInfo.A03 || this.A04 != threadThemeInfo.A04 || this.A05 != threadThemeInfo.A05 || this.A06 != threadThemeInfo.A06 || this.A07 != threadThemeInfo.A07 || !C24750yX.areEqual(this.A0h, threadThemeInfo.A0h) || this.A08 != threadThemeInfo.A08 || !C24750yX.areEqual(this.A0i, threadThemeInfo.A0i) || !C24750yX.areEqual(this.A0b, threadThemeInfo.A0b) || !C24750yX.areEqual(this.A0c, threadThemeInfo.A0c) || this.A09 != threadThemeInfo.A09 || this.A0A != threadThemeInfo.A0A || this.A0B != threadThemeInfo.A0B || !C24750yX.areEqual(this.A0d, threadThemeInfo.A0d) || this.A0C != threadThemeInfo.A0C || this.A0D != threadThemeInfo.A0D || this.A0E != threadThemeInfo.A0E || this.A0n != threadThemeInfo.A0n || this.A0o != threadThemeInfo.A0o || !C24750yX.areEqual(this.A0W, threadThemeInfo.A0W) || !C24750yX.areEqual(this.A0X, threadThemeInfo.A0X) || this.A0F != threadThemeInfo.A0F || this.A0G != threadThemeInfo.A0G || this.A0H != threadThemeInfo.A0H || this.A0I != threadThemeInfo.A0I || this.A0J != threadThemeInfo.A0J || this.A0S != threadThemeInfo.A0S || !C24750yX.areEqual(this.A0Y, threadThemeInfo.A0Y) || this.A0K != threadThemeInfo.A0K || !C24750yX.areEqual(this.A0e, threadThemeInfo.A0e) || this.A0L != threadThemeInfo.A0L || !C24750yX.areEqual(this.A0Z, threadThemeInfo.A0Z) || this.A0M != threadThemeInfo.A0M || this.A0T != threadThemeInfo.A0T || !C24750yX.areEqual(BJH(), threadThemeInfo.BJH()) || this.A0N != threadThemeInfo.A0N || this.A0O != threadThemeInfo.A0O || this.A0P != threadThemeInfo.A0P || this.A0Q != threadThemeInfo.A0Q || !C24750yX.areEqual(BLV(), threadThemeInfo.BLV()) || !C24750yX.areEqual(this.A0l, threadThemeInfo.A0l) || this.A0R != threadThemeInfo.A0R) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A0l, C2N6.A04(BLV(), (((((((C2N6.A04(BJH(), C2N6.A01((C2N6.A04(this.A0Z, (C2N6.A04(this.A0e, (C2N6.A04(this.A0Y, C2N6.A01((((((((((C2N6.A04(this.A0X, C2N6.A04(this.A0W, C2N6.A02(C2N6.A02((((((C2N6.A04(this.A0d, (((((C2N6.A04(this.A0c, C2N6.A04(this.A0b, C2N6.A04(this.A0i, (C2N6.A04(this.A0h, (((((((((((((((C2N6.A04(this.A0a, C2N6.A04(AZN(), C2N6.A04(this.A0V, C2N6.A04(this.A0U, C2N6.A04(this.A0f, 1))))) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05) * 31) + this.A06) * 31) + this.A07) * 31) + this.A08))) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A0B) * 31) + this.A0C) * 31) + this.A0D) * 31) + this.A0E, this.A0n), this.A0o))) * 31) + this.A0F) * 31) + this.A0G) * 31) + this.A0H) * 31) + this.A0I) * 31) + this.A0J, this.A0S)) * 31) + this.A0K) * 31) + this.A0L) * 31) + this.A0M, this.A0T)) * 31) + this.A0N) * 31) + this.A0O) * 31) + this.A0P) * 31) + this.A0Q)) * 31) + this.A0R;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadThemeInfo{accessibilityLabel=");
        sbA0k.append(this.A0f);
        sbA0k.append(", aiGeneratedBackgroundUri=");
        sbA0k.append(this.A0U);
        sbA0k.append(", animatedBackgroundAssetUri=");
        sbA0k.append(this.A0V);
        sbA0k.append(", appColorMode=");
        sbA0k.append(AZN());
        sbA0k.append(", backgroundGradientColors=");
        sbA0k.append(this.A0a);
        sbA0k.append(", composerBackgroundColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", composerInputBackgroundColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", composerInputBorderColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", composerInputBorderWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", composerInputPlaceholderColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", composerTintColor=");
        sbA0k.append(this.A05);
        sbA0k.append(", composerUnselectedTintColor=");
        sbA0k.append(this.A06);
        sbA0k.append(", deliveryReceiptColor=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC36434HSp.A00(27));
        sbA0k.append(this.A0h);
        sbA0k.append(", fallbackColor=");
        sbA0k.append(this.A08);
        sbA0k.append(", gradientBackgroundJsonString=");
        sbA0k.append(this.A0i);
        sbA0k.append(", gradientColors=");
        sbA0k.append(this.A0b);
        sbA0k.append(", hashProviders=");
        sbA0k.append(this.A0c);
        sbA0k.append(", hotLikeColor=");
        sbA0k.append(this.A09);
        sbA0k.append(", inboundMessageBorderColor=");
        sbA0k.append(this.A0A);
        sbA0k.append(", inboundMessageBorderWidth=");
        sbA0k.append(this.A0B);
        sbA0k.append(", inboundMessageGradientColors=");
        sbA0k.append(this.A0d);
        sbA0k.append(", inboundMessageLargeCornerRadius=");
        sbA0k.append(this.A0C);
        sbA0k.append(", inboundMessageSmallCornerRadius=");
        sbA0k.append(this.A0D);
        sbA0k.append(", inboundMessageTextColor=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isDeprecated=");
        sbA0k.append(this.A0n);
        sbA0k.append(", isReverseGradientsForRadial=");
        sbA0k.append(this.A0o);
        sbA0k.append(", largeBackgroundImageUri=");
        sbA0k.append(this.A0W);
        sbA0k.append(", largeIconAssetUri=");
        sbA0k.append(this.A0X);
        sbA0k.append(", messageBorderColor=");
        sbA0k.append(this.A0F);
        sbA0k.append(", messageBorderWidth=");
        sbA0k.append(this.A0G);
        sbA0k.append(", messageLargeCornerRadius=");
        sbA0k.append(this.A0H);
        sbA0k.append(", messageSmallCornerRadius=");
        sbA0k.append(this.A0I);
        sbA0k.append(", messageTextColor=");
        sbA0k.append(this.A0J);
        sbA0k.append(", normalThemeId=");
        sbA0k.append(this.A0S);
        sbA0k.append(", previewAssetUri=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", primaryButtonBackgroundColor=");
        sbA0k.append(this.A0K);
        sbA0k.append(", reactionAssets=");
        sbA0k.append(this.A0e);
        sbA0k.append(", reactionPillBackgroundColor=");
        sbA0k.append(this.A0L);
        sbA0k.append(", smallIconAssetUri=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", tertiaryTextColor=");
        sbA0k.append(this.A0M);
        sbA0k.append(", themeId=");
        sbA0k.append(this.A0T);
        sbA0k.append(", threadViewMode=");
        sbA0k.append(BJH());
        sbA0k.append(", titleBarAttributionColor=");
        sbA0k.append(this.A0N);
        sbA0k.append(", titleBarBackgroundColor=");
        sbA0k.append(this.A0O);
        sbA0k.append(", titleBarButtonTintColor=");
        sbA0k.append(this.A0P);
        sbA0k.append(", titleBarTextColor=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", type=");
        sbA0k.append(BLV());
        sbA0k.append(", variantHash=");
        sbA0k.append(this.A0l);
        sbA0k.append(", voiceRecordSoundwaveColor=");
        sbA0k.append(this.A0R);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0f);
        C18P.A0w(parcel, this.A0U, i);
        C18P.A0w(parcel, this.A0V, i);
        C18P.A10(parcel, this.A0g);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0a);
        while (c4ggA0a.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a));
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A07);
        C18P.A10(parcel, this.A0h);
        parcel.writeInt(this.A08);
        C18P.A10(parcel, this.A0i);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0b);
        while (c4ggA0a2.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a2));
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0c);
        while (c4ggA0a3.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a3));
        }
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A0B);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0d);
        while (c4ggA0a4.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a4));
        }
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0D);
        parcel.writeInt(this.A0E);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeInt(this.A0o ? 1 : 0);
        C18P.A0w(parcel, this.A0W, i);
        C18P.A0w(parcel, this.A0X, i);
        parcel.writeInt(this.A0F);
        parcel.writeInt(this.A0G);
        parcel.writeInt(this.A0H);
        parcel.writeInt(this.A0I);
        parcel.writeInt(this.A0J);
        parcel.writeLong(this.A0S);
        C18P.A0w(parcel, this.A0Y, i);
        parcel.writeInt(this.A0K);
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0e);
        while (c4ggA0a5.hasNext()) {
            parcel.writeParcelable((ThreadThemeReactionAssetInfo) c4ggA0a5.next(), i);
        }
        parcel.writeInt(this.A0L);
        C18P.A0w(parcel, this.A0Z, i);
        parcel.writeInt(this.A0M);
        parcel.writeLong(this.A0T);
        C18P.A10(parcel, this.A0j);
        parcel.writeInt(this.A0N);
        parcel.writeInt(this.A0O);
        parcel.writeInt(this.A0P);
        parcel.writeInt(this.A0Q);
        C18P.A10(parcel, this.A0k);
        C18P.A10(parcel, this.A0l);
        parcel.writeInt(this.A0R);
        Set set = this.A0m;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C18O.A0z(parcel, it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThreadThemeInfo(C56772gW c56772gW) {
        String str = c56772gW.A0f;
        String str2 = "accessibilityLabel";
        String str3 = str;
        if (str != null) {
            this.A0f = str;
            this.A0U = c56772gW.A0U;
            this.A0V = c56772gW.A0V;
            this.A0g = c56772gW.A0g;
            ImmutableList immutableList = c56772gW.A0a;
            str2 = "backgroundGradientColors";
            str3 = immutableList;
            if (immutableList != 0) {
                this.A0a = immutableList;
                this.A00 = c56772gW.A00;
                this.A01 = c56772gW.A01;
                this.A02 = c56772gW.A02;
                this.A03 = c56772gW.A03;
                this.A04 = c56772gW.A04;
                this.A05 = c56772gW.A05;
                this.A06 = c56772gW.A06;
                this.A07 = c56772gW.A07;
                this.A0h = c56772gW.A0h;
                this.A08 = c56772gW.A08;
                this.A0i = c56772gW.A0i;
                ImmutableList immutableList2 = c56772gW.A0b;
                str2 = "gradientColors";
                str3 = immutableList2;
                if (immutableList2 != 0) {
                    this.A0b = immutableList2;
                    ImmutableList immutableList3 = c56772gW.A0c;
                    str2 = "hashProviders";
                    str3 = immutableList3;
                    if (immutableList3 != 0) {
                        this.A0c = immutableList3;
                        this.A09 = c56772gW.A09;
                        this.A0A = c56772gW.A0A;
                        this.A0B = c56772gW.A0B;
                        ImmutableList immutableList4 = c56772gW.A0d;
                        str2 = "inboundMessageGradientColors";
                        str3 = immutableList4;
                        if (immutableList4 != 0) {
                            this.A0d = immutableList4;
                            this.A0C = c56772gW.A0C;
                            this.A0D = c56772gW.A0D;
                            this.A0E = c56772gW.A0E;
                            this.A0n = c56772gW.A0n;
                            this.A0o = c56772gW.A0o;
                            this.A0W = c56772gW.A0W;
                            this.A0X = c56772gW.A0X;
                            this.A0F = c56772gW.A0F;
                            this.A0G = c56772gW.A0G;
                            this.A0H = c56772gW.A0H;
                            this.A0I = c56772gW.A0I;
                            this.A0J = c56772gW.A0J;
                            this.A0S = c56772gW.A0S;
                            this.A0Y = c56772gW.A0Y;
                            this.A0K = c56772gW.A0K;
                            ImmutableList immutableList5 = c56772gW.A0e;
                            str2 = "reactionAssets";
                            str3 = immutableList5;
                            if (immutableList5 != 0) {
                                this.A0e = immutableList5;
                                this.A0L = c56772gW.A0L;
                                this.A0Z = c56772gW.A0Z;
                                this.A0M = c56772gW.A0M;
                                this.A0T = c56772gW.A0T;
                                this.A0j = c56772gW.A0j;
                                this.A0N = c56772gW.A0N;
                                this.A0O = c56772gW.A0O;
                                this.A0P = c56772gW.A0P;
                                this.A0Q = c56772gW.A0Q;
                                this.A0k = c56772gW.A0k;
                                this.A0l = c56772gW.A0l;
                                this.A0R = c56772gW.A0R;
                                this.A0m = Collections.unmodifiableSet(c56772gW.A0m);
                                if ((this.A0T == -1) == (this.A0S == -1)) {
                                    return;
                                } else {
                                    throw AnonymousClass001.A0P("ThemeId and NormalThemeId should be both valid or invalid. ");
                                }
                            }
                        }
                    }
                }
            }
        }
        C2N6.A07(str3, str2);
        throw C0RU.createAndThrow();
    }

    public ThreadThemeInfo(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, String str, String str2, String str3, String str4, String str5, String str6, Set set, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, long j, long j2, boolean z, boolean z2) {
        this.A0f = str;
        this.A0U = null;
        this.A0V = uri;
        this.A0g = str2;
        this.A0a = immutableList;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A04 = i5;
        this.A05 = i6;
        this.A06 = i7;
        this.A07 = i8;
        this.A0h = str3;
        this.A08 = i9;
        this.A0i = str4;
        this.A0b = immutableList2;
        this.A0c = immutableList3;
        this.A09 = i10;
        this.A0A = i11;
        this.A0B = i12;
        this.A0d = immutableList4;
        this.A0C = i13;
        this.A0D = i14;
        this.A0E = i15;
        this.A0n = z;
        this.A0o = z2;
        this.A0W = uri2;
        this.A0X = uri3;
        this.A0F = i16;
        this.A0G = i17;
        this.A0H = i18;
        this.A0I = i19;
        this.A0J = i20;
        this.A0S = j;
        this.A0Y = uri4;
        this.A0K = i21;
        this.A0e = immutableList5;
        this.A0L = i22;
        this.A0Z = uri5;
        this.A0M = i23;
        this.A0T = j2;
        this.A0j = null;
        this.A0N = i24;
        this.A0O = i25;
        this.A0P = i26;
        this.A0Q = i27;
        this.A0k = str5;
        this.A0l = str6;
        this.A0R = i28;
        this.A0m = Collections.unmodifiableSet(set);
        if ((this.A0T == -1) == (this.A0S == -1)) {
        } else {
            throw AnonymousClass001.A0P("ThemeId and NormalThemeId should be both valid or invalid. ");
        }
    }
}
