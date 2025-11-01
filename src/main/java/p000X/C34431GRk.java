package p000X;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.model.music.MusicMetaData;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GRk */
/* loaded from: classes7.dex */
public final class C34431GRk {
    public final C0M4 A01 = C271818c.A00(131140);
    public final C0M4 A06 = C271818c.A00(114698);
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C0M4 A04 = C271918d.A00(132624);
    public final C0M4 A05 = C271818c.A00(132633);
    public final C0M4 A03 = C271818c.A00(49526);

    public static final String A00(MusicMetaData musicMetaData) {
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put("asset_id", musicMetaData.A01);
        builderA15.put("trim_start", String.valueOf(musicMetaData.A00));
        builderA15.put("music_browse_session_id", musicMetaData.A02);
        builderA15.put("music_picker_mode", musicMetaData.A03);
        try {
            return C37991kY.A00().A0T(builderA15.build());
        } catch (AbstractC79203mA e) {
            C18960nH.A0J("MusicMetaData.Util", "Unable to map music properties", e);
            return "";
        }
    }

    public static void A01(MediaResource mediaResource, ImmutableList.Builder builder) {
        MediaResourceSendSource mediaResourceSendSource = mediaResource.A0Z;
        builder.add((Object) new BasicNameValuePair("media_send_interface", mediaResourceSendSource.A00.toString()));
        builder.add((Object) new BasicNameValuePair("media_send_type", mediaResourceSendSource.A01.toString()));
        builder.add((Object) new BasicNameValuePair("media_type", mediaResource.A0R.DBSerialValue));
        ThreadKey threadKey = mediaResource.A0K;
        if (threadKey != null) {
            builder.add((Object) new BasicNameValuePair(AbstractC76793hO.A00(94), threadKey.A06.toString()));
        }
        builder.add((Object) new BasicNameValuePair(AbstractC93724aA.A00(1312), Long.toString(mediaResource.A07)));
    }

    public static void A02(MediaResource mediaResource, ImmutableList.Builder builder) {
        ContentAppAttribution contentAppAttribution = mediaResource.A0J;
        if (contentAppAttribution != null) {
            builder.add((Object) new BasicNameValuePair("attribution_app_id", contentAppAttribution.A04));
            builder.add((Object) new BasicNameValuePair("android_key_hash", contentAppAttribution.A05));
            String str = contentAppAttribution.A0A;
            if (str != null) {
                builder.add((Object) new BasicNameValuePair("attribution_app_metadata", str));
            }
        }
    }

    public void A03(FbUserSession fbUserSession, MediaResource mediaResource, ImmutableList.Builder builder) {
        Message messageA09;
        ImmutableList immutableListA01;
        ThreadKey threadKey = mediaResource.A0K;
        if (threadKey == null || !ThreadKey.A0q(threadKey)) {
            return;
        }
        builder.add((Object) new BasicNameValuePair("thread_fbid", AbstractC93734aB.A15(threadKey)));
        MediaUploadResult mediaUploadResult = mediaResource.A0U;
        String str = mediaUploadResult != null ? mediaUploadResult.A09 : null;
        if (Platform.stringIsNullOrEmpty(str) || !str.startsWith("mid") || (messageA09 = ECK.A0W(fbUserSession).A09(mediaResource.A10)) == null || (immutableListA01 = C4IA.A01(messageA09)) == null || immutableListA01.size() != 1) {
            return;
        }
        builder.add((Object) new BasicNameValuePair("message_id", str));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(FbUserSession fbUserSession, MediaResource mediaResource, ImmutableList.Builder builder) {
        ImmutableMap immutableMap;
        builder.add((Object) new BasicNameValuePair("send_message_by_server", ConstantsKt.CAMERA_ID_BACK));
        builder.add((Object) new BasicNameValuePair("ttl", String.valueOf(0)));
        this.A01.get();
        builder.add((Object) new BasicNameValuePair("app_id", "256002347743983"));
        builder.add((Object) new BasicNameValuePair("device_id", ((C30851Pw) this.A06.get()).A03()));
        builder.add((Object) new BasicNameValuePair("original_timestamp", String.valueOf(C18P.A0D(this.A00))));
        C101054ni c101054ni = (C101054ni) C1C7.A04(fbUserSession, 49185);
        String str = mediaResource.A10;
        Message messageA09 = c101054ni.A09(str);
        if (messageA09 != null) {
            ImmutableMap immutableMap2 = messageA09.A1D;
            if (immutableMap2 != null) {
                boolean z = immutableMap2.isEmpty() ? false : true;
                ImmutableList immutableList = messageA09.A16;
                boolean zA00 = C0DB.A00(immutableList);
                ImmutableList immutableList2 = C2A7.A06;
                String str2 = messageA09.A1v;
                boolean z2 = AbstractC29281Ij.A0C(str2, "montage_composition", "montage_camera", "montage_media_library");
                ImmutableMap immutableMap3 = messageA09.A1C;
                if (immutableMap3 != null) {
                    boolean z3 = immutableMap3.isEmpty() ? false : true;
                    if (z || z2 || zA00 || z3) {
                        ImmutableMap.Builder builderA15 = ECF.A15();
                        if (z) {
                            Pair pairA00 = AbstractC126755xw.A00(immutableMap2);
                            builderA15.put(pairA00.first, pairA00.second);
                        }
                        if (z2) {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            try {
                                jSONObjectA15.put("message_source", str2);
                            } catch (JSONException unused) {
                                C18960nH.A0F("MediaUploadHeaderHelper", "failed to add message source");
                            }
                            ECG.A1Q(builderA15, jSONObjectA15, "message_source_data");
                        }
                        if (zA00) {
                            C77173i9 c77173i9A0i = ECG.A0i();
                            if (immutableList != null) {
                                C4GG it = immutableList.iterator();
                                while (it.hasNext()) {
                                    c77173i9A0i.A0h(((ProfileRange) it.next()).A02());
                                }
                                ECG.A1Q(builderA15, c77173i9A0i, "prng");
                            }
                        }
                        if (immutableMap3 != null && !immutableMap3.isEmpty()) {
                            builderA15.putAll(immutableMap3);
                        }
                        builder.add((Object) new BasicNameValuePair("generic_metadata", new JSONObject(builderA15.build()).toString()));
                    }
                }
            }
        }
        Message messageA092 = ((C101054ni) C1C7.A04(fbUserSession, 49185)).A09(str);
        if (messageA092 != null && (immutableMap = messageA092.A1B) != null && !immutableMap.isEmpty()) {
            builder.add((Object) new BasicNameValuePair("client_tags", new JSONObject(immutableMap).toString()));
        }
        String str3 = mediaResource.A0x;
        if (AbstractC29281Ij.A0A(str3)) {
            return;
        }
        builder.add((Object) new BasicNameValuePair("replied_to_message_id", str3));
    }

    public void A05(FbUserSession fbUserSession, MediaResource mediaResource, ImmutableList.Builder builder, String str, boolean z) {
        builder.add((Object) new BasicNameValuePair("use_ent_video", ConstantsKt.CAMERA_ID_BACK));
        if (z && A09(fbUserSession, mediaResource, builder, str)) {
            A04(fbUserSession, mediaResource, builder);
        }
        builder.add((Object) new BasicNameValuePair("thread_type_hint", ((C5fG) this.A04.get()).A02(fbUserSession, mediaResource) ? "story" : "thread"));
        MusicMetaData musicMetaData = mediaResource.A0X;
        if (musicMetaData != null) {
            builder.add((Object) new BasicNameValuePair("music_video_properties", A00(musicMetaData)));
        }
    }

    public void A06(FbUserSession fbUserSession, MediaResource mediaResource, ImmutableList.Builder builder, String str, boolean z) {
        builder.add((Object) new BasicNameValuePair("video_type", AbstractC30402ELl.A00(mediaResource).apiStringValue));
        if (z && A09(fbUserSession, mediaResource, builder, str)) {
            A04(fbUserSession, mediaResource, builder);
        }
        builder.add((Object) new BasicNameValuePair("thread_type_hint", ((C5fG) this.A04.get()).A02(fbUserSession, mediaResource) ? "story" : "thread"));
        MusicMetaData musicMetaData = mediaResource.A0X;
        if (musicMetaData != null) {
            builder.add((Object) new BasicNameValuePair("music_video_properties", A00(musicMetaData)));
        }
    }

    public void A07(MediaResource mediaResource, ImmutableList.Builder builder) {
        String strBGH;
        String str = mediaResource.A10;
        if (TextUtils.isEmpty(str) || (strBGH = C18N.A0Q(this.A02).BGH(new C28051Cd(str))) == null) {
            return;
        }
        builder.add((Object) new BasicNameValuePair(AbstractC44809L6o.A00(111), strBGH));
    }

    public void A08(MediaResource mediaResource, ImmutableList.Builder builder) {
        this.A05.get();
        if (GPI.A00(mediaResource)) {
            C0M4 c0m4 = this.A03;
            if (TextUtils.isEmpty(C117365fR.A00((C117365fR) c0m4.get(), GLD.A01(mediaResource)))) {
                return;
            }
            builder.add((Object) new BasicNameValuePair("media_hash", C117365fR.A00((C117365fR) c0m4.get(), GLD.A01(mediaResource))));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A09(FbUserSession fbUserSession, MediaResource mediaResource, ImmutableList.Builder builder, String str) {
        String str2;
        String str3;
        String strA0W;
        String str4;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        ThreadKey threadKey = mediaResource.A0K;
        if (threadKey != null) {
            if (((C5fG) this.A04.get()).A02(fbUserSession, mediaResource)) {
                return false;
            }
            if (ThreadKey.A0q(threadKey)) {
                str3 = "to";
                strA0W = AbstractC93734aB.A15(threadKey);
            } else if (threadKey.A1L()) {
                str3 = "to";
                strA0W = AbstractC10760Rg.A0W("tfbid_", threadKey.A04);
            } else {
                str2 = "to is missing.";
            }
            builder.add((Object) new BasicNameValuePair(str3, strA0W));
            str4 = mediaResource.A10;
            if (str4 != null) {
                sbA0k.append("offlineThreadingId is missing.");
            } else {
                builder.add((Object) new BasicNameValuePair("offline_threading_id", str4));
            }
            if (sbA0k.length() <= 0) {
                return false;
            }
            if (!AbstractC29281Ij.A09(str)) {
                builder.add((Object) new BasicNameValuePair("caption", Base64.encodeToString(str.getBytes(), 3)));
            }
            return true;
        }
        str2 = "threadKey is missing.";
        sbA0k.append(str2);
        str4 = mediaResource.A10;
        if (str4 != null) {
        }
        if (sbA0k.length() <= 0) {
        }
    }
}
