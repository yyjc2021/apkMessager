package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import p000X.C53579QPg;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyAspectRatioMismatchDetail {
    public static volatile MediaAccuracyAspectRatioDetail A04;
    public static volatile MediaAccuracyAspectRatioDetail A05;
    public final MediaAccuracyAspectRatioDetail A00;
    public final MediaAccuracyAspectRatioDetail A01;
    public final MediaAccuracyAspectRatioDetail A02;
    public final Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0068 A[Catch: Exception -> 0x0072, TRY_LEAVE, TryCatch #0 {Exception -> 0x0072, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x004c, B:20:0x0054, B:24:0x0068, B:12:0x0025, B:14:0x002d, B:15:0x0039, B:17:0x0041, B:21:0x005f), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53579QPg c53579QPg = new C53579QPg();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -717941539) {
                            if (iHashCode != -445202524) {
                                if (iHashCode == 1113812786 && strA0q.equals("aspect_ratio_detail_compare")) {
                                    c53579QPg.A00((MediaAccuracyAspectRatioDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyAspectRatioDetail.class));
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("aspect_ratio_detail_base")) {
                                c53579QPg.A01((MediaAccuracyAspectRatioDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyAspectRatioDetail.class));
                            }
                        } else if (strA0q.equals("aspect_ratio_detail_optional_base")) {
                            c53579QPg.A02 = (MediaAccuracyAspectRatioDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyAspectRatioDetail.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyAspectRatioMismatchDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyAspectRatioMismatchDetail(c53579QPg);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail = (MediaAccuracyAspectRatioMismatchDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyAspectRatioMismatchDetail.A00(), "aspect_ratio_detail_base");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyAspectRatioMismatchDetail.A01(), "aspect_ratio_detail_compare");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyAspectRatioMismatchDetail.A00, "aspect_ratio_detail_optional_base");
            c4mk.A0j();
        }
    }

    public MediaAccuracyAspectRatioMismatchDetail(C53579QPg c53579QPg) {
        this.A01 = c53579QPg.A00;
        this.A02 = c53579QPg.A01;
        this.A00 = c53579QPg.A02;
        this.A03 = Collections.unmodifiableSet(c53579QPg.A03);
    }

    public MediaAccuracyAspectRatioDetail A00() {
        if (this.A03.contains("aspectRatioDetailBase")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new MediaAccuracyAspectRatioDetail();
                }
            }
        }
        return A04;
    }

    public MediaAccuracyAspectRatioDetail A01() {
        if (this.A03.contains("aspectRatioDetailCompare")) {
            return this.A02;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = new MediaAccuracyAspectRatioDetail();
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyAspectRatioMismatchDetail) {
                MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail = (MediaAccuracyAspectRatioMismatchDetail) obj;
                if (!C24750yX.areEqual(A00(), mediaAccuracyAspectRatioMismatchDetail.A00()) || !C24750yX.areEqual(A01(), mediaAccuracyAspectRatioMismatchDetail.A01()) || !C24750yX.areEqual(this.A00, mediaAccuracyAspectRatioMismatchDetail.A00)) {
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
