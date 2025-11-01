package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.photos.creativeediting.utilities.rendermodel.RenderInfo;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.QYX;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyDistortedOverlayMismatchDetail {
    public static volatile MediaAccuracyOverlayParamsListDetail A03;
    public static volatile RenderInfo A04;
    public final MediaAccuracyOverlayParamsListDetail A00;
    public final RenderInfo A01;
    public final Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #0 {Exception -> 0x0075, blocks: (B:3:0x0006, B:5:0x000e, B:9:0x0020, B:11:0x0028, B:13:0x003b, B:19:0x005f, B:23:0x006b, B:14:0x0040, B:16:0x0048, B:18:0x005b, B:20:0x0062), top: B:29:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail = null;
            RenderInfo renderInfo = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1627887177) {
                            if (iHashCode == -1039870424 && strA0q.equals("overlay_params_list_detail")) {
                                mediaAccuracyOverlayParamsListDetail = (MediaAccuracyOverlayParamsListDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyOverlayParamsListDetail.class);
                                str = "overlayParamsListDetail";
                                C2N6.A07(mediaAccuracyOverlayParamsListDetail, "overlayParamsListDetail");
                                if (!hashSetA0x.contains("overlayParamsListDetail")) {
                                    hashSetA0x = C18N.A0y(hashSetA0x);
                                    hashSetA0x.add(str);
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("render_info")) {
                            renderInfo = (RenderInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, RenderInfo.class);
                            str = "renderInfo";
                            C2N6.A07(renderInfo, "renderInfo");
                            if (!hashSetA0x.contains("renderInfo")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyDistortedOverlayMismatchDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyDistortedOverlayMismatchDetail(mediaAccuracyOverlayParamsListDetail, renderInfo, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyDistortedOverlayMismatchDetail mediaAccuracyDistortedOverlayMismatchDetail = (MediaAccuracyDistortedOverlayMismatchDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyDistortedOverlayMismatchDetail.A00(), "overlay_params_list_detail");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyDistortedOverlayMismatchDetail.A01(), "render_info");
            c4mk.A0j();
        }
    }

    public MediaAccuracyDistortedOverlayMismatchDetail(MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail, RenderInfo renderInfo, Set set) {
        this.A00 = mediaAccuracyOverlayParamsListDetail;
        this.A01 = renderInfo;
        this.A02 = Collections.unmodifiableSet(set);
    }

    public MediaAccuracyOverlayParamsListDetail A00() {
        if (this.A02.contains("overlayParamsListDetail")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = QYX.A00();
                }
            }
        }
        return A03;
    }

    public RenderInfo A01() {
        if (this.A02.contains("renderInfo")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new RenderInfo(ImmutableList.m410of(), 0, 0);
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyDistortedOverlayMismatchDetail) {
                MediaAccuracyDistortedOverlayMismatchDetail mediaAccuracyDistortedOverlayMismatchDetail = (MediaAccuracyDistortedOverlayMismatchDetail) obj;
                if (!C24750yX.areEqual(A00(), mediaAccuracyDistortedOverlayMismatchDetail.A00()) || !C24750yX.areEqual(A01(), mediaAccuracyDistortedOverlayMismatchDetail.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A03(A00()));
    }
}
