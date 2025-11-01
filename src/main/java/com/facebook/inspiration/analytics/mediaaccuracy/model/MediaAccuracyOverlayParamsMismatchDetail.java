package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53580QPh;
import p000X.EnumC39391nP;
import p000X.QYX;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyOverlayParamsMismatchDetail {
    public static volatile MediaAccuracyOverlayParamsListDetail A04;
    public static volatile MediaAccuracyOverlayParamsListDetail A05;
    public final ImmutableList A00;
    public final MediaAccuracyOverlayParamsListDetail A01;
    public final MediaAccuracyOverlayParamsListDetail A02;
    public final Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x004a, B:20:0x0052, B:24:0x0066, B:12:0x0025, B:14:0x002d, B:15:0x0036, B:17:0x003e, B:21:0x005d), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53580QPh c53580QPh = new C53580QPh();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1565060658) {
                            if (iHashCode != 1243308165) {
                                if (iHashCode == 1463517832 && strA0q.equals("overlay_params_list_detail_base")) {
                                    c53580QPh.A01((MediaAccuracyOverlayParamsListDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyOverlayParamsListDetail.class));
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("overlay_params_mismatch_detail_list")) {
                                c53580QPh.A02 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaAccuracyOverlayMismatchParams.class);
                            }
                        } else if (strA0q.equals("overlay_params_list_detail_compare")) {
                            c53580QPh.A00((MediaAccuracyOverlayParamsListDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyOverlayParamsListDetail.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyOverlayParamsMismatchDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyOverlayParamsMismatchDetail(c53580QPh);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyOverlayParamsMismatchDetail mediaAccuracyOverlayParamsMismatchDetail = (MediaAccuracyOverlayParamsMismatchDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParamsMismatchDetail.A00(), "overlay_params_list_detail_base");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParamsMismatchDetail.A01(), "overlay_params_list_detail_compare");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "overlay_params_mismatch_detail_list", mediaAccuracyOverlayParamsMismatchDetail.A00);
            c4mk.A0j();
        }
    }

    public MediaAccuracyOverlayParamsMismatchDetail(C53580QPh c53580QPh) {
        this.A01 = c53580QPh.A00;
        this.A02 = c53580QPh.A01;
        this.A00 = c53580QPh.A02;
        this.A03 = Collections.unmodifiableSet(c53580QPh.A03);
    }

    public MediaAccuracyOverlayParamsListDetail A00() {
        if (this.A03.contains("overlayParamsListDetailBase")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = QYX.A00();
                }
            }
        }
        return A04;
    }

    public MediaAccuracyOverlayParamsListDetail A01() {
        if (this.A03.contains("overlayParamsListDetailCompare")) {
            return this.A02;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = QYX.A00();
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyOverlayParamsMismatchDetail) {
                MediaAccuracyOverlayParamsMismatchDetail mediaAccuracyOverlayParamsMismatchDetail = (MediaAccuracyOverlayParamsMismatchDetail) obj;
                if (!C24750yX.areEqual(A00(), mediaAccuracyOverlayParamsMismatchDetail.A00()) || !C24750yX.areEqual(A01(), mediaAccuracyOverlayParamsMismatchDetail.A01()) || !C24750yX.areEqual(this.A00, mediaAccuracyOverlayParamsMismatchDetail.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(A01(), C2N6.A03(A00())));
    }
}
