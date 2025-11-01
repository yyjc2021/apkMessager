package p000X;

import android.net.Uri;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.4n6 */
/* loaded from: classes4.dex */
public final class C100674n6 {
    public final C4n5 A00 = (C4n5) C272118f.A01(98422);

    @NeverInline
    public C100674n6() {
    }

    private AttachmentImageMap A00(AbstractC38141kx abstractC38141kx, String str) {
        if (abstractC38141kx != null && abstractC38141kx.A0c()) {
            String strA0L = abstractC38141kx.A0L();
            HashMap mapA0w = AnonymousClass001.A0w();
            if (!AbstractC29281Ij.A0A(strA0L)) {
                C4n5 c4n5 = this.A00;
                Iterator itA0Q = c4n5.A01(strA0L).A0Q();
                while (itA0Q.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                    Object key = entryA13.getKey();
                    C2d6[] c2d6ArrValues = C2d6.values();
                    int length = c2d6ArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            C2d6 c2d6 = c2d6ArrValues[i];
                            if (Objects.equal(c2d6.serializedName, key)) {
                                String strA0L2 = ((AbstractC38141kx) entryA13.getValue()).A0L();
                                String strA0q = null;
                                if (!AbstractC29281Ij.A0A(strA0L2)) {
                                    AbstractC38141kx abstractC38141kxA01 = c4n5.A01(strA0L2);
                                    iA02 = abstractC38141kxA01.A0d(Property.ICON_TEXT_FIT_WIDTH) ? AbstractC93744aC.A02(abstractC38141kxA01, Property.ICON_TEXT_FIT_WIDTH, 0) : 0;
                                    iA02 = abstractC38141kxA01.A0d(Property.ICON_TEXT_FIT_HEIGHT) ? AbstractC93744aC.A02(abstractC38141kxA01, Property.ICON_TEXT_FIT_HEIGHT, 0) : 0;
                                    if (abstractC38141kxA01.A0d("src")) {
                                        strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "src", null);
                                    }
                                }
                                mapA0w.put(c2d6, new ImageUrl(iA02, strA0q, iA02));
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return new AttachmentImageMap(C8VT.A00(str), mapA0w);
            }
        }
        return null;
    }

    public static String A01(AttachmentImageMap attachmentImageMap) {
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        C4GG c4ggA0S = AbstractC93744aC.A0S(attachmentImageMap.A01);
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            String str = ((C2d6) entryA13.getKey()).serializedName;
            ImageUrl imageUrl = (ImageUrl) entryA13.getValue();
            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            if (imageUrl != null) {
                c2l6A0w2.A0n(Property.ICON_TEXT_FIT_WIDTH, imageUrl.A01);
                c2l6A0w2.A0n(Property.ICON_TEXT_FIT_HEIGHT, imageUrl.A00);
                c2l6A0w2.A0r("src", imageUrl.A02);
            }
            c2l6A0w.A0r(str, c2l6A0w2.toString());
        }
        return c2l6A0w.toString();
    }

    public static void A02(C2L6 c2l6, ImmutableMap immutableMap, String str) {
        if (immutableMap.get(str) != null) {
            c2l6.A0r(str, (String) immutableMap.get(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x032c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A03(String str, String str2) {
        Integer numValueOf;
        AudioData audioData;
        Uri uriA04;
        Uri uriA042;
        if (AbstractC29281Ij.A0A(str) || str.equals("[]")) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = this.A00.A01(str).iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
            C54982cl c54982cl = new C54982cl(C0FA.A0J(abstractC38141kx.A0G("id"), null), str2);
            c54982cl.A0G = AbstractC93744aC.A0q(abstractC38141kx, "fbid", null);
            c54982cl.A0K = AbstractC93744aC.A0q(abstractC38141kx, "mime_type", null);
            c54982cl.A0H = AbstractC93744aC.A0q(abstractC38141kx, "filename", null);
            c54982cl.A00 = AbstractC93754aD.A02(abstractC38141kx, "file_size");
            if (abstractC38141kx.A0d("image_data_width") && abstractC38141kx.A0d("image_data_height")) {
                int iA02 = C0FA.A02(abstractC38141kx.A0G("image_data_source"), 0);
                C2d9 c2d9 = C2d9.QUICKCAM;
                if (iA02 != c2d9.intValue) {
                    c2d9 = C2d9.NONQUICKCAM;
                }
                c54982cl.A07 = new ImageData(A00(abstractC38141kx.A0G("urls"), AbstractC93744aC.A0q(abstractC38141kx, "image_format", null)), A00(abstractC38141kx.A0G("image_animated_urls"), AbstractC93744aC.A0q(abstractC38141kx, "animated_image_format", null)), c2d9, AbstractC93744aC.A0q(abstractC38141kx, "mini_preview", null), AbstractC93744aC.A0q(abstractC38141kx, "blurred_image_uri", null), AbstractC93744aC.A02(abstractC38141kx, "image_data_width", 0), AbstractC93744aC.A02(abstractC38141kx, "image_data_height", 0), AbstractC93744aC.A1T(abstractC38141kx, "render_as_sticker", false));
            }
            if (abstractC38141kx.A0d("video_data_width") && abstractC38141kx.A0d("video_data_height")) {
                int iA022 = AbstractC93754aD.A02(abstractC38141kx, "video_data_source");
                EnumC55022cq enumC55022cq = EnumC55022cq.QUICKCAM;
                if (iA022 != enumC55022cq.intValue) {
                    enumC55022cq = EnumC55022cq.VIDEO_STICKER;
                    if (iA022 != enumC55022cq.intValue) {
                        enumC55022cq = EnumC55022cq.VIDEO_MAIL;
                        if (iA022 != enumC55022cq.intValue) {
                            enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                        }
                    }
                }
                if (abstractC38141kx.A0e("video_data_thumbnail_url")) {
                    try {
                        uriA04 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kx, "video_data_thumbnail_url", null));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        uriA04 = null;
                    }
                } else {
                    uriA04 = null;
                }
                int iA023 = C0FA.A02(abstractC38141kx.A0G("video_data_width"), 0);
                int iA024 = AbstractC93744aC.A02(abstractC38141kx, "video_data_height", 0);
                int iA025 = AbstractC93744aC.A02(abstractC38141kx, "video_data_rotation", 0);
                int iA026 = AbstractC93744aC.A02(abstractC38141kx, "video_data_length", 0);
                int iA027 = AbstractC93744aC.A02(abstractC38141kx, "video_data_length_ms", 0);
                int iA028 = AbstractC93744aC.A02(abstractC38141kx, "video_loop_count", 0);
                try {
                    uriA042 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kx, "video_data_url", null));
                } catch (SecurityException | UnsupportedOperationException unused2) {
                    uriA042 = null;
                }
                String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "video_data_playable_url_fallback", null);
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "video_dash_manifest", null);
                VideoData videoData = new VideoData(uriA042, uriA04, enumC55022cq, null, iA023, iA024, iA025, iA026, iA028);
                videoData.A02 = iA027;
                videoData.A0G = strA0q;
                videoData.A0E = strA0q2;
                c54982cl.A08 = videoData;
            }
            if (abstractC38141kx.A0d("ephemeral_media_state") && abstractC38141kx.A0d("ephemeral_media_type")) {
                EphemeralMediaState ephemeralMediaStateA00 = EphemeralMediaState.A00(AbstractC93744aC.A0q(abstractC38141kx, "ephemeral_media_state", null));
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "ephemeral_media_type", null);
                EphemeralMediaType ephemeralMediaType = EphemeralMediaType.PHOTO;
                if (!"PHOTO".equalsIgnoreCase(strA0q3)) {
                    ephemeralMediaType = EphemeralMediaType.VIDEO;
                    if (!"VIDEO".equalsIgnoreCase(strA0q3)) {
                        ephemeralMediaType = EphemeralMediaType.UNKNOWN;
                    }
                }
                c54982cl.A06 = new EphemeralMediaData(ephemeralMediaStateA00, ephemeralMediaType, AbstractC93754aD.A08(abstractC38141kx, "ephemeral_media_viewer_seen_timestamp"));
            }
            if (abstractC38141kx.A0d("is_voicemail")) {
                if (abstractC38141kx.A0d("call_id") && abstractC38141kx.A0e("audio_uri")) {
                    boolean zA0L = C0FA.A0L(abstractC38141kx.A0G("is_voicemail"), false);
                    String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "call_id", null);
                    Uri uriA043 = null;
                    try {
                        uriA043 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kx, "audio_uri", null));
                    } catch (SecurityException | UnsupportedOperationException unused3) {
                    }
                    audioData = new AudioData(uriA043, AbstractC1520579m.A01(AbstractC93744aC.A0q(abstractC38141kx, "waveform_data", null)), null, strA0q4, null, null, null, null, null, AbstractC93744aC.A02(abstractC38141kx, "durationS", 0), AbstractC93744aC.A02(abstractC38141kx, "durationMs", 0), zA0L);
                } else {
                    audioData = new AudioData(null, null, null, "", null, null, null, null, null, 0, 0, C0FA.A0L(abstractC38141kx.A0G("is_voicemail"), false));
                }
                c54982cl.A05 = audioData;
            }
            ImmutableMap.Builder builderA0O = C18O.A0O();
            if (abstractC38141kx.A0d("is_preview")) {
                builderA0O.put("is_preview", AbstractC93744aC.A0q(abstractC38141kx, "is_preview", null));
            }
            String strA00 = AbstractC76793hO.A00(77);
            if (abstractC38141kx.A0d(strA00)) {
                builderA0O.put(strA00, AbstractC93744aC.A0q(abstractC38141kx, strA00, null));
            }
            if (abstractC38141kx.A0d("dash_manifest")) {
                builderA0O.put("dash_manifest", AbstractC93744aC.A0q(abstractC38141kx, "dash_manifest", null));
            }
            if (abstractC38141kx.A0d("spherical_metadata")) {
                builderA0O.put("spherical_metadata", AbstractC93744aC.A0q(abstractC38141kx, "spherical_metadata", null));
            }
            if (abstractC38141kx.A0d("blurred_image_url")) {
                builderA0O.put("blurred_image_url", AbstractC93744aC.A0q(abstractC38141kx, "blurred_image_url", null));
            }
            c54982cl.A0N = builderA0O.build();
            if (abstractC38141kx.A0d("setReceivedTimestampMs")) {
                c54982cl.A02 = AbstractC93754aD.A08(abstractC38141kx, "setReceivedTimestampMs");
            }
            if (abstractC38141kx.A0d(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.ATTACHMENT_TYPE)) {
                int iA029 = AbstractC93754aD.A02(abstractC38141kx, MsysOpenMessagingAttachmentDeletionPluginPostmailbox.ATTACHMENT_TYPE);
                if (iA029 >= 0) {
                    EnumC55002cn[] enumC55002cnArr = EnumC55002cn.A00;
                    EnumC55002cn enumC55002cn = iA029 < enumC55002cnArr.length ? enumC55002cnArr[iA029] : EnumC55002cn.NONE;
                    c54982cl.A04 = enumC55002cn;
                }
            }
            c54982cl.A01 = AbstractC93754aD.A08(abstractC38141kx, "avatar_count");
            if (abstractC38141kx.A0d("eyebrow_text")) {
                c54982cl.A0F = AbstractC93744aC.A0q(abstractC38141kx, "eyebrow_text", null);
            }
            if (abstractC38141kx.A0d("mustache_text")) {
                c54982cl.A0L = AbstractC93744aC.A0q(abstractC38141kx, "mustache_text", null);
            }
            c54982cl.A03 = C0FA.A03(abstractC38141kx.A0G("target_id"), -1L);
            if (abstractC38141kx.A0d("gating_type") && (numValueOf = Integer.valueOf(AbstractC93754aD.A02(abstractC38141kx, "gating_type"))) != null) {
                c54982cl.A09 = numValueOf;
            }
            if (abstractC38141kx.A0d("gating_title")) {
                c54982cl.A0I = AbstractC93744aC.A0q(abstractC38141kx, "gating_title", null);
            }
            c54982cl.A0P = C0FA.A0L(abstractC38141kx.A0G("is_hd"), false);
            if (abstractC38141kx.A0d("bloks_payload")) {
                c54982cl.A0B = AbstractC93744aC.A0q(abstractC38141kx, "bloks_payload", null);
            }
            builder.add((Object) new Attachment(c54982cl));
        }
        return builder.build();
    }

    public String A04(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Attachment attachment = (Attachment) it.next();
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("id", attachment.A0K);
            c2l6A0w.A0r("fbid", attachment.A0H);
            c2l6A0w.A0r("mime_type", attachment.A0N);
            c2l6A0w.A0r("filename", attachment.A0I);
            c2l6A0w.A0n("file_size", attachment.A00);
            ImageData imageData = attachment.A07;
            if (imageData != null) {
                c2l6A0w.A0n("image_data_width", imageData.A01);
                c2l6A0w.A0n("image_data_height", imageData.A00);
                AttachmentImageMap attachmentImageMap = imageData.A03;
                if (attachmentImageMap != null) {
                    c2l6A0w.A0r("urls", A01(attachmentImageMap));
                    C8VT c8vt = attachmentImageMap.A00;
                    if (c8vt != null) {
                        c2l6A0w.A0r("image_format", c8vt.stringValue);
                    }
                }
                AttachmentImageMap attachmentImageMap2 = imageData.A02;
                if (attachmentImageMap2 != null) {
                    c2l6A0w.A0r("image_animated_urls", A01(attachmentImageMap2));
                    C8VT c8vt2 = attachmentImageMap2.A00;
                    if (c8vt2 != null) {
                        c2l6A0w.A0r("animated_image_format", c8vt2.stringValue);
                    }
                }
                c2l6A0w.A0n("image_data_source", imageData.A04.intValue);
                c2l6A0w.A0s("render_as_sticker", imageData.A07);
                c2l6A0w.A0r("mini_preview", imageData.A06);
                c2l6A0w.A0r("blurred_image_uri", imageData.A05);
            }
            VideoData videoData = attachment.A08;
            if (videoData != null) {
                c2l6A0w.A0n("video_data_width", videoData.A08);
                c2l6A0w.A0n("video_data_height", videoData.A05);
                c2l6A0w.A0n("video_data_rotation", videoData.A07);
                c2l6A0w.A0n("video_data_length", videoData.A03);
                c2l6A0w.A0n("video_data_length_ms", videoData.A02);
                c2l6A0w.A0n("video_loop_count", videoData.A06);
                c2l6A0w.A0n("video_data_source", videoData.A0D.intValue);
                c2l6A0w.A0r("video_data_url", videoData.A0B.toString());
                c2l6A0w.A0r("video_data_playable_url_fallback", videoData.A0G);
                Uri uri = videoData.A0C;
                if (uri != null) {
                    c2l6A0w.A0r("video_data_thumbnail_url", uri.toString());
                }
                c2l6A0w.A0r("video_dash_manifest", videoData.A0E);
            }
            EphemeralMediaData ephemeralMediaData = attachment.A06;
            if (ephemeralMediaData != null) {
                c2l6A0w.A0r("ephemeral_media_state", ephemeralMediaData.A01.name());
                c2l6A0w.A0r("ephemeral_media_type", ephemeralMediaData.A02.name());
                c2l6A0w.A0o("ephemeral_media_viewer_seen_timestamp", ephemeralMediaData.A00);
            }
            AudioData audioData = attachment.A05;
            if (audioData != null) {
                Uri uri2 = audioData.A02;
                c2l6A0w.A0s("is_voicemail", audioData.A05);
                c2l6A0w.A0r("call_id", audioData.A04);
                c2l6A0w.A0r("audio_uri", uri2 == null ? "" : uri2.toString());
                c2l6A0w.A0n("durationS", audioData.A01);
                c2l6A0w.A0n("durationMs", audioData.A00);
                c2l6A0w.A0r("waveform_data", AbstractC1520579m.A03(audioData.A03));
            }
            ImmutableMap immutableMap = attachment.A09;
            if (immutableMap != null) {
                A02(c2l6A0w, immutableMap, "is_preview");
                A02(c2l6A0w, immutableMap, AbstractC76793hO.A00(77));
                A02(c2l6A0w, immutableMap, "dash_manifest");
                A02(c2l6A0w, immutableMap, "spherical_metadata");
                A02(c2l6A0w, immutableMap, "blurred_image_url");
            }
            long j = attachment.A02;
            if (j > 0) {
                c2l6A0w.A0o("setReceivedTimestampMs", j);
            }
            EnumC55002cn enumC55002cn = attachment.A04;
            if (enumC55002cn != null) {
                c2l6A0w.A0n(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.ATTACHMENT_TYPE, enumC55002cn.value);
            }
            c2l6A0w.A0o("avatar_count", attachment.A01);
            String str = attachment.A0G;
            if (str != null) {
                c2l6A0w.A0r("eyebrow_text", str);
            }
            String str2 = attachment.A0O;
            if (str2 != null) {
                c2l6A0w.A0r("mustache_text", str2);
            }
            String str3 = attachment.A0J;
            if (str3 != null) {
                c2l6A0w.A0r("gating_title", str3);
            }
            Integer num = attachment.A0A;
            if (num != null) {
                c2l6A0w.A0j(num, "gating_type");
            }
            c2l6A0w.A0o("target_id", attachment.A03);
            c2l6A0w.A0s("is_hd", attachment.A0R);
            String str4 = attachment.A0C;
            if (str4 != null) {
                c2l6A0w.A0r("bloks_payload", str4);
            }
            c77173i9.A0h(c2l6A0w);
        }
        return c77173i9.toString();
    }
}
