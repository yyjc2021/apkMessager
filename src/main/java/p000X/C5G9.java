package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Charsets;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5G9 */
/* loaded from: classes4.dex */
public final class C5G9 implements InterfaceC76233en {
    public static final Set A0L;
    public static final Set A0M;
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A04;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0H;
    public final C0M4 A0J;
    public final C0M4 A0A = new C271918d(67575);
    public final C0M4 A03 = new C271818c(49187);
    public final C105114wV A0E = (C105114wV) C272118f.A01(49466);
    public final C0M4 A0K = new C271818c(66898);
    public final C0M4 A0I = new C271818c(98421);
    public final C0M4 A0F = new C271818c(66262);
    public final C0M4 A09 = new C271818c(16494);
    public final C0M4 A05 = new C271818c(49658);
    public final C0M4 A0G = new C271818c(82986);

    static {
        C5GA c5ga = C5GA.A1F;
        C5GA c5ga2 = C5GA.A1G;
        C5GA c5ga3 = C5GA.A1H;
        A0L = Collections.unmodifiableSet(new HashSet(Arrays.asList(c5ga, c5ga2, c5ga3, C5GA.A0W, C5GA.A26)));
        A0M = Collections.unmodifiableSet(new HashSet(Arrays.asList(c5ga, c5ga2, c5ga3)));
    }

    public C5G9() {
        this.A08 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 98761);
        this.A07 = new C271818c(99132);
        this.A02 = new C271818c(98390);
        this.A0H = new C271818c(100542);
        this.A06 = new C271818c(49662);
        this.A0J = new C271918d(16420);
        this.A04 = new C271818c(67348);
        this.A01 = new C271818c(131140);
        this.A0B = new C271818c(67805);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A0C = new C27801Bb(contextA00, 65901);
        this.A0D = new C271818c(68950);
    }

    private AbstractC38141kx A00(byte[] bArr) throws AbstractC79203mA {
        try {
            AbstractC38141kx abstractC38141kxA0F = ((C47P) this.A0I.get()).A0F(new String(bArr, Charsets.UTF_8.name()));
            if (C18960nH.A01.BYv(2)) {
                abstractC38141kxA0F.toString();
            }
            return abstractC38141kxA0F;
        } catch (UnsupportedEncodingException unused) {
            throw AnonymousClass001.A0T(AnonymousClass000.A00(107));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0461 A[Catch: IOException -> 0x04f4, TryCatch #2 {IOException -> 0x04f4, blocks: (B:205:0x0002, B:207:0x0012, B:209:0x001a, B:211:0x0022, B:213:0x002a, B:215:0x0032, B:217:0x0048, B:219:0x006b, B:221:0x0071, B:223:0x0087, B:224:0x008f, B:230:0x00b7, B:232:0x00c1, B:233:0x00c5, B:236:0x00d4, B:237:0x0103, B:239:0x0109, B:241:0x011d, B:243:0x0126, B:246:0x012e, B:248:0x0132, B:296:0x0238, B:308:0x0256, B:310:0x025f, B:312:0x0265, B:314:0x026b, B:317:0x0277, B:318:0x0286, B:320:0x028c, B:322:0x02a2, B:324:0x02e3, B:326:0x02f4, B:327:0x02f6, B:328:0x0324, B:330:0x032f, B:332:0x033c, B:333:0x0342, B:335:0x0349, B:336:0x0385, B:338:0x038e, B:340:0x039f, B:342:0x03a5, B:344:0x03ab, B:345:0x03ad, B:347:0x03b9, B:348:0x03bd, B:350:0x03c4, B:351:0x03ea, B:353:0x03f1, B:354:0x0400, B:357:0x0416, B:358:0x041c, B:355:0x040c, B:363:0x042a, B:365:0x0461, B:366:0x0464, B:356:0x0411, B:359:0x041d, B:299:0x0240, B:251:0x014b, B:253:0x0151, B:255:0x015a, B:257:0x0160, B:259:0x0166, B:260:0x0177, B:262:0x017d, B:264:0x0183, B:272:0x0193, B:274:0x01a7, B:276:0x01b0, B:283:0x01ce, B:285:0x01d7, B:287:0x01e1, B:289:0x01ed, B:291:0x01f3, B:282:0x01c8, B:292:0x0225, B:225:0x009e, B:227:0x00ad, B:368:0x04ba, B:372:0x04cd, B:376:0x04d9, B:378:0x04e1), top: B:389:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(FbUserSession fbUserSession, C5G9 c5g9, Long l, Object obj, byte[] bArr, long j) {
        ThreadKey threadKeyA0A;
        String strA0J;
        boolean zA0L;
        String strA0q;
        boolean z;
        PaymentTransactionData paymentTransactionData;
        AbstractC38141kx abstractC38141kx;
        String strA0q2;
        ImmutableList immutableListBuild;
        boolean z2;
        Uri uriA04;
        Uri uriA042;
        try {
            if ("/t_tn".equals(obj) || "/t_typ_att".equals(obj) || "/t_thread_typing".equals(obj) || "195".equals(obj)) {
                A06(c5g9, fbUserSession, bArr);
                return;
            }
            if (!"/orca_message_notifications".equals(obj)) {
                if ("/t_rtc_multi".equals(obj)) {
                    A05(c5g9, fbUserSession, l, bArr, j);
                    return;
                } else if ("/mercury".equals(obj)) {
                    A03(fbUserSession, c5g9, bArr);
                    return;
                } else {
                    if ("/t_trace".equals(obj)) {
                        C18N.A14(c5g9.A0J).execute(new RunnableC36083HDz(fbUserSession, c5g9, bArr));
                        return;
                    }
                    return;
                }
            }
            AbstractC38141kx abstractC38141kxA00 = c5g9.A00(bArr);
            if ("message".equals(AbstractC93744aC.A0q(abstractC38141kxA00, "type", null))) {
                C0M4 c0m4 = c5g9.A08;
                C126255wq c126255wq = (C126255wq) c0m4.get();
                C24750yX.A0G(fbUserSession, 1);
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA00, "sender_fbid", null);
                CommerceData commerceDataA03 = null;
                if (C24750yX.areEqual(strA0q3, ConstantsKt.CAMERA_ID_FRONT)) {
                    c5g9.A08(EnumC110885Ia.A0D);
                    return;
                }
                long jA03 = C0FA.A03(abstractC38141kxA00.A0G(AbstractC56223RyW.A00(39)), -1L);
                if (jA03 > 0) {
                    threadKeyA0A = c126255wq.A04.A02(jA03);
                } else {
                    long jA032 = C0FA.A03(abstractC38141kxA00.A0G("thread_fbid"), -1L);
                    threadKeyA0A = jA032 > 0 ? ThreadKey.A0A(jA032) : null;
                }
                String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA00, "body", null);
                String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA00, "mid", null);
                if (strA0q5 != null && C24750yX.A0W("m_", 1, strA0q5)) {
                    strA0q5 = AbstractC93734aB.A18(strA0q5, 2);
                }
                String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA00, "offline_threading_id", null);
                if (Platform.stringIsNullOrEmpty(strA0q6)) {
                    strA0q6 = null;
                }
                String strA0J2 = C0FA.A0J(abstractC38141kxA00.A0H(AbstractC22351AkC.A00(86)), null);
                C79113lz c79113lz = new C79113lz();
                c79113lz.A0A = C18N.A0a(strA0q3);
                c79113lz.A0E = strA0J2;
                c79113lz.A0D = AbstractC10760Rg.A0Z(strA0q3, "@facebook.com");
                ParticipantInfo participantInfoA00 = c79113lz.A00();
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA00.A0G("api_tags");
                int i = 0;
                while (true) {
                    if (i >= abstractC38141kxA0G.A08()) {
                        strA0J = null;
                        break;
                    }
                    strA0J = C0FA.A0J(abstractC38141kxA0G.A0E(i), null);
                    AnonymousClass066.A00(strA0J);
                    if (!strA0J.equals("messenger")) {
                        if (strA0J.startsWith("source:")) {
                            strA0J = strA0J.substring(7);
                        } else {
                            continue;
                            i++;
                        }
                    }
                    if (strA0J != null) {
                        break;
                    } else {
                        i++;
                    }
                }
                long jA033 = C0FA.A03(abstractC38141kxA00.A0G("timestamp"), 0L);
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA00.A0G(AbstractC76793hO.A00(510));
                if (abstractC38141kxA0G2 != null) {
                    zA0L = C0FA.A0L(abstractC38141kxA0G2, false);
                    if (zA0L) {
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA00.A0G("share_map");
                        strA0q = (abstractC38141kxA0G3 == null || !abstractC38141kxA0G3.A0Y() || abstractC38141kxA0G3.A08() == 0) ? null : AbstractC93744aC.A0q((AbstractC38141kx) C18N.A0o(abstractC38141kxA0G3.iterator()), "sticker_id", null);
                        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA00.A0G("share_map");
                        if (abstractC38141kxA0G4 == null || !abstractC38141kxA0G4.A0Y()) {
                            paymentTransactionData = null;
                            if (!z) {
                                if (abstractC38141kxA0G4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) C18N.A0o(abstractC38141kxA0G4.iterator());
                                boolean z3 = false;
                                boolean zA1P = AnonymousClass001.A1P(abstractC38141kx2.A0Y() ? 1 : 0, 1);
                                if (abstractC38141kx2.A0d("fb_object_type") && C24750yX.areEqual(abstractC38141kx2.A0G("fb_object_type").A0L(), "p2p_payment_info_map")) {
                                    z3 = true;
                                }
                                if (zA1P && z3 && abstractC38141kx2.A0d("fb_object_contents")) {
                                    AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx2.A0G("fb_object_contents");
                                    if (abstractC38141kxA0G5.A08() != 0 && (abstractC38141kx = (AbstractC38141kx) abstractC38141kxA0G5.iterator().next()) != null && abstractC38141kx.A0Y()) {
                                        paymentTransactionData = new PaymentTransactionData(AbstractC93744aC.A0q(abstractC38141kx, "id", null), AbstractC93744aC.A0q(abstractC38141kx, "currency", null), AbstractC93744aC.A02(abstractC38141kx, "amount", 0), C0FA.A03(abstractC38141kx.A0G("from"), 0L), C0FA.A03(abstractC38141kx.A0G("to"), 0L));
                                    }
                                }
                            }
                            commerceDataA03 = c126255wq.A03.A03(abstractC38141kxA00.A0G("share_map"));
                        } else {
                            z = abstractC38141kxA0G4.A08() == 0;
                            paymentTransactionData = null;
                            if (!z) {
                            }
                            commerceDataA03 = c126255wq.A03.A03(abstractC38141kxA00.A0G("share_map"));
                        }
                    }
                    if ((strA0q4 == null && strA0q4.length() != 0) || strA0q == null || (strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA00, "admin_snippet", null)) == null) {
                        strA0q2 = strA0q4;
                    }
                    if (abstractC38141kxA0G2 == null) {
                        immutableListBuild = null;
                        z2 = false;
                    } else {
                        if (zA0L && strA0q == null && paymentTransactionData == null && commerceDataA03 == null) {
                            if (abstractC38141kxA00.A0d("attachment_map")) {
                                AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA00.A0G("attachment_map");
                                if (abstractC38141kxA0G6 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (abstractC38141kxA0G6.A0Y() && abstractC38141kxA00.A0G("attachment_map").A08() != 0 && strA0q5 != null) {
                                    abstractC38141kxA00.A0G("attachment_map");
                                    AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA00.A0G("attachment_map");
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    Iterator itA0P = abstractC38141kxA0G7.A0P();
                                    while (itA0P.hasNext()) {
                                        AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kxA0G7.A0G(AnonymousClass001.A0h(itA0P));
                                        C06D.A02(abstractC38141kxA0G8);
                                        String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "id", null);
                                        if (strA0q7 == null) {
                                            throw AnonymousClass001.A0P("The JSON node is not textual or numeric");
                                        }
                                        String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "fbid", null);
                                        C0FA.A02(abstractC38141kxA0G8.A0G("type"), 0);
                                        C54982cl c54982cl = new C54982cl(strA0q7, strA0q5);
                                        c54982cl.A0G = strA0q8;
                                        c54982cl.A0K = AbstractC93744aC.A0q(abstractC38141kxA0G8, "mime_type", null);
                                        c54982cl.A0H = AbstractC93744aC.A0q(abstractC38141kxA0G8, "filename", null);
                                        c54982cl.A00 = AbstractC93744aC.A02(abstractC38141kxA0G8, "file_size", 0);
                                        if (abstractC38141kxA0G8.A0e("image_data")) {
                                            AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kxA0G8.A0G("image_data");
                                            int iA02 = AbstractC93744aC.A02(abstractC38141kxA0G9, "image_type", 0);
                                            C2d9 c2d9 = C2d9.QUICKCAM;
                                            if (iA02 != c2d9.intValue) {
                                                c2d9 = C2d9.NONQUICKCAM;
                                            }
                                            c54982cl.A07 = new ImageData(null, null, c2d9, AbstractC93744aC.A0q(abstractC38141kxA0G9, "mini_preview", null), AbstractC93744aC.A0q(abstractC38141kxA0G9, "blurred_image_uri", null), AbstractC93744aC.A02(abstractC38141kxA0G9, Property.ICON_TEXT_FIT_WIDTH, 0), AbstractC93744aC.A02(abstractC38141kxA0G9, Property.ICON_TEXT_FIT_HEIGHT, 0), AbstractC93744aC.A1T(abstractC38141kxA0G9, "render_as_sticker", false));
                                        }
                                        Uri uriA043 = null;
                                        if (abstractC38141kxA0G8.A0e("audio_data")) {
                                            AbstractC38141kx abstractC38141kxA0G10 = abstractC38141kxA0G8.A0G("audio_data");
                                            if (abstractC38141kxA0G10.A0e("audio_uri")) {
                                                uriA042 = null;
                                                try {
                                                    uriA042 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kxA0G10, "audio_uri", null));
                                                } catch (SecurityException | UnsupportedOperationException unused) {
                                                }
                                            } else {
                                                uriA042 = null;
                                            }
                                            c54982cl.A05 = new AudioData(uriA042, AbstractC1520579m.A01(AbstractC93744aC.A0q(abstractC38141kxA0G10, "waveform_data", null)), null, AbstractC93744aC.A0q(abstractC38141kxA0G10, "call_id", null), null, null, null, null, null, AbstractC93744aC.A02(abstractC38141kxA0G10, "durationsS", 0), AbstractC93744aC.A02(abstractC38141kxA0G10, "durationMs", 0), AbstractC93744aC.A1T(abstractC38141kxA0G10, "is_voicemail", false));
                                        }
                                        if (abstractC38141kxA0G8.A0e("video_data")) {
                                            AbstractC38141kx abstractC38141kxA0G11 = abstractC38141kxA0G8.A0G("video_data");
                                            int iA022 = AbstractC93744aC.A02(abstractC38141kxA0G11, "video_type", 0);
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
                                            String strA00 = ECE.A00(78);
                                            if (abstractC38141kxA0G11.A0e(strA00)) {
                                                try {
                                                    uriA043 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kxA0G11, strA00, null));
                                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                                    uriA043 = null;
                                                }
                                            }
                                            int iA023 = AbstractC93744aC.A02(abstractC38141kxA0G11, Property.ICON_TEXT_FIT_WIDTH, 0);
                                            int iA024 = AbstractC93744aC.A02(abstractC38141kxA0G11, Property.ICON_TEXT_FIT_HEIGHT, 0);
                                            int iA025 = AbstractC93744aC.A02(abstractC38141kxA0G11, "rotation", 0);
                                            int iA026 = AbstractC93744aC.A02(abstractC38141kxA0G11, "length", 0);
                                            int iA027 = AbstractC93744aC.A02(abstractC38141kxA0G11, "loop_count", 0);
                                            try {
                                                uriA04 = C0C4.A04(AbstractC93744aC.A0q(abstractC38141kxA0G11, "url", null));
                                            } catch (SecurityException | UnsupportedOperationException unused3) {
                                                uriA04 = null;
                                            }
                                            VideoData videoData = new VideoData(uriA04, uriA043, enumC55022cq, null, iA023, iA024, iA025, iA026, iA027);
                                            videoData.A0E = null;
                                            c54982cl.A08 = videoData;
                                        }
                                        builder.add((Object) new Attachment(c54982cl));
                                    }
                                    immutableListBuild = builder.build();
                                }
                            }
                            C18960nH.A02(C126255wq.class, "Did not receive an attachment_map");
                            immutableListBuild = null;
                            z2 = false;
                        } else {
                            immutableListBuild = null;
                        }
                        z2 = true;
                    }
                    C5QF c5qf = new C5QF();
                    c5qf.A0D(strA0q5);
                    c5qf.A0V = threadKeyA0A;
                    c5qf.A1q = strA0q6;
                    C5QF.A00(c5qf, strA0q2);
                    c5qf.A1w = strA0q;
                    c5qf.A05 = jA033;
                    c5qf.A0L = participantInfoA00;
                    c5qf.A2C = !z2;
                    c5qf.A1v = strA0J;
                    c5qf.A03(C5QH.MQTT);
                    c5qf.A0P = paymentTransactionData;
                    c5qf.A06(Publicity.A01);
                    c5qf.A07 = commerceDataA03;
                    if (immutableListBuild != null) {
                        c5qf.A0F(immutableListBuild);
                    }
                    Message messageA0g = AbstractC93734aB.A0g(c5qf);
                    ((C182348i4) AbstractC93754aD.A0m(c126255wq.A00, fbUserSession, 65537)).A01(messageA0g, EnumC182358i5.PUSH_MQTT_MESSAGE);
                    ((C56H) c5g9.A07.get()).A00(fbUserSession, messageA0g);
                    C90254Jb c90254Jb = (C90254Jb) C1C7.A04(fbUserSession, 98374);
                    PushProperty pushProperty = new PushProperty(EnumC110885Ia.A0D);
                    c0m4.get();
                    ((C126235wo) c5g9.A02.get()).A02(fbUserSession, c90254Jb.A04(messageA0g, new ServerMessageAlertFlags(false, false, false, ConstantsKt.CAMERA_ID_BACK.equals(AbstractC93744aC.A0q(abstractC38141kxA00, "z", null))), pushProperty), null);
                }
                zA0L = false;
                paymentTransactionData = null;
                strA0q = null;
                if (strA0q4 == null) {
                }
                if (abstractC38141kxA0G2 == null) {
                }
                C5QF c5qf2 = new C5QF();
                c5qf2.A0D(strA0q5);
                c5qf2.A0V = threadKeyA0A;
                c5qf2.A1q = strA0q6;
                C5QF.A00(c5qf2, strA0q2);
                c5qf2.A1w = strA0q;
                c5qf2.A05 = jA033;
                c5qf2.A0L = participantInfoA00;
                c5qf2.A2C = !z2;
                c5qf2.A1v = strA0J;
                c5qf2.A03(C5QH.MQTT);
                c5qf2.A0P = paymentTransactionData;
                c5qf2.A06(Publicity.A01);
                c5qf2.A07 = commerceDataA03;
                if (immutableListBuild != null) {
                }
                Message messageA0g2 = AbstractC93734aB.A0g(c5qf2);
                ((C182348i4) AbstractC93754aD.A0m(c126255wq.A00, fbUserSession, 65537)).A01(messageA0g2, EnumC182358i5.PUSH_MQTT_MESSAGE);
                ((C56H) c5g9.A07.get()).A00(fbUserSession, messageA0g2);
                C90254Jb c90254Jb2 = (C90254Jb) C1C7.A04(fbUserSession, 98374);
                PushProperty pushProperty2 = new PushProperty(EnumC110885Ia.A0D);
                c0m4.get();
                ((C126235wo) c5g9.A02.get()).A02(fbUserSession, c90254Jb2.A04(messageA0g2, new ServerMessageAlertFlags(false, false, false, ConstantsKt.CAMERA_ID_BACK.equals(AbstractC93744aC.A0q(abstractC38141kxA00, "z", null))), pushProperty2), null);
            }
        } catch (IOException unused4) {
        }
    }

    public static void A02(FbUserSession fbUserSession, C5G9 c5g9, Long l, String str, byte[] bArr, long j, long j2) {
        if (!((C4BJ) c5g9.A0F.get()).BYw()) {
            if (l != null) {
                ((C5v7) c5g9.A0A.get()).A09(C0RG.A05, l.longValue());
            }
            C18960nH.A0O("MessagingMqttPushHandler", "Not logged in: throwing out Mqtt message. %s ", str);
            ((C101084nm) c5g9.A03.get()).A0E("Not logged in: throwing out Mqtt message.");
            ((AbstractC22375Akb) c5g9.A0B.get()).A03("Not logged in");
            return;
        }
        try {
            if ("/t_ps".equals(str)) {
                A07(c5g9, bArr);
            } else if ("/t_ms".equals(str)) {
                A04(fbUserSession, c5g9, bArr, j);
            } else {
                A01(fbUserSession, c5g9, l, str, bArr, j2);
            }
        } catch (IOException unused) {
        }
    }

    public static void A03(FbUserSession fbUserSession, C5G9 c5g9, byte[] bArr) {
        AbstractC38141kx abstractC38141kxA0G;
        C5QF c5qfA01;
        Message message;
        String strA03;
        try {
            AbstractC38141kx abstractC38141kxA0G2 = c5g9.A00(bArr).A0G("actions");
            if (abstractC38141kxA0G2 == null || abstractC38141kxA0G2.A0U()) {
                c5g9.A08(EnumC110885Ia.A0D);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < abstractC38141kxA0G2.A08(); i++) {
                AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0G2.A0E(i);
                Preconditions.checkNotNull(abstractC38141kxA0E);
                c5g9.A08.get();
                C24750yX.A0G(abstractC38141kxA0E, 0);
                C24750yX.A0G(fbUserSession, 1);
                String strA0J = C0FA.A0J(abstractC38141kxA0E.A0G("log_message_type"), null);
                ImmutableMap immutableMap = C126255wq.A0A;
                if (immutableMap.containsKey(strA0J)) {
                    C2A9 c2a9 = (C2A9) immutableMap.get(strA0J);
                    if (c2a9 != null && (strA03 = C126255wq.A03(C0FA.A0J(abstractC38141kxA0E.A0G("author"), null))) != null) {
                        String strA0J2 = C0FA.A0J(abstractC38141kxA0E.A0G("message_id"), null);
                        if (strA0J2 != null && strA0J2.startsWith("m_")) {
                            strA0J2 = strA0J2.substring(2);
                            C24750yX.A0C(strA0J2);
                        }
                        String strA0J3 = C0FA.A0J(abstractC38141kxA0E.A0G("log_message_body"), null);
                        if (strA0J2 != null && strA0J2.length() != 0 && strA0J3 != null && strA0J3.length() != 0) {
                            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, strA03);
                            C79113lz c79113lz = new C79113lz();
                            c79113lz.A0A = userKey;
                            c79113lz.A0E = null;
                            ParticipantInfo participantInfoA00 = c79113lz.A00();
                            long jA03 = C0FA.A03(abstractC38141kxA0E.A0G("timestamp"), 0L);
                            C5QF c5qf = new C5QF();
                            c5qf.A05(c2a9);
                            c5qf.A0L = participantInfoA00;
                            c5qf.A0A(new SecretString(strA0J3));
                            c5qf.A05 = jA03;
                            c5qf.A0D(strA0J2);
                            message = new Message(c5qf);
                            arrayList.add(message);
                        }
                    }
                } else {
                    if ("log:phone-call".equals(strA0J)) {
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0E.A0G("log_message_data");
                        if (abstractC38141kxA0G3 != null && abstractC38141kxA0G3.A0Y()) {
                            boolean zA0L = C0FA.A0L(abstractC38141kxA0G3.A0G("answered"), false);
                            String strA032 = C126255wq.A03(C0FA.A0J(abstractC38141kxA0G3.A0G("caller"), null));
                            if (strA032 != null) {
                                C2A9 c2a92 = !Boolean.TRUE.equals(Boolean.valueOf(zA0L)) ? C2A9.A0D : strA032.equals(((FbUserSessionImpl) fbUserSession).A00) ? C2A9.A0I : C2A9.A0C;
                                c5qfA01 = C126255wq.A01(abstractC38141kxA0E);
                                if (c5qfA01 != null) {
                                    c5qfA01.A05(c2a92);
                                    message = new Message(c5qfA01);
                                }
                            }
                        }
                    } else if ("log:orion".equals(strA0J) && (abstractC38141kxA0G = abstractC38141kxA0E.A0G("log_message_data")) != null && abstractC38141kxA0G.A0Y()) {
                        c5qfA01 = C126255wq.A01(abstractC38141kxA0E);
                        EnumC32572FPw enumC32572FPwA00 = EnumC32572FPw.A00(C0FA.A02(abstractC38141kxA0G.A0G("message_type"), 0));
                        if (c5qfA01 != null) {
                            c5qfA01.A05(AbstractC33153Fkq.A00(enumC32572FPwA00));
                            c5qfA01.A0P = new PaymentTransactionData(C0FA.A0J(abstractC38141kxA0G.A0G("transfer_id"), null), C0FA.A0J(abstractC38141kxA0G.A0G("currency"), null), C0FA.A02(abstractC38141kxA0G.A0G("amount"), 0), C0FA.A03(abstractC38141kxA0G.A0G("senderId"), 0L), C0FA.A03(abstractC38141kxA0G.A0G("receiverId"), 0L));
                            message = new Message(c5qfA01);
                        }
                    }
                    arrayList.add(message);
                }
            }
            C182348i4 c182348i4 = (C182348i4) C1C7.A04(fbUserSession, 65537);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Message message2 = (Message) arrayList.get(i2);
                if (message2 == null) {
                    c5g9.A08(EnumC110885Ia.A0D);
                } else {
                    c182348i4.A01(message2, EnumC182358i5.MERCURY_ACTION_DELIVERY);
                    ((C126235wo) c5g9.A02.get()).A02(fbUserSession, ((C90254Jb) C1C7.A04(fbUserSession, 98374)).A04(message2, ServerMessageAlertFlags.A06, new PushProperty(EnumC110885Ia.A0D)), null);
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x025f, code lost:
    
        r4 = ((p000X.InterfaceC17960lN) r0.A04.get()).now() - r11;
        r15 = (p000X.GC5) r0.A05.get();
        r12 = r18.size();
        r11 = new p000X.C2R7("deltas_receive_latency");
        r11.A0D("latency_ms", r4);
        r11.A0C("batch_size", r12);
        r15.A00.A00(r11, r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.facebook.mobileconfig.factory.MobileConfigUnsafeContext] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.473] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.473, com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.GCI] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(FbUserSession fbUserSession, C5G9 c5g9, byte[] bArr, long j) {
        ?? r3;
        C7RL c7rl;
        int i = 0;
        try {
            C0M4 c0m4 = c5g9.A06;
            C5R8 c5r8 = (C5R8) c0m4.get();
            int length = bArr.length;
            synchronized (c5r8) {
                try {
                    if (!TextUtils.isEmpty(c5r8.A02)) {
                        c5r8.A01 += length;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C5R8 c5r82 = (C5R8) c0m4.get();
            synchronized (c5r82) {
                try {
                    r3 = (MobileConfigUnsafeContext) C1CO.A08();
                    if (r3.Ac4(36316345080163374L)) {
                        c5r82.A06 = false;
                    }
                } finally {
                }
            }
            ((C101084nm) c5g9.A03.get()).A0E("onMessage");
            C34656Gd9 c34656Gd9 = (C34656Gd9) c5g9.A0H.get();
            synchronized (c34656Gd9) {
                try {
                    if (((Boolean) AbstractC272018e.A05(98331)).booleanValue()) {
                        boolean z = false;
                        try {
                            r3 = fbUserSession;
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                            C5GC c5gcA00 = C5GC.A00(new C59112li(new C58972lH(byteArrayInputStream), -1L, -1L));
                            int iAvailable = length - byteArrayInputStream.available();
                            i = iAvailable;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            z = true;
                            C35846H4k c35846H4kA00 = C35846H4k.A00(C5R5.A00(bArr, iAvailable));
                            String str = c5gcA00.traceInfo;
                            FbTraceNode fbTraceNodeA02 = FbTraceNode.A03;
                            if (str != null) {
                                fbTraceNodeA02 = c34656Gd9.A02.A02(str);
                                FhW.A00(fbTraceNodeA02).put("op", "received_sync_push");
                            }
                            List list = c35846H4kA00.deltas;
                            if (list == null || list.size() <= 0) {
                                String str2 = c35846H4kA00.errorCode;
                                if (str2 != null) {
                                    C18960nH.A0O(C34656Gd9.__redex_internal_original_name, "Got error code in a Sync payload: %s. queueEntityId=%s", str2, c35846H4kA00.queueEntityId);
                                    C0M4 c0m42 = c34656Gd9.A06;
                                    ((C101084nm) c0m42.get()).A0E(AbstractC10760Rg.A0Z("payload-error-", c35846H4kA00.errorCode));
                                    MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) c34656Gd9.A07.get();
                                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "sync_process_failed_with_no_delta");
                                    MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "sync_delta_count", -1);
                                    C34157G9u c34157G9u = c34656Gd9.A0F;
                                    FLP flp = FLP.MESSAGES_QUEUE_TYPE;
                                    c34157G9u.A00.A04(AbstractC71243Pk.A01, StringFormatUtil.formatStrLocaleSafe("Sync payload error code on %s queue: %s", flp.apiString, c35846H4kA00.errorCode));
                                    try {
                                        String str3 = c35846H4kA00.errorCode;
                                        if ("ERROR_QUEUE_TEMPORARY_NOT_AVAILABLE".equals(str3)) {
                                            c34656Gd9.A0H.A01(GDR.A00(flp, Long.toString(c34656Gd9.A0D.A01(c35846H4kA00).longValue())));
                                            ((C101084nm) c0m42.get()).A0E("queue-unavailable");
                                            C0M4 c0m43 = c34656Gd9.A0C;
                                            ((C5R8) c0m43.get()).A01(60, 121);
                                            ((C5R8) c0m43.get()).A01(60, 85);
                                        } else {
                                            Bundle bundleA00 = c34656Gd9.A0D.A00(r3, new FullRefreshReason(FLA.ERROR_CODE_FROM_SERVER, str3));
                                            N2G n2g = (N2G) C1C7.A04(r3, 131905);
                                            C1ER c1erA01 = C1EO.A01(bundleA00, r3, CallerContext.A06(c34656Gd9.getClass()), (BlueServiceOperationFactory) c34656Gd9.A03.get(), C18M.A00(188), 1, 806029023);
                                            c1erA01.A0A = true;
                                            n2g.A01(c1erA01);
                                        }
                                    } catch (C7Mn e) {
                                        C18960nH.A0I(C34656Gd9.__redex_internal_original_name, "handlePayloadWithError", e);
                                        ((C101084nm) c0m42.get()).A0D(e, "bad-sync-context");
                                        ((C0NH) c34656Gd9.A0G.A01.get()).softReport("sync_delta_handling", e);
                                    }
                                } else {
                                    MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = (MessagingStateChangePerformanceLogger) c34656Gd9.A07.get();
                                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger2, "sync_process_success_with_no_delta");
                                    MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger2, "sync_delta_count", 0);
                                    ((C5R8) c34656Gd9.A0C.get()).A00();
                                }
                            } else {
                                C5R8 c5r83 = (C5R8) c34656Gd9.A0C.get();
                                int size = c35846H4kA00.deltas.size();
                                synchronized (c5r83) {
                                    if (!TextUtils.isEmpty(c5r83.A02)) {
                                        c5r83.A00 += size;
                                    }
                                }
                                try {
                                    InterfaceC90984Mo interfaceC90984Mo = InterfaceC90984Mo.A01;
                                    try {
                                        G7E fEe = c34656Gd9.A00;
                                        if (fEe == null) {
                                            fEe = new FEe();
                                            c34656Gd9.A00 = fEe;
                                        }
                                        Long l = c35846H4kA00.firstDeltaSeqId;
                                        long jLongValue = l.longValue();
                                        long jLongValue2 = c35846H4kA00.lastIssuedSeqId.longValue();
                                        C34157G9u c34157G9u2 = c34656Gd9.A0F;
                                        FLP flp2 = FLP.MESSAGES_QUEUE_TYPE;
                                        List list2 = c35846H4kA00.deltas;
                                        QWD qwd = QWD.A01;
                                        c34157G9u2.A00(fEe, flp2, l, list2);
                                        GAY gay = (GAY) c34656Gd9.A08.get();
                                        int iA03 = AbstractC93744aC.A03(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
                                        MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) gay.A02.A00.get(), "delta_received");
                                        C0M4 c0m44 = gay.A03.A00;
                                        ((QuickPerformanceLogger) c0m44.get()).markerStart(5505144, iA03);
                                        ((QuickPerformanceLogger) c0m44.get()).markerTag(5505144, iA03, AbstractC10760Rg.A0Z("RECEIVED_", ((C1GO) gay.A00.A00.get()).A0I() ? "BG" : "FG"));
                                        MessagingStateChangePerformanceLogger.A06((MessagingStateChangePerformanceLogger) ((C96694fu) gay.A01.A00.get()).A00.A00.get(), "ensure_sync_delta_count", (jLongValue2 - jLongValue) + 1);
                                        C0M4 c0m45 = c34656Gd9.A06;
                                        ((C101084nm) c0m45.get()).A07(jLongValue, jLongValue2, "startDeltaProcessing");
                                        synchronized (((C44991yK) c34656Gd9.A09.get())) {
                                        }
                                        try {
                                            ImmutableList immutableListA00 = GGP.A00(fbTraceNodeA02, c34656Gd9.A0E, c35846H4kA00.deltas, jLongValue);
                                            C35726Gzu c35726Gzu = (C35726Gzu) C1C7.A04(r3, 100370);
                                            IdentityHashMap identityHashMap = new IdentityHashMap();
                                            C4GG it = immutableListA00.iterator();
                                            while (it.hasNext()) {
                                                C34199GCc c34199GCc = (C34199GCc) it.next();
                                                identityHashMap.put(c34199GCc, c35726Gzu.Aqx((C32394FEw) c34199GCc.A02));
                                            }
                                            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) identityHashMap);
                                            ((FTG) C1C7.A04(r3, 100290)).A00.set(j);
                                            C35726Gzu c35726Gzu2 = (C35726Gzu) C1C7.A04(r3, 100370);
                                            C4GG it2 = immutableMapCopyOf.keySet().iterator();
                                            while (it2.hasNext()) {
                                                C34199GCc c34199GCc2 = (C34199GCc) it2.next();
                                                c35726Gzu2.Aqx((C32394FEw) c34199GCc2.A02).A0d(c34199GCc2);
                                            }
                                            C4GG it3 = immutableMapCopyOf.entrySet().iterator();
                                            while (it3.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it3.next();
                                                long jA0Y = ((AbstractC35722Gzq) entry.getValue()).A0Y((C34199GCc) entry.getKey());
                                                if (jA0Y != -1) {
                                                    c34656Gd9.A0I.A00(jA0Y);
                                                }
                                            }
                                            C4GG it4 = immutableMapCopyOf.entrySet().iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    Map.Entry entry2 = (Map.Entry) it4.next();
                                                    long jA0Y2 = ((AbstractC35722Gzq) entry2.getValue()).A0Y((C34199GCc) entry2.getKey());
                                                    if (jA0Y2 != -1) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            C18960nH.A0Q(C34656Gd9.__redex_internal_original_name, e2, "exception when processing batch");
                                            ((C101084nm) c0m45.get()).A0D(e2, "get-processable-deltas-error");
                                        }
                                        try {
                                            C96544ff c96544ff = c34656Gd9.A0D.A00;
                                            Bundle bundle = new Bundle();
                                            bundle.putSerializable("syncPayload", c35846H4kA00);
                                            bundle.putParcelable("fbTraceNode", fbTraceNodeA02);
                                            bundle.putLong("paramsId", c96544ff.A00.incrementAndGet());
                                            AtomicInteger atomicInteger = c34656Gd9.A0K;
                                            atomicInteger.incrementAndGet();
                                            G7E g7e = c34656Gd9.A00;
                                            StringBuilder sb = new StringBuilder();
                                            int size2 = c35846H4kA00.deltas.size();
                                            for (int i2 = 0; i2 < size2; i2++) {
                                                if (i2 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(g7e.A00((H08) c35846H4kA00.deltas.get(i2)));
                                            }
                                            String string = sb.toString();
                                            if (!c34656Gd9.A0O && (c7rl = (C7RL) c34656Gd9.A0J.peek()) != null) {
                                                long jNow = ((C0Js) c34656Gd9.A0B.get()).now() - c7rl.A00;
                                                if (jNow > 600000) {
                                                    c34656Gd9.A0O = true;
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append("stalled_delta_payload_processing, stalled_period_ms=");
                                                    sb2.append(jNow);
                                                    sb2.append(", mFirstDeltaSeqId=");
                                                    sb2.append(c7rl.A01);
                                                    sb2.append(", mLastIssuedSeqId=");
                                                    sb2.append(c7rl.A02);
                                                    sb2.append(", mDeltaPayloadProcessChainSize=");
                                                    sb2.append(atomicInteger.intValue());
                                                    sb2.append(", mDeltaNames=");
                                                    sb2.append(c7rl.A03);
                                                    String string2 = sb2.toString();
                                                    GC5 gc5 = (GC5) c34656Gd9.A05.get();
                                                    C2R7 c2r7 = new C2R7("deltas_processing_stalled");
                                                    c2r7.A0E("log_message", string2);
                                                    gc5.A00.A00(c2r7, flp2);
                                                }
                                            }
                                            ConcurrentLinkedQueue concurrentLinkedQueue = c34656Gd9.A0J;
                                            long jNow2 = ((C0Js) c34656Gd9.A0B.get()).now();
                                            C7RL c7rl2 = new C7RL();
                                            c7rl2.A00 = jNow2;
                                            c7rl2.A03 = string;
                                            c7rl2.A01 = jLongValue;
                                            c7rl2.A02 = jLongValue2;
                                            concurrentLinkedQueue.offer(c7rl2);
                                            C47g c47gA01 = ((N2G) C1C7.A04(r3, 131905)).A01(C1EO.A01(bundle, r3, CallerContext.A06(c34656Gd9.getClass()), (BlueServiceOperationFactory) c34656Gd9.A03.get(), "deltas", 1, -948887797));
                                            c34656Gd9.A01 = c47gA01;
                                            c47gA01.addListener(new RunnableC36095HEl(r3, c34656Gd9, jLongValue, jLongValue2), C1E5.A01);
                                        } catch (C7Mn e3) {
                                            C18960nH.A0I(C34656Gd9.__redex_internal_original_name, "startDeltaProcessing", e3);
                                            ((C101084nm) c0m45.get()).A0D(e3, "make-deltas-params-error");
                                            ((C0NH) c34656Gd9.A0G.A01.get()).softReport("sync_delta_handling", e3);
                                        }
                                        interfaceC90984Mo.close();
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            try {
                                                interfaceC90984Mo.close();
                                            } catch (Throwable th4) {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (C7Mn e4) {
                                    C18960nH.A0I(C34656Gd9.__redex_internal_original_name, "handlePush", e4);
                                    ((C101084nm) c34656Gd9.A06.get()).A0D(e4, "delta-process-error");
                                    ((C0NH) c34656Gd9.A0G.A01.get()).softReport("sync_delta_handling", e4);
                                    MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger3 = (MessagingStateChangePerformanceLogger) c34656Gd9.A07.get();
                                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger3, "sync_process_success_with_no_delta");
                                    MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger3, "sync_delta_count", 0);
                                }
                            }
                        } catch (C79233mE e5) {
                            C18960nH.A0H(C34656Gd9.__redex_internal_original_name, "Dropping invalid payload.", e5);
                            ((C101084nm) c34656Gd9.A06.get()).A0D(e5, "deserialize-error");
                            c34656Gd9.A0G.A00(FLP.MESSAGES_QUEUE_TYPE, e5, bArr, z ? i : -1, ((C32972FgO) C1C7.A04(r3, 100364)).A00());
                        }
                    } else {
                        C18960nH.A0F(C34656Gd9.__redex_internal_original_name, "Received messages sync push while GK not enabled. Ignoring.");
                    }
                } finally {
                }
            }
        } catch (IOException unused) {
        }
    }

    public static void A05(C5G9 c5g9, AnonymousClass473 anonymousClass473, Long l, byte[] bArr, long j) {
        try {
            c5g9.A01.get();
            if (Boolean.FALSE.equals(AbstractC272018e.A05(66155))) {
                if (l != null) {
                    ((C5v7) c5g9.A0A.get()).A09(C0RG.A06, l.longValue());
                }
                ((AbstractC22375Akb) c5g9.A0B.get()).A03("VOIP DISABLED");
                return;
            }
            try {
                c5g9.A05.get();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                C5GC.A00(new C59112li(new C58972lH(byteArrayInputStream), -1L, -1L));
                int length = bArr.length;
                int iAvailable = length - byteArrayInputStream.available();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i = length - iAvailable;
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArr, iAvailable, bArr2, 0, i);
                ((LCi) C1C7.A04(anonymousClass473, 131306)).A03(EnumC125695vq.MQTT, l, bArr2, j);
            } catch (C79233mE e) {
                if (l != null) {
                    ((C5v7) c5g9.A0A.get()).A0A(C0RG.A01, e.getMessage(), l.longValue());
                }
                ((AbstractC22375Akb) c5g9.A0B.get()).A03("Dropping invalid thrift payload");
                C78343kV.A03.A06("MessagingMqttPushHandler", "Dropping invalid thrift payload", new Object[0]);
            }
        } catch (IOException unused) {
        }
    }

    public static void A06(C5G9 c5g9, Object obj, byte[] bArr) {
        EnumC198549Zl enumC198549Zl;
        Long lValueOf = null;
        String strA0l = null;
        String strA0l2 = null;
        String strA0l3 = null;
        String strA0l4 = null;
        Long lValueOf2 = null;
        Long lValueOf3 = null;
        try {
            C58982lI c58982lI = C58972lH.A02;
            C59112li c59112li = new C59112li(new C58972lH(new ByteArrayInputStream(bArr, 0, bArr.length)), -1L, -1L);
            try {
                c59112li.A0n();
                boolean z = false;
                Long lValueOf4 = null;
                EnumC198559Zm enumC198559Zm = null;
                boolean z2 = false;
                ThreadKey threadKeyA05 = null;
                C21317AGz c21317AGzA00 = null;
                while (true) {
                    C58942lE c58942lEA0h = c59112li.A0h();
                    byte b = c58942lEA0h.A00;
                    if (b == 0) {
                        c59112li.A0p();
                        String string = lValueOf4.toString();
                        if (enumC198559Zm == EnumC198559Zm.TYPING && c21317AGzA00 != null && c21317AGzA00.threadType == EnumC198549Zl.COMMUNITY_CHANNEL) {
                            C18N.A0V(c5g9.A09).markerStart(1072834769);
                        }
                        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                        UserKey userKey = new UserKey(enumC27841Bf, string);
                        int value = enumC198559Zm != null ? enumC198559Zm.getValue() : 0;
                        TypingAttributionData typingAttributionData = !z2 ? null : new TypingAttributionData(lValueOf3.longValue(), strA0l4, lValueOf2.longValue(), strA0l3);
                        if (c21317AGzA00 != null && (enumC198549Zl = c21317AGzA00.threadType) != null) {
                            String str = c21317AGzA00.threadId;
                            if (enumC198549Zl != EnumC198549Zl.CANONICAL || str == null || str.equals(string)) {
                                int iOrdinal = enumC198549Zl.ordinal();
                                if (iOrdinal == 2) {
                                    threadKeyA05 = ThreadKey.A05(Long.parseLong(str));
                                } else if (iOrdinal == 3) {
                                    threadKeyA05 = ThreadKey.A06(Long.parseLong(str));
                                } else if (iOrdinal == 1) {
                                    threadKeyA05 = ThreadKey.A0A(Long.parseLong(str));
                                }
                            } else {
                                threadKeyA05 = C51S.A00((C51S) c5g9.A0C.get(), new UserKey(enumC27841Bf, str));
                            }
                        }
                        MessagePlatformPersona messagePlatformPersona = z ? new MessagePlatformPersona(String.valueOf(lValueOf), strA0l2, strA0l) : null;
                        C56H c56h = (C56H) c5g9.A07.get();
                        C24750yX.A0G(obj, 0);
                        Intent intentA08 = AnonymousClass001.A08("com.facebook.presence.ACTION_OTHER_USER_TYPING_CHANGED");
                        intentA08.putExtra(C18M.A00(1272), userKey);
                        intentA08.putExtra(C18M.A00(1267), value);
                        if (typingAttributionData != null) {
                            intentA08.putExtra(C18M.A00(1270), typingAttributionData);
                        }
                        if (threadKeyA05 != null) {
                            intentA08.putExtra(C18M.A00(1269), threadKeyA05);
                        }
                        if (messagePlatformPersona != null) {
                            intentA08.putExtra(C18M.A00(1271), messagePlatformPersona);
                        }
                        c56h.A01.Cur(intentA08);
                        c56h.A02.A00(intentA08, c56h.A00);
                        return;
                    }
                    short s = c58942lEA0h.A03;
                    if (s != 1) {
                        if (s != 2) {
                            if (s != 3) {
                                if (s != 4) {
                                    if (s == 5 && b == 12) {
                                        c59112li.A0n();
                                        lValueOf = null;
                                        strA0l2 = null;
                                        strA0l = null;
                                        while (true) {
                                            C58942lE c58942lEA0h2 = c59112li.A0h();
                                            byte b2 = c58942lEA0h2.A00;
                                            if (b2 == 0) {
                                                c59112li.A0p();
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                z = true;
                                            } else {
                                                short s2 = c58942lEA0h2.A03;
                                                if (s2 != 1) {
                                                    if (s2 != 2) {
                                                        if (s2 == 3 && b2 == 11) {
                                                            strA0l = c59112li.A0l();
                                                        } else {
                                                            TIF.A00(c59112li, b2);
                                                        }
                                                    } else if (b2 == 11) {
                                                        strA0l2 = c59112li.A0l();
                                                    } else {
                                                        TIF.A00(c59112li, b2);
                                                    }
                                                } else if (b2 == 10) {
                                                    lValueOf = Long.valueOf(c59112li.A0g());
                                                } else {
                                                    TIF.A00(c59112li, b2);
                                                }
                                            }
                                        }
                                    } else {
                                        TIF.A00(c59112li, b);
                                    }
                                } else if (b == 12) {
                                    c21317AGzA00 = C21317AGz.A00(c59112li);
                                } else {
                                    TIF.A00(c59112li, b);
                                }
                            } else if (b == 12) {
                                c59112li.A0n();
                                lValueOf3 = null;
                                lValueOf2 = null;
                                strA0l4 = null;
                                strA0l3 = null;
                                while (true) {
                                    C58942lE c58942lEA0h3 = c59112li.A0h();
                                    byte b3 = c58942lEA0h3.A00;
                                    if (b3 == 0) {
                                        c59112li.A0p();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        z2 = true;
                                    } else {
                                        short s3 = c58942lEA0h3.A03;
                                        if (s3 != 1) {
                                            if (s3 != 2) {
                                                if (s3 != 3) {
                                                    if (s3 == 4 && b3 == 11) {
                                                        strA0l3 = c59112li.A0l();
                                                    } else {
                                                        TIF.A00(c59112li, b3);
                                                    }
                                                } else if (b3 == 11) {
                                                    strA0l4 = c59112li.A0l();
                                                } else {
                                                    TIF.A00(c59112li, b3);
                                                }
                                            } else if (b3 == 10) {
                                                lValueOf2 = Long.valueOf(c59112li.A0g());
                                            } else {
                                                TIF.A00(c59112li, b3);
                                            }
                                        } else if (b3 == 10) {
                                            lValueOf3 = Long.valueOf(c59112li.A0g());
                                        } else {
                                            TIF.A00(c59112li, b3);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(c59112li, b);
                            }
                        } else if (b == 8) {
                            switch (c59112li.A0f()) {
                                case 0:
                                    enumC198559Zm = EnumC198559Zm.IDLE;
                                    break;
                                case 1:
                                    enumC198559Zm = EnumC198559Zm.TYPING;
                                    break;
                                case 2:
                                    enumC198559Zm = EnumC198559Zm.LLM_STREAMING;
                                    break;
                                case 3:
                                    enumC198559Zm = EnumC198559Zm.LLM_DONE;
                                    break;
                                case 4:
                                    enumC198559Zm = EnumC198559Zm.OVERALL_DONE;
                                    break;
                                case 5:
                                    enumC198559Zm = EnumC198559Zm.SEARCHING;
                                    break;
                                case 6:
                                    enumC198559Zm = EnumC198559Zm.IMAGINING;
                                    break;
                                default:
                                    enumC198559Zm = null;
                                    break;
                            }
                        } else {
                            TIF.A00(c59112li, b);
                        }
                    } else if (b == 10) {
                        lValueOf4 = Long.valueOf(c59112li.A0g());
                    } else {
                        TIF.A00(c59112li, b);
                    }
                }
            } catch (C79233mE e) {
                throw AnonymousClass001.A0U(e);
            }
        } catch (IOException unused) {
        }
    }

    public static void A07(C5G9 c5g9, byte[] bArr) {
        BlueServiceOperationFactory blueServiceOperationFactory;
        Bundle bundle;
        CallerContext callerContextA06;
        int i;
        String strA00;
        try {
            Gd7 gd7 = (Gd7) c5g9.A0K.get();
            FbUserSession fbUserSessionA01 = C1BN.A01();
            C41J c41j = (C41J) C1C7.A04(fbUserSessionA01, 100648);
            if (!AnonymousClass001.A1U(gd7.A06.get())) {
                C18960nH.A03(Gd7.class, "Received payments sync push while GK not enabled. Ignoring.");
                return;
            }
            boolean z = false;
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                C5GC.A00(new C59112li(new C58972lH(byteArrayInputStream), -1L, -1L));
                int length = bArr.length - byteArrayInputStream.available();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                z = true;
                C35839H4d c35839H4dA00 = C35839H4d.A00(C5R5.A00(bArr, length));
                List list = c35839H4dA00.deltas;
                if (list == null || list.isEmpty()) {
                    String str = c35839H4dA00.errorCode;
                    if (str == null) {
                        return;
                    }
                    if ("ERROR_QUEUE_TEMPORARY_NOT_AVAILABLE".equals(str)) {
                        C96554fg c96554fg = gd7.A04;
                        Long lValueOf = c35839H4dA00.queueEntityId;
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(Long.parseLong(((ViewerContext) gd7.A07.get()).mUserId));
                        }
                        c96554fg.A01(GDR.A00(FLP.PAYMENTS_QUEUE_TYPE, Long.toString(lValueOf.longValue())));
                        return;
                    }
                    C18960nH.A0C(Gd7.class, "Got error code in payments Sync payload: %s. Try create queue.", str);
                    gd7.A02.A00.A04(AbstractC71243Pk.A01, StringFormatUtil.formatStrLocaleSafe("Sync payload error code on %s queue: %s", FLP.PAYMENTS_QUEUE_TYPE.apiString, c35839H4dA00.errorCode));
                    blueServiceOperationFactory = gd7.A01;
                    C96544ff c96544ff = gd7.A05;
                    FullRefreshReason fullRefreshReason = new FullRefreshReason(FLA.ERROR_CODE_FROM_SERVER, c35839H4dA00.errorCode);
                    String strA01 = c41j.A01(AbstractC33639Fsy.A0A);
                    bundle = new Bundle();
                    bundle.putParcelable(ECE.A00(521), fullRefreshReason);
                    bundle.putString(ECE.A00(710), strA01);
                    bundle.putLong("paramsId", c96544ff.A00.incrementAndGet());
                    callerContextA06 = CallerContext.A06(gd7.getClass());
                    i = -1778629356;
                    strA00 = C18M.A00(528);
                } else {
                    G7E g7e = gd7.A00;
                    if (g7e == null) {
                        g7e = new G7E();
                        gd7.A00 = g7e;
                    }
                    gd7.A02.A00(g7e, FLP.PAYMENTS_QUEUE_TYPE, c35839H4dA00.firstDeltaSeqId, c35839H4dA00.deltas);
                    blueServiceOperationFactory = gd7.A01;
                    C96544ff c96544ff2 = gd7.A05;
                    FbTraceNode fbTraceNode = FbTraceNode.A03;
                    bundle = C18N.A0G();
                    bundle.putSerializable("syncPayload", c35839H4dA00);
                    bundle.putParcelable("fbTraceNode", fbTraceNode);
                    bundle.putLong("paramsId", c96544ff2.A00.incrementAndGet());
                    callerContextA06 = AbstractC93744aC.A0C(gd7);
                    i = -2037290250;
                    strA00 = C18M.A00(527);
                }
                C1ER c1erA00 = C1EO.A00(bundle, fbUserSessionA01, callerContextA06, blueServiceOperationFactory, strA00, i);
                c1erA00.A0A = true;
                C1ER.A00(c1erA00, true);
            } catch (C79233mE e) {
                C18960nH.A05(Gd7.class, "Dropping invalid payments payload.", e);
                gd7.A03.A00(FLP.PAYMENTS_QUEUE_TYPE, e, bArr, z ? 0 : -1, c41j.A00(AbstractC33639Fsy.A03, -1L));
            }
        } catch (IOException unused) {
        }
    }

    private void A08(EnumC110885Ia enumC110885Ia) {
        C82823sl c82823sl = (C82823sl) this.A0G.get();
        c82823sl.A01.A05(enumC110885Ia.toString(), null, "invalid_payload", "message_id", "", AnonymousClass001.A0w());
    }

    @Override // p000X.InterfaceC76233en
    public String getHandlerName() {
        return "MessagingMqttPushHandler";
    }

    @Override // p000X.InterfaceC76233en
    public void onMessage(String str, byte[] bArr, int i, long j, Long l) {
        A02(C1BN.A01(), this, l, str, bArr, j, 0L);
    }
}
