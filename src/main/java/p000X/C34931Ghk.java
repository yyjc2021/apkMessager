package p000X;

import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghk */
/* loaded from: classes7.dex */
public final class C34931Ghk implements InterfaceC93664a3 {
    public static final AtomicLong A06 = new AtomicLong(0);
    public static final String __redex_internal_original_name = "MediaUploadMethod";
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final NF1 A04 = (NF1) C272118f.A01(100995);
    public final G84 A02 = (G84) AbstractC272018e.A05(132618);
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final GPI A05 = (GPI) C272118f.A01(132633);
    public final C117365fR A03 = (C117365fR) C272118f.A01(49526);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0202  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        String str2;
        ContentAppAttribution contentAppAttribution;
        boolean z;
        String str3;
        String str4;
        BasicNameValuePair basicNameValuePair;
        C32667FUs c32667FUs = (C32667FUs) obj;
        MediaResource mediaResource = c32667FUs.A00;
        C46045LoY c46045LoYA01 = this.A04.A01(mediaResource);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC93744aC.A17(FbInjector.A00());
        boolean zA00 = this.A02.A00(mediaResource);
        String str5 = ConstantsKt.CAMERA_ID_BACK;
        if (zA00) {
            Uri uri = mediaResource.A0D;
            builder.add((Object) new BasicNameValuePair("external_attachment_url", uri != null ? uri.toString() : ""));
            builder.add((Object) (mediaResource.A1A ? new BasicNameValuePair("skip_attachment_hash_check", ConstantsKt.CAMERA_ID_BACK) : new BasicNameValuePair("external_attachment_sha256_hash", C117365fR.A00(this.A03, GLD.A01(mediaResource)))));
        } else {
            arrayListA0t.add(new C864240o(c46045LoYA01, AbstractC10760Rg.A0k(String.valueOf(C18P.A0D(this.A00)), "_", String.valueOf(A06.getAndIncrement()))));
        }
        C5VO c5vo = mediaResource.A0R;
        if (c5vo == C5VO.A0G || c5vo == C5VO.A03) {
            str = "image_type";
            str2 = (mediaResource.A0P.A00() ? C2d9.QUICKCAM : C2d9.NONQUICKCAM).apiStringValue;
        } else {
            if (c5vo != C5VO.A0I) {
                if (c5vo == C5VO.A04) {
                    builder.add((Object) new BasicNameValuePair("audio_type", "VOICE_MESSAGE"));
                    builder.add((Object) new BasicNameValuePair(TraceFieldType.Duration, String.valueOf(mediaResource.A08)));
                    basicNameValuePair = new BasicNameValuePair("waveform_data", AbstractC1520579m.A03(mediaResource.A0a));
                    builder.add((Object) basicNameValuePair);
                }
                if (GPI.A00(mediaResource)) {
                    C117365fR c117365fR = this.A03;
                    if (!Platform.stringIsNullOrEmpty(C117365fR.A00(c117365fR, GLD.A01(mediaResource)))) {
                        builder.add((Object) new BasicNameValuePair("media_hash", C117365fR.A00(c117365fR, GLD.A01(mediaResource))));
                    }
                }
                builder.add((Object) new BasicNameValuePair(AbstractC44809L6o.A00(53), C0FA.A0D(c32667FUs.A01).toString()));
                contentAppAttribution = mediaResource.A0J;
                if (contentAppAttribution != null) {
                    builder.add((Object) new BasicNameValuePair("attribution_app_id", contentAppAttribution.A04));
                    builder.add((Object) (mediaResource.A1A ? new BasicNameValuePair("skip_android_hash_check", ConstantsKt.CAMERA_ID_BACK) : new BasicNameValuePair("android_key_hash", contentAppAttribution.A05)));
                    String str6 = contentAppAttribution.A0A;
                    if (str6 != null) {
                        builder.add((Object) new BasicNameValuePair("attribution_app_metadata", str6));
                    }
                }
                z = mediaResource.A1C;
                String str7 = ConstantsKt.CAMERA_ID_FRONT;
                if (z) {
                    str7 = ConstantsKt.CAMERA_ID_BACK;
                }
                builder.add((Object) new BasicNameValuePair("render_as_sticker", str7));
                if (!mediaResource.A1B) {
                    str5 = ConstantsKt.CAMERA_ID_FRONT;
                }
                builder.add((Object) new BasicNameValuePair("is_voicemail", str5));
                builder.add((Object) new BasicNameValuePair("call_id", mediaResource.A0m));
                str3 = mediaResource.A13;
                if (str3 != null) {
                    builder.add((Object) new BasicNameValuePair("product_attribution", str3));
                }
                C864640t c864640t = new C864640t();
                ECF.A1P(c864640t, AbstractC10760Rg.A0V("media-", 0));
                switch (c5vo.ordinal()) {
                    case 0:
                    case 8:
                    case 10:
                        if (!mediaResource.A03()) {
                            str4 = "me/message_images";
                            break;
                        } else {
                            str4 = "me/message_animated_images";
                            break;
                        }
                    case 1:
                    case 9:
                        str4 = "messagevideoattachment";
                        break;
                    case 2:
                        str4 = "me/message_audios";
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    default:
                        throw AnonymousClass001.A0q(AbstractC44809L6o.A00(282));
                    case 4:
                        str4 = "me/message_files";
                        break;
                }
                c864640t.A0F = str4;
                c864640t.A0J = builder.build();
                c864640t.A06 = C0RG.A01;
                c864640t.A0I = arrayListA0t;
                return c864640t.A01();
            }
            Uri uri2 = mediaResource.A0F;
            if (uri2 == null || !Objects.equal(uri2.getScheme(), "file")) {
                C18N.A0I(this.A01).DBI("SendMessageParameterHelper_missing_video_thumbnail", "No thumbnail was set for video");
            } else {
                File fileA0G = AnonymousClass001.A0G(uri2.getPath());
                arrayListA0t.add(new C864240o(new C46048Lob(fileA0G, "image/jpeg", fileA0G.getName()), AbstractC50862Ofx.A00(305)));
            }
            str = "video_type";
            str2 = AbstractC30402ELl.A00(mediaResource).apiStringValue;
        }
        basicNameValuePair = new BasicNameValuePair(str, str2);
        builder.add((Object) basicNameValuePair);
        if (GPI.A00(mediaResource)) {
        }
        builder.add((Object) new BasicNameValuePair(AbstractC44809L6o.A00(53), C0FA.A0D(c32667FUs.A01).toString()));
        contentAppAttribution = mediaResource.A0J;
        if (contentAppAttribution != null) {
        }
        z = mediaResource.A1C;
        String str72 = ConstantsKt.CAMERA_ID_FRONT;
        if (z) {
        }
        builder.add((Object) new BasicNameValuePair("render_as_sticker", str72));
        if (!mediaResource.A1B) {
        }
        builder.add((Object) new BasicNameValuePair("is_voicemail", str5));
        builder.add((Object) new BasicNameValuePair("call_id", mediaResource.A0m));
        str3 = mediaResource.A13;
        if (str3 != null) {
        }
        C864640t c864640t2 = new C864640t();
        ECF.A1P(c864640t2, AbstractC10760Rg.A0V("media-", 0));
        switch (c5vo.ordinal()) {
        }
        c864640t2.A0F = str4;
        c864640t2.A0J = builder.build();
        c864640t2.A06 = C0RG.A01;
        c864640t2.A0I = arrayListA0t;
        return c864640t2.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        return abstractC38141kxA01.A0c() ? abstractC38141kxA01.A0L() : AbstractC93754aD.A0r(abstractC38141kxA01, "id");
    }
}
