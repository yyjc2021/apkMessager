package com.facebook.messaging.montage.model.art;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.EffectAssetType;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.previewvideo.EffectVideoPreviewData;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C44896LAu;
import p000X.C4GG;
import p000X.C51T;
import p000X.C52788PtO;
import p000X.C8I3;
import p000X.ECH;
import p000X.ECL;
import p000X.EDQ;
import p000X.EnumC32505FMz;
import p000X.EnumC44898LAw;
import p000X.InterfaceC39441nf;
import p000X.LBB;
import p000X.NQ3;
import p000X.PhE;

/* loaded from: classes9.dex */
public final class EffectItem extends BaseItem {
    public static final Parcelable.Creator CREATOR = new EDQ(94);
    public ImmutableMap A00;
    public final double A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final Uri A09;
    public final Uri A0A;
    public final Uri A0B;
    public final Uri A0C;
    public final C52788PtO A0D;
    public final ARRequestAsset.CompressionMethod A0E;
    public final InteractiveEffectMetadata A0F;
    public final EnumC44898LAw A0G;
    public final EffectMetaData A0H;
    public final MontageAttributionData A0I;
    public final EffectVideoPreviewData A0J;
    public final ImmutableList A0K;
    public final ImmutableList A0L;
    public final ImmutableList A0M;
    public final ImmutableList A0N;
    public final ImmutableMap A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final String A0a;
    public final String A0b;
    public final String A0c;
    public final String A0d;
    public final String A0e;
    public final String A0f;
    public final String A0g;
    public final String A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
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
    public final boolean A10;
    public final boolean A11;
    public final boolean A12;
    public final boolean A13;
    public final boolean A14;
    public final ImmutableList A15;

    public EffectItem(Uri uri, Uri uri2, Uri uri3, Uri uri4, ARRequestAsset.CompressionMethod compressionMethod, InteractiveEffectMetadata interactiveEffectMetadata, EnumC44898LAw enumC44898LAw, C8I3 c8i3, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableMap immutableMap, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, double d, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        super.A09 = str18;
        super.A03 = null;
        super.A02 = uri3;
        super.A01 = uri2;
        super.A05 = str14;
        super.A06 = str15;
        super.A04 = c8i3;
        super.A08 = str17;
        super.A07 = str16;
        this.A0C = uri4;
        this.A09 = uri;
        this.A0o = z5;
        this.A0p = z6;
        this.A0G = enumC44898LAw;
        this.A0X = str6;
        this.A0T = null;
        this.A0U = null;
        this.A0W = str5;
        this.A0d = str10;
        this.A0a = str8;
        this.A0g = str12;
        this.A0D = null;
        this.A0L = immutableList2;
        this.A0M = null;
        this.A0f = str11;
        this.A0e = null;
        this.A0F = interactiveEffectMetadata;
        this.A0h = str13;
        this.A0c = str9;
        this.A07 = j2;
        this.A08 = j3;
        this.A0E = compressionMethod;
        this.A0N = immutableList3;
        this.A0K = immutableList;
        this.A0H = null;
        this.A0Y = str7;
        this.A0R = str3;
        this.A0l = z3;
        this.A0O = immutableMap;
        this.A00 = null;
        this.A0u = false;
        this.A0v = false;
        this.A10 = z10;
        this.A0w = false;
        this.A14 = false;
        this.A11 = false;
        this.A12 = z11;
        this.A13 = false;
        this.A0z = false;
        this.A0y = false;
        this.A0x = z9;
        this.A0S = str4;
        this.A0m = z4;
        this.A01 = d;
        this.A02 = 0;
        this.A0b = null;
        this.A0I = null;
        this.A15 = A00();
        this.A0J = null;
        this.A0i = z;
        this.A0s = z7;
        this.A0r = false;
        this.A0q = false;
        this.A0k = false;
        this.A0j = z2;
        this.A0t = z8;
        this.A0Z = null;
        this.A0V = null;
        this.A06 = 0L;
        super.A00 = null;
        this.A0n = false;
        this.A0P = str;
        this.A0A = null;
        this.A0Q = str2;
        this.A05 = j;
        this.A04 = 0;
        this.A03 = 0;
        this.A0B = null;
    }

    public EffectItem(Parcel parcel) {
        HashMap map;
        super(parcel);
        this.A0C = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
        this.A09 = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
        this.A0o = C51T.A0L(parcel);
        this.A0p = C51T.A0L(parcel);
        this.A0G = (EnumC44898LAw) C51T.A06(parcel, EnumC44898LAw.class);
        this.A0X = parcel.readString();
        this.A0T = parcel.readString();
        this.A0U = parcel.readString();
        this.A0W = parcel.readString();
        this.A0d = parcel.readString();
        this.A0a = parcel.readString();
        this.A0g = parcel.readString();
        this.A0D = null;
        this.A0L = C51T.A01(parcel, AREffectAsyncAsset.CREATOR);
        this.A0M = C51T.A01(parcel, EffectAsset.CREATOR);
        this.A0f = parcel.readString();
        this.A0e = parcel.readString();
        this.A0F = (InteractiveEffectMetadata) C18O.A07(parcel, InteractiveEffectMetadata.class);
        this.A0h = parcel.readString();
        this.A0c = parcel.readString();
        this.A07 = parcel.readLong();
        this.A08 = parcel.readLong();
        this.A0E = ARRequestAsset.CompressionMethod.values()[parcel.readInt()];
        this.A0N = C51T.A02(parcel, PhE.class);
        this.A0K = C51T.A03(parcel, ARCapabilityMinVersionModeling.class);
        this.A0H = (EffectMetaData) C18O.A07(parcel, EffectMetaData.class);
        this.A0Y = parcel.readString();
        this.A0R = parcel.readString();
        this.A0l = C51T.A0L(parcel);
        int i = parcel.readInt();
        if (i == -1) {
            map = null;
        } else {
            map = new HashMap(i);
            for (int i2 = 0; i2 < i; i2++) {
                map.put(parcel.readString(), NQ3.A01(parcel));
            }
        }
        this.A0O = ImmutableMap.copyOf((Map) map);
        this.A00 = null;
        this.A0u = C51T.A0L(parcel);
        this.A0v = C51T.A0L(parcel);
        this.A10 = C51T.A0L(parcel);
        this.A0w = C51T.A0L(parcel);
        this.A14 = C51T.A0L(parcel);
        this.A11 = C51T.A0L(parcel);
        this.A12 = C51T.A0L(parcel);
        this.A13 = C51T.A0L(parcel);
        this.A0z = C51T.A0L(parcel);
        this.A0y = C51T.A0L(parcel);
        this.A0x = C51T.A0L(parcel);
        this.A0S = parcel.readString();
        this.A0m = C51T.A0L(parcel);
        this.A01 = parcel.readDouble();
        this.A02 = parcel.readInt();
        this.A0b = parcel.readString();
        this.A15 = A00();
        this.A0I = (MontageAttributionData) C18O.A07(parcel, MontageAttributionData.class);
        this.A0J = (EffectVideoPreviewData) C18O.A07(parcel, EffectVideoPreviewData.class);
        this.A0i = C51T.A0L(parcel);
        this.A0s = C51T.A0L(parcel);
        this.A0r = C51T.A0L(parcel);
        this.A0q = C51T.A0L(parcel);
        this.A0k = C51T.A0L(parcel);
        this.A0j = C51T.A0L(parcel);
        this.A0t = C51T.A0L(parcel);
        this.A0Z = parcel.readString();
        this.A0V = parcel.readString();
        this.A06 = parcel.readLong();
        this.A0n = C51T.A0L(parcel);
        this.A0P = parcel.readString();
        this.A0A = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
        this.A0Q = parcel.readString();
        this.A05 = parcel.readLong();
        this.A04 = parcel.readInt();
        this.A03 = parcel.readInt();
        this.A0B = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
    }

    private ImmutableList A00() {
        if (this.A0G != EnumC44898LAw.A01) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC93744aC.A17(C18P.A0H());
        String str = this.A0g;
        if (str != null) {
            boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36320635751776883L);
            String str2 = this.A0X;
            String str3 = super.A09;
            if (str3 == null) {
                str3 = str2;
            }
            String strConcat = str3.concat(".msqrd");
            String str4 = this.A0W;
            String str5 = this.A0f;
            String str6 = this.A0h;
            long j = this.A07;
            long j2 = this.A08;
            ARRequestAsset.CompressionMethod compressionMethod = this.A0E;
            ImmutableList immutableList = this.A0K;
            builder.add((Object) ARRequestAsset.A00(compressionMethod, null, str2, strConcat, str, str3, str4, str5, str6, this.A0S, zA1V ? this.A0c : null, immutableList, this.A0L, j, j2, false, false, false, this.A10));
        }
        return builder.build();
    }

    public ImmutableList A02(boolean z) {
        boolean zA04 = A04();
        if (!zA04 && !z) {
            return this.A15;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = this.A15;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ARRequestAsset aRRequestAsset = (ARRequestAsset) it.next();
                String str = zA04 ? "1004" : "";
                LBB lbb = aRRequestAsset.A02;
                String str2 = lbb.A0B;
                String str3 = aRRequestAsset.A07;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = aRRequestAsset.A09;
                boolean z2 = aRRequestAsset.A0B;
                EffectAssetType effectAssetType = EffectAssetType.PINNED_EFFECT;
                ARAssetType aRAssetType = lbb.A02;
                ARAssetType aRAssetType2 = ARAssetType.EFFECT;
                AnonymousClass066.A07(C18O.A1W(aRAssetType, aRAssetType2), "Cannot get effect asset type from asset type other than effect");
                boolean zA1W = C18O.A1W(effectAssetType, lbb.A04);
                String str5 = aRRequestAsset.A06;
                AnonymousClass066.A07(C18O.A1W(aRAssetType, aRAssetType2), "Cannot get required SDK version from support asset");
                String str6 = lbb.A0C;
                long j = aRRequestAsset.A00;
                long j2 = aRRequestAsset.A01;
                String str7 = str3;
                builder.add((Object) ARRequestAsset.A00(lbb.A03, aRRequestAsset.A03, str2, str7, str4, str, "", str5, str6, lbb.A08, aRRequestAsset.A08, aRRequestAsset.A0A, aRRequestAsset.A04, j, j2, z2, zA1W, lbb.A06.booleanValue(), aRRequestAsset.A0C));
            }
        }
        return builder.build();
    }

    public String A03() {
        InteractiveEffectMetadata interactiveEffectMetadata = this.A0F;
        String str = interactiveEffectMetadata != null ? interactiveEffectMetadata.A00 : this.A0V;
        if (!AbstractC29281Ij.A0A(str)) {
            return str;
        }
        String str2 = this.A0X;
        return AbstractC29281Ij.A0A(str2) ? "" : str2;
    }

    public boolean A04() {
        C8I3 c8i3 = super.A04;
        return c8i3 == C8I3.AVATAR_EFFECT || c8i3 == C8I3.AVATAR_SDK_PRESETS;
    }

    @NeverInline
    public boolean A05() {
        return (!this.A0s || this.A0r || this.A0q) ? false : true;
    }

    public boolean A06() {
        return this.A0r && this.A0q;
    }

    public boolean A07() {
        return super.A04 == C8I3.AVATAR_EFFECT;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof EffectItem)) {
            if (obj != this) {
                EffectItem effectItem = (EffectItem) obj;
                if (!Objects.equal(super.A09, ((BaseItem) effectItem).A09) || !Objects.equal(this.A0W, effectItem.A0W) || !Objects.equal(this.A0d, effectItem.A0d) || !Objects.equal(super.A03, ((BaseItem) effectItem).A03) || !Objects.equal(super.A02, ((BaseItem) effectItem).A02) || !Objects.equal(super.A01, ((BaseItem) effectItem).A01) || !Objects.equal(this.A0C, effectItem.A0C) || !Objects.equal(this.A09, effectItem.A09) || !Objects.equal(this.A0X, effectItem.A0X) || !Objects.equal(this.A0T, effectItem.A0T) || !Objects.equal(this.A0U, effectItem.A0U) || !Objects.equal(this.A0a, effectItem.A0a) || !Objects.equal(this.A0g, effectItem.A0g) || !Objects.equal(this.A0M, effectItem.A0M) || !Objects.equal(this.A0F, effectItem.A0F) || !Objects.equal(super.A04, ((BaseItem) effectItem).A04) || !Objects.equal(super.A08, ((BaseItem) effectItem).A08) || !Objects.equal(super.A07, ((BaseItem) effectItem).A07) || !Objects.equal(this.A0f, effectItem.A0f) || !Objects.equal(this.A0e, effectItem.A0e) || !Objects.equal(this.A0h, effectItem.A0h) || !Objects.equal(this.A0c, effectItem.A0c) || !Objects.equal(Long.valueOf(this.A07), Long.valueOf(effectItem.A07)) || !Objects.equal(Long.valueOf(this.A08), Long.valueOf(effectItem.A08)) || !Objects.equal(this.A0E, effectItem.A0E) || !Objects.equal(this.A0N, effectItem.A0N) || !Objects.equal(this.A0K, effectItem.A0K) || !Objects.equal(this.A0H, effectItem.A0H) || !Objects.equal(this.A0Y, effectItem.A0Y) || !Objects.equal(this.A0R, effectItem.A0R) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0l), effectItem.A0l) || !Objects.equal(this.A0O, effectItem.A0O) || !Objects.equal(this.A00, effectItem.A00) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0u), effectItem.A0u) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A14), effectItem.A14) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A11), effectItem.A11) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A12), effectItem.A12) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A13), effectItem.A13) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0z), effectItem.A0z) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0y), effectItem.A0y) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0x), effectItem.A0x) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0v), effectItem.A0v) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A10), effectItem.A10) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0w), effectItem.A0w) || !Objects.equal(this.A0S, effectItem.A0S) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0m), effectItem.A0m) || !Objects.equal(Double.valueOf(this.A01), Double.valueOf(effectItem.A01)) || !Objects.equal(Integer.valueOf(this.A02), Integer.valueOf(effectItem.A02)) || !Objects.equal(this.A0b, effectItem.A0b) || !Objects.equal(this.A0I, effectItem.A0I) || !Objects.equal(this.A0J, effectItem.A0J) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0i), effectItem.A0i) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0s), effectItem.A0s) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0r), effectItem.A0r) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0q), effectItem.A0q) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0k), effectItem.A0k) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0j), effectItem.A0j) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0t), effectItem.A0t) || !Objects.equal(this.A0Z, effectItem.A0Z) || !Objects.equal(this.A0V, effectItem.A0V) || !Objects.equal(Long.valueOf(this.A06), Long.valueOf(effectItem.A06)) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0n), effectItem.A0n) || !Objects.equal(this.A0P, effectItem.A0P) || !Objects.equal(this.A0Q, effectItem.A0Q) || !Objects.equal(Long.valueOf(this.A05), Long.valueOf(effectItem.A05)) || !Objects.equal(this.A0A, effectItem.A0A) || !Objects.equal(Integer.valueOf(this.A04), Integer.valueOf(effectItem.A04)) || !Objects.equal(Integer.valueOf(this.A03), Integer.valueOf(effectItem.A03)) || !Objects.equal(this.A0B, effectItem.A0B)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object[] objArr = new Object[68];
        System.arraycopy(new Object[]{super.A09, this.A0W, this.A0d, super.A03, this.A0X, this.A0T, this.A0U, this.A0g, super.A02, super.A01, this.A0C, this.A09, this.A0M, this.A0F, super.A08, super.A07, this.A0f, this.A0e, this.A0h, this.A0c, Long.valueOf(this.A07), Long.valueOf(this.A08), this.A0E, this.A0N, this.A0K, this.A0H, this.A0Y}, 0, objArr, 0, 27);
        String str = this.A0R;
        Boolean boolValueOf = Boolean.valueOf(this.A0l);
        ImmutableMap immutableMap = this.A0O;
        ImmutableMap immutableMap2 = this.A00;
        Boolean boolValueOf2 = Boolean.valueOf(this.A0u);
        Boolean boolValueOf3 = Boolean.valueOf(this.A0v);
        Boolean boolValueOf4 = Boolean.valueOf(this.A10);
        Boolean boolValueOf5 = Boolean.valueOf(this.A0w);
        Boolean boolValueOf6 = Boolean.valueOf(this.A14);
        Boolean boolValueOf7 = Boolean.valueOf(this.A11);
        Boolean boolValueOf8 = Boolean.valueOf(this.A12);
        Boolean boolValueOf9 = Boolean.valueOf(this.A13);
        Boolean boolValueOf10 = Boolean.valueOf(this.A0z);
        Boolean boolValueOf11 = Boolean.valueOf(this.A0y);
        Boolean boolValueOf12 = Boolean.valueOf(this.A0x);
        String str2 = this.A0S;
        Double dValueOf = Double.valueOf(this.A01);
        System.arraycopy(new Object[]{str, boolValueOf, immutableMap, immutableMap2, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, boolValueOf9, boolValueOf10, boolValueOf11, boolValueOf12, str2, dValueOf, dValueOf, Integer.valueOf(this.A02), this.A0b, this.A0I, this.A0J, Boolean.valueOf(this.A0i), Boolean.valueOf(this.A0s), Boolean.valueOf(this.A0r), Boolean.valueOf(this.A0q), Boolean.valueOf(this.A0k)}, 0, objArr, 27, 27);
        Boolean boolValueOf13 = Boolean.valueOf(this.A0j);
        Boolean boolValueOf14 = Boolean.valueOf(this.A0t);
        String str3 = this.A0Z;
        String str4 = this.A0V;
        Long lValueOf = Long.valueOf(this.A06);
        Boolean boolValueOf15 = Boolean.valueOf(this.A0n);
        String str5 = this.A0P;
        Uri uri = this.A0A;
        System.arraycopy(new Object[]{boolValueOf13, boolValueOf14, str3, str4, lValueOf, boolValueOf15, str5, uri, this.A0Q, Long.valueOf(this.A05), uri, Integer.valueOf(this.A04), Integer.valueOf(this.A03), this.A0B}, 0, objArr, 54, 14);
        return Arrays.hashCode(objArr);
    }

    @Override // com.facebook.messaging.montage.model.art.BaseItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.A0C);
        parcel.writeValue(this.A09);
        parcel.writeInt(this.A0o ? 1 : 0);
        parcel.writeInt(this.A0p ? 1 : 0);
        C51T.A0F(parcel, this.A0G);
        parcel.writeString(this.A0X);
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0W);
        parcel.writeString(this.A0d);
        parcel.writeString(this.A0a);
        parcel.writeString(this.A0g);
        C51T.A0A(parcel, this.A0L);
        C51T.A0A(parcel, this.A0M);
        parcel.writeString(this.A0f);
        parcel.writeString(this.A0e);
        parcel.writeParcelable(this.A0F, 0);
        parcel.writeString(this.A0h);
        parcel.writeString(this.A0c);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A08);
        AbstractC93734aB.A1J(parcel, this.A0E);
        ImmutableList immutableListM410of = this.A0N;
        if (immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
        }
        C51T.A09(parcel, immutableListM410of);
        parcel.writeList(this.A0K);
        parcel.writeParcelable(this.A0H, i);
        parcel.writeString(this.A0Y);
        parcel.writeString(this.A0R);
        parcel.writeInt(this.A0l ? 1 : 0);
        ImmutableMap immutableMap = this.A0O;
        parcel.writeInt(immutableMap == null ? -1 : immutableMap.size());
        if (immutableMap != null) {
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                NQ3.A09(parcel, (InterfaceC39441nf) ECL.A0B(parcel, itA15));
            }
        }
        parcel.writeInt(this.A0u ? 1 : 0);
        parcel.writeInt(this.A0v ? 1 : 0);
        parcel.writeInt(this.A10 ? 1 : 0);
        parcel.writeInt(this.A0w ? 1 : 0);
        parcel.writeInt(this.A14 ? 1 : 0);
        parcel.writeInt(this.A11 ? 1 : 0);
        parcel.writeInt(this.A12 ? 1 : 0);
        parcel.writeInt(this.A13 ? 1 : 0);
        parcel.writeInt(this.A0z ? 1 : 0);
        parcel.writeInt(this.A0y ? 1 : 0);
        parcel.writeInt(this.A0x ? 1 : 0);
        parcel.writeString(this.A0S);
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeDouble(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0b);
        parcel.writeParcelable(this.A0I, 0);
        parcel.writeParcelable(this.A0J, 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeInt(this.A0s ? 1 : 0);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0q ? 1 : 0);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A0t ? 1 : 0);
        parcel.writeString(this.A0Z);
        parcel.writeString(this.A0V);
        parcel.writeLong(this.A06);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeString(this.A0P);
        parcel.writeValue(this.A0A);
        parcel.writeString(this.A0Q);
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A03);
        parcel.writeValue(this.A0B);
    }

    public EffectItem(C44896LAu c44896LAu) {
        String str = c44896LAu.A0r;
        EnumC32505FMz enumC32505FMz = c44896LAu.A0I;
        Uri uri = c44896LAu.A0D;
        Uri uri2 = c44896LAu.A0A;
        String str2 = c44896LAu.A0n;
        String str3 = c44896LAu.A0o;
        C8I3 c8i3 = c44896LAu.A0L;
        String str4 = c44896LAu.A0q;
        String str5 = c44896LAu.A0p;
        super.A09 = str;
        super.A03 = enumC32505FMz;
        super.A02 = uri;
        super.A01 = uri2;
        super.A05 = str2;
        super.A06 = str3;
        super.A04 = c8i3;
        super.A08 = str4;
        super.A07 = str5;
        this.A0C = c44896LAu.A0E;
        this.A09 = c44896LAu.A08;
        this.A0o = c44896LAu.A0y;
        this.A0p = c44896LAu.A0z;
        this.A0G = c44896LAu.A0J;
        this.A0X = c44896LAu.A0c;
        this.A0T = c44896LAu.A0Y;
        this.A0U = c44896LAu.A0Z;
        this.A0W = c44896LAu.A0b;
        this.A0d = c44896LAu.A0i;
        this.A0a = c44896LAu.A0f;
        this.A0g = c44896LAu.A0l;
        this.A0D = c44896LAu.A0F;
        this.A0L = c44896LAu.A0P;
        this.A0M = c44896LAu.A0Q;
        this.A0f = c44896LAu.A0k;
        this.A0e = c44896LAu.A0j;
        this.A0F = c44896LAu.A0H;
        this.A0h = c44896LAu.A0m;
        this.A0c = c44896LAu.A0h;
        this.A07 = c44896LAu.A06;
        this.A08 = c44896LAu.A07;
        this.A0E = c44896LAu.A0G;
        this.A0N = c44896LAu.A0R;
        this.A0K = c44896LAu.A0O;
        this.A0H = c44896LAu.A0K;
        this.A0Y = c44896LAu.A0d;
        this.A0R = c44896LAu.A0W;
        this.A0l = c44896LAu.A0v;
        this.A0O = c44896LAu.A0S;
        this.A00 = c44896LAu.A0T;
        this.A0u = c44896LAu.A14;
        this.A0v = c44896LAu.A15;
        this.A10 = c44896LAu.A1A;
        this.A0w = c44896LAu.A16;
        this.A14 = c44896LAu.A1E;
        this.A11 = c44896LAu.A1B;
        this.A12 = c44896LAu.A1C;
        this.A13 = c44896LAu.A1D;
        this.A0z = c44896LAu.A19;
        this.A0y = c44896LAu.A18;
        this.A0x = c44896LAu.A17;
        this.A0S = c44896LAu.A0X;
        this.A0m = c44896LAu.A0w;
        this.A01 = c44896LAu.A00;
        this.A02 = c44896LAu.A01;
        this.A0b = c44896LAu.A0g;
        this.A0I = c44896LAu.A0M;
        this.A15 = A00();
        this.A0J = c44896LAu.A0N;
        this.A0i = c44896LAu.A0s;
        this.A0s = c44896LAu.A12;
        this.A0r = c44896LAu.A11;
        this.A0q = c44896LAu.A10;
        this.A0k = c44896LAu.A0u;
        this.A0j = c44896LAu.A0t;
        this.A0t = c44896LAu.A13;
        this.A0Z = c44896LAu.A0e;
        this.A0V = c44896LAu.A0a;
        this.A06 = c44896LAu.A05;
        super.A00 = c44896LAu.A09;
        this.A0n = c44896LAu.A0x;
        this.A0P = c44896LAu.A0U;
        this.A0A = c44896LAu.A0B;
        this.A0Q = c44896LAu.A0V;
        this.A05 = c44896LAu.A04;
        this.A04 = c44896LAu.A03;
        this.A03 = c44896LAu.A02;
        this.A0B = c44896LAu.A0C;
    }
}
