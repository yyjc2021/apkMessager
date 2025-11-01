package p000X;

import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.facebook.p116ui.media.attachments.model.music.MusicMetaData;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4nE */
/* loaded from: classes4.dex */
public final class C100754nE {
    public final C4n5 A00;
    public final C100764nF A01;

    @NeverInline
    public C100754nE() {
        C4n5 c4n5 = (C4n5) C272118f.A01(98422);
        C100764nF c100764nF = (C100764nF) AbstractC272018e.A05(49178);
        this.A00 = c4n5;
        this.A01 = c100764nF;
    }

    private MediaResource A00(AbstractC38141kx abstractC38141kx) {
        C5VT c5vt;
        Uri uriA04;
        RectF rectF;
        Uri uriA042;
        EnumC113715Vc enumC113715Vc;
        Uri uriA043;
        C5VV c5vv;
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return null;
        }
        C5VS c5vsA00 = C5VS.A00();
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, TraceFieldType.Uri, null);
        if (strA0q == null) {
            throw AnonymousClass001.A0P("The JSON node is not textual or numeric");
        }
        Uri uriA044 = null;
        try {
            uriA044 = C0C4.A04(strA0q);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Preconditions.checkNotNull(uriA044);
        c5vsA00.A03(uriA044);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "type", null);
        if (strA0q2 == null) {
            throw AnonymousClass001.A0P("The JSON node is not textual or numeric");
        }
        C0K4 c0k4 = C5VO.A00;
        if (!((ImmutableMap) C18N.A0q(c0k4)).containsKey(strA0q2)) {
            throw AbstractC10760Rg.A04("Unsupported Type: ", strA0q2);
        }
        Object obj = ((ImmutableMap) C18N.A0q(c0k4)).get(strA0q2);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        c5vsA00.A07((C5VO) obj);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, Property.SYMBOL_Z_ORDER_SOURCE, null);
        if (strA0q3 == null) {
            c5vt = C5VT.A0S;
        } else {
            C0K4 c0k42 = C5VT.A00;
            if (!((ImmutableMap) C18N.A0q(c0k42)).containsKey(strA0q3)) {
                throw AbstractC10760Rg.A04("Unsupported Source: ", strA0q3);
            }
            Object obj2 = ((ImmutableMap) C18N.A0q(c0k42)).get(strA0q3);
            if (obj2 == null) {
                throw AnonymousClass001.A0O();
            }
            c5vt = (C5VT) obj2;
        }
        c5vsA00.A06(c5vt);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "thumbnailUri", null);
        if (strA0q4 != null) {
            try {
                uriA04 = C0C4.A04(strA0q4);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA04 = null;
            }
        } else {
            uriA04 = null;
        }
        c5vsA00.A0F = uriA04;
        c5vsA00.A09 = C0FA.A03(abstractC38141kx.A0G("mediaItemId"), 0L);
        c5vsA00.A0S = A00(abstractC38141kx.A0G("originalMediaResource"));
        c5vsA00.A08 = C0FA.A03(abstractC38141kx.A0G(TraceFieldType.Duration), 0L);
        c5vsA00.A04 = C0FA.A02(abstractC38141kx.A0G(Property.ICON_TEXT_FIT_WIDTH), 0);
        c5vsA00.A00 = AbstractC93744aC.A02(abstractC38141kx, Property.ICON_TEXT_FIT_HEIGHT, 0);
        c5vsA00.A03 = AbstractC93744aC.A02(abstractC38141kx, "videoBitrate", 0);
        c5vsA00.A04(AbstractC18060lY.A00(AbstractC93744aC.A02(abstractC38141kx, "orientationHint", 0)));
        c5vsA00.A0z = AbstractC93744aC.A0q(abstractC38141kx, "offlineThreadingId", null);
        c5vsA00.A0x = AbstractC93744aC.A0q(abstractC38141kx, "mimeType", null);
        c5vsA00.A07 = AbstractC93744aC.A02(abstractC38141kx, "fileSize", 0);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "cropArea", null);
        if (TextUtils.isEmpty(strA0q5)) {
            rectF = MediaResource.A1G;
        } else {
            Splitter splitterM409on = Splitter.m409on(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            if (strA0q5 == null) {
                Preconditions.checkNotNull(strA0q5);
                throw C0RU.createAndThrow();
            }
            Iterator it = splitterM409on.strategy.iterator(splitterM409on, strA0q5);
            rectF = new RectF(Float.parseFloat(AnonymousClass001.A0h(it)), Float.parseFloat(AnonymousClass001.A0h(it)), Float.parseFloat(AnonymousClass001.A0h(it)), Float.parseFloat(AnonymousClass001.A0h(it)));
        }
        c5vsA00.A0C = rectF;
        c5vsA00.A1F = AbstractC93744aC.A1T(abstractC38141kx, "wantFirstFrameForThumbnail", false);
        c5vsA00.A02 = C0FA.A02(abstractC38141kx.A0G("trimStartTimeMs"), -1);
        c5vsA00.A01 = C0FA.A02(abstractC38141kx.A0G("trimEndTimeMs"), -2);
        String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "externalContentUri", null);
        if (strA0q6 != null) {
            try {
                uriA042 = C0C4.A04(strA0q6);
            } catch (SecurityException | UnsupportedOperationException unused3) {
                uriA042 = null;
            }
        } else {
            uriA042 = null;
        }
        c5vsA00.A0D = uriA042;
        c5vsA00.A1A = AbstractC93744aC.A1T(abstractC38141kx, "isTrustedExternalContentProvider", false);
        c5vsA00.A0J = this.A01.A01(AbstractC93744aC.A0q(abstractC38141kx, "contentAppAttribution", null));
        c5vsA00.A18 = AbstractC93744aC.A1T(abstractC38141kx, "renderAsSticker", false);
        c5vsA00.A1B = AbstractC93744aC.A1T(abstractC38141kx, "isVoicemail", false);
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("callId"), "");
        C24750yX.A0G(strA0J, 0);
        c5vsA00.A0l = strA0J;
        c5vsA00.A0a = AbstractC1520579m.A01(AbstractC93744aC.A0q(abstractC38141kx, "waveform_data", null));
        c5vsA00.A0e = abstractC38141kx.A0d("avatarAudioMessagePoseId") ? Integer.valueOf(AbstractC93744aC.A02(abstractC38141kx, "avatarAudioMessagePoseId", 0)) : null;
        c5vsA00.A0K = ThreadKey.A0Q(AbstractC93744aC.A0q(abstractC38141kx, "threadKey", null), true);
        c5vsA00.A09(C7V3.A00(AbstractC93744aC.A0q(abstractC38141kx, "sendSource", null)));
        String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "qualitySettingOption", null);
        if (strA0q7 == null) {
            enumC113715Vc = EnumC113715Vc.A03;
        } else {
            enumC113715Vc = (EnumC113715Vc) ((ImmutableMap) C18N.A0q(EnumC113715Vc.A00)).get(strA0q7);
            if (enumC113715Vc == null) {
                throw AbstractC10760Rg.A04("Unsupported photo quality: ", strA0q7);
            }
        }
        c5vsA00.A0Q = enumC113715Vc;
        String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx, "overlayImageUri", null);
        if (strA0q8 != null) {
            try {
                uriA043 = C0C4.A04(strA0q8);
            } catch (SecurityException | UnsupportedOperationException unused4) {
                uriA043 = null;
            }
        } else {
            uriA043 = null;
        }
        c5vsA00.A0E = uriA043;
        c5vsA00.A0g = Integer.valueOf(AbstractC93744aC.A02(abstractC38141kx, "overlayRotationDegrees", 0));
        String strA0q9 = AbstractC93744aC.A0q(abstractC38141kx, "cameraType", null);
        if (strA0q9 == null) {
            c5vv = C5VV.A04;
        } else {
            c5vv = (C5VV) ((ImmutableMap) C18N.A0q(C5VV.A00)).get(strA0q9);
            if (c5vv == null) {
                throw AbstractC10760Rg.A04("Unsupported Type: ", strA0q9);
            }
        }
        c5vsA00.A0O = c5vv;
        String strA0q10 = AbstractC93744aC.A0q(abstractC38141kx, "sphericalPhotoMetadata", null);
        c5vsA00.A0M = TextUtils.isEmpty(strA0q10) ? null : (SphericalPhotoMetadata) this.A00.A02(strA0q10, SphericalPhotoMetadata.class);
        c5vsA00.A06 = C0FA.A03(abstractC38141kx.A0G("dateTakenMs"), 0L);
        c5vsA00.A1C = AbstractC93744aC.A1T(abstractC38141kx, "isMuted", false);
        c5vsA00.A0r = AbstractC93744aC.A0q(abstractC38141kx, "fileName", null);
        c5vsA00.A0q = AbstractC93744aC.A0q(abstractC38141kx, "fileIconUri", null);
        String strA0q11 = AbstractC93744aC.A0q(abstractC38141kx, "animatedMediaPreprocessData", null);
        c5vsA00.A0N = TextUtils.isEmpty(strA0q11) ? null : (AnimatedMediaPreprocessData) this.A00.A02(strA0q11, AnimatedMediaPreprocessData.class);
        String strA0q12 = AbstractC93744aC.A0q(abstractC38141kx, "musicMetaData", null);
        c5vsA00.A0X = TextUtils.isEmpty(strA0q12) ? null : (MusicMetaData) this.A00.A02(strA0q12, MusicMetaData.class);
        c5vsA00.A12 = AbstractC93744aC.A0q(abstractC38141kx, "productAttribution", null);
        c5vsA00.A16 = AbstractC93744aC.A1T(abstractC38141kx, "isEphemeral", false);
        c5vsA00.A19 = AbstractC93744aC.A1T(abstractC38141kx, "isSentByEnt", false);
        c5vsA00.A1D = AbstractC93744aC.A1T(abstractC38141kx, "shouldAutoplayVideo", false);
        c5vsA00.A0d = C0FA.A0F(abstractC38141kx.A0G("unifiedUploadMosClientSide"), null);
        String strA0q13 = AbstractC93744aC.A0q(abstractC38141kx, "highlightsTabMetadata", null);
        c5vsA00.A0b = TextUtils.isEmpty(strA0q13) ? null : (HighlightsTabMetadata) this.A00.A02(strA0q13, HighlightsTabMetadata.class);
        String strA0q14 = AbstractC93744aC.A0q(abstractC38141kx, "sourceAttribution", null);
        c5vsA00.A0T = TextUtils.isEmpty(strA0q14) ? null : (MediaSourceAttributionData) this.A00.A02(strA0q14, MediaSourceAttributionData.class);
        String strA0q15 = AbstractC93744aC.A0q(abstractC38141kx, "fbid", null);
        if (strA0q15 != null) {
            c5vsA00.A0U = new MediaUploadResult(strA0q15);
        }
        String strA0q16 = AbstractC93744aC.A0q(abstractC38141kx, "encryptionKeyBase64", null);
        if (strA0q16 != null) {
            c5vsA00.A0o = strA0q16;
        }
        String strA0q17 = AbstractC93744aC.A0q(abstractC38141kx, "dashManifest", null);
        if (strA0q17 != null) {
            c5vsA00.A0n = strA0q17;
        }
        String strA0q18 = AbstractC93744aC.A0q(abstractC38141kx, "videoTranscodeParams", null);
        if (strA0q18 != null) {
            c5vsA00.A0W = (VideoTranscodeParams) C5I4.A03.A00(strA0q18, C55103RaK.A00);
        }
        String strA0q19 = AbstractC93744aC.A0q(abstractC38141kx, "previewComposerSessionId", null);
        if (strA0q19 != null) {
            c5vsA00.A11 = strA0q19;
        }
        return AbstractC93734aB.A0p(c5vsA00);
    }

    private C2L6 A01(MediaResource mediaResource) {
        String string;
        if (mediaResource == null) {
            return null;
        }
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r(TraceFieldType.Uri, AbstractC93754aD.A0s(mediaResource.A0G));
        c2l6A0v.A0r("type", mediaResource.A0R.DBSerialValue);
        c2l6A0v.A0r(Property.SYMBOL_Z_ORDER_SOURCE, mediaResource.A0P.DBSerialValue);
        c2l6A0v.A0r("thumbnailUri", AbstractC93754aD.A0s(mediaResource.A0F));
        c2l6A0v.A0o("mediaItemId", mediaResource.A09);
        c2l6A0v.A0i(A01(mediaResource.A0S), "originalMediaResource");
        c2l6A0v.A0o(TraceFieldType.Duration, mediaResource.A08);
        c2l6A0v.A0n(Property.ICON_TEXT_FIT_WIDTH, mediaResource.A04);
        c2l6A0v.A0n(Property.ICON_TEXT_FIT_HEIGHT, mediaResource.A00);
        c2l6A0v.A0n("videoBitrate", mediaResource.A03);
        c2l6A0v.A0n("orientationHint", mediaResource.A0H.exifValue);
        c2l6A0v.A0r("offlineThreadingId", mediaResource.A10);
        c2l6A0v.A0r("mimeType", mediaResource.A0y);
        c2l6A0v.A0o("fileSize", mediaResource.A07);
        RectF rectF = mediaResource.A0C;
        if (rectF == null) {
            string = null;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(rectF.left);
            sbA0k.append(',');
            sbA0k.append(rectF.top);
            sbA0k.append(',');
            sbA0k.append(rectF.right);
            sbA0k.append(',');
            sbA0k.append(rectF.bottom);
            string = sbA0k.toString();
        }
        c2l6A0v.A0r("cropArea", string);
        c2l6A0v.A0s("wantFirstFrameForThumbnail", mediaResource.A1F);
        c2l6A0v.A0n("trimStartTimeMs", mediaResource.A02);
        c2l6A0v.A0n("trimEndTimeMs", mediaResource.A01);
        c2l6A0v.A0r("fbid", mediaResource.A02());
        c2l6A0v.A0r("externalContentUri", AbstractC93754aD.A0s(mediaResource.A0D));
        c2l6A0v.A0s("isTrustedExternalContentProvider", mediaResource.A1A);
        c2l6A0v.A0r("contentAppAttribution", C100764nF.A00(mediaResource.A0J));
        c2l6A0v.A0s("renderAsSticker", mediaResource.A1C);
        c2l6A0v.A0s("isVoicemail", mediaResource.A1B);
        c2l6A0v.A0r("callId", mediaResource.A0m);
        c2l6A0v.A0r("waveform_data", AbstractC1520579m.A03(mediaResource.A0a));
        Integer num = mediaResource.A0f;
        if (num != null) {
            c2l6A0v.A0j(num, "avatarAudioMessagePoseId");
        }
        c2l6A0v.A0r("encryptionKeyBase64", mediaResource.A0p);
        ThreadKey threadKey = mediaResource.A0K;
        if (threadKey != null) {
            c2l6A0v.A0r("threadKey", threadKey.A0z());
        }
        MediaResourceSendSource mediaResourceSendSource = mediaResource.A0Z;
        if (mediaResourceSendSource != null) {
            c2l6A0v.A0r("sendSource", mediaResourceSendSource.toString());
        }
        c2l6A0v.A0r("qualitySettingOption", mediaResource.A0Q.DBSerialValue);
        c2l6A0v.A0r("overlayImageUri", AbstractC93754aD.A0s(mediaResource.A0E));
        c2l6A0v.A0j(mediaResource.A0h, "overlayRotationDegrees");
        c2l6A0v.A0r("cameraType", mediaResource.A0O.DBSerialValue);
        c2l6A0v.A0o("dateTakenMs", mediaResource.A06);
        SphericalPhotoMetadata sphericalPhotoMetadata = mediaResource.A0M;
        if (sphericalPhotoMetadata != null) {
            c2l6A0v.A0r("sphericalPhotoMetadata", this.A00.A03(sphericalPhotoMetadata));
        }
        c2l6A0v.A0s("isMuted", mediaResource.A18);
        c2l6A0v.A0r("fileName", mediaResource.A0s);
        c2l6A0v.A0r("fileIconUri", mediaResource.A0r);
        AnimatedMediaPreprocessData animatedMediaPreprocessData = mediaResource.A0N;
        if (animatedMediaPreprocessData != null) {
            if (AbstractC36434HSp.A00(18).equals(animatedMediaPreprocessData.A04)) {
                c2l6A0v.A0r("animatedMediaPreprocessData", this.A00.A03(animatedMediaPreprocessData));
            }
        }
        MusicMetaData musicMetaData = mediaResource.A0X;
        if (musicMetaData != null) {
            c2l6A0v.A0r("musicMetaData", this.A00.A03(musicMetaData));
        }
        c2l6A0v.A0r("productAttribution", mediaResource.A13);
        c2l6A0v.A0s("isEphemeral", mediaResource.A16);
        c2l6A0v.A0s("isSentByEnt", mediaResource.A19);
        c2l6A0v.A0s("shouldAutoplayVideo", mediaResource.A1D);
        c2l6A0v.A0q("unifiedUploadMosClientSide", mediaResource.A0e);
        HighlightsTabMetadata highlightsTabMetadata = mediaResource.A0b;
        if (highlightsTabMetadata != null) {
            c2l6A0v.A0r("highlightsTabMetadata", this.A00.A03(highlightsTabMetadata));
        }
        String str = mediaResource.A0o;
        if (str != null) {
            c2l6A0v.A0r("dashManifest", str);
        }
        MediaSourceAttributionData mediaSourceAttributionData = mediaResource.A0T;
        if (mediaSourceAttributionData != null) {
            c2l6A0v.A0r("sourceAttribution", this.A00.A03(mediaSourceAttributionData));
        }
        VideoTranscodeParams videoTranscodeParams = mediaResource.A0W;
        if (videoTranscodeParams != null) {
            c2l6A0v.A0r("videoTranscodeParams", C5I4.A03.A01(videoTranscodeParams, C55103RaK.A00));
        }
        String str2 = mediaResource.A12;
        if (str2 == null) {
            return c2l6A0v;
        }
        c2l6A0v.A0r("previewComposerSessionId", str2);
        return c2l6A0v;
    }

    public ImmutableList A02(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = this.A00.A01(str).iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA00 = A00((AbstractC38141kx) it.next());
            if (mediaResourceA00 != null) {
                builder.add((Object) mediaResourceA00);
            }
        }
        return builder.build();
    }

    public String A03(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c77173i9.A0h(A01(AbstractC93734aB.A0q(it)));
        }
        return c77173i9.toString();
    }
}
