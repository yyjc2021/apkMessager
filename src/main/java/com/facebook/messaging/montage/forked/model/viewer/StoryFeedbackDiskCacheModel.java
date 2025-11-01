package com.facebook.messaging.montage.forked.model.viewer;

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
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.SZN;
import p000X.SZO;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class StoryFeedbackDiskCacheModel {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:3:0x0010, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x002f, B:13:0x0037, B:14:0x0043, B:16:0x004b, B:17:0x0057, B:19:0x005f, B:20:0x006b, B:22:0x0073, B:8:0x0026), top: B:28:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case 292320589:
                                if (!strA1q.equals("viewer_poll_vote_info_list")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of3 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ViewerPollVoteInfo.class);
                                    C2N6.A07(immutableListM410of3, "viewerPollVoteInfoList");
                                    break;
                                }
                            case 367097538:
                                if (strA1q.equals("light_weight_reaction_models")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, SZN.class);
                                    C2N6.A07(immutableListM410of, "lightWeightReactionModels");
                                    break;
                                }
                                break;
                            case 666252427:
                                if (strA1q.equals("viewer_quiz_answer_info_list")) {
                                    immutableListM410of4 = AbstractC39481nm.A01(abstractC78133k5, c4mv, SZO.class);
                                    C2N6.A07(immutableListM410of4, "viewerQuizAnswerInfoList");
                                    break;
                                }
                                break;
                            case 1389201916:
                                if (strA1q.equals("poll_vote_results_list")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PollVoteResults.class);
                                    C2N6.A07(immutableListM410of2, "pollVoteResultsList");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryFeedbackDiskCacheModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new StoryFeedbackDiskCacheModel(immutableListM410of, immutableListM410of2, immutableListM410of3, immutableListM410of4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryFeedbackDiskCacheModel storyFeedbackDiskCacheModel = (StoryFeedbackDiskCacheModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "light_weight_reaction_models", storyFeedbackDiskCacheModel.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "poll_vote_results_list", storyFeedbackDiskCacheModel.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "viewer_poll_vote_info_list", storyFeedbackDiskCacheModel.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "viewer_quiz_answer_info_list", storyFeedbackDiskCacheModel.A03);
            c4mk.A0j();
        }
    }

    public StoryFeedbackDiskCacheModel(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4) {
        C2N6.A07(immutableList, "lightWeightReactionModels");
        this.A00 = immutableList;
        C2N6.A07(immutableList2, "pollVoteResultsList");
        this.A01 = immutableList2;
        C2N6.A07(immutableList3, "viewerPollVoteInfoList");
        this.A02 = immutableList3;
        C2N6.A07(immutableList4, "viewerQuizAnswerInfoList");
        this.A03 = immutableList4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryFeedbackDiskCacheModel) {
                StoryFeedbackDiskCacheModel storyFeedbackDiskCacheModel = (StoryFeedbackDiskCacheModel) obj;
                if (!C24750yX.areEqual(this.A00, storyFeedbackDiskCacheModel.A00) || !C24750yX.areEqual(this.A01, storyFeedbackDiskCacheModel.A01) || !C24750yX.areEqual(this.A02, storyFeedbackDiskCacheModel.A02) || !C24750yX.areEqual(this.A03, storyFeedbackDiskCacheModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }
}
