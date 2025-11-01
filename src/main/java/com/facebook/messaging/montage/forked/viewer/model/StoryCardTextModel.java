package com.facebook.messaging.montage.forked.viewer.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C30662EZx;
import p000X.C30744EbH;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.I8D;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class StoryCardTextModel {
    public C30662EZx A00;
    public ImmutableList A01 = null;
    public ImmutableList A02 = null;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0086, TryCatch #0 {Exception -> 0x0086, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:23:0x005f, B:25:0x0067, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            boolean zA1S = false;
            ImmutableList immutableListA012 = null;
            C30662EZx c30662EZx = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1510456032:
                                if (!strA1q.equals("delight_ranges")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, C30744EbH.class);
                                    break;
                                }
                            case -1071752347:
                                if (strA1q.equals("text_format_metadata")) {
                                    c30662EZx = (C30662EZx) AbstractC39481nm.A03(abstractC78133k5, c4mv, C30662EZx.class);
                                    break;
                                }
                                break;
                            case -967836489:
                                if (strA1q.equals("is_plain_text")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -938283306:
                                if (strA1q.equals("ranges")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, I8D.class);
                                    break;
                                }
                                break;
                            case 3556653:
                                if (strA1q.equals("text")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "text");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryCardTextModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryCardTextModel storyCardTextModel = new StoryCardTextModel();
            storyCardTextModel.A01 = immutableListA01;
            storyCardTextModel.A04 = zA1S;
            storyCardTextModel.A02 = immutableListA012;
            C2N6.A07(strA0z, "text");
            storyCardTextModel.A03 = strA0z;
            storyCardTextModel.A00 = c30662EZx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyCardTextModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryCardTextModel storyCardTextModel = (StoryCardTextModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "delight_ranges", storyCardTextModel.A01);
            boolean z = storyCardTextModel.A04;
            c4mk.A16("is_plain_text");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ranges", storyCardTextModel.A02);
            AbstractC39481nm.A0E(c4mk, "text", storyCardTextModel.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyCardTextModel.A00, "text_format_metadata");
            c4mk.A0j();
        }
    }

    public StoryCardTextModel(C30662EZx c30662EZx, String str, boolean z) {
        this.A04 = z;
        C2N6.A07(str, "text");
        this.A03 = str;
        this.A00 = c30662EZx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryCardTextModel) {
                StoryCardTextModel storyCardTextModel = (StoryCardTextModel) obj;
                if (!C24750yX.areEqual(this.A01, storyCardTextModel.A01) || this.A04 != storyCardTextModel.A04 || !C24750yX.areEqual(this.A02, storyCardTextModel.A02) || !C24750yX.areEqual(this.A03, storyCardTextModel.A03) || !C24750yX.areEqual(this.A00, storyCardTextModel.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A03(this.A01), this.A04))));
    }
}
