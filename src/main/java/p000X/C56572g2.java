package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageResharedFbShortsSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.2g2 */
/* loaded from: classes2.dex */
public final class C56572g2 {
    public final C273418w A00 = C273518x.A00(284);
    public final C2Pl A05 = (C2Pl) C272118f.A01(98439);
    public final C0NX A06 = (C0NX) AbstractC272018e.A05(66216);
    public final C273418w A02 = C273318u.A00(147849);
    public final C273418w A03 = C273518x.A00(83181);
    public final C273418w A01 = C273318u.A00(83179);
    public final C273418w A04 = C273518x.A00(98440);

    public static final MontageFeedbackOverlay A00(C86273zy c86273zy, int i) {
        String string = c86273zy.mResultSet.getString(i, 18);
        HashSet hashSet = new HashSet();
        MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = AbstractC56602g6.A00(c86273zy, i);
        if (!hashSet.contains("montageStickerOverlayBounds")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("montageStickerOverlayBounds");
        }
        if (string == null) {
            string = "";
        }
        return new MontageFeedbackOverlay(null, null, null, null, null, null, null, null, null, null, null, new MontageResharedFbShortsSticker(montageStickerOverlayBoundsA00, string, hashSet), null, null);
    }

    private final String A01(Long l, String str, String str2) {
        C0C9 c0c9 = (C0C9) this.A00.A00.get();
        if (l == null) {
            l = null;
        }
        return c0c9.A04(l, str, str2, false);
    }

    @NeverInline
    public static final void A02(C56572g2 c56572g2, Exception exc, String str, String str2) {
        C18960nH.A0H(AbstractC10760Rg.A0Z("MsysMontageCardConverter_", str2), str, exc);
        InterfaceC09250Jq interfaceC09250JqACl = c56572g2.A06.ACl(AbstractC10760Rg.A0Z("MsysMontageCardConverter_", str2), 13250707);
        interfaceC09250JqACl.CxF(exc);
        interfaceC09250JqACl.report();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageBucketPreview A03(C56562g1 c56562g1, int i) throws Exception {
        int i2;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C56582g3 c56582g3A04 = A04(c56562g1, i);
        if (c56582g3A04 == null) {
            return null;
        }
        MontageCard montageCardA00 = c56582g3A04.A00();
        boolean z = c56562g1.mResultSet.getBoolean(i, 50);
        boolean zBooleanValue = false;
        if (!z) {
            i2 = c56562g1.mResultSet.getBoolean(i, 46) ? 0 : 1;
        }
        boolean z2 = !z;
        this.A04.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
            Boolean nullableBoolean = c56562g1.mResultSet.getNullableBoolean(i, 49);
            if (nullableBoolean != null) {
                zBooleanValue = nullableBoolean.booleanValue();
            } else if (!z) {
                zBooleanValue = true;
            }
        } else {
            zBooleanValue = z2;
        }
        return C55052cz.A00(montageCardA00, null, null, 0, i2, i2, z, zBooleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0637: INVOKE (r8 I:X.2g2), (r3 I:java.lang.Exception), (r1 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.2g2.A02(X.2g2, java.lang.Exception, java.lang.String, java.lang.String):void A[MD:(X.2g2, java.lang.Exception, java.lang.String, java.lang.String):void (m)], block:B:526:0x0633 */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0041 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00fa A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0108 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x012e A[Catch: Exception -> 0x0632, TRY_ENTER, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0190 A[Catch: Exception -> 0x0632, TRY_ENTER, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x01b2 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x02e8 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0301 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0329 A[Catch: Exception -> 0x0632, TRY_ENTER, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0341 A[Catch: Exception -> 0x0632, TRY_ENTER, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x037d A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0416 A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x062a A[Catch: Exception -> 0x0632, TryCatch #8 {Exception -> 0x0632, blocks: (B:281:0x001f, B:283:0x002f, B:291:0x003e, B:294:0x0046, B:298:0x0050, B:303:0x00a1, B:305:0x00c7, B:318:0x00e1, B:320:0x00fa, B:321:0x00fe, B:323:0x0108, B:332:0x0120, B:333:0x0123, B:334:0x0128, B:336:0x012e, B:338:0x0158, B:341:0x0163, B:345:0x0170, B:343:0x016a, B:317:0x00da, B:310:0x00cf, B:311:0x00d2, B:395:0x02dd, B:397:0x02e8, B:408:0x02fe, B:411:0x0306, B:415:0x0310, B:417:0x031a, B:419:0x0322, B:429:0x034d, B:430:0x0358, B:422:0x0329, B:424:0x0333, B:426:0x033b, B:428:0x0341, B:410:0x0304, B:409:0x0301, B:431:0x035f, B:433:0x037d, B:435:0x039c, B:436:0x039e, B:438:0x03d4, B:439:0x03d8, B:441:0x03e7, B:442:0x03eb, B:465:0x0421, B:470:0x042f, B:472:0x047d, B:473:0x0481, B:476:0x04c4, B:478:0x04ce, B:479:0x04d2, B:489:0x04fc, B:494:0x050a, B:497:0x053e, B:501:0x0564, B:502:0x056e, B:503:0x0573, B:505:0x0589, B:507:0x0591, B:509:0x05af, B:510:0x05b6, B:511:0x05b7, B:512:0x05bb, B:513:0x05bc, B:515:0x0613, B:517:0x0617, B:519:0x061b, B:521:0x0623, B:493:0x0508, B:490:0x04ff, B:491:0x0502, B:492:0x0505, B:474:0x04bf, B:469:0x042d, B:466:0x0424, B:467:0x0427, B:468:0x042a, B:449:0x0401, B:459:0x0416, B:450:0x0404, B:458:0x0413, B:523:0x062a, B:524:0x0631, B:347:0x0190, B:350:0x01b2, B:352:0x01bc, B:353:0x01c0, B:355:0x01ca, B:356:0x01ce, B:358:0x01f1, B:360:0x01fb, B:361:0x01ff, B:363:0x0209, B:364:0x020d, B:365:0x0212, B:367:0x0230, B:369:0x023a, B:370:0x023e, B:372:0x0248, B:373:0x024c, B:374:0x0251, B:383:0x0273, B:387:0x027d, B:388:0x0282, B:390:0x02ae, B:391:0x02b2, B:393:0x02bc, B:394:0x02c0, B:293:0x0044, B:292:0x0041), top: B:547:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C56582g3 A04(C56562g1 c56562g1, int i) throws Exception {
        C56572g2 c56572g2A02;
        Attachment attachment;
        Integer nullableInteger;
        String string;
        EnumC54922cc enumC54922cc;
        StoryBackgroundInfo storyBackgroundInfo;
        EnumC55002cn enumC55002cn;
        int iOrdinal;
        String string2;
        Uri uriA04;
        C5VS c5vs;
        C5VO c5vo;
        EnumC55002cn enumC55002cn2;
        int iOrdinal2;
        String strA01;
        ImageUrl imageUrl;
        C6NL c6nl;
        int iIntValue;
        int iIntValue2;
        Uri uriA042;
        Uri uriA043;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        try {
            Integer nullableInteger2 = c56562g1.mResultSet.getNullableInteger(i, 19);
            if (nullableInteger2 != null) {
                int iIntValue3 = nullableInteger2.intValue();
                if (iIntValue3 == 0 || iIntValue3 == 1) {
                    enumC55002cn2 = EnumC55002cn.IMAGE;
                    iOrdinal2 = enumC55002cn2.ordinal();
                    if (iOrdinal2 == 2 && iOrdinal2 == 4) {
                        String string3 = c56562g1.mResultSet.getString(i, 41);
                        Long nullableLong = c56562g1.mResultSet.getNullableLong(i, 18);
                        String strA012 = A01(c56562g1.mResultSet.getNullableLong(i, 26), c56562g1.mResultSet.getString(i, 25), c56562g1.mResultSet.getString(i, 27));
                        String string4 = c56562g1.mResultSet.getString(i, 20);
                        String string5 = c56562g1.mResultSet.getString(i, 22);
                        String strA013 = A01(c56562g1.mResultSet.getNullableLong(i, 21), string4, string5);
                        attachment = null;
                        if (nullableLong != null && strA012 != null && strA013 != null) {
                            if (string3 != null) {
                                try {
                                    try {
                                        Charset charsetForName = Charset.forName("UTF-8");
                                        C24750yX.A0C(charsetForName);
                                        byte[] bytes = string3.getBytes(charsetForName);
                                        C24750yX.A0C(bytes);
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                                        try {
                                            C55504RjV c55504RjV = new C55504RjV();
                                            LruCache lruCache = C0C4.A00;
                                            C6NL c6nlCgQ = c55504RjV.CgQ(Uri.parse(""), byteArrayInputStream);
                                            byteArrayInputStream.close();
                                            c6nl = c6nlCgQ;
                                        } finally {
                                        }
                                    } catch (IOException e) {
                                        e = e;
                                        A02(this, e, "Unable to parse video manifest", "videoAttachment");
                                        c6nl = string5;
                                        String string6 = nullableLong.toString();
                                        String strValueOf = String.valueOf(c56562g1.mResultSet.getLong(i, 5));
                                        Integer nullableInteger3 = c56562g1.mResultSet.getNullableInteger(i, 23);
                                        if (nullableInteger3 != null) {
                                        }
                                        Integer nullableInteger4 = c56562g1.mResultSet.getNullableInteger(i, 24);
                                        if (nullableInteger4 != null) {
                                        }
                                        if (iIntValue == 0) {
                                        }
                                        nullableInteger = c56562g1.mResultSet.getNullableInteger(i, 19);
                                        MediaResource mediaResource = null;
                                        if (nullableInteger != null) {
                                        }
                                        UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(c56562g1.mResultSet.getLong(i, 10)));
                                        string = c56562g1.mResultSet.getString(i, 4);
                                        if (string == null) {
                                        }
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    string5 = null;
                                    A02(this, e, "Unable to parse video manifest", "videoAttachment");
                                    c6nl = string5;
                                    String string62 = nullableLong.toString();
                                    String strValueOf2 = String.valueOf(c56562g1.mResultSet.getLong(i, 5));
                                    Integer nullableInteger32 = c56562g1.mResultSet.getNullableInteger(i, 23);
                                    if (nullableInteger32 != null) {
                                    }
                                    Integer nullableInteger42 = c56562g1.mResultSet.getNullableInteger(i, 24);
                                    if (nullableInteger42 != null) {
                                    }
                                    if (iIntValue == 0) {
                                        iIntValue = 720;
                                        iIntValue2 = 1280;
                                        if (c6nl == 0) {
                                        }
                                        int i2 = (int) (i / 1000);
                                        uriA042 = C0C4.A04(strA012);
                                        if (uriA042 == null) {
                                        }
                                    }
                                    nullableInteger = c56562g1.mResultSet.getNullableInteger(i, 19);
                                    MediaResource mediaResource2 = null;
                                    if (nullableInteger != null) {
                                    }
                                    UserKey userKey2 = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(c56562g1.mResultSet.getLong(i, 10)));
                                    string = c56562g1.mResultSet.getString(i, 4);
                                    if (string == null) {
                                    }
                                }
                            } else {
                                c6nl = 0;
                            }
                            String string622 = nullableLong.toString();
                            String strValueOf22 = String.valueOf(c56562g1.mResultSet.getLong(i, 5));
                            Integer nullableInteger322 = c56562g1.mResultSet.getNullableInteger(i, 23);
                            iIntValue = nullableInteger322 != null ? nullableInteger322.intValue() : 0;
                            Integer nullableInteger422 = c56562g1.mResultSet.getNullableInteger(i, 24);
                            iIntValue2 = nullableInteger422 != null ? nullableInteger422.intValue() : 0;
                            if (iIntValue == 0 || iIntValue2 == 0) {
                                iIntValue = 720;
                                iIntValue2 = 1280;
                            }
                            int i3 = c6nl == 0 ? (int) c6nl.A04 : 6000;
                            int i22 = (int) (i3 / 1000);
                            try {
                                uriA042 = C0C4.A04(strA012);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (uriA042 == null) {
                                C24750yX.A0G(fbUserSessionA06, 0);
                                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842840594429L);
                                C54982cl c54982cl = new C54982cl(string622, strValueOf22);
                                c54982cl.A0G = string622;
                                c54982cl.A04 = EnumC55002cn.VIDEO;
                                EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                String string7 = c56562g1.mResultSet.getString(i, 27);
                                if (zAc4) {
                                    String string8 = c56562g1.mResultSet.getString(i, 33);
                                    if (string8 != null) {
                                        strA013 = string8;
                                    }
                                    try {
                                        uriA043 = C0C4.A04(strA013);
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                        uriA043 = null;
                                    }
                                } else {
                                    try {
                                        uriA043 = C0C4.A04(strA013);
                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                        uriA043 = null;
                                    }
                                }
                                VideoData videoData = new VideoData(uriA042, uriA043, enumC55022cq, null, iIntValue, iIntValue2, 0, i22, 0);
                                videoData.A02 = i3;
                                videoData.A0G = string7;
                                c54982cl.A08 = videoData;
                                c54982cl.A0K = "video/mp4";
                                attachment = new Attachment(c54982cl);
                            } else {
                                attachment = null;
                            }
                        }
                    } else {
                        strA01 = A01(c56562g1.mResultSet.getNullableLong(i, 21), c56562g1.mResultSet.getString(i, 20), c56562g1.mResultSet.getString(i, 22));
                        ImageUrl imageUrl2 = null;
                        if (strA01 != null) {
                            attachment = null;
                        } else {
                            Integer nullableInteger5 = c56562g1.mResultSet.getNullableInteger(i, 24);
                            int iIntValue4 = nullableInteger5 != null ? nullableInteger5.intValue() : 0;
                            Integer nullableInteger6 = c56562g1.mResultSet.getNullableInteger(i, 23);
                            ImageUrl imageUrl3 = new ImageUrl(iIntValue4, strA01, nullableInteger6 != null ? nullableInteger6.intValue() : 0);
                            String strA014 = A01(c56562g1.mResultSet.getNullableLong(i, 30), c56562g1.mResultSet.getString(i, 28), c56562g1.mResultSet.getString(i, 29));
                            if (strA014 != null) {
                                Integer nullableInteger7 = c56562g1.mResultSet.getNullableInteger(i, 32);
                                int iIntValue5 = nullableInteger7 != null ? nullableInteger7.intValue() : 0;
                                Integer nullableInteger8 = c56562g1.mResultSet.getNullableInteger(i, 31);
                                imageUrl = new ImageUrl(iIntValue5, strA014, nullableInteger8 != null ? nullableInteger8.intValue() : 0);
                            } else {
                                imageUrl = null;
                            }
                            String strA015 = A01(c56562g1.mResultSet.getNullableLong(i, 35), c56562g1.mResultSet.getString(i, 33), c56562g1.mResultSet.getString(i, 34));
                            if (strA015 != null) {
                                Integer nullableInteger9 = c56562g1.mResultSet.getNullableInteger(i, 37);
                                int iIntValue6 = nullableInteger9 != null ? nullableInteger9.intValue() : 0;
                                Integer nullableInteger10 = c56562g1.mResultSet.getNullableInteger(i, 36);
                                imageUrl2 = new ImageUrl(iIntValue6, strA015, nullableInteger10 != null ? nullableInteger10.intValue() : 0);
                            }
                            HashMap map = new HashMap();
                            map.put(C2d6.A02, imageUrl3);
                            map.put(C2d6.A03, imageUrl3);
                            if (imageUrl != null) {
                                map.put(C2d6.A04, imageUrl);
                            }
                            if (imageUrl2 != null) {
                                map.put(C2d6.A05, imageUrl2);
                            }
                            String strValueOf3 = String.valueOf(c56562g1.mResultSet.getNullableLong(i, 18));
                            C54982cl c54982cl2 = new C54982cl(strValueOf3, String.valueOf(c56562g1.mResultSet.getLong(i, 5)));
                            c54982cl2.A0G = strValueOf3;
                            c54982cl2.A04 = EnumC55002cn.IMAGE;
                            Integer nullableInteger11 = c56562g1.mResultSet.getNullableInteger(i, 23);
                            int iIntValue7 = nullableInteger11 != null ? nullableInteger11.intValue() : 0;
                            Integer nullableInteger12 = c56562g1.mResultSet.getNullableInteger(i, 24);
                            c54982cl2.A07 = new ImageData(new AttachmentImageMap(null, map), null, C2d9.NONQUICKCAM, "", "", iIntValue7, nullableInteger12 != null ? nullableInteger12.intValue() : 0, false);
                            c54982cl2.A0K = "image/jpg";
                            attachment = new Attachment(c54982cl2);
                        }
                    }
                } else {
                    if (iIntValue3 == 2) {
                        enumC55002cn2 = EnumC55002cn.VIDEO;
                    } else if (iIntValue3 == 3) {
                        enumC55002cn2 = EnumC55002cn.ANIMATED_IMAGE;
                    }
                    iOrdinal2 = enumC55002cn2.ordinal();
                    if (iOrdinal2 == 2) {
                        strA01 = A01(c56562g1.mResultSet.getNullableLong(i, 21), c56562g1.mResultSet.getString(i, 20), c56562g1.mResultSet.getString(i, 22));
                        ImageUrl imageUrl22 = null;
                        if (strA01 != null) {
                        }
                    }
                }
            } else {
                attachment = null;
            }
            nullableInteger = c56562g1.mResultSet.getNullableInteger(i, 19);
            MediaResource mediaResource22 = null;
            if (nullableInteger != null) {
                int iIntValue8 = nullableInteger.intValue();
                if (iIntValue8 == 0 || iIntValue8 == 1) {
                    enumC55002cn = EnumC55002cn.IMAGE;
                    iOrdinal = enumC55002cn.ordinal();
                    try {
                        if (iOrdinal == 2 && iOrdinal == 4) {
                            String string9 = c56562g1.mResultSet.getString(i, 25);
                            if (string9 != null && string9.startsWith("file://")) {
                                Uri uriA044 = C0C4.A04(string9);
                                if (uriA044 != null) {
                                    Parcelable.Creator creator = MediaResource.CREATOR;
                                    c5vs = new C5VS();
                                    c5vs.A0G = uriA044;
                                    c5vo = C5VO.A0I;
                                    c5vs.A0R = c5vo;
                                    mediaResource22 = new MediaResource(c5vs);
                                }
                            }
                        } else {
                            string2 = c56562g1.mResultSet.getString(i, 20);
                            if (string2 != null && string2.startsWith("file://")) {
                                uriA04 = C0C4.A04(string2);
                                if (uriA04 != null) {
                                    Parcelable.Creator creator2 = MediaResource.CREATOR;
                                    c5vs = new C5VS();
                                    c5vs.A0G = uriA04;
                                    c5vo = C5VO.A0G;
                                    c5vs.A0R = c5vo;
                                    mediaResource22 = new MediaResource(c5vs);
                                }
                            }
                        }
                    } catch (SecurityException | UnsupportedOperationException unused4) {
                    }
                } else {
                    if (iIntValue8 == 2) {
                        enumC55002cn = EnumC55002cn.VIDEO;
                    } else if (iIntValue8 == 3) {
                        enumC55002cn = EnumC55002cn.ANIMATED_IMAGE;
                    }
                    iOrdinal = enumC55002cn.ordinal();
                    if (iOrdinal == 2) {
                        string2 = c56562g1.mResultSet.getString(i, 20);
                        if (string2 != null) {
                            uriA04 = C0C4.A04(string2);
                            if (uriA04 != null) {
                            }
                        }
                    }
                }
            }
            UserKey userKey22 = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(c56562g1.mResultSet.getLong(i, 10)));
            string = c56562g1.mResultSet.getString(i, 4);
            if (string == null) {
                C2N6.A07(string, "userName");
                throw C0RU.createAndThrow();
            }
            MontageUser montageUser = new MontageUser(userKey22, string, 0L);
            Integer nullableInteger13 = c56562g1.mResultSet.getNullableInteger(i, 19);
            Long nullableLong2 = c56562g1.mResultSet.getNullableLong(i, 16);
            String string10 = c56562g1.mResultSet.getString(i, 15);
            if (nullableLong2 != null) {
                enumC54922cc = EnumC54922cc.A04;
            } else if (nullableInteger13 == null) {
                enumC54922cc = string10 != null ? EnumC54922cc.A05 : EnumC54922cc.A03;
            } else {
                int iIntValue9 = nullableInteger13.intValue();
                if (iIntValue9 != 0 && iIntValue9 != 1 && iIntValue9 != 3 && iIntValue9 == 2) {
                    enumC54922cc = EnumC54922cc.A06;
                }
            }
            C56582g3 c56582g3 = new C56582g3();
            c56582g3.A0R = true;
            c56582g3.A07 = enumC54922cc;
            c56582g3.A08 = montageUser;
            c56582g3.A02 = c56562g1.mResultSet.getLong(i, 0);
            c56582g3.A0I = String.valueOf(c56562g1.mResultSet.getLong(i, 5));
            c56582g3.A0M = c56562g1.mResultSet.getString(i, 8);
            Long nullableLong3 = c56562g1.mResultSet.getNullableLong(i, 12);
            c56582g3.A04 = nullableLong3 != null ? nullableLong3.longValue() : 0L;
            Integer numValueOf = Integer.valueOf(c56562g1.mResultSet.getInteger(i, 6));
            c56582g3.A01 = numValueOf != null ? numValueOf.intValue() : 0;
            int integer = c56562g1.mResultSet.getInteger(i, 7);
            c56582g3.A0L = (integer != 2 ? integer != 3 ? integer != 4 ? integer != 5 ? EnumC54942ce.A0C : EnumC54942ce.A08 : EnumC54942ce.A03 : EnumC54942ce.A0B : EnumC54942ce.A02).toString();
            c56582g3.A0K = c56562g1.mResultSet.getString(i, 47);
            c56582g3.A0H = c56562g1.mResultSet.getNullableLong(i, 13);
            c56582g3.A0N = String.valueOf(c56562g1.mResultSet.getNullableLong(i, 16));
            c56582g3.A03 = 6000L;
            c56582g3.A0T = !c56562g1.mResultSet.getBoolean(i, 46);
            c56582g3.A0S = c56562g1.mResultSet.getBoolean(i, 50);
            c56582g3.A0E = ImmutableList.m410of();
            c56582g3.A0J = null;
            Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA002);
            FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552));
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strName = enumC54922cc.name();
            boolean z = c56562g1.mResultSet.getBoolean(i, 50);
            boolean zBooleanValue = !z;
            this.A04.A00.get();
            C24750yX.A0G(fbUserSessionA062, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                Boolean nullableBoolean = c56562g1.mResultSet.getNullableBoolean(i, 49);
                zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : AnonymousClass001.A1O(z ? 1 : 0);
            }
            boolean z2 = !c56562g1.mResultSet.getBoolean(i, 46);
            String string11 = c56562g1.mResultSet.getString(i, 17);
            int integer2 = c56562g1.mResultSet.getInteger(i, 7);
            MontageActorInfo montageActorInfo = new MontageActorInfo((integer2 != 2 ? integer2 != 3 ? integer2 != 4 ? integer2 != 5 ? EnumC54942ce.A0C : EnumC54942ce.A08 : EnumC54942ce.A03 : EnumC54942ce.A0B : EnumC54942ce.A02).toString(), c56562g1.mResultSet.getString(i, 4), c56562g1.mResultSet.getString(i, 51));
            Integer nullableInteger14 = c56562g1.mResultSet.getNullableInteger(i, 38);
            Integer nullableInteger15 = c56562g1.mResultSet.getNullableInteger(i, 39);
            Integer nullableInteger16 = c56562g1.mResultSet.getNullableInteger(i, 40);
            if (nullableInteger14 == null || nullableInteger15 == null) {
                storyBackgroundInfo = null;
            } else {
                C56592g5 c56592g5 = new C56592g5();
                c56592g5.A00(ImmutableList.m412of((Object) AbstractC56602g6.A01(nullableInteger14.intValue()), (Object) AbstractC56602g6.A01(nullableInteger15.intValue())));
                c56592g5.A01("TOP_BOTTOM");
                if (nullableInteger16 != null) {
                    c56592g5.A02 = AbstractC56602g6.A01(nullableInteger16.intValue());
                }
                storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
            }
            Float fValueOf = Float.valueOf((float) c56562g1.mResultSet.getDouble(i, 3));
            if (c56562g1.mResultSet.getString(i, 48) != null) {
                String string12 = c56562g1.mResultSet.getString(i, 48);
                if (string12 == null) {
                    throw AnonymousClass001.A0O();
                }
                Locale locale = Locale.ROOT;
                C24750yX.A0D(locale);
                String upperCase = string12.toUpperCase(locale);
                C24750yX.A0C(upperCase);
                immutableListM410of2 = ImmutableList.copyOf((Collection) AbstractC18130li.A0N(upperCase, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0));
                if (immutableListM410of2 == null) {
                    C2N6.A07(immutableListM410of2, "reshareIntents");
                    throw C0RU.createAndThrow();
                }
            }
            c56582g3.A0A = new MontageMetadata(null, null, null, storyBackgroundInfo, montageActorInfo, null, null, immutableListM410of, immutableListM410of2, null, null, null, fValueOf, null, null, null, null, null, string11, null, strName, null, null, null, zBooleanValue, zBooleanValue, zBooleanValue, false, false, false, false, z, z2, false);
            c56582g3.A05 = null;
            c56582g3.A0C = ImmutableList.m410of();
            c56582g3.A0F = new ImmutableMap.Builder(4).build();
            String string13 = c56562g1.mResultSet.getString(i, 15);
            if (string13 != null && enumC54922cc == EnumC54922cc.A05) {
                c56582g3.A0O = string13;
            }
            if (attachment != null) {
                c56582g3.A0B = ImmutableList.m411of((Object) attachment);
            }
            if (mediaResource22 != null) {
                c56582g3.A0C = ImmutableList.m411of((Object) mediaResource22);
            }
            return c56582g3;
        } catch (Exception e3) {
            A02(c56572g2A02, e3, "Failed to convert to montage card builder", "convertToMontageCardBuilder");
            if (C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                return null;
            }
            throw e3;
        }
    }

    public final ImmutableList A05(ImmutableList immutableList) throws Exception {
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C4GG it = immutableList.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                MontageCard montageCard = (MontageCard) it.next();
                Long lValueOf = Long.valueOf(montageCard.A03);
                ImmutableList.Builder builder2 = (ImmutableList.Builder) linkedHashMap.get(lValueOf);
                if (builder2 == null) {
                    builder2 = new ImmutableList.Builder();
                    linkedHashMap.put(lValueOf, builder2);
                }
                builder2.add((Object) montageCard);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                ImmutableList.Builder builder3 = (ImmutableList.Builder) entry.getValue();
                HashSet hashSet = new HashSet();
                ImmutableList.m410of();
                ImmutableList immutableListBuild = builder3.build();
                if (immutableListBuild == null) {
                    C2N6.A07(immutableListBuild, "cards");
                    throw C0RU.createAndThrow();
                }
                ImmutableList immutableListM410of = ImmutableList.m410of();
                if (!hashSet.contains("seenByUserList")) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    hashSet = hashSet2;
                    hashSet2.add("seenByUserList");
                }
                builder.add((Object) new MontageBucketInfo(immutableListBuild, immutableListM410of, hashSet, 1, jLongValue, true));
            }
        } catch (Exception e) {
            A02(this, e, "Failed to convert to montage bucket infos", "convertToMontageBucketInfos");
            C1BN.A0C();
            if (!C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                throw e;
            }
        }
        ImmutableList immutableListBuild2 = builder.build();
        C24750yX.A0C(immutableListBuild2);
        return immutableListBuild2;
    }
}
