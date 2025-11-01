package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.Pi9;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MediaAccuracyOptimisticMetadata {
    public Pi9 A00;
    public ImmutableList A01;
    public Boolean A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:23:0x005b, B:25:0x0063, B:26:0x0068, B:28:0x0070, B:29:0x0079, B:31:0x0081, B:32:0x0086, B:34:0x008e, B:8:0x001e), top: B:40:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Boolean boolA0h = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            ImmutableList immutableListA0X = null;
            Pi9 pi9 = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -724893880:
                                if (!strA1q.equals("is_media_post_param_null")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -27722202:
                                if (strA1q.equals("is_publish_post_params_null")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 682416282:
                                if (strA1q.equals("post_source")) {
                                    pi9 = (Pi9) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pi9.class);
                                    break;
                                }
                                break;
                            case 1285785610:
                                if (strA1q.equals("is_story_optimistic_media_info_null")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1290249328:
                                if (strA1q.equals("is_story_upload_optimistic_model_null")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1513910771:
                                if (strA1q.equals("media_metadata_key_list")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1680640572:
                                if (strA1q.equals("story_card_offline_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1958820788:
                                if (strA1q.equals("fb_story_card_optimistic_media_key")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyOptimisticMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaAccuracyOptimisticMetadata mediaAccuracyOptimisticMetadata = new MediaAccuracyOptimisticMetadata();
            mediaAccuracyOptimisticMetadata.A03 = strA04;
            mediaAccuracyOptimisticMetadata.A02 = boolA0h;
            mediaAccuracyOptimisticMetadata.A05 = zA1S;
            mediaAccuracyOptimisticMetadata.A06 = zA1S2;
            mediaAccuracyOptimisticMetadata.A07 = zA1S3;
            mediaAccuracyOptimisticMetadata.A01 = immutableListA0X;
            mediaAccuracyOptimisticMetadata.A00 = pi9;
            mediaAccuracyOptimisticMetadata.A04 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaAccuracyOptimisticMetadata;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyOptimisticMetadata mediaAccuracyOptimisticMetadata = (MediaAccuracyOptimisticMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "fb_story_card_optimistic_media_key", mediaAccuracyOptimisticMetadata.A03);
            AbstractC39481nm.A09(c4mk, mediaAccuracyOptimisticMetadata.A02, "is_media_post_param_null");
            boolean z = mediaAccuracyOptimisticMetadata.A05;
            c4mk.A16("is_publish_post_params_null");
            c4mk.A1D(z);
            boolean z2 = mediaAccuracyOptimisticMetadata.A06;
            c4mk.A16("is_story_optimistic_media_info_null");
            c4mk.A1D(z2);
            boolean z3 = mediaAccuracyOptimisticMetadata.A07;
            c4mk.A16("is_story_upload_optimistic_model_null");
            c4mk.A1D(z3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_metadata_key_list", mediaAccuracyOptimisticMetadata.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyOptimisticMetadata.A00, "post_source");
            AbstractC39481nm.A0E(c4mk, "story_card_offline_id", mediaAccuracyOptimisticMetadata.A04);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyOptimisticMetadata) {
                MediaAccuracyOptimisticMetadata mediaAccuracyOptimisticMetadata = (MediaAccuracyOptimisticMetadata) obj;
                if (!C24750yX.areEqual(this.A03, mediaAccuracyOptimisticMetadata.A03) || !C24750yX.areEqual(this.A02, mediaAccuracyOptimisticMetadata.A02) || this.A05 != mediaAccuracyOptimisticMetadata.A05 || this.A06 != mediaAccuracyOptimisticMetadata.A06 || this.A07 != mediaAccuracyOptimisticMetadata.A07 || !C24750yX.areEqual(this.A01, mediaAccuracyOptimisticMetadata.A01) || this.A00 != mediaAccuracyOptimisticMetadata.A00 || !C24750yX.areEqual(this.A04, mediaAccuracyOptimisticMetadata.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A03)), this.A05), this.A06), this.A07)) * 31) + AbstractC165647oU.A08(this.A00));
    }
}
