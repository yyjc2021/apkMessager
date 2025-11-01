package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.label.GenericXmaInformTreatmentLabel;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.warningscreen.GenericXmaWarningScreen;
import com.facebook.messaging.xma.template.plugins.core.media.grid.GenericXmaGridMedia;
import com.facebook.messaging.xma.template.plugins.core.media.image.GenericXmaSingleImageMedia;
import com.facebook.messaging.xma.template.plugins.core.media.placeholder.GenericXmaPlaceholder;
import com.facebook.messaging.xma.template.plugins.core.media.playbuttonimage.GenericXmaVideoThumbnailWithPlayButton;
import com.facebook.messaging.xma.template.plugins.core.media.profileimage.GenericXmaProfileImageWithBlurredBackgroundMedia;
import com.facebook.messaging.xma.template.plugins.core.media.video.autoplay.GenericXmaAutoPlayableVideo;
import com.facebook.messaging.xma.template.plugins.core.media.youtube.GenericXmaYoutubePlayer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183108jY {
    public final C183118jZ A00;

    public C183108jY(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, C183098jX c183098jX, Float f, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C183118jZ(context, fbUserSession, interfaceC187048r6, interfaceC22305AjS, c181488gO, c183098jX, f);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x09ad A[Catch: Exception -> 0x0b52, all -> 0x0b54, TryCatch #12 {all -> 0x0b54, blocks: (B:101:0x01a8, B:498:0x0b53, B:137:0x0231, B:143:0x0259, B:203:0x03d8, B:212:0x03f9, B:221:0x041a, B:223:0x0425, B:225:0x042b, B:227:0x0434, B:229:0x0449, B:231:0x044f, B:233:0x0455, B:235:0x045b, B:238:0x046f, B:240:0x0475, B:242:0x0483, B:244:0x0487, B:246:0x048d, B:248:0x0498, B:249:0x04a3, B:258:0x04e4, B:260:0x04f0, B:262:0x04f6, B:264:0x04ff, B:266:0x0508, B:268:0x050e, B:270:0x0514, B:272:0x0529, B:274:0x0562, B:276:0x0568, B:277:0x056c, B:279:0x0572, B:282:0x0582, B:284:0x0592, B:286:0x0596, B:288:0x059a, B:290:0x05a0, B:292:0x05ab, B:293:0x05b4, B:329:0x063d, B:332:0x0645, B:376:0x07b0, B:378:0x07bd, B:381:0x07c5, B:383:0x07cd, B:385:0x07d6, B:387:0x07e2, B:392:0x07ee, B:394:0x0807, B:395:0x083e, B:397:0x0870, B:399:0x087d, B:400:0x0880, B:401:0x0951, B:402:0x095a, B:403:0x095e, B:405:0x0968, B:408:0x0970, B:410:0x0977, B:412:0x097d, B:413:0x0985, B:415:0x098b, B:422:0x099d, B:423:0x09a9, B:425:0x09ad, B:426:0x09b1, B:432:0x09d3, B:433:0x09d5, B:429:0x09c2, B:442:0x09fb, B:451:0x0a1d, B:488:0x0b31), top: B:523:0x0198, outer: #2, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x09be  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x09d3 A[Catch: Exception -> 0x0b52, all -> 0x0b54, TryCatch #12 {all -> 0x0b54, blocks: (B:101:0x01a8, B:498:0x0b53, B:137:0x0231, B:143:0x0259, B:203:0x03d8, B:212:0x03f9, B:221:0x041a, B:223:0x0425, B:225:0x042b, B:227:0x0434, B:229:0x0449, B:231:0x044f, B:233:0x0455, B:235:0x045b, B:238:0x046f, B:240:0x0475, B:242:0x0483, B:244:0x0487, B:246:0x048d, B:248:0x0498, B:249:0x04a3, B:258:0x04e4, B:260:0x04f0, B:262:0x04f6, B:264:0x04ff, B:266:0x0508, B:268:0x050e, B:270:0x0514, B:272:0x0529, B:274:0x0562, B:276:0x0568, B:277:0x056c, B:279:0x0572, B:282:0x0582, B:284:0x0592, B:286:0x0596, B:288:0x059a, B:290:0x05a0, B:292:0x05ab, B:293:0x05b4, B:329:0x063d, B:332:0x0645, B:376:0x07b0, B:378:0x07bd, B:381:0x07c5, B:383:0x07cd, B:385:0x07d6, B:387:0x07e2, B:392:0x07ee, B:394:0x0807, B:395:0x083e, B:397:0x0870, B:399:0x087d, B:400:0x0880, B:401:0x0951, B:402:0x095a, B:403:0x095e, B:405:0x0968, B:408:0x0970, B:410:0x0977, B:412:0x097d, B:413:0x0985, B:415:0x098b, B:422:0x099d, B:423:0x09a9, B:425:0x09ad, B:426:0x09b1, B:432:0x09d3, B:433:0x09d5, B:429:0x09c2, B:442:0x09fb, B:451:0x0a1d, B:488:0x0b31), top: B:523:0x0198, outer: #2, inners: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A00(C41681s6 c41681s6, MigColorScheme migColorScheme, int i) {
        long j;
        boolean zA0F;
        long j2;
        long j3;
        C119085j7 c119085j7A0y;
        String strA15;
        String strA0t;
        List listA0N;
        int size;
        Integer numValueOf;
        C119085j7 c119085j7A0y2;
        boolean zA00;
        Boolean bool;
        Object obj;
        boolean zA002;
        Boolean bool2;
        Object obj2;
        C58462jc c58462jcA0x;
        String strA0t2;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0y3;
        ThreadKey threadKey;
        String str;
        C58462jc c58462jcA0x2;
        String strA0t3;
        C138736ef c138736efAyI2;
        C119085j7 c119085j7A0y4;
        String strA152;
        ThreadKey threadKey2;
        C119085j7 c119085j7A0w;
        boolean zA003;
        Boolean bool3;
        Object obj3;
        int i2;
        C119085j7 c119085j7A0y5;
        String strA0t4;
        float fFloatValue;
        String strA12;
        boolean zA004;
        Boolean bool4;
        Object obj4;
        C183118jZ c183118jZ = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c183118jZ.A0a;
        c1ye.A05("messaging.xma.template.media.GenericXmaMediaSpec", "createComponent");
        C26T c26tA0X = null;
        Float fValueOf = null;
        c84yA2N = null;
        c84yA2N = null;
        C84Y c84yA2N = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        numValueOf = null;
        Integer numValueOf2 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        c1gbA00 = null;
        C1GB c1gbA00 = null;
        c26tA0X = null;
        c26tA0X = null;
        try {
            if (i == -1) {
                if (c183118jZ.A0G == null) {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.xma.template.core.media.image.GenericXmaSingleImageMedia");
                    try {
                        try {
                            Boolean boolBZU = c183118jZ.A0X.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
                            if (boolBZU != null) {
                                zA004 = boolBZU.booleanValue();
                            } else {
                                int i3 = C1Y5.A00;
                                zA004 = (AbstractC183128ja.A00 != i3 || (bool4 = AbstractC183128ja.A01) == null) ? AbstractC183128ja.A00(c1ye, atomicInteger, i3) : bool4.booleanValue();
                            }
                            if (zA004) {
                                c183118jZ.A08 = new GenericXmaSingleImageMedia(c183118jZ.A0W);
                                obj4 = C1Y5.A02;
                            } else {
                                obj4 = C1Y5.A03;
                            }
                            c183118jZ.A0G = obj4;
                            long j4 = c1ye.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, -1763805368);
                            }
                        } catch (Exception e) {
                            c183118jZ.A0G = C1Y5.A03;
                            throw e;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i2 = -1763805368;
                        C0CT.A00(j, i2);
                        throw th;
                    }
                }
                if (c183118jZ.A0G != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.xma.template.core.media.image.GenericXmaSingleImageMedia", "createComponent");
                    try {
                        try {
                            GenericXmaSingleImageMedia genericXmaSingleImageMedia = c183118jZ.A08;
                            InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                            Float f = c183118jZ.A0c;
                            C181488gO c181488gO = c183118jZ.A0b;
                            C24750yX.A0G(interfaceC22305AjS, 2);
                            C24750yX.A0G(c181488gO, 4);
                            C138736ef c138736efAyI3 = interfaceC22305AjS.AyI();
                            EnumC34131dQ enumC34131dQ = null;
                            if (c138736efAyI3 != null && (c119085j7A0y5 = c138736efAyI3.A0y()) != null && (strA0t4 = c119085j7A0y5.A0t(116076)) != null) {
                                int intValue = c119085j7A0y5.getIntValue(-1221029593);
                                Integer numValueOf3 = Integer.valueOf(intValue);
                                int intValue2 = c119085j7A0y5.getIntValue(113126854);
                                Integer numValueOf4 = Integer.valueOf(intValue2);
                                C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
                                C183058jS c183058jS = genericXmaSingleImageMedia.A01;
                                boolean z = (c118275hOAzx != null ? c118275hOAzx.A0w() : null) == EnumC183068jT.OVERLAY_PREVIEW;
                                if (numValueOf3 == null || numValueOf4 == null) {
                                    fFloatValue = 1.0f;
                                } else {
                                    float f2 = intValue;
                                    fFloatValue = intValue2 / f2;
                                    fValueOf = Float.valueOf(c183058jS.A02(interfaceC22305AjS, z) / f2);
                                }
                                C84Z c84z = new C84Z(c41681s6, new C84Y());
                                c84z.A2P(genericXmaSingleImageMedia.A00);
                                c84z.A2Q(migColorScheme);
                                C84Y c84y = c84z.A01;
                                c84y.A09 = strA0t4;
                                if (!z && c118275hOAzx != null && (strA12 = c118275hOAzx.A12()) != null) {
                                    switch (strA12.hashCode()) {
                                        case -1523187131:
                                            if (strA12.equals("MESSENGER_ICON")) {
                                                enumC34131dQ = EnumC34131dQ.A0R;
                                                break;
                                            }
                                            break;
                                        case -1146318996:
                                            if (strA12.equals("MULTI_PHOTO")) {
                                                enumC34131dQ = EnumC34131dQ.A5f;
                                                break;
                                            }
                                            break;
                                        case -792346362:
                                            if (strA12.equals("INSTAGRAM_ICON")) {
                                                enumC34131dQ = EnumC34131dQ.A0N;
                                                break;
                                            }
                                            break;
                                        case 2337004:
                                            if (strA12.equals("LIVE")) {
                                                enumC34131dQ = EnumC34131dQ.A4l;
                                                break;
                                            }
                                            break;
                                        case 81665115:
                                            if (strA12.equals("VIDEO")) {
                                                enumC34131dQ = EnumC34131dQ.A7p;
                                                break;
                                            }
                                            break;
                                        case 2097282943:
                                            if (strA12.equals("REELS_ICON")) {
                                                enumC34131dQ = EnumC34131dQ.A0P;
                                                break;
                                            }
                                            break;
                                    }
                                }
                                c84y.A04 = enumC34131dQ;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                                c84y.A00 = fFloatValue;
                                c84y.A07 = fValueOf;
                                if (C183058jS.A00(c118275hOAzx) != null) {
                                    c84z.A0p(r0.intValue());
                                }
                                c84yA2N = c84z.A2N();
                            }
                            long j5 = c1ye.A00;
                            if (Systrace.A0F(j5)) {
                                C0CT.A00(j5, 820237276);
                            }
                            return c84yA2N;
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = 820237276;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                return null;
            }
            try {
                try {
                    if (i == 1) {
                        if (C183118jZ.A0B(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("payments.p2p.messenger.xmacustommediarenderer.previewimagewithtextoverlay.P2pXmaPreviewImageWithTextOverlayImplementation", "createComponent");
                            c1gbA00 = c183118jZ.A0E.A00(c41681s6, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 9) {
                        if (c183118jZ.A0H == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.xma.template.core.media.playbuttonimage.GenericXmaVideoThumbnailWithPlayButton");
                            try {
                                try {
                                    Boolean boolBZU2 = c183118jZ.A0X.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
                                    if (boolBZU2 != null) {
                                        zA003 = boolBZU2.booleanValue();
                                    } else {
                                        int i4 = C1Y5.A00;
                                        zA003 = (AbstractC183128ja.A00 != i4 || (bool3 = AbstractC183128ja.A01) == null) ? AbstractC183128ja.A00(c1ye, atomicInteger, i4) : bool3.booleanValue();
                                    }
                                    if (zA003) {
                                        c183118jZ.A0A = new GenericXmaVideoThumbnailWithPlayButton(c183118jZ.A0W, c183118jZ.A0Z, c183118jZ.A0b, c183118jZ.A0c);
                                        obj3 = C1Y5.A02;
                                    } else {
                                        obj3 = C1Y5.A03;
                                    }
                                    c183118jZ.A0H = obj3;
                                    long j6 = c1ye.A00;
                                    if (Systrace.A0F(j6)) {
                                        C0CT.A00(j6, -1763805368);
                                    }
                                } catch (Exception e3) {
                                    c183118jZ.A0H = C1Y5.A03;
                                    throw e3;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        if (c183118jZ.A0H != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.xma.template.core.media.playbuttonimage.GenericXmaVideoThumbnailWithPlayButton", "createComponent");
                            GenericXmaVideoThumbnailWithPlayButton genericXmaVideoThumbnailWithPlayButton = c183118jZ.A0A;
                            c1gbA00 = new C1922194e(genericXmaVideoThumbnailWithPlayButton.A00, genericXmaVideoThumbnailWithPlayButton.A01, genericXmaVideoThumbnailWithPlayButton.A02, migColorScheme, genericXmaVideoThumbnailWithPlayButton.A03);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 2) {
                        if (C183118jZ.A09(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.xma.template.core.media.video.GenericXmaSinglePlayableMedia", "createComponent");
                            c1gbA00 = c183118jZ.A0C.A00(c41681s6, c183118jZ.A0Z);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 3) {
                        if (C183118jZ.A0A(c183118jZ)) {
                            try {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.xma.template.core.media.video.autoplay.GenericXmaAutoPlayableVideo", "createComponent");
                                try {
                                    Float f3 = c183118jZ.A0c;
                                    InterfaceC22305AjS interfaceC22305AjS2 = c183118jZ.A0Z;
                                    C181488gO c181488gO2 = c183118jZ.A0b;
                                    FbUserSession fbUserSession = c183118jZ.A0W;
                                    C24750yX.A0G(interfaceC22305AjS2, 3);
                                    AbstractC93754aD.A1M(c181488gO2, fbUserSession);
                                    C1GB c1922194e = null;
                                    if (interfaceC22305AjS2 instanceof C118265hN) {
                                        C118265hN c118265hN = (C118265hN) interfaceC22305AjS2;
                                        String.valueOf(c118265hN.A0o());
                                        C118275hO c118275hO = (C118275hO) c118265hN.A0L(-45127653, C118275hO.class, -1368874338);
                                        boolean z2 = false;
                                        if (c118275hO != null && c118275hO.getIntValue(1208616083) == 2009) {
                                            z2 = true;
                                        }
                                        C138736ef c138736efAyI4 = c118265hN.AyI();
                                        if (c138736efAyI4 != null && (c119085j7A0w = c138736efAyI4.A0w()) != null) {
                                            float fA05 = AbstractC165607oQ.A05(c119085j7A0w) / AbstractC165607oQ.A04(c119085j7A0w);
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                            int iAxI = (int) mobileConfigUnsafeContext.AxI(36601633987368828L);
                                            Context context = c41681s6.A0C;
                                            ActivityManager activityManagerA0C = AbstractC165637oT.A0C(context);
                                            C24750yX.A0G(activityManagerA0C, 0);
                                            C86093zc c86093zc = AbstractC86083zb.A00;
                                            if (c86093zc == null) {
                                                c86093zc = new C86093zc(activityManagerA0C);
                                                AbstractC86083zb.A00 = c86093zc;
                                            }
                                            int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36601633987237755L);
                                            if (c86093zc.A00().A01.availMem / 1048576.0f <= iAxI || (iAxI2 < 0 && !z2)) {
                                                long j7 = C1922194e.A05;
                                                if (f3 != null) {
                                                    fA05 = f3.floatValue();
                                                }
                                                c1922194e = new C1922194e(fbUserSession, interfaceC22305AjS2, c181488gO2, migColorScheme, Float.valueOf(fA05));
                                            } else {
                                                String strA0m = c138736efAyI4.A0m();
                                                if (strA0m != null) {
                                                    int intValue3 = c138736efAyI4.getIntValue(115581542);
                                                    String strA0t5 = c138736efAyI4.A0t(752641086);
                                                    if (strA0t5 != null) {
                                                        try {
                                                            Uri uriA04 = C0C4.A04(strA0t5);
                                                            if (uriA04 != null) {
                                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                arrayListA0t.add(C28231Dh.A01(context, 69042));
                                                                PlayerOrigin playerOrigin = GenericXmaAutoPlayableVideo.A01;
                                                                C6I3 c6i3 = C6I3.A0O;
                                                                float fFloatValue2 = f3 != null ? f3.floatValue() : fA05;
                                                                C6J8 c6j8 = new C6J8(fbUserSession);
                                                                C6J1 c6j1 = new C6J1();
                                                                RectF rectF = VideoDataSource.A0D;
                                                                C45V c45v = new C45V();
                                                                c45v.A03 = uriA04;
                                                                c45v.A04 = C4DM.A02;
                                                                c6j1.A0Z = new VideoDataSource(c45v);
                                                                c6j1.A0N = intValue3;
                                                                c6j1.A0F = intValue3;
                                                                c6j1.A0E = intValue3;
                                                                c6j1.A0s = strA0m;
                                                                c6j1.A0v = true;
                                                                c6j1.A27 = true;
                                                                c6j1.A0C = iAxI2;
                                                                c6j8.A02 = new VideoPlayerParams(c6j1);
                                                                if (f3 != null) {
                                                                    fA05 = f3.floatValue();
                                                                }
                                                                c6j8.A00 = fA05;
                                                                c1922194e = new C196399Ni(C29X.A02, c6i3, playerOrigin, c6j8.A01(), arrayListA0t, fFloatValue2);
                                                            }
                                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C18P.A18(c1ye);
                                    return c1922194e;
                                } catch (Exception e4) {
                                    throw e4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = 820237276;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        return null;
                    }
                    if (i == 4) {
                        if (C183118jZ.A03(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.xma.template.core.media.blurredimage.GenericXmaBlurredSingleImage", "createComponent");
                            c1gbA00 = c183118jZ.A03.A00(c41681s6);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 5) {
                        if (C183118jZ.A04(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.xma.template.core.media.blurredvideo.GenericXmaBlurredSinglePlayable", "createComponent");
                            c1gbA00 = c183118jZ.A04.A01(c41681s6);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 7) {
                        if (C183118jZ.A02(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.harmfulcontent.informtreatment.warningscreen.GenericXmaWarningScreen", "createComponent");
                            GenericXmaWarningScreen genericXmaWarningScreen = c183118jZ.A02;
                            InterfaceC22305AjS interfaceC22305AjS3 = genericXmaWarningScreen.A01;
                            C118275hO c118275hOAzx2 = interfaceC22305AjS3.Azx();
                            if (c118275hOAzx2 != null && (c58462jcA0x2 = c118275hOAzx2.A0x()) != null && (strA0t3 = c58462jcA0x2.A0t(-1342911918)) != null) {
                                C208789w1 c208789w1 = (C208789w1) AbstractC272018e.A05(67538);
                                C181488gO c181488gO3 = genericXmaWarningScreen.A02;
                                C197499Rx c197499RxA00 = c208789w1.A00(interfaceC22305AjS3, c181488gO3.A03.A25);
                                if (c197499RxA00 != null && (c138736efAyI2 = interfaceC22305AjS3.AyI()) != null && (c119085j7A0y4 = c138736efAyI2.A0y()) != null && (strA152 = AbstractC165607oQ.A15(c119085j7A0y4)) != null) {
                                    int iA04 = AbstractC165607oQ.A04(c119085j7A0y4);
                                    Integer numValueOf5 = Integer.valueOf(iA04);
                                    int iA05 = AbstractC165607oQ.A05(c119085j7A0y4);
                                    float f4 = (numValueOf5 == null || Integer.valueOf(iA05) == null) ? 1.0f : iA05 / iA04;
                                    AbstractC272018e.A05(68354);
                                    C03R c03rA01 = C138716ed.A01(c58462jcA0x2);
                                    ThreadSummary threadSummary = c181488gO3.A05;
                                    if (threadSummary != null && (threadKey2 = threadSummary.A0i) != null && threadKey2.A1S()) {
                                        A5Y a5y = (A5Y) C272118f.A01(68361);
                                        if (c03rA01 != null) {
                                            a5y.A04(genericXmaWarningScreen.A00, c181488gO3, strA0t3, AnonymousClass001.A01(c03rA01.first));
                                        }
                                    }
                                    C85Z c85z = (C85Z) AbstractC272018e.A05(67609);
                                    long j8 = C9OD.A05;
                                    FbUserSession fbUserSession2 = genericXmaWarningScreen.A00;
                                    C84Z c84zA06 = C84Z.A06(fbUserSession2, c41681s6, migColorScheme);
                                    C84Y c84y2 = c84zA06.A01;
                                    c84y2.A09 = strA152;
                                    c84y2.A00 = f4;
                                    c84y2.A05 = c85z.A00();
                                    c1gbA00 = new C9OD(fbUserSession2, c84zA06.A2N(), c197499RxA00, migColorScheme);
                                }
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 6) {
                        if (C183118jZ.A01(c183118jZ)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.harmfulcontent.informtreatment.label.GenericXmaInformTreatmentLabel", "createComponent");
                            GenericXmaInformTreatmentLabel genericXmaInformTreatmentLabel = c183118jZ.A01;
                            InterfaceC22305AjS interfaceC22305AjS4 = genericXmaInformTreatmentLabel.A01;
                            C118275hO c118275hOAzx3 = interfaceC22305AjS4.Azx();
                            String strA1B = null;
                            if (c118275hOAzx3 != null && (c58462jcA0x = c118275hOAzx3.A0x()) != null && (strA0t2 = c58462jcA0x.A0t(-1342911918)) != null && c58462jcA0x.A0t(-1342710015) != null && (c138736efAyI = interfaceC22305AjS4.AyI()) != null && (c119085j7A0y3 = c138736efAyI.A0y()) != null) {
                                C208789w1 c208789w12 = (C208789w1) AbstractC272018e.A05(67538);
                                C181488gO c181488gO4 = genericXmaInformTreatmentLabel.A02;
                                C197499Rx c197499RxA002 = c208789w12.A00(interfaceC22305AjS4, c181488gO4.A03.A25);
                                if (c197499RxA002 != null) {
                                    String strA153 = AbstractC165607oQ.A15(c119085j7A0y3);
                                    C84Z c84zA07 = C84Z.A07(c41681s6);
                                    FbUserSession fbUserSession3 = genericXmaInformTreatmentLabel.A00;
                                    c84zA07.A2P(fbUserSession3);
                                    c84zA07.A2Q(migColorScheme);
                                    C84Y c84y3 = c84zA07.A01;
                                    c84y3.A09 = strA153;
                                    c84y3.A00 = AbstractC165607oQ.A05(c119085j7A0y3) / AbstractC165607oQ.A04(c119085j7A0y3);
                                    c1gbA00 = c84zA07.A2N();
                                    AbstractC272018e.A05(68354);
                                    C03R c03rA012 = C138716ed.A01(c58462jcA0x);
                                    Locale locale = Locale.ROOT;
                                    String strA1B2 = AbstractC93734aB.A1B(locale, "AI_GENERATED_CONTENT");
                                    if (c03rA012 != null && (str = (String) c03rA012.second) != null) {
                                        strA1B = AbstractC93734aB.A1B(locale, str);
                                    }
                                    if (!strA1B2.equals(strA1B) || C18N.A1X(C1CO.A03(), 72340752641890128L)) {
                                        AbstractC272018e.A05(67540);
                                        boolean zA1W = C18O.A1W(c118275hOAzx3.A0w(), EnumC183068jT.OVERLAY_PREVIEW);
                                        ThreadSummary threadSummary2 = c181488gO4.A05;
                                        if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null && threadKey.A1S()) {
                                            A5Y a5y2 = (A5Y) C272118f.A01(68361);
                                            if (c03rA012 != null) {
                                                a5y2.A04(fbUserSession3, c181488gO4, strA0t2, AnonymousClass001.A01(c03rA012.first));
                                            }
                                        }
                                        c1gbA00 = new C9NG(fbUserSession3, c1gbA00, c197499RxA002, zA1W);
                                    }
                                }
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 8) {
                        if (c183118jZ.A0I == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.xma.template.core.media.youtube.GenericXmaYoutubePlayer");
                            try {
                                try {
                                    Boolean boolBZU3 = c183118jZ.A0X.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
                                    if (boolBZU3 != null) {
                                        zA002 = boolBZU3.booleanValue();
                                    } else {
                                        int i5 = C1Y5.A00;
                                        zA002 = (AbstractC183128ja.A00 != i5 || (bool2 = AbstractC183128ja.A01) == null) ? AbstractC183128ja.A00(c1ye, atomicInteger, i5) : bool2.booleanValue();
                                    }
                                    if (zA002) {
                                        c183118jZ.A0D = new GenericXmaYoutubePlayer(c183118jZ.A0W, c183118jZ.A0Y, c183118jZ.A0Z, c183118jZ.A0b);
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    c183118jZ.A0I = obj2;
                                    long j9 = c1ye.A00;
                                    if (Systrace.A0F(j9)) {
                                        C0CT.A00(j9, -1763805368);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            } catch (Exception e5) {
                                c183118jZ.A0I = C1Y5.A03;
                                throw e5;
                            }
                        }
                        if (c183118jZ.A0I != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.xma.template.core.media.youtube.GenericXmaYoutubePlayer", "createComponent");
                            GenericXmaYoutubePlayer genericXmaYoutubePlayer = c183118jZ.A0D;
                            c1gbA00 = genericXmaYoutubePlayer.A01 == null ? null : new C1926296l(genericXmaYoutubePlayer.A00, genericXmaYoutubePlayer.A02, genericXmaYoutubePlayer.A03, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    try {
                        try {
                            if (i == 10) {
                                if (C183118jZ.A07(c183118jZ)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.media.placeholder.GenericXmaPlaceholder", "createComponent");
                                    GenericXmaPlaceholder genericXmaPlaceholder = c183118jZ.A09;
                                    C24750yX.A0G(c183118jZ.A0Z, 3);
                                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                    c26uA01.A2V();
                                    c26uA01.A2U();
                                    C2GG c2ggA05 = C2GF.A05(c41681s6);
                                    AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0K, AbstractC165617oR.A0D(genericXmaPlaceholder.A02));
                                    c2ggA05.A2P(migColorScheme.AYk());
                                    c2ggA05.A19(((HT1) C273418w.A0D(genericXmaPlaceholder.A03)).getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
                                    c2ggA05.A1J(((HT1) C273418w.A0D(genericXmaPlaceholder.A03)).getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
                                    AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                                    Context context2 = c41681s6.A0C;
                                    c2ggA05.A1y(anonymousClass277, AbstractC165627oS.A02(context2));
                                    c26uA01.A2P(AbstractC165617oR.A0C(c2ggA05));
                                    Resources resources = context2.getResources();
                                    c26uA01.A2P(new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0G, null, C29T.A03, migColorScheme, null, resources.getText(2132033896), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                    c26uA01.A19(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d));
                                    c26uA01.A1J(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d));
                                    c26uA01.A0Y(1.0f);
                                    c26uA01.A1Q(new ColorDrawable(migColorScheme.BIn()));
                                    c26tA0X = c26uA01.A00;
                                    j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i != 12) {
                                if (i == 15) {
                                    if (C183118jZ.A06(c183118jZ)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.xma.template.core.media.earlyaccess.GenericXmaEarlyAccessImage", "createComponent");
                                        c1gbA00 = c183118jZ.A06.A00(migColorScheme);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                    return null;
                                }
                                if (i == 13) {
                                    if (C183118jZ.A00(c183118jZ)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.memories.receiver.xma.GenericXmaMemoryMedia", "createComponent");
                                        c1gbA00 = c183118jZ.A00.A00(c41681s6, migColorScheme);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                    return null;
                                }
                                if (i == 14) {
                                    if (C183118jZ.A08(c183118jZ)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.xma.template.core.media.profileimage.GenericXmaProfileImageWithBlurredBackgroundMedia", "createComponent");
                                        GenericXmaProfileImageWithBlurredBackgroundMedia genericXmaProfileImageWithBlurredBackgroundMedia = c183118jZ.A0B;
                                        InterfaceC22305AjS interfaceC22305AjS5 = c183118jZ.A0Z;
                                        C24750yX.A0G(interfaceC22305AjS5, 2);
                                        C138736ef c138736efAyI5 = interfaceC22305AjS5.AyI();
                                        if (c138736efAyI5 != null && (c119085j7A0y = c138736efAyI5.A0y()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) != null) {
                                            int iA042 = AbstractC165607oQ.A04(c119085j7A0y);
                                            Integer numValueOf6 = Integer.valueOf(iA042);
                                            int iA052 = AbstractC165607oQ.A05(c119085j7A0y);
                                            float f5 = (numValueOf6 == null || Integer.valueOf(iA052) == null) ? 1.0f : iA052 / iA042;
                                            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                            c26uA012.A2U();
                                            c26uA012.A2V();
                                            C29Y c29y = C29X.A02;
                                            Integer num = C0RG.A01;
                                            AbstractC49322Fi.A00(c26uA012, C61672qw.A00(null, num, 1.0f, 1));
                                            c26uA012.A0q(100.0f);
                                            c26uA012.A0V(f5);
                                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                            AbstractC49322Fi.A00(anonymousClass273A01, C61672qw.A00(C61672qw.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num, 100.0f, 0), C0RG.A00, 100.0f, 0));
                                            C53E c53eA06 = C53C.A06(c41681s6);
                                            c53eA06.A2S(C5LL.A02(strA15, null));
                                            C53G c53gA0E = AbstractC165607oQ.A0E();
                                            ((HTF) c53gA0E).A0A = ((C85Z) C273418w.A0D(genericXmaProfileImageWithBlurredBackgroundMedia.A01)).A00();
                                            c53gA0E.A01(InterfaceC84623wX.A01);
                                            AbstractC165617oR.A18(c53eA06, c53gA0E);
                                            c53eA06.A0q(100.0f);
                                            c53eA06.A0b(100.0f);
                                            c53eA06.A2O(f5);
                                            c53eA06.A0D();
                                            anonymousClass273A01.A2P(c53eA06.A00);
                                            c26uA012.A2O(anonymousClass273A01);
                                            C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                                            c57392hgA05.A2Q(AbstractC53282Ze.A00);
                                            c57392hgA05.A2R(migColorScheme);
                                            c57392hgA05.A2P(Uri.parse(strA15));
                                            c26tA0X = AbstractC165607oQ.A0X(c26uA012, c57392hgA05.A2N());
                                        }
                                        j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                } else if (i == 17 && C183118jZ.A05(c183118jZ)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.media.dxmalive.DxmaLiveMedia", "createComponent");
                                    c1gbA00 = c183118jZ.A05.A00(c41681s6, migColorScheme);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (c183118jZ.A0F == null) {
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.xma.template.core.media.grid.GenericXmaGridMedia");
                                try {
                                    try {
                                        Boolean boolBZU4 = c183118jZ.A0X.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
                                        if (boolBZU4 != null) {
                                            zA00 = boolBZU4.booleanValue();
                                        } else {
                                            int i6 = C1Y5.A00;
                                            zA00 = (AbstractC183128ja.A00 != i6 || (bool = AbstractC183128ja.A01) == null) ? AbstractC183128ja.A00(c1ye, atomicInteger, i6) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            c183118jZ.A07 = new GenericXmaGridMedia(c183118jZ.A0W, c183118jZ.A0Z, c183118jZ.A0c);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        c183118jZ.A0F = obj;
                                        long j10 = c1ye.A00;
                                        if (Systrace.A0F(j10)) {
                                            C0CT.A00(j10, -1763805368);
                                        }
                                    } catch (Exception e6) {
                                        c183118jZ.A0F = C1Y5.A03;
                                        throw e6;
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (c183118jZ.A0F != C1Y5.A03) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.xma.template.core.media.grid.GenericXmaGridMedia", "createComponent");
                                GenericXmaGridMedia genericXmaGridMedia = c183118jZ.A07;
                                FbUserSession fbUserSession4 = genericXmaGridMedia.A00;
                                if (!AnonymousClass831.A00(fbUserSession4)) {
                                    boolean z3 = AnonymousClass831.A01(fbUserSession4);
                                    InterfaceC22305AjS interfaceC22305AjS6 = genericXmaGridMedia.A01;
                                    C118275hO c118275hOAzx4 = interfaceC22305AjS6.Azx();
                                    if (c118275hOAzx4 != null && (strA0t = c118275hOAzx4.A0t(3457029)) != null && (listA0N = AbstractC18130li.A0N(strA0t, new String[]{", "}, 0)) != null && (size = listA0N.size()) != 0) {
                                        if (size == 1 || z3) {
                                            String strA0w = C18N.A0w(listA0N, 0);
                                            if (!AnonymousClass831.A00(fbUserSession4)) {
                                                boolean z4 = AnonymousClass831.A01(fbUserSession4);
                                                C138736ef c138736efAyI6 = interfaceC22305AjS6.AyI();
                                                if (c138736efAyI6 == null || (c119085j7A0y2 = c138736efAyI6.A0y()) == null) {
                                                    numValueOf = null;
                                                    if (c138736efAyI6 != null) {
                                                    }
                                                    float fA02 = numValueOf == null ? genericXmaGridMedia.A02.A02(interfaceC22305AjS6, false) / numValueOf.intValue() : 0.0f;
                                                    Float f6 = genericXmaGridMedia.A03;
                                                    float fFloatValue3 = f6 == null ? f6.floatValue() : (numValueOf == null || numValueOf2 == null) ? 1.0f : numValueOf2.intValue() / numValueOf.intValue();
                                                    C84Z c84zA062 = C84Z.A06(fbUserSession4, c41681s6, migColorScheme);
                                                    Float fValueOf2 = Float.valueOf(fA02);
                                                    C84Y c84y4 = c84zA062.A01;
                                                    c84y4.A07 = fValueOf2;
                                                    c84y4.A04 = z4 ? EnumC34131dQ.A6f : null;
                                                    c84y4.A09 = strA0w;
                                                    c84y4.A00 = fFloatValue3;
                                                    c1gbA00 = c84zA062.A2N();
                                                } else {
                                                    numValueOf = Integer.valueOf(AbstractC165607oQ.A04(c119085j7A0y2));
                                                }
                                                C119085j7 c119085j7A0y6 = c138736efAyI6.A0y();
                                                if (c119085j7A0y6 != null) {
                                                    numValueOf2 = Integer.valueOf(AbstractC165607oQ.A05(c119085j7A0y6));
                                                }
                                                if (numValueOf == null) {
                                                }
                                                Float f62 = genericXmaGridMedia.A03;
                                                if (f62 == null) {
                                                }
                                                C84Z c84zA0622 = C84Z.A06(fbUserSession4, c41681s6, migColorScheme);
                                                Float fValueOf22 = Float.valueOf(fA02);
                                                C84Y c84y42 = c84zA0622.A01;
                                                c84y42.A07 = fValueOf22;
                                                c84y42.A04 = z4 ? EnumC34131dQ.A6f : null;
                                                c84y42.A09 = strA0w;
                                                c84y42.A00 = fFloatValue3;
                                                c1gbA00 = c84zA0622.A2N();
                                            }
                                        } else {
                                            int intValue4 = c118275hOAzx4.getIntValue(-1555980818);
                                            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                                            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                                            int iMin = Math.min(3, size) - 1;
                                            int i7 = 0;
                                            for (int i8 = 0; i8 < iMin; i8++) {
                                                String str2 = (String) listA0N.get(i7);
                                                C84Z c84z2 = new C84Z(c41681s6, new C84Y());
                                                c84z2.A2P(fbUserSession4);
                                                c84z2.A2Q(migColorScheme);
                                                C84Y c84y5 = c84z2.A01;
                                                c84y5.A09 = str2;
                                                c84y5.A00 = 1.0f;
                                                c84z2.A1t(AnonymousClass277.TOP, 0.0f);
                                                c84z2.A1t(AnonymousClass277.END, 2.0f);
                                                anonymousClass273A012.A2P(c84z2.A2N());
                                                i7++;
                                            }
                                            String str3 = (String) listA0N.get(i7);
                                            C84Z c84z3 = new C84Z(c41681s6, new C84Y());
                                            c84z3.A2P(fbUserSession4);
                                            c84z3.A2Q(migColorScheme);
                                            C84Y c84y6 = c84z3.A01;
                                            c84y6.A09 = str3;
                                            c84y6.A00 = 1.0f;
                                            AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
                                            c84z3.A1t(anonymousClass2772, 0.0f);
                                            c84z3.A1t(AnonymousClass277.END, 0.0f);
                                            C1GB c1gbA2N = c84z3.A2N();
                                            int i9 = intValue4 - 3;
                                            if (i9 > 0) {
                                                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A013.A2P(c1gbA2N);
                                                if (!AnonymousClass831.A00(fbUserSession4)) {
                                                    AnonymousClass831.A01(fbUserSession4);
                                                }
                                                int iArgb = Color.argb(GenericXmaGridMedia.A05, Color.red(migColorScheme.Abf()), Color.green(migColorScheme.Abf()), Color.blue(migColorScheme.Abf()));
                                                long j11 = GenericXmaGridMedia.A06;
                                                C24750yX.A0C(c41681s6.A0E);
                                                Drawable drawableA03 = AbstractC50172Iv.A03(C2H6.A00(r14, j11), iArgb, migColorScheme.Abe());
                                                String string = c41681s6.A0C.getResources().getString(2132035607, Integer.valueOf(i9));
                                                C24750yX.A0C(string);
                                                C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                                                C28u c28u = C28u.CENTER;
                                                c26uA014.A2R(c28u);
                                                c26uA014.A2S(EnumC49622Gn.CENTER);
                                                c26uA014.A0q(100.0f);
                                                c26uA014.A0b(100.0f);
                                                c26uA014.A25(C2GD.ABSOLUTE);
                                                c26uA014.A1v(anonymousClass2772, 0.0f);
                                                c26uA014.A0C();
                                                c26uA014.A1Q(drawableA03);
                                                C26u c26uA015 = C26D.A01(c41681s6, null, 0);
                                                c26uA015.A0Y(0.0f);
                                                c26uA015.A0Z(0.0f);
                                                c26uA015.A0C();
                                                C29T c29t = C29T.A08;
                                                C29V c29v = C29V.A0G;
                                                C29Y c29y2 = C29X.A02;
                                                c26uA015.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(null, new C61692qy(C0RG.A00, c28u, 1)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
                                                c26uA014.A2O(c26uA015);
                                                anonymousClass273A013.A2P(c26uA014.A00);
                                                anonymousClass273A012.A2O(anonymousClass273A013);
                                            } else {
                                                anonymousClass273A012.A2P(c1gbA2N);
                                            }
                                            c26uA013.A2P(anonymousClass273A012.A00);
                                            c1gbA00 = c26uA013.A00;
                                        }
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            return null;
                            return c26tA0X;
                        } catch (Throwable th6) {
                            th = th6;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = 820237276;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    } catch (Exception e7) {
                        throw e7;
                    }
                    return c1gbA00;
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                    i2 = 820237276;
                    C0CT.A00(j, i2);
                    throw th;
                }
            } catch (Exception e8) {
                throw e8;
            }
            C0CT.A00(j, i2);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
