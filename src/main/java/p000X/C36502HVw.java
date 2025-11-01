package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.cowatch.gen.CowatchAutoplayModel;
import com.facebook.rsys.cowatch.gen.CowatchAutoplayPayload;
import com.facebook.rsys.cowatch.gen.CowatchAutoplaySimpleModel;
import com.facebook.rsys.cowatch.gen.CowatchCaptionLocale;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchMediaMetadata;
import com.facebook.rsys.cowatch.gen.CowatchMediaModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerInternalModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.cowatch.gen.CowatchReelsMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchSuggestedContentQueueModel;
import com.facebook.rsys.cowatchad.gen.AdInfo;
import com.facebook.rsys.cowatchad.gen.CowatchAd;
import com.facebook.rsys.cowatchad.gen.CowatchAdBreak;
import com.facebook.rsys.cowatchad.gen.CowatchAdModel;
import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.rsys.metaaivoicestate.api.gen.RelevantMessage;
import com.facebook.rsys.netobject.gen.NetObjectApi;
import com.facebook.rsys.netobject.gen.NetObjectSession;
import com.facebook.rsys.videoinput.api.gen.VideoInputStream;

/* renamed from: X.HVw */
/* loaded from: classes8.dex */
public final class C36502HVw implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f2138$t;

    public C36502HVw(int i) {
        this.f2138$t = i;
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f2138$t) {
            case 0:
                AbstractC56310S0c.A00();
                return CowatchAutoplayModel.createFromMcfType(mcfReference);
            case 1:
                AbstractC56310S0c.A00();
                return CowatchAutoplayPayload.createFromMcfType(mcfReference);
            case 2:
                AbstractC56310S0c.A00();
                return CowatchAutoplaySimpleModel.createFromMcfType(mcfReference);
            case 3:
                AbstractC56310S0c.A00();
                return CowatchCaptionLocale.createFromMcfType(mcfReference);
            case 4:
                AbstractC56310S0c.A00();
                return CowatchMediaInfoModel.createFromMcfType(mcfReference);
            case 5:
                AbstractC56310S0c.A00();
                return CowatchMediaMetadata.createFromMcfType(mcfReference);
            case 6:
                AbstractC56310S0c.A00();
                return CowatchMediaModel.createFromMcfType(mcfReference);
            case 7:
                return CowatchPlayerApi.CProxy.createFromMcfType(mcfReference);
            case 8:
                AbstractC56310S0c.A00();
                return CowatchPlayerInternalModel.createFromMcfType(mcfReference);
            case 9:
                AbstractC56310S0c.A00();
                return CowatchPlayerModel.createFromMcfType(mcfReference);
            case 10:
                AbstractC56310S0c.A00();
                return CowatchReelsMediaInfoModel.createFromMcfType(mcfReference);
            case 11:
                AbstractC56310S0c.A00();
                return CowatchSuggestedContentQueueModel.createFromMcfType(mcfReference);
            case 12:
                AbstractC58282T7t.A00();
                return AdInfo.createFromMcfType(mcfReference);
            case 13:
                AbstractC58282T7t.A00();
                return CowatchAd.createFromMcfType(mcfReference);
            case 14:
                AbstractC58282T7t.A00();
                return CowatchAdBreak.createFromMcfType(mcfReference);
            case 15:
                AbstractC58282T7t.A00();
                return CowatchAdModel.createFromMcfType(mcfReference);
            case 16:
                AbstractC58286T7x.A00();
                return Conversation.createFromMcfType(mcfReference);
            case 17:
                return MetaAiVoiceStateApi.CProxy.createFromMcfType(mcfReference);
            case 18:
                AbstractC58286T7x.A00();
                return RelevantMessage.createFromMcfType(mcfReference);
            case 19:
                return NetObjectApi.CProxy.createFromMcfType(mcfReference);
            case 20:
                return NetObjectSession.CProxy.createFromMcfType(mcfReference);
            case 21:
                return VideoInputStream.CProxy.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f2138$t) {
            case 0:
                return CowatchAutoplayModel.class;
            case 1:
                return CowatchAutoplayPayload.class;
            case 2:
                return CowatchAutoplaySimpleModel.class;
            case 3:
                return CowatchCaptionLocale.class;
            case 4:
                return CowatchMediaInfoModel.class;
            case 5:
                return CowatchMediaMetadata.class;
            case 6:
                return CowatchMediaModel.class;
            case 7:
                return CowatchPlayerApi.class;
            case 8:
                return CowatchPlayerInternalModel.class;
            case 9:
                return CowatchPlayerModel.class;
            case 10:
                return CowatchReelsMediaInfoModel.class;
            case 11:
                return CowatchSuggestedContentQueueModel.class;
            case 12:
                return AdInfo.class;
            case 13:
                return CowatchAd.class;
            case 14:
                return CowatchAdBreak.class;
            case 15:
                return CowatchAdModel.class;
            case 16:
                return Conversation.class;
            case 17:
                return MetaAiVoiceStateApi.class;
            case 18:
                return RelevantMessage.class;
            case 19:
                return NetObjectApi.class;
            case 20:
                return NetObjectSession.class;
            case 21:
                return VideoInputStream.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f2138$t) {
            case 0:
                AbstractC56310S0c.A00();
                long j = CowatchAutoplayModel.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = CowatchAutoplayModel.nativeGetMcfTypeId();
                CowatchAutoplayModel.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                AbstractC56310S0c.A00();
                long j2 = CowatchAutoplayPayload.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = CowatchAutoplayPayload.nativeGetMcfTypeId();
                CowatchAutoplayPayload.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC56310S0c.A00();
                long j3 = CowatchAutoplaySimpleModel.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = CowatchAutoplaySimpleModel.nativeGetMcfTypeId();
                CowatchAutoplaySimpleModel.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                AbstractC56310S0c.A00();
                long j4 = CowatchCaptionLocale.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = CowatchCaptionLocale.nativeGetMcfTypeId();
                CowatchCaptionLocale.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                AbstractC56310S0c.A00();
                long j5 = CowatchMediaInfoModel.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = CowatchMediaInfoModel.nativeGetMcfTypeId();
                CowatchMediaInfoModel.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                AbstractC56310S0c.A00();
                long j6 = CowatchMediaMetadata.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = CowatchMediaMetadata.nativeGetMcfTypeId();
                CowatchMediaMetadata.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                AbstractC56310S0c.A00();
                long j7 = CowatchMediaModel.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = CowatchMediaModel.nativeGetMcfTypeId();
                CowatchMediaModel.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                long j8 = CowatchPlayerApi.CProxy.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = CowatchPlayerApi.CProxy.nativeGetMcfTypeId();
                CowatchPlayerApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                AbstractC56310S0c.A00();
                long j9 = CowatchPlayerInternalModel.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = CowatchPlayerInternalModel.nativeGetMcfTypeId();
                CowatchPlayerInternalModel.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                if (!AbstractC56310S0c.A00) {
                    AbstractC56310S0c.A00();
                }
                long j10 = CowatchPlayerModel.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = CowatchPlayerModel.nativeGetMcfTypeId();
                CowatchPlayerModel.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                AbstractC56310S0c.A00();
                long j11 = CowatchReelsMediaInfoModel.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = CowatchReelsMediaInfoModel.nativeGetMcfTypeId();
                CowatchReelsMediaInfoModel.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                AbstractC56310S0c.A00();
                long j12 = CowatchSuggestedContentQueueModel.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = CowatchSuggestedContentQueueModel.nativeGetMcfTypeId();
                CowatchSuggestedContentQueueModel.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                AbstractC58282T7t.A00();
                long j13 = AdInfo.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = AdInfo.nativeGetMcfTypeId();
                AdInfo.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                AbstractC58282T7t.A00();
                long j14 = CowatchAd.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = CowatchAd.nativeGetMcfTypeId();
                CowatchAd.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                AbstractC58282T7t.A00();
                long j15 = CowatchAdBreak.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = CowatchAdBreak.nativeGetMcfTypeId();
                CowatchAdBreak.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                AbstractC58282T7t.A00();
                long j16 = CowatchAdModel.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = CowatchAdModel.nativeGetMcfTypeId();
                CowatchAdModel.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                AbstractC58286T7x.A00();
                long j17 = Conversation.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = Conversation.nativeGetMcfTypeId();
                Conversation.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                long j18 = MetaAiVoiceStateApi.CProxy.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = MetaAiVoiceStateApi.CProxy.nativeGetMcfTypeId();
                MetaAiVoiceStateApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                AbstractC58286T7x.A00();
                long j19 = RelevantMessage.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = RelevantMessage.nativeGetMcfTypeId();
                RelevantMessage.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                long j20 = NetObjectApi.CProxy.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = NetObjectApi.CProxy.nativeGetMcfTypeId();
                NetObjectApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                long j21 = NetObjectSession.CProxy.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = NetObjectSession.CProxy.nativeGetMcfTypeId();
                NetObjectSession.CProxy.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                long j22 = VideoInputStream.CProxy.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = VideoInputStream.CProxy.nativeGetMcfTypeId();
                VideoInputStream.CProxy.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            default:
                return 0L;
        }
    }
}
