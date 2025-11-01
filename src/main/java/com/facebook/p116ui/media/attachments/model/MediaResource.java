package com.facebook.p116ui.media.attachments.model;

import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.music.MusicMetaData;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C5VO;
import p000X.C5VR;
import p000X.C5VS;
import p000X.C5VT;
import p000X.C5VV;
import p000X.C5VY;
import p000X.C7V3;
import p000X.EnumC113705Vb;
import p000X.EnumC113715Vc;

/* loaded from: classes4.dex */
public final class MediaResource implements Parcelable {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final long A0A;
    public final long A0B;
    public final RectF A0C;
    public final Uri A0D;
    public final Uri A0E;
    public final Uri A0F;
    public final Uri A0G;
    public final ExifOrientation A0H;
    public final MemoryShareMetadata A0I;
    public final ContentAppAttribution A0J;
    public final ThreadKey A0K;
    public final MusicData A0L;
    public final SphericalPhotoMetadata A0M;
    public final AnimatedMediaPreprocessData A0N;
    public final C5VV A0O;
    public final C5VT A0P;
    public final EnumC113715Vc A0Q;
    public final C5VO A0R;
    public final MediaResource A0S;
    public final MediaSourceAttributionData A0T;
    public final MediaUploadResult A0U;
    public final ProgressiveJpegResult A0V;
    public final VideoTranscodeParams A0W;
    public final MusicMetaData A0X;
    public final MediaResourceCameraPosition A0Y;
    public final MediaResourceSendSource A0Z;
    public final WaveformData A0a;
    public final HighlightsTabMetadata A0b;
    public final WearablesAttributionMessageMetadata A0c;
    public final ImmutableMap A0d;
    public final Float A0e;
    public final Integer A0f;
    public final Integer A0g;
    public final Integer A0h;
    public final String A0i;
    public final String A0j;
    public final String A0k;
    public final String A0l;
    public final String A0m;
    public final String A0n;
    public final String A0o;
    public final String A0p;
    public final String A0q;
    public final String A0r;
    public final String A0s;
    public final String A0t;
    public final String A0u;
    public final String A0v;
    public final String A0w;
    public final String A0x;
    public final String A0y;
    public final String A0z;
    public final String A10;
    public final String A11;
    public final String A12;
    public final String A13;
    public final boolean A14;
    public final boolean A15;
    public final boolean A16;
    public final boolean A17;
    public final boolean A18;
    public final boolean A19;
    public final boolean A1A;
    public final boolean A1B;
    public final boolean A1C;
    public final boolean A1D;
    public final boolean A1E;
    public final boolean A1F;
    public static final Comparator A1H = C5VR.A00;
    public static final RectF A1G = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public static final Parcelable.Creator CREATOR = new C186178pZ(94);

    /* JADX WARN: Multi-variable type inference failed */
    public MediaResource(Parcel parcel) {
        MediaResourceCameraPosition mediaResourceCameraPosition;
        Object next;
        Parcelable parcelable = parcel.readParcelable(null);
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0G = (Uri) parcelable;
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0R = C5VO.valueOf(string);
        this.A0P = (C5VT) C5VT.A01.get(parcel.readInt());
        Class cls = Integer.TYPE;
        this.A0g = (Integer) AbstractC93744aC.A0d(parcel, cls);
        this.A0w = parcel.readString();
        this.A0v = parcel.readString();
        this.A0j = parcel.readString();
        this.A0u = parcel.readString();
        this.A0k = parcel.readString();
        this.A0O = (C5VV) C5VV.A01.get(parcel.readInt());
        this.A0F = (Uri) parcel.readParcelable(null);
        this.A09 = parcel.readLong();
        this.A0S = (MediaResource) C18O.A07(parcel, MediaResource.class);
        this.A08 = parcel.readLong();
        this.A04 = parcel.readInt();
        this.A00 = parcel.readInt();
        Serializable serializable = parcel.readSerializable();
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.common.util.ExifOrientation");
        this.A0H = (ExifOrientation) serializable;
        this.A0q = parcel.readString();
        this.A03 = parcel.readInt();
        this.A17 = AnonymousClass001.A1N(parcel.readInt());
        this.A0E = (Uri) C18O.A07(parcel, Uri.class);
        this.A0h = (Integer) AbstractC93744aC.A0d(parcel, cls);
        this.A0V = (ProgressiveJpegResult) C18O.A07(parcel, ProgressiveJpegResult.class);
        this.A10 = parcel.readString();
        this.A0z = parcel.readString();
        this.A0K = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
        this.A0y = parcel.readString();
        this.A07 = parcel.readLong();
        this.A0C = (RectF) parcel.readParcelable(null);
        this.A18 = C51T.A0L(parcel);
        this.A1F = parcel.readInt() != 0;
        this.A02 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A0U = (MediaUploadResult) C18O.A07(parcel, MediaUploadResult.class);
        this.A14 = C51T.A0L(parcel);
        HashMap hashMap = parcel.readHashMap(null);
        C24750yX.A0K(hashMap, AbstractC44809L6o.A00(26));
        this.A0d = ImmutableMap.copyOf((Map) hashMap);
        this.A0J = (ContentAppAttribution) C18O.A07(parcel, MediaResource.class);
        this.A0D = (Uri) parcel.readParcelable(null);
        this.A1A = C51T.A0L(parcel);
        this.A06 = parcel.readLong();
        this.A05 = parcel.readLong();
        this.A1C = C51T.A0L(parcel);
        this.A1B = C51T.A0L(parcel);
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0m = string2;
        this.A0p = parcel.readString();
        this.A0Z = C7V3.A00(parcel.readString());
        String string3 = parcel.readString();
        if (string3 == null || string3.length() == 0) {
            mediaResourceCameraPosition = MediaResourceCameraPosition.A01;
        } else {
            Iterator<E> it = EnumC113705Vb.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (C24750yX.areEqual(((EnumC113705Vb) next).analyticsName, string3)) {
                        break;
                    }
                }
            }
            EnumC113705Vb enumC113705Vb = (EnumC113705Vb) next;
            mediaResourceCameraPosition = new MediaResourceCameraPosition(enumC113705Vb == null ? EnumC113705Vb.A04 : enumC113705Vb);
        }
        this.A0Y = mediaResourceCameraPosition;
        this.A0n = parcel.readString();
        String string4 = parcel.readString();
        if (string4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0Q = EnumC113715Vc.valueOf(string4);
        this.A0M = (SphericalPhotoMetadata) C18O.A07(parcel, SphericalPhotoMetadata.class);
        this.A0L = (MusicData) C18O.A07(parcel, MusicData.class);
        this.A0B = parcel.readLong();
        this.A0A = parcel.readLong();
        this.A1E = C51T.A0L(parcel);
        this.A11 = parcel.readString();
        this.A0l = parcel.readString();
        this.A0x = parcel.readString();
        this.A0s = parcel.readString();
        this.A0r = parcel.readString();
        this.A0N = (AnimatedMediaPreprocessData) C18O.A07(parcel, AnimatedMediaPreprocessData.class);
        this.A0X = (MusicMetaData) C18O.A07(parcel, MusicMetaData.class);
        this.A0a = (WaveformData) C18O.A07(parcel, WaveformData.class);
        this.A0f = (Integer) AbstractC93744aC.A0d(parcel, cls);
        this.A13 = parcel.readString();
        this.A0i = parcel.readString();
        this.A0t = parcel.readString();
        this.A16 = C51T.A0L(parcel);
        this.A19 = C51T.A0L(parcel);
        this.A1D = C51T.A0L(parcel);
        this.A0e = parcel.readInt() == 1 ? Float.valueOf(parcel.readFloat()) : null;
        this.A0I = (MemoryShareMetadata) C18O.A07(parcel, MemoryShareMetadata.class);
        this.A0b = (HighlightsTabMetadata) C18O.A07(parcel, HighlightsTabMetadata.class);
        this.A0o = parcel.readString();
        this.A0T = (MediaSourceAttributionData) C18O.A07(parcel, MediaSourceAttributionData.class);
        this.A0c = (WearablesAttributionMessageMetadata) C18O.A07(parcel, WearablesAttributionMessageMetadata.class);
        this.A15 = C51T.A0L(parcel);
        this.A0W = (VideoTranscodeParams) C18O.A07(parcel, VideoTranscodeParams.class);
        this.A12 = parcel.readString();
    }

    public final int A00() {
        long j = this.A08;
        int i = this.A02;
        long j2 = i >= 0 ? i : 0L;
        int i2 = this.A01;
        if (i2 >= 0) {
            j = i2;
        }
        return (int) Math.min((long) Math.max(0.0d, j - j2), j);
    }

    public final String A01() {
        C5VT c5vt;
        MediaResourceSendSource mediaResourceSendSource = this.A0Z;
        return (mediaResourceSendSource.A00 != C5VY.A0q || (c5vt = this.A0P) == C5VT.A0S) ? mediaResourceSendSource.toString() : c5vt.DBSerialValue;
    }

    public final String A02() {
        MediaUploadResult mediaUploadResult = this.A0U;
        if (mediaUploadResult != null) {
            return mediaUploadResult.A08;
        }
        return null;
    }

    public final boolean A03() {
        String str = this.A0y;
        return "image/gif".equals(str) || "image/webp".equals(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MediaResource)) {
            return false;
        }
        MediaResource mediaResource = (MediaResource) obj;
        return C24750yX.areEqual(this.A0G, mediaResource.A0G) && this.A0R == mediaResource.A0R && this.A0P == mediaResource.A0P && C24750yX.areEqual(this.A0g, mediaResource.A0g) && C24750yX.areEqual(this.A0w, mediaResource.A0w) && C24750yX.areEqual(this.A0v, mediaResource.A0v) && C24750yX.areEqual(this.A0j, mediaResource.A0j) && C24750yX.areEqual(this.A0u, mediaResource.A0u) && C24750yX.areEqual(this.A0k, mediaResource.A0k) && this.A0O == mediaResource.A0O && C24750yX.areEqual(this.A0F, mediaResource.A0F) && C24750yX.areEqual(this.A0V, mediaResource.A0V) && this.A09 == mediaResource.A09 && C24750yX.areEqual(this.A0S, mediaResource.A0S) && this.A08 == mediaResource.A08 && this.A04 == mediaResource.A04 && this.A00 == mediaResource.A00 && this.A0H == mediaResource.A0H && this.A03 == mediaResource.A03 && this.A17 == mediaResource.A17 && C24750yX.areEqual(this.A0E, mediaResource.A0E) && C24750yX.areEqual(this.A0h, mediaResource.A0h) && C24750yX.areEqual(this.A10, mediaResource.A10) && C24750yX.areEqual(this.A0z, mediaResource.A0z) && C24750yX.areEqual(this.A0K, mediaResource.A0K) && C24750yX.areEqual(this.A0y, mediaResource.A0y) && this.A07 == mediaResource.A07 && C24750yX.areEqual(this.A0C, mediaResource.A0C) && this.A18 == mediaResource.A18 && this.A1F == mediaResource.A1F && this.A02 == mediaResource.A02 && this.A01 == mediaResource.A01 && C24750yX.areEqual(this.A0U, mediaResource.A0U) && this.A14 == mediaResource.A14 && C24750yX.areEqual(this.A0d, mediaResource.A0d) && C24750yX.areEqual(this.A0J, mediaResource.A0J) && C24750yX.areEqual(this.A0D, mediaResource.A0D) && this.A1A == mediaResource.A1A && this.A06 == mediaResource.A06 && this.A05 == mediaResource.A05 && this.A1C == mediaResource.A1C && this.A1B == mediaResource.A1B && C24750yX.areEqual(this.A0m, mediaResource.A0m) && C24750yX.areEqual(this.A0p, mediaResource.A0p) && C24750yX.areEqual(this.A0Z, mediaResource.A0Z) && C24750yX.areEqual(this.A0Y, mediaResource.A0Y) && C24750yX.areEqual(this.A0n, mediaResource.A0n) && this.A0Q == mediaResource.A0Q && C24750yX.areEqual(this.A0M, mediaResource.A0M) && C24750yX.areEqual(this.A0L, mediaResource.A0L) && this.A0B == mediaResource.A0B && this.A0A == mediaResource.A0A && this.A1E == mediaResource.A1E && C24750yX.areEqual(this.A11, mediaResource.A11) && C24750yX.areEqual(this.A0l, mediaResource.A0l) && C24750yX.areEqual(this.A0x, mediaResource.A0x) && C24750yX.areEqual(this.A0s, mediaResource.A0s) && C24750yX.areEqual(this.A0r, mediaResource.A0r) && C24750yX.areEqual(this.A0N, mediaResource.A0N) && C24750yX.areEqual(this.A0X, mediaResource.A0X) && C24750yX.areEqual(this.A0a, mediaResource.A0a) && C24750yX.areEqual(this.A0f, mediaResource.A0f) && C24750yX.areEqual(this.A13, mediaResource.A13) && C24750yX.areEqual(this.A0i, mediaResource.A0i) && C24750yX.areEqual(this.A0t, mediaResource.A0t) && this.A16 == mediaResource.A16 && this.A19 == mediaResource.A19 && this.A1D == mediaResource.A1D && C24750yX.A0S(this.A0e, mediaResource.A0e) && C24750yX.areEqual(this.A0I, mediaResource.A0I) && C24750yX.areEqual(this.A0b, mediaResource.A0b) && C24750yX.areEqual(this.A0o, mediaResource.A0o) && C24750yX.areEqual(this.A0T, mediaResource.A0T) && C24750yX.areEqual(this.A0c, mediaResource.A0c) && this.A15 == mediaResource.A15 && C24750yX.areEqual(this.A0W, mediaResource.A0W) && C24750yX.areEqual(this.A12, mediaResource.A12);
    }

    public int hashCode() {
        Object[] objArr = new Object[78];
        System.arraycopy(new Object[]{this.A0G, this.A0R, this.A0P, this.A0g, this.A0w, this.A0v, this.A0j, this.A0u, this.A0k, this.A0O, this.A0F, this.A0V, Long.valueOf(this.A09), this.A0S, Long.valueOf(this.A08), Integer.valueOf(this.A04), Integer.valueOf(this.A00), this.A0H, this.A0q, Integer.valueOf(this.A03), Boolean.valueOf(this.A17), this.A0E, this.A0h, this.A10, this.A0z, this.A0K, this.A0y}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{Long.valueOf(this.A07), this.A0C, Boolean.valueOf(this.A18), Boolean.valueOf(this.A1F), Integer.valueOf(this.A02), Integer.valueOf(this.A01), this.A0U, Boolean.valueOf(this.A14), this.A0d, this.A0J, this.A0D, Boolean.valueOf(this.A1A), Long.valueOf(this.A06), Long.valueOf(this.A05), Boolean.valueOf(this.A1C), Boolean.valueOf(this.A1B), this.A0m, this.A0p, this.A0Z, this.A0Y, this.A0n, this.A0Q, this.A0M, this.A0L, Long.valueOf(this.A0B), Long.valueOf(this.A0A), Boolean.valueOf(this.A1E)}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{this.A11, this.A0l, this.A0x, this.A0s, this.A0r, this.A0N, this.A0X, this.A0a, this.A0f, this.A13, this.A0i, this.A0t, Boolean.valueOf(this.A16), Boolean.valueOf(this.A19), Boolean.valueOf(this.A1D), this.A0e, this.A0I, this.A0b, this.A0o, this.A0T, this.A0c, Boolean.valueOf(this.A15), this.A0W, this.A12}, 0, objArr, 54, 24);
        return Arrays.hashCode(objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A0G, i);
        C18N.A1D(parcel, this.A0R);
        AbstractC93734aB.A1J(parcel, this.A0P);
        parcel.writeValue(this.A0g);
        parcel.writeString(this.A0w);
        parcel.writeString(this.A0v);
        parcel.writeString(this.A0j);
        parcel.writeString(this.A0u);
        parcel.writeString(this.A0k);
        AbstractC93734aB.A1J(parcel, this.A0O);
        parcel.writeParcelable(this.A0F, i);
        parcel.writeLong(this.A09);
        parcel.writeParcelable(this.A0S, i);
        parcel.writeLong(this.A08);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeSerializable(this.A0H);
        parcel.writeString(this.A0q);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A17 ? 1 : 0);
        parcel.writeParcelable(this.A0E, i);
        parcel.writeValue(this.A0h);
        parcel.writeParcelable(this.A0V, i);
        parcel.writeString(this.A10);
        parcel.writeString(this.A0z);
        parcel.writeParcelable(this.A0K, i);
        parcel.writeString(this.A0y);
        parcel.writeLong(this.A07);
        parcel.writeParcelable(this.A0C, i);
        parcel.writeInt(this.A18 ? 1 : 0);
        parcel.writeInt(this.A1F ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeParcelable(this.A0U, i);
        parcel.writeInt(this.A14 ? 1 : 0);
        parcel.writeMap(this.A0d);
        parcel.writeParcelable(this.A0J, i);
        parcel.writeParcelable(this.A0D, i);
        parcel.writeInt(this.A1A ? 1 : 0);
        parcel.writeLong(this.A06);
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A1C ? 1 : 0);
        parcel.writeInt(this.A1B ? 1 : 0);
        parcel.writeString(this.A0m);
        parcel.writeString(this.A0p);
        parcel.writeString(this.A0Z.toString());
        parcel.writeString(this.A0Y.toString());
        parcel.writeString(this.A0n);
        C18N.A1D(parcel, this.A0Q);
        parcel.writeParcelable(this.A0M, i);
        parcel.writeParcelable(this.A0L, i);
        parcel.writeLong(this.A0B);
        parcel.writeLong(this.A0A);
        parcel.writeInt(this.A1E ? 1 : 0);
        parcel.writeString(this.A11);
        parcel.writeString(this.A0l);
        parcel.writeString(this.A0x);
        parcel.writeString(this.A0s);
        parcel.writeString(this.A0r);
        parcel.writeParcelable(this.A0N, i);
        parcel.writeParcelable(this.A0X, i);
        parcel.writeParcelable(this.A0a, i);
        parcel.writeValue(this.A0f);
        parcel.writeString(this.A13);
        parcel.writeString(this.A0i);
        parcel.writeString(this.A0t);
        parcel.writeInt(this.A16 ? 1 : 0);
        parcel.writeInt(this.A19 ? 1 : 0);
        parcel.writeInt(this.A1D ? 1 : 0);
        Float f = this.A0e;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        parcel.writeParcelable(this.A0I, i);
        parcel.writeParcelable(this.A0b, i);
        parcel.writeString(this.A0o);
        parcel.writeParcelable(this.A0T, i);
        parcel.writeParcelable(this.A0c, i);
        parcel.writeInt(this.A15 ? 1 : 0);
        parcel.writeParcelable(this.A0W, i);
        parcel.writeString(this.A12);
    }

    public MediaResource(C5VS c5vs) {
        ImmutableMap immutableMapCopyOf;
        Uri uri = c5vs.A0G;
        if (uri != null) {
            this.A0G = uri;
            C5VO c5vo = c5vs.A0R;
            if (c5vo != null) {
                this.A0R = c5vo;
                this.A0P = c5vs.A0P;
                this.A0g = c5vs.A0f;
                this.A0w = c5vs.A0v;
                this.A0v = c5vs.A0u;
                this.A0j = c5vs.A0i;
                this.A0u = c5vs.A0t;
                this.A0k = c5vs.A0j;
                this.A0O = c5vs.A0O;
                this.A0F = c5vs.A0F;
                this.A0V = c5vs.A0V;
                this.A09 = c5vs.A09;
                this.A0S = c5vs.A0S;
                this.A08 = c5vs.A08;
                this.A04 = c5vs.A04;
                this.A00 = c5vs.A00;
                this.A0H = c5vs.A0H;
                this.A0q = c5vs.A0p;
                this.A03 = c5vs.A03;
                this.A17 = c5vs.A17;
                this.A0E = c5vs.A0E;
                this.A0h = c5vs.A0g;
                this.A10 = c5vs.A0z;
                this.A0z = c5vs.A0y;
                this.A0K = c5vs.A0K;
                this.A0y = c5vs.A0x;
                this.A07 = c5vs.A07;
                this.A0C = c5vs.A0C;
                this.A18 = c5vs.A1C;
                this.A1F = c5vs.A1F;
                this.A02 = c5vs.A02;
                this.A01 = c5vs.A01;
                this.A0U = c5vs.A0U;
                this.A14 = c5vs.A15;
                Map map = c5vs.A13;
                if (map == null) {
                    immutableMapCopyOf = RegularImmutableMap.A03;
                } else {
                    immutableMapCopyOf = ImmutableMap.copyOf(map);
                }
                C24750yX.A0C(immutableMapCopyOf);
                this.A0d = immutableMapCopyOf;
                this.A0J = c5vs.A0J;
                this.A0D = c5vs.A0D;
                this.A1A = c5vs.A1A;
                this.A06 = c5vs.A06;
                this.A05 = c5vs.A05;
                this.A1C = c5vs.A18;
                this.A1B = c5vs.A1B;
                this.A0m = c5vs.A0l;
                this.A0p = c5vs.A0o;
                this.A0Z = c5vs.A0Z;
                this.A0Y = c5vs.A0Y;
                this.A0n = c5vs.A0m;
                this.A0Q = c5vs.A0Q;
                this.A0M = c5vs.A0M;
                this.A0L = c5vs.A0L;
                this.A0B = c5vs.A0B;
                this.A0A = c5vs.A0A;
                this.A1E = c5vs.A1E;
                this.A11 = c5vs.A10;
                this.A0l = c5vs.A0k;
                this.A0x = c5vs.A0w;
                this.A0s = c5vs.A0r;
                this.A0r = c5vs.A0q;
                this.A0N = c5vs.A0N;
                this.A0X = c5vs.A0X;
                this.A0a = c5vs.A0a;
                this.A0f = c5vs.A0e;
                this.A13 = c5vs.A12;
                this.A0i = c5vs.A0h;
                this.A0t = c5vs.A0s;
                this.A16 = c5vs.A16;
                this.A19 = c5vs.A19;
                this.A1D = c5vs.A1D;
                this.A0e = c5vs.A0d;
                this.A0I = c5vs.A0I;
                this.A0b = c5vs.A0b;
                this.A0o = c5vs.A0n;
                this.A0T = c5vs.A0T;
                this.A0c = c5vs.A0c;
                this.A15 = c5vs.A14;
                this.A0W = c5vs.A0W;
                this.A12 = c5vs.A11;
                return;
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
