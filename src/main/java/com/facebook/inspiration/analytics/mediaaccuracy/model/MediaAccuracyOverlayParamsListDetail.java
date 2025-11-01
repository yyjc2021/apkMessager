package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.EnumC39391nP;
import p000X.QYX;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyOverlayParamsListDetail {
    public final int A00;
    public final ImmutableList A01;
    public final String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x004b, B:20:0x0053, B:24:0x0062, B:12:0x0025, B:14:0x002d, B:15:0x0039, B:17:0x0041, B:21:0x0059), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QYX qyx = new QYX();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1997791672) {
                            if (iHashCode != -84625186) {
                                if (iHashCode == 1523790919 && strA0q.equals("number_of_overlay_params")) {
                                    qyx.A00 = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("source_type")) {
                                String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                qyx.A02 = strA04;
                                C2N6.A07(strA04, "sourceType");
                            }
                        } else if (strA0q.equals("overlay_params_list")) {
                            qyx.A01(AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaAccuracyOverlayParams.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyOverlayParamsListDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyOverlayParamsListDetail(qyx);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail = (MediaAccuracyOverlayParamsListDetail) obj;
            c4mk.A0m();
            int i = mediaAccuracyOverlayParamsListDetail.A00;
            c4mk.A16("number_of_overlay_params");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "overlay_params_list", mediaAccuracyOverlayParamsListDetail.A01);
            AbstractC39481nm.A0E(c4mk, "source_type", mediaAccuracyOverlayParamsListDetail.A02);
            c4mk.A0j();
        }
    }

    public MediaAccuracyOverlayParamsListDetail(QYX qyx) {
        this.A00 = qyx.A00;
        ImmutableList immutableList = qyx.A01;
        C2N6.A07(immutableList, "overlayParamsList");
        this.A01 = immutableList;
        String str = qyx.A02;
        C2N6.A07(str, "sourceType");
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyOverlayParamsListDetail) {
                MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail = (MediaAccuracyOverlayParamsListDetail) obj;
                if (this.A00 != mediaAccuracyOverlayParamsListDetail.A00 || !C24750yX.areEqual(this.A01, mediaAccuracyOverlayParamsListDetail.A01) || !C24750yX.areEqual(this.A02, mediaAccuracyOverlayParamsListDetail.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, this.A00 + 31));
    }
}
