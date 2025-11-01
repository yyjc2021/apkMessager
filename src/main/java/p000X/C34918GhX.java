package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.ProgressiveJpegResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GhX */
/* loaded from: classes7.dex */
public final class C34918GhX implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "StartResumableUploadMethod";
    public final C0M4 A00 = C271818c.A00(132638);

    /* JADX WARN: Removed duplicated region for block: B:143:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0170 A[LOOP:0: B:154:0x016a->B:156:0x0170, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x032a  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        BasicNameValuePair basicNameValuePair;
        String str2;
        String str3;
        MFN mfn;
        H9G h9g;
        Iterator itA15;
        String strA02;
        String str4;
        C46898MVi c46898MVi = (C46898MVi) obj;
        File file = c46898MVi.A04;
        int length = (int) file.length();
        int i = c46898MVi.A00;
        int i2 = length - i;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(FbInjector.A00());
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "post_resumable_upload_session");
        c864640t.A0F = AbstractC10760Rg.A0Z(c46898MVi.A02.mNamespace, c46898MVi.A07);
        c864640t.A0Y = true;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("Offset", Long.toString(c46898MVi.A00)));
        File file2 = c46898MVi.A04;
        builder.add((Object) new BasicNameValuePair("X-Entity-Length", Long.toString(file2.length())));
        try {
            builder.add((Object) new BasicNameValuePair("X-Entity-Name", URLEncoder.encode(file2.getName(), "utf-8")));
        } catch (UnsupportedEncodingException unused) {
        }
        builder.add((Object) new BasicNameValuePair("X-Entity-Type", c46898MVi.A03.A0y));
        String str5 = c46898MVi.A06;
        if (str5 != null) {
            builder.add((Object) new BasicNameValuePair("X-Entity-Digest", AbstractC10760Rg.A0k("sha256", " ", str5)));
        }
        String str6 = c46898MVi.A05;
        if (!TextUtils.isEmpty(str6)) {
            builder.add((Object) new BasicNameValuePair("X-Rupload-Edge-Routing-Dc", str6));
        }
        builder.add((Object) new BasicNameValuePair("attempt_id", Long.toString(c46898MVi.A01)));
        MediaResource mediaResource = c46898MVi.A03;
        C0M4 c0m4 = this.A00;
        ((C34431GRk) c0m4.get()).A07(mediaResource, builder);
        C5VO c5vo = mediaResource.A0R;
        C5VO c5vo2 = C5VO.A0G;
        String str7 = ConstantsKt.CAMERA_ID_FRONT;
        String str8 = "image_type";
        if (c5vo == c5vo2 || c5vo == (c5vo = C5VO.A03) || c5vo == C5VO.A0H) {
            builder.add((Object) new BasicNameValuePair("image_type", (mediaResource.A0P.A00() ? C2d9.QUICKCAM : C2d9.NONQUICKCAM).apiStringValue));
            H9G h9g2 = c46898MVi.A02;
            if (h9g2.mSendMessageByServer && ((C34431GRk) c0m4.get()).A09(fbUserSessionA0N, mediaResource, builder, h9g2.mAttachmentCaption)) {
                ((C34431GRk) c0m4.get()).A04(fbUserSessionA0N, mediaResource, builder);
            }
            if (ThreadKey.A0p(mediaResource.A0K) && mediaResource.A19) {
                builder.add((Object) new BasicNameValuePair("use_ent_photo", ConstantsKt.CAMERA_ID_BACK));
            }
            ProgressiveJpegResult progressiveJpegResult = mediaResource.A0V;
            if (progressiveJpegResult != null) {
                builder.add((Object) new BasicNameValuePair("num_scan", Integer.toString(progressiveJpegResult.A00)));
                builder.add((Object) new BasicNameValuePair("total_scan", Integer.toString(progressiveJpegResult.A01)));
            }
            C5VO c5vo3 = C5VO.A03;
            if (c5vo == c5vo3) {
                if (mediaResource.A1C) {
                    str7 = ConstantsKt.CAMERA_ID_BACK;
                }
                builder.add((Object) new BasicNameValuePair("render_as_sticker", str7));
            }
            if (c5vo == C5VO.A0H) {
                str = "selfie_sticker";
                basicNameValuePair = new BasicNameValuePair(str, ConstantsKt.CAMERA_ID_BACK);
            }
            c0m4.get();
            C34431GRk.A01(mediaResource, builder);
            if (mediaResource.A16) {
                builder.add((Object) new BasicNameValuePair("ephemeral_media_view_mode", ConstantsKt.CAMERA_ID_BACK));
            }
            str2 = mediaResource.A0l;
            if (!AbstractC29281Ij.A09(str2)) {
                builder.add((Object) new BasicNameValuePair("aloha_action", str2));
            }
            str3 = mediaResource.A13;
            if (str3 != null) {
                builder.add((Object) new BasicNameValuePair("product_attribution", str3));
            }
            mfn = MFN.PRE_UPLOAD;
            h9g = c46898MVi.A02;
            if (mfn == h9g.mUploadType) {
                builder.add((Object) new BasicNameValuePair("is_temporary", ConstantsKt.CAMERA_ID_BACK));
            }
            itA15 = ECH.A15(ImmutableMap.copyOf(h9g.mApiParams));
            while (itA15.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                builder.add((Object) new BasicNameValuePair(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13)));
            }
            strA02 = mediaResource.A02();
            if (strA02 == null) {
                ((C34431GRk) c0m4.get()).A08(mediaResource, builder);
                C34431GRk.A02(mediaResource, builder);
            } else if (c5vo == C5VO.A0I) {
                builder.add((Object) new BasicNameValuePair("video_original_fbid", strA02));
            } else {
                builder.add((Object) new BasicNameValuePair("original_fbid", strA02));
                if (c5vo == c5vo2 || c5vo == c5vo3) {
                    ((C34431GRk) c0m4.get()).A03(fbUserSessionA0N, mediaResource, builder);
                }
            }
            c864640t.A0J = builder.build();
            Integer num = C0RG.A01;
            c864640t.A06 = num;
            c864640t.A07 = C0RG.A0N;
            c864640t.A05(file, i, i2);
            c864640t.A06(num);
            return c864640t.A01();
        }
        if (c5vo == C5VO.A0I) {
            C34431GRk c34431GRk = (C34431GRk) c0m4.get();
            H9G h9g3 = c46898MVi.A02;
            c34431GRk.A06(fbUserSessionA0N, mediaResource, builder, h9g3.mAttachmentCaption, h9g3.mSendMessageByServer);
            if (ThreadKey.A0p(mediaResource.A0K) && mediaResource.A19) {
                ((C34431GRk) c0m4.get()).A05(fbUserSessionA0N, mediaResource, builder, h9g3.mAttachmentCaption, h9g3.mSendMessageByServer);
            }
        } else if (C183888l0.A01(mediaResource)) {
            basicNameValuePair = new BasicNameValuePair("encrypted_blob", "FILE_ATTACHMENT");
        } else if (c5vo == C5VO.A08) {
            builder.add((Object) new BasicNameValuePair("image_type", (mediaResource.A0P.A00() ? C2d9.QUICKCAM : C2d9.NONQUICKCAM).apiStringValue));
            basicNameValuePair = new BasicNameValuePair("use_ent_photo", ConstantsKt.CAMERA_ID_BACK);
        } else if (c5vo == C5VO.A0B || c5vo == C5VO.A0C) {
            if (c5vo.ordinal() != 11) {
                str8 = "video_type";
                str4 = AbstractC30402ELl.A00(mediaResource).apiStringValue;
            } else {
                str4 = (mediaResource.A0P.A00() ? C2d9.QUICKCAM : C2d9.NONQUICKCAM).apiStringValue;
            }
            builder.add((Object) new BasicNameValuePair(str8, str4));
            str = "custom_bg_integrity_check";
            basicNameValuePair = new BasicNameValuePair(str, ConstantsKt.CAMERA_ID_BACK);
        } else if (c5vo == C5VO.A04) {
            builder.add((Object) new BasicNameValuePair("audio_type", "VOICE_MESSAGE"));
            builder.add((Object) new BasicNameValuePair(TraceFieldType.Duration, String.valueOf(mediaResource.A08)));
            boolean z = mediaResource.A1B;
            if (z) {
                str7 = ConstantsKt.CAMERA_ID_BACK;
            }
            builder.add((Object) new BasicNameValuePair("is_voicemail", str7));
            builder.add((Object) new BasicNameValuePair("call_id", mediaResource.A0m));
            builder.add((Object) new BasicNameValuePair("waveform_data", AbstractC1520579m.A03(mediaResource.A0a)));
            if (!z) {
                H9G h9g4 = c46898MVi.A02;
                if (h9g4.mSendMessageByServer && ((C34431GRk) c0m4.get()).A09(fbUserSessionA0N, mediaResource, builder, h9g4.mAttachmentCaption)) {
                    ((C34431GRk) c0m4.get()).A04(fbUserSessionA0N, mediaResource, builder);
                }
            }
        }
        c0m4.get();
        C34431GRk.A01(mediaResource, builder);
        if (mediaResource.A16) {
        }
        str2 = mediaResource.A0l;
        if (!AbstractC29281Ij.A09(str2)) {
        }
        str3 = mediaResource.A13;
        if (str3 != null) {
        }
        mfn = MFN.PRE_UPLOAD;
        h9g = c46898MVi.A02;
        if (mfn == h9g.mUploadType) {
        }
        itA15 = ECH.A15(ImmutableMap.copyOf(h9g.mApiParams));
        while (itA15.hasNext()) {
        }
        strA02 = mediaResource.A02();
        if (strA02 == null) {
        }
        c864640t.A0J = builder.build();
        Integer num2 = C0RG.A01;
        c864640t.A06 = num2;
        c864640t.A07 = C0RG.A0N;
        c864640t.A05(file, i, i2);
        c864640t.A06(num2);
        return c864640t.A01();
        builder.add((Object) basicNameValuePair);
        c0m4.get();
        C34431GRk.A01(mediaResource, builder);
        if (mediaResource.A16) {
        }
        str2 = mediaResource.A0l;
        if (!AbstractC29281Ij.A09(str2)) {
        }
        str3 = mediaResource.A13;
        if (str3 != null) {
        }
        mfn = MFN.PRE_UPLOAD;
        h9g = c46898MVi.A02;
        if (mfn == h9g.mUploadType) {
        }
        itA15 = ECH.A15(ImmutableMap.copyOf(h9g.mApiParams));
        while (itA15.hasNext()) {
        }
        strA02 = mediaResource.A02();
        if (strA02 == null) {
        }
        c864640t.A0J = builder.build();
        Integer num22 = C0RG.A01;
        c864640t.A06 = num22;
        c864640t.A07 = C0RG.A0N;
        c864640t.A05(file, i, i2);
        c864640t.A06(num22);
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        JSONObject jSONObjectA18 = C18N.A18(ECG.A0h(c867842a).toString());
        jSONObjectA18.optString("id", "");
        String strOptString = jSONObjectA18.optString(((C46898MVi) obj).A02.mExpectedResponseDataKey, "");
        String str = strOptString != null ? strOptString : "";
        String strOptString2 = jSONObjectA18.optString("mac", null);
        boolean zOptBoolean = jSONObjectA18.optBoolean("sent_by_server", false);
        boolean zOptBoolean2 = jSONObjectA18.optBoolean("success", false);
        int iOptInt = jSONObjectA18.optInt("err_code", 0);
        String strOptString3 = jSONObjectA18.optString("err_str", null);
        boolean zOptBoolean3 = jSONObjectA18.optBoolean("isRetryable", false);
        boolean zOptBoolean4 = jSONObjectA18.optBoolean("replaced_msg_success", false);
        String strOptString4 = jSONObjectA18.optString("message_id", null);
        C46904MVq c46904MVq = new C46904MVq();
        c46904MVq.A03 = str;
        c46904MVq.A02 = strOptString2;
        c46904MVq.A07 = zOptBoolean;
        c46904MVq.A08 = zOptBoolean2;
        c46904MVq.A00 = iOptInt;
        c46904MVq.A01 = strOptString3;
        c46904MVq.A05 = zOptBoolean3;
        c46904MVq.A06 = zOptBoolean4;
        c46904MVq.A04 = strOptString4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46904MVq;
    }
}
