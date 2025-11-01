package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.MGI;
import p000X.QOZ;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyOverlayParams {
    public static volatile MGI A09;
    public final float A00;
    public final int A01;
    public final MediaAccuracyStickerInfo A02;
    public final MediaAccuracyTextInfo A03;
    public final PersistableRect A04;
    public final String A05;
    public final String A06;
    public final MGI A07;
    public final Set A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0018 A[Catch: Exception -> 0x00b4, TryCatch #0 {Exception -> 0x00b4, blocks: (B:47:0x0005, B:49:0x000d, B:50:0x0015, B:51:0x0018, B:55:0x0025, B:57:0x002d, B:58:0x0034, B:60:0x003c, B:61:0x0047, B:63:0x0050, B:64:0x005b, B:66:0x0064, B:67:0x006b, B:69:0x0073, B:70:0x007a, B:72:0x0083, B:73:0x008a, B:75:0x0092, B:76:0x0099, B:78:0x00a1, B:52:0x001b), top: B:84:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QOZ qoz = new QOZ();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2100961746:
                                if (!strA0q.equals("selected_index")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qoz.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -2031332752:
                                if (strA0q.equals("sticker_info")) {
                                    qoz.A02 = (MediaAccuracyStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1037890432:
                                if (strA0q.equals("text_info")) {
                                    qoz.A03 = (MediaAccuracyTextInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyTextInfo.class);
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA0q.equals("unique_id")) {
                                    qoz.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    qoz.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    qoz.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3496420:
                                if (strA0q.equals("rect")) {
                                    qoz.A05 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 333364987:
                                if (strA0q.equals("overlay_param_type")) {
                                    qoz.A00((MGI) AbstractC39481nm.A03(abstractC78133k5, c4mv, MGI.class));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyOverlayParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyOverlayParams(qoz);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyOverlayParams mediaAccuracyOverlayParams = (MediaAccuracyOverlayParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParams.A00(), "overlay_param_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParams.A04, "rect");
            float f = mediaAccuracyOverlayParams.A00;
            c4mk.A16("rotation");
            c4mk.A0p(f);
            int i = mediaAccuracyOverlayParams.A01;
            c4mk.A16("selected_index");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParams.A02, "sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOverlayParams.A03, "text_info");
            AbstractC39481nm.A0E(c4mk, "unique_id", mediaAccuracyOverlayParams.A05);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, mediaAccuracyOverlayParams.A06);
            c4mk.A0j();
        }
    }

    public MediaAccuracyOverlayParams(MGI mgi, PersistableRect persistableRect, String str, String str2, Set set, float f) {
        this.A07 = mgi;
        this.A04 = persistableRect;
        this.A00 = f;
        this.A01 = 0;
        this.A02 = null;
        this.A03 = null;
        this.A05 = str;
        this.A06 = str2;
        this.A08 = Collections.unmodifiableSet(set);
    }

    public MediaAccuracyOverlayParams(QOZ qoz) {
        this.A07 = qoz.A04;
        this.A04 = qoz.A05;
        this.A00 = qoz.A00;
        this.A01 = qoz.A01;
        this.A02 = qoz.A02;
        this.A03 = qoz.A03;
        this.A05 = qoz.A06;
        this.A06 = qoz.A07;
        this.A08 = Collections.unmodifiableSet(qoz.A08);
    }

    public MGI A00() {
        if (this.A08.contains("overlayParamType")) {
            return this.A07;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = MGI.A05;
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyOverlayParams) {
                MediaAccuracyOverlayParams mediaAccuracyOverlayParams = (MediaAccuracyOverlayParams) obj;
                if (A00() != mediaAccuracyOverlayParams.A00() || !C24750yX.areEqual(this.A04, mediaAccuracyOverlayParams.A04) || this.A00 != mediaAccuracyOverlayParams.A00 || this.A01 != mediaAccuracyOverlayParams.A01 || !C24750yX.areEqual(this.A02, mediaAccuracyOverlayParams.A02) || !C24750yX.areEqual(this.A03, mediaAccuracyOverlayParams.A03) || !C24750yX.areEqual(this.A05, mediaAccuracyOverlayParams.A05) || !C24750yX.areEqual(this.A06, mediaAccuracyOverlayParams.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A04(this.A02, (AbstractC36440HSv.A05(C2N6.A04(this.A04, AbstractC165647oU.A08(A00()) + 31), this.A00) * 31) + this.A01))));
    }
}
