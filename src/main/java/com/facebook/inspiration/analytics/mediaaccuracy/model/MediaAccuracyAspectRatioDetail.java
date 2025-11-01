package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.QKG;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyAspectRatioDetail {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003b, B:17:0x0042, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x0069, B:26:0x0070, B:28:0x0078, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QKG qkg = new QKG();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1614480352:
                                if (!strA0q.equals("height_px")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qkg.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1439500848:
                                if (strA0q.equals("orientation")) {
                                    qkg.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1387124959:
                                if (strA0q.equals("width_px")) {
                                    qkg.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -115006108:
                                if (strA0q.equals("aspect_ratio")) {
                                    qkg.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -84625186:
                                if (strA0q.equals("source_type")) {
                                    qkg.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1271078965:
                                if (strA0q.equals("raw_exif_orientation_info")) {
                                    qkg.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyAspectRatioDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyAspectRatioDetail(qkg);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyAspectRatioDetail mediaAccuracyAspectRatioDetail = (MediaAccuracyAspectRatioDetail) obj;
            c4mk.A0m();
            float f = mediaAccuracyAspectRatioDetail.A00;
            c4mk.A16("aspect_ratio");
            c4mk.A0p(f);
            int i = mediaAccuracyAspectRatioDetail.A01;
            c4mk.A16("height_px");
            c4mk.A0q(i);
            int i2 = mediaAccuracyAspectRatioDetail.A02;
            c4mk.A16("orientation");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "raw_exif_orientation_info", mediaAccuracyAspectRatioDetail.A04);
            AbstractC39481nm.A0E(c4mk, "source_type", mediaAccuracyAspectRatioDetail.A05);
            ECK.A1W(c4mk, "width_px", mediaAccuracyAspectRatioDetail.A03);
        }
    }

    public MediaAccuracyAspectRatioDetail() {
        this.A00 = -1.0f;
        this.A01 = 0;
        this.A02 = -1;
        this.A04 = null;
        this.A05 = "DUMMY";
        this.A03 = 0;
    }

    public MediaAccuracyAspectRatioDetail(QKG qkg) {
        this.A00 = qkg.A00;
        this.A01 = qkg.A01;
        this.A02 = qkg.A02;
        this.A04 = qkg.A04;
        this.A05 = qkg.A05;
        this.A03 = qkg.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyAspectRatioDetail) {
                MediaAccuracyAspectRatioDetail mediaAccuracyAspectRatioDetail = (MediaAccuracyAspectRatioDetail) obj;
                if (this.A00 != mediaAccuracyAspectRatioDetail.A00 || this.A01 != mediaAccuracyAspectRatioDetail.A01 || this.A02 != mediaAccuracyAspectRatioDetail.A02 || !C24750yX.areEqual(this.A04, mediaAccuracyAspectRatioDetail.A04) || !C24750yX.areEqual(this.A05, mediaAccuracyAspectRatioDetail.A05) || this.A03 != mediaAccuracyAspectRatioDetail.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A05, C2N6.A04(this.A04, (((AbstractC50865Og0.A01(this.A00) * 31) + this.A01) * 31) + this.A02)) * 31) + this.A03;
    }
}
