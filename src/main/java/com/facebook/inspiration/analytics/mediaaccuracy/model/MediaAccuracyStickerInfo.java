package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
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
import p000X.PhX;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyStickerInfo {
    public final PhX A00;
    public final Integer A01;
    public final String A02;
    public final String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0030, B:16:0x0038, B:17:0x003d, B:19:0x0045, B:20:0x004e, B:22:0x0056, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            String strA04 = null;
            String strA042 = null;
            PhX phX = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2037673351:
                                if (!strA0q.equals("sticker_creation_source")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -2031196083:
                                if (strA0q.equals("sticker_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2030994180:
                                if (strA0q.equals("sticker_type")) {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    break;
                                }
                                break;
                            case 296780693:
                                if (strA0q.equals("music_sticker_style")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyStickerInfo(phX, numA0l, strA04, strA042);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyStickerInfo mediaAccuracyStickerInfo = (MediaAccuracyStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, mediaAccuracyStickerInfo.A01, "music_sticker_style");
            AbstractC39481nm.A0E(c4mk, "sticker_creation_source", mediaAccuracyStickerInfo.A02);
            AbstractC39481nm.A0E(c4mk, "sticker_name", mediaAccuracyStickerInfo.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyStickerInfo.A00, "sticker_type");
            c4mk.A0j();
        }
    }

    public MediaAccuracyStickerInfo(PhX phX, Integer num, String str, String str2) {
        this.A01 = num;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = phX;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyStickerInfo) {
                MediaAccuracyStickerInfo mediaAccuracyStickerInfo = (MediaAccuracyStickerInfo) obj;
                if (!C24750yX.areEqual(this.A01, mediaAccuracyStickerInfo.A01) || !C24750yX.areEqual(this.A02, mediaAccuracyStickerInfo.A02) || !C24750yX.areEqual(this.A03, mediaAccuracyStickerInfo.A03) || this.A00 != mediaAccuracyStickerInfo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }
}
