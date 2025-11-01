package com.facebook.camerarollprocessor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaFeatureData implements Parcelable {
    public static volatile ImmutableList A0G;
    public static volatile ImmutableList A0H;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(5);
    public Location A00;
    public InspirationZoomCropParams A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public Double A0B;
    public Double A0C;
    public Double A0D;
    public Double A0E;
    public Set A0F;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002f A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:3:0x0018, B:5:0x0022, B:6:0x002c, B:7:0x002f, B:11:0x003c, B:13:0x0044, B:14:0x0049, B:16:0x0051, B:17:0x0058, B:19:0x0060, B:20:0x0069, B:22:0x0071, B:23:0x0078, B:25:0x0081, B:26:0x0088, B:28:0x0090, B:29:0x0097, B:31:0x009f, B:32:0x00a4, B:34:0x00ac, B:35:0x00b1, B:37:0x00b9, B:38:0x00c5, B:40:0x00cd, B:41:0x00d3, B:43:0x00db, B:44:0x00e1, B:46:0x00e9, B:47:0x00f1, B:49:0x00f9, B:50:0x0101, B:52:0x0109, B:53:0x0111, B:55:0x011a, B:8:0x0032), top: B:61:0x0018 }] */
        /* JADX WARN: Type inference failed for: r1v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r1v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r1v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r1;
            EnumC39391nP enumC39391nPA00;
            ImmutableList immutableListA01 = null;
            ImmutableList immutableListA012 = null;
            Location location = null;
            Double dA0h = null;
            ImmutableList immutableListA013 = null;
            Double dA0h2 = null;
            ImmutableList immutableListA014 = null;
            ImmutableList immutableListA015 = null;
            ImmutableList immutableListA016 = null;
            Double dA0h3 = null;
            Double dA0h4 = null;
            ImmutableList immutableListA017 = null;
            InspirationZoomCropParams inspirationZoomCropParamsA0R = null;
            ImmutableList immutableListA018 = null;
            ImmutableList immutableListA019 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    r1 = abstractC78133k5;
                    if (r1.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(r1);
                        switch (strA0q.hashCode()) {
                            case -1816868889:
                                if (!strA0q.equals("x_ray_concepts")) {
                                    r1.A2B();
                                    break;
                                } else {
                                    immutableListA019 = AbstractC39481nm.A01(r1, c4mv, XRayConcept.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(immutableListA019, "xRayConcepts", hashSetA0x);
                                    break;
                                }
                            case -1641839324:
                                if (strA0q.equals("scene_x_keywords")) {
                                    immutableListA016 = AbstractC39481nm.A01(r1, c4mv, ContextualFeatureConcept.class);
                                    break;
                                }
                                break;
                            case -1408481449:
                                if (strA0q.equals("embedding")) {
                                    immutableListA01 = AbstractC39481nm.A01(r1, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case -826410124:
                                if (strA0q.equals("scene_x_fb_concepts")) {
                                    immutableListA015 = AbstractC39481nm.A01(r1, c4mv, ContextualFeatureConcept.class);
                                    break;
                                }
                                break;
                            case -764199873:
                                if (strA0q.equals("occlusion_value")) {
                                    dA0h = AbstractC50865Og0.A0h(r1, c4mv);
                                    break;
                                }
                                break;
                            case -692499435:
                                if (strA0q.equals("scene_x_violence")) {
                                    dA0h4 = AbstractC50865Og0.A0h(r1, c4mv);
                                    break;
                                }
                                break;
                            case 97187254:
                                if (strA0q.equals("faces")) {
                                    immutableListA012 = AbstractC39481nm.A01(r1, c4mv, Face.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(immutableListA012, "faces", hashSetA0x);
                                    break;
                                }
                                break;
                            case 414484946:
                                if (strA0q.equals("scene_x_aesthetic")) {
                                    dA0h2 = AbstractC50865Og0.A0h(r1, c4mv);
                                    break;
                                }
                                break;
                            case 844684299:
                                if (strA0q.equals("scene_x_nudity")) {
                                    dA0h3 = AbstractC50865Og0.A0h(r1, c4mv);
                                    break;
                                }
                                break;
                            case 1309367998:
                                if (strA0q.equals("scene_x_xray_concepts")) {
                                    immutableListA017 = AbstractC39481nm.A01(r1, c4mv, ContextualFeatureConcept.class);
                                    break;
                                }
                                break;
                            case 1524021528:
                                if (strA0q.equals("visual_embedding")) {
                                    immutableListA018 = AbstractC39481nm.A01(r1, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case 1791890166:
                                if (strA0q.equals("scene_x_embeddings")) {
                                    immutableListA014 = AbstractC39481nm.A01(r1, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case 1901043637:
                                if (strA0q.equals("location")) {
                                    location = (Location) AbstractC39481nm.A03(r1, c4mv, Location.class);
                                    break;
                                }
                                break;
                            case 1940272554:
                                if (strA0q.equals("saliency")) {
                                    immutableListA013 = AbstractC39481nm.A01(r1, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case 1991768888:
                                if (strA0q.equals("smart_crop_value")) {
                                    inspirationZoomCropParamsA0R = AbstractC50866Og1.A0R(r1, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r1);
                    r1 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r1, MediaFeatureData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r1);
            return new MediaFeatureData(location, inspirationZoomCropParamsA0R, immutableListA01, immutableListA012, immutableListA013, immutableListA014, immutableListA015, immutableListA016, immutableListA017, immutableListA018, immutableListA019, dA0h, dA0h2, dA0h3, dA0h4, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaFeatureData mediaFeatureData = (MediaFeatureData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "embedding", mediaFeatureData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "faces", mediaFeatureData.A00());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaFeatureData.A00, "location");
            AbstractC39481nm.A0A(c4mk, mediaFeatureData.A0B, "occlusion_value");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "saliency", mediaFeatureData.A04);
            AbstractC39481nm.A0A(c4mk, mediaFeatureData.A0C, "scene_x_aesthetic");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "scene_x_embeddings", mediaFeatureData.A05);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "scene_x_fb_concepts", mediaFeatureData.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "scene_x_keywords", mediaFeatureData.A07);
            AbstractC39481nm.A0A(c4mk, mediaFeatureData.A0D, "scene_x_nudity");
            AbstractC39481nm.A0A(c4mk, mediaFeatureData.A0E, "scene_x_violence");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "scene_x_xray_concepts", mediaFeatureData.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaFeatureData.A01, "smart_crop_value");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "visual_embedding", mediaFeatureData.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "x_ray_concepts", mediaFeatureData.A01());
            c4mk.A0j();
        }
    }

    public MediaFeatureData(Location location, InspirationZoomCropParams inspirationZoomCropParams, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, ImmutableList immutableList6, ImmutableList immutableList7, ImmutableList immutableList8, ImmutableList immutableList9, Double d, Double d2, Double d3, Double d4, Set set) {
        this.A02 = immutableList;
        this.A03 = immutableList2;
        this.A00 = location;
        this.A0B = d;
        this.A04 = immutableList3;
        this.A0C = d2;
        this.A05 = immutableList4;
        this.A06 = immutableList5;
        this.A07 = immutableList6;
        this.A0D = d3;
        this.A0E = d4;
        this.A08 = immutableList7;
        this.A01 = inspirationZoomCropParams;
        this.A09 = immutableList8;
        this.A0A = immutableList9;
        this.A0F = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public ImmutableList A00() {
        if (this.A0F.contains("faces")) {
            return this.A03;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    A0G = immutableListM410of;
                }
            }
        }
        return A0G;
    }

    public ImmutableList A01() {
        if (this.A0F.contains("xRayConcepts")) {
            return this.A0A;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    A0H = immutableListM410of;
                }
            }
        }
        return A0H;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaFeatureData) {
                MediaFeatureData mediaFeatureData = (MediaFeatureData) obj;
                if (!C24750yX.areEqual(this.A02, mediaFeatureData.A02) || !C24750yX.areEqual(A00(), mediaFeatureData.A00()) || !C24750yX.areEqual(this.A00, mediaFeatureData.A00) || !C24750yX.areEqual(this.A0B, mediaFeatureData.A0B) || !C24750yX.areEqual(this.A04, mediaFeatureData.A04) || !C24750yX.areEqual(this.A0C, mediaFeatureData.A0C) || !C24750yX.areEqual(this.A05, mediaFeatureData.A05) || !C24750yX.areEqual(this.A06, mediaFeatureData.A06) || !C24750yX.areEqual(this.A07, mediaFeatureData.A07) || !C24750yX.areEqual(this.A0D, mediaFeatureData.A0D) || !C24750yX.areEqual(this.A0E, mediaFeatureData.A0E) || !C24750yX.areEqual(this.A08, mediaFeatureData.A08) || !C24750yX.areEqual(this.A01, mediaFeatureData.A01) || !C24750yX.areEqual(this.A09, mediaFeatureData.A09) || !C24750yX.areEqual(A01(), mediaFeatureData.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A04(this.A09, C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A0C, C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A00, C2N6.A04(A00(), C2N6.A03(this.A02)))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A03;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((Face) c4ggA162.next(), i);
            }
        }
        C18P.A0w(parcel, this.A00, i);
        AbstractC44815L6u.A10(parcel, this.A0B);
        ImmutableList immutableList3 = this.A04;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA163);
            }
        }
        AbstractC44815L6u.A10(parcel, this.A0C);
        ImmutableList immutableList4 = this.A05;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA164);
            }
        }
        ImmutableList immutableList5 = this.A06;
        if (immutableList5 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA165 = ECK.A16(parcel, immutableList5);
            while (c4ggA165.hasNext()) {
                parcel.writeParcelable((ContextualFeatureConcept) c4ggA165.next(), i);
            }
        }
        ImmutableList immutableList6 = this.A07;
        if (immutableList6 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA166 = ECK.A16(parcel, immutableList6);
            while (c4ggA166.hasNext()) {
                parcel.writeParcelable((ContextualFeatureConcept) c4ggA166.next(), i);
            }
        }
        AbstractC44815L6u.A10(parcel, this.A0D);
        AbstractC44815L6u.A10(parcel, this.A0E);
        ImmutableList immutableList7 = this.A08;
        if (immutableList7 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA167 = ECK.A16(parcel, immutableList7);
            while (c4ggA167.hasNext()) {
                parcel.writeParcelable((ContextualFeatureConcept) c4ggA167.next(), i);
            }
        }
        AbstractC50866Og1.A0y(parcel, this.A01, i);
        ImmutableList immutableList8 = this.A09;
        if (immutableList8 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA168 = ECK.A16(parcel, immutableList8);
            while (c4ggA168.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA168);
            }
        }
        ImmutableList immutableList9 = this.A0A;
        if (immutableList9 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA169 = ECK.A16(parcel, immutableList9);
            while (c4ggA169.hasNext()) {
                parcel.writeParcelable((XRayConcept) c4ggA169.next(), i);
            }
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0F);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
