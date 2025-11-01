package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.plugins.threadview.orcavideomessageattachment.OrcaVideoMessageAttachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messagemetadata.types.p2ppayments.P2PPaymentMetadata;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.plugins.threadview.messageattachment.ImagesMessageAttachment;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.messagecontent.PostSendFrictionMessageContentImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.messagecontentinterfacespec.CensoredBlockeeMessageContentImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6T9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6T9 {
    public C0X0 A00;
    public C134776Tz A01;
    public C6ZT A02;
    public C135486Wt A03;
    public C6E6 A04;
    public C4H5 A05;
    public boolean A06;
    public final SparseArray A07;
    public final C273418w A08;
    public final C41681s6 A09;
    public final InterfaceC165037nE A0A;
    public final C6T5 A0B;
    public final C6TD A0C;
    public final InterfaceC163747kx A0D;

    /* JADX WARN: Removed duplicated region for block: B:74:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6T9(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC165037nE interfaceC165037nE, C6T5 c6t5, InterfaceC163747kx interfaceC163747kx, C6T8 c6t8) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        C24750yX.A0G(interfaceC163747kx, 4);
        C24750yX.A0G(interfaceC165037nE, 5);
        C24750yX.A0G(fbUserSession, 7);
        this.A0B = c6t5;
        this.A0D = interfaceC163747kx;
        this.A0A = interfaceC165037nE;
        this.A08 = C273318u.A00(68234);
        this.A09 = new C41681s6(context);
        C6TD c6td = null;
        C6TB c6tb = ((C6TA) C1Y5.A00("com_facebook_messaging_threadview_messagelist_binders_plugins_interfaces_messagecomponentbinder_MessageBinderProviderInterfaceSpec", "MessageBinderProvider", new Object[]{context, abstractC90674Kz, c6t8})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6tb.A04;
        c1ye.A05("messaging.threadview.messagelist.binders.messagecomponentbinder.MessageBinderProviderInterfaceSpec", "createMessageBinder");
        try {
            if (c6tb.A00 != null) {
                if (c6tb.A00 != C1Y5.A03) {
                }
                c1ye.A00();
                this.A0C = c6td;
                this.A07 = new SparseArray();
                return;
            }
            try {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.threadview.messagelist.binders.messagecomponentbinder.defaultmessagecomponentbinder.DefaultMessageBinderProvider");
                try {
                    Boolean boolBZU = c6tb.A02.BZU("com.facebook.messaging.threadview.messagelist.binders.plugins.messagecomponentbinder.ThreadviewMessagelistBindersMessagecomponentbinderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = C6TC.A00;
                        if (i3 != i2 || (bool = C6TC.A01) == null) {
                            if (C6TC.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.messagelist.binders.messagecomponentbinder.ThreadviewMessagelistBindersMessagecomponentbinderKillSwitch");
                                try {
                                    try {
                                        C6TC.A01 = true;
                                        C6TC.A00 = i2;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = C6TC.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    c6tb.A00 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, -1763805368);
                    }
                    if (c6tb.A00 != C1Y5.A03) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.threadview.messagelist.binders.messagecomponentbinder.defaultmessagecomponentbinder.DefaultMessageBinderProvider", "createMessageBinder");
                            try {
                                Context context2 = c6tb.A01;
                                AbstractC90674Kz abstractC90674Kz2 = c6tb.A03;
                                C6T8 c6t82 = c6tb.A05;
                                C24750yX.A0G(context2, 2);
                                C24750yX.A0G(abstractC90674Kz2, 3);
                                C24750yX.A0G(c6t82, 4);
                                AbstractC272018e.A0F((HTL) AbstractC272018e.A05(213));
                                try {
                                    c6td = new C6TD(context2, fbUserSession, abstractC90674Kz2, interfaceC163747kx, c6t82);
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                } finally {
                                    AbstractC272018e.A0D();
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    c1ye.A00();
                    this.A0C = c6td;
                    this.A07 = new SparseArray();
                    return;
                } catch (Exception e3) {
                    c6tb.A00 = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }

    public static C178398a6 A00(FbUserSession fbUserSession, C41681s6 c41681s6, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, Capabilities capabilities) {
        C178398a6 c178398a6A05 = C8a5.A05(c41681s6);
        c178398a6A05.A2Q(fbUserSession);
        c178398a6A05.A2X(c181488gO);
        c178398a6A05.A2Y(enumC182458iJ);
        c178398a6A05.A2Z(capabilities);
        c178398a6A05.A2W(C178368a2.A06);
        return c178398a6A05;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0723, code lost:
    
        if (r0 == 3) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x1023, code lost:
    
        if (r9 != null) goto L491;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x047e A[Catch: all -> 0x1509, TRY_LEAVE, TryCatch #18 {all -> 0x1509, blocks: (B:13:0x00eb, B:15:0x00f3, B:21:0x017e, B:138:0x0464, B:140:0x0478, B:142:0x047e, B:27:0x018b, B:150:0x04b7, B:151:0x04ba, B:30:0x0195, B:32:0x0199, B:47:0x01e5, B:44:0x01db, B:48:0x01e8, B:50:0x01ee, B:136:0x045c, B:55:0x022c, B:58:0x0236, B:60:0x023a, B:84:0x02a4, B:81:0x029a, B:85:0x02a7, B:87:0x02ab, B:89:0x02e4, B:95:0x02f1, B:98:0x02fb, B:100:0x02ff, B:128:0x0373, B:125:0x0366, B:129:0x0376, B:131:0x037a, B:133:0x0453, B:147:0x04ac, B:101:0x030b, B:103:0x0313, B:113:0x0332, B:115:0x033d, B:117:0x0347, B:119:0x035c, B:120:0x035e, B:104:0x0318, B:106:0x031e, B:108:0x0322, B:109:0x0327, B:122:0x0362, B:123:0x0364, B:132:0x0383, B:145:0x04aa, B:51:0x01f7, B:53:0x022a, B:88:0x02b4, B:93:0x02ef, B:16:0x00fc, B:20:0x016e, B:19:0x0163, B:25:0x0189, B:61:0x0249, B:63:0x0251, B:73:0x0270, B:75:0x0290, B:76:0x0292, B:64:0x0256, B:66:0x025c, B:68:0x0260, B:69:0x0265, B:78:0x0296, B:79:0x0298, B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:643:0x00eb, inners: #3, #8, #9, #11, #19, #27, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0a23 A[Catch: Exception -> 0x1152, all -> 0x1154, TRY_LEAVE, TryCatch #25 {all -> 0x1154, blocks: (B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:649:0x0929, outer: #2, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0b57  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0d9f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d1 A[Catch: Exception -> 0x01d4, all -> 0x01da, TRY_LEAVE, TryCatch #28 {all -> 0x01da, blocks: (B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:647:0x01a2, outer: #18, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0dcc A[Catch: all -> 0x1164, TRY_LEAVE, TryCatch #2 {all -> 0x1164, blocks: (B:280:0x0925, B:282:0x092b, B:309:0x0a50, B:431:0x0ed7, B:492:0x1030, B:494:0x1036, B:496:0x1045, B:497:0x104d, B:499:0x1053, B:502:0x1063, B:504:0x1069, B:507:0x1079, B:509:0x107f, B:512:0x108f, B:514:0x1095, B:518:0x10b3, B:520:0x10b9, B:522:0x10f8, B:532:0x1119, B:534:0x111f, B:527:0x1102, B:544:0x1160, B:545:0x1163, B:541:0x1155, B:312:0x0a5a, B:314:0x0a60, B:316:0x0a90, B:342:0x0bc3, B:318:0x0a9a, B:320:0x0aa0, B:429:0x0ecf, B:322:0x0afc, B:324:0x0b02, B:331:0x0b9a, B:334:0x0ba4, B:336:0x0baa, B:345:0x0bcd, B:347:0x0bd3, B:363:0x0cff, B:366:0x0d09, B:368:0x0d0f, B:370:0x0d46, B:373:0x0d50, B:375:0x0d54, B:410:0x0dc5, B:407:0x0dbb, B:411:0x0dc8, B:413:0x0dcc, B:426:0x0ec6, B:432:0x0edf, B:434:0x0ee3, B:458:0x0f36, B:455:0x0f29, B:459:0x0f39, B:461:0x0f3d, B:487:0x1017, B:435:0x0eef, B:437:0x0ef7, B:447:0x0f16, B:449:0x0f1f, B:450:0x0f21, B:438:0x0efc, B:440:0x0f02, B:442:0x0f06, B:443:0x0f0b, B:452:0x0f25, B:453:0x0f27, B:376:0x0d60, B:378:0x0d68, B:394:0x0da1, B:396:0x0daa, B:397:0x0dac, B:379:0x0d6d, B:381:0x0d73, B:383:0x0d77, B:384:0x0d7c, B:390:0x0d96, B:387:0x0d82, B:389:0x0d93, B:401:0x0db2, B:402:0x0db5, B:404:0x0db7, B:405:0x0db9, B:521:0x10c2, B:525:0x1100, B:315:0x0a69, B:340:0x0bc1, B:337:0x0bb3, B:338:0x0bbf, B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:624:0x0925, inners: #6, #13, #16, #17, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0edf A[Catch: all -> 0x1164, TryCatch #2 {all -> 0x1164, blocks: (B:280:0x0925, B:282:0x092b, B:309:0x0a50, B:431:0x0ed7, B:492:0x1030, B:494:0x1036, B:496:0x1045, B:497:0x104d, B:499:0x1053, B:502:0x1063, B:504:0x1069, B:507:0x1079, B:509:0x107f, B:512:0x108f, B:514:0x1095, B:518:0x10b3, B:520:0x10b9, B:522:0x10f8, B:532:0x1119, B:534:0x111f, B:527:0x1102, B:544:0x1160, B:545:0x1163, B:541:0x1155, B:312:0x0a5a, B:314:0x0a60, B:316:0x0a90, B:342:0x0bc3, B:318:0x0a9a, B:320:0x0aa0, B:429:0x0ecf, B:322:0x0afc, B:324:0x0b02, B:331:0x0b9a, B:334:0x0ba4, B:336:0x0baa, B:345:0x0bcd, B:347:0x0bd3, B:363:0x0cff, B:366:0x0d09, B:368:0x0d0f, B:370:0x0d46, B:373:0x0d50, B:375:0x0d54, B:410:0x0dc5, B:407:0x0dbb, B:411:0x0dc8, B:413:0x0dcc, B:426:0x0ec6, B:432:0x0edf, B:434:0x0ee3, B:458:0x0f36, B:455:0x0f29, B:459:0x0f39, B:461:0x0f3d, B:487:0x1017, B:435:0x0eef, B:437:0x0ef7, B:447:0x0f16, B:449:0x0f1f, B:450:0x0f21, B:438:0x0efc, B:440:0x0f02, B:442:0x0f06, B:443:0x0f0b, B:452:0x0f25, B:453:0x0f27, B:376:0x0d60, B:378:0x0d68, B:394:0x0da1, B:396:0x0daa, B:397:0x0dac, B:379:0x0d6d, B:381:0x0d73, B:383:0x0d77, B:384:0x0d7c, B:390:0x0d96, B:387:0x0d82, B:389:0x0d93, B:401:0x0db2, B:402:0x0db5, B:404:0x0db7, B:405:0x0db9, B:521:0x10c2, B:525:0x1100, B:315:0x0a69, B:340:0x0bc1, B:337:0x0bb3, B:338:0x0bbf, B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:624:0x0925, inners: #6, #13, #16, #17, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0f14  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0f91  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0fa5  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0fab A[Catch: Exception -> 0x1152, all -> 0x1154, TryCatch #25 {all -> 0x1154, blocks: (B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:649:0x0929, outer: #2, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0fb0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0fcf A[Catch: Exception -> 0x1152, all -> 0x1154, TryCatch #25 {all -> 0x1154, blocks: (B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:649:0x0929, outer: #2, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0fe2 A[Catch: Exception -> 0x1152, all -> 0x1154, TryCatch #25 {all -> 0x1154, blocks: (B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:649:0x0929, outer: #2, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:485:0x1003 A[Catch: Exception -> 0x1152, all -> 0x1154, TryCatch #25 {all -> 0x1154, blocks: (B:283:0x0934, B:285:0x095a, B:286:0x095c, B:293:0x0972, B:295:0x0976, B:297:0x097a, B:298:0x0989, B:303:0x0993, B:305:0x09dd, B:307:0x09e6, B:308:0x0a23, B:301:0x098e, B:539:0x1153, B:321:0x0aa9, B:325:0x0b0b, B:327:0x0b4d, B:330:0x0b59, B:348:0x0bdc, B:350:0x0c74, B:352:0x0c78, B:353:0x0c7a, B:355:0x0ce0, B:357:0x0ce6, B:359:0x0cea, B:361:0x0cf0, B:362:0x0cfb, B:369:0x0d18, B:414:0x0dd5, B:416:0x0e2c, B:417:0x0e35, B:419:0x0e3b, B:421:0x0e59, B:424:0x0e6c, B:425:0x0eaa, B:462:0x0f46, B:464:0x0f87, B:466:0x0f8b, B:469:0x0f93, B:471:0x0f97, B:473:0x0f9b, B:476:0x0fa7, B:478:0x0fab, B:481:0x0fb2, B:482:0x0fcf, B:484:0x0fe2, B:486:0x1014, B:485:0x1003), top: B:649:0x0929, outer: #2, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ee A[Catch: all -> 0x1509, TRY_LEAVE, TryCatch #18 {all -> 0x1509, blocks: (B:13:0x00eb, B:15:0x00f3, B:21:0x017e, B:138:0x0464, B:140:0x0478, B:142:0x047e, B:27:0x018b, B:150:0x04b7, B:151:0x04ba, B:30:0x0195, B:32:0x0199, B:47:0x01e5, B:44:0x01db, B:48:0x01e8, B:50:0x01ee, B:136:0x045c, B:55:0x022c, B:58:0x0236, B:60:0x023a, B:84:0x02a4, B:81:0x029a, B:85:0x02a7, B:87:0x02ab, B:89:0x02e4, B:95:0x02f1, B:98:0x02fb, B:100:0x02ff, B:128:0x0373, B:125:0x0366, B:129:0x0376, B:131:0x037a, B:133:0x0453, B:147:0x04ac, B:101:0x030b, B:103:0x0313, B:113:0x0332, B:115:0x033d, B:117:0x0347, B:119:0x035c, B:120:0x035e, B:104:0x0318, B:106:0x031e, B:108:0x0322, B:109:0x0327, B:122:0x0362, B:123:0x0364, B:132:0x0383, B:145:0x04aa, B:51:0x01f7, B:53:0x022a, B:88:0x02b4, B:93:0x02ef, B:16:0x00fc, B:20:0x016e, B:19:0x0163, B:25:0x0189, B:61:0x0249, B:63:0x0251, B:73:0x0270, B:75:0x0290, B:76:0x0292, B:64:0x0256, B:66:0x025c, B:68:0x0260, B:69:0x0265, B:78:0x0296, B:79:0x0298, B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:643:0x00eb, inners: #3, #8, #9, #11, #19, #27, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:561:0x12f0 A[PHI: r19
      0x12f0: PHI (r19v5 X.8Zr) = (r19v3 X.8Zr), (r19v2 X.8Zr), (r19v2 X.8Zr), (r19v2 X.8Zr) binds: [B:558:0x12ea, B:276:0x08f3, B:560:0x12ed, B:490:0x1023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:583:0x13e6  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x13eb  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1461  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0236 A[Catch: all -> 0x1509, TryCatch #18 {all -> 0x1509, blocks: (B:13:0x00eb, B:15:0x00f3, B:21:0x017e, B:138:0x0464, B:140:0x0478, B:142:0x047e, B:27:0x018b, B:150:0x04b7, B:151:0x04ba, B:30:0x0195, B:32:0x0199, B:47:0x01e5, B:44:0x01db, B:48:0x01e8, B:50:0x01ee, B:136:0x045c, B:55:0x022c, B:58:0x0236, B:60:0x023a, B:84:0x02a4, B:81:0x029a, B:85:0x02a7, B:87:0x02ab, B:89:0x02e4, B:95:0x02f1, B:98:0x02fb, B:100:0x02ff, B:128:0x0373, B:125:0x0366, B:129:0x0376, B:131:0x037a, B:133:0x0453, B:147:0x04ac, B:101:0x030b, B:103:0x0313, B:113:0x0332, B:115:0x033d, B:117:0x0347, B:119:0x035c, B:120:0x035e, B:104:0x0318, B:106:0x031e, B:108:0x0322, B:109:0x0327, B:122:0x0362, B:123:0x0364, B:132:0x0383, B:145:0x04aa, B:51:0x01f7, B:53:0x022a, B:88:0x02b4, B:93:0x02ef, B:16:0x00fc, B:20:0x016e, B:19:0x0163, B:25:0x0189, B:61:0x0249, B:63:0x0251, B:73:0x0270, B:75:0x0290, B:76:0x0292, B:64:0x0256, B:66:0x025c, B:68:0x0260, B:69:0x0265, B:78:0x0296, B:79:0x0298, B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:643:0x00eb, inners: #3, #8, #9, #11, #19, #27, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x1466  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x14f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ab A[Catch: all -> 0x1509, TRY_LEAVE, TryCatch #18 {all -> 0x1509, blocks: (B:13:0x00eb, B:15:0x00f3, B:21:0x017e, B:138:0x0464, B:140:0x0478, B:142:0x047e, B:27:0x018b, B:150:0x04b7, B:151:0x04ba, B:30:0x0195, B:32:0x0199, B:47:0x01e5, B:44:0x01db, B:48:0x01e8, B:50:0x01ee, B:136:0x045c, B:55:0x022c, B:58:0x0236, B:60:0x023a, B:84:0x02a4, B:81:0x029a, B:85:0x02a7, B:87:0x02ab, B:89:0x02e4, B:95:0x02f1, B:98:0x02fb, B:100:0x02ff, B:128:0x0373, B:125:0x0366, B:129:0x0376, B:131:0x037a, B:133:0x0453, B:147:0x04ac, B:101:0x030b, B:103:0x0313, B:113:0x0332, B:115:0x033d, B:117:0x0347, B:119:0x035c, B:120:0x035e, B:104:0x0318, B:106:0x031e, B:108:0x0322, B:109:0x0327, B:122:0x0362, B:123:0x0364, B:132:0x0383, B:145:0x04aa, B:51:0x01f7, B:53:0x022a, B:88:0x02b4, B:93:0x02ef, B:16:0x00fc, B:20:0x016e, B:19:0x0163, B:25:0x0189, B:61:0x0249, B:63:0x0251, B:73:0x0270, B:75:0x0290, B:76:0x0292, B:64:0x0256, B:66:0x025c, B:68:0x0260, B:69:0x0265, B:78:0x0296, B:79:0x0298, B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:643:0x00eb, inners: #3, #8, #9, #11, #19, #27, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02fb A[Catch: all -> 0x1509, TryCatch #18 {all -> 0x1509, blocks: (B:13:0x00eb, B:15:0x00f3, B:21:0x017e, B:138:0x0464, B:140:0x0478, B:142:0x047e, B:27:0x018b, B:150:0x04b7, B:151:0x04ba, B:30:0x0195, B:32:0x0199, B:47:0x01e5, B:44:0x01db, B:48:0x01e8, B:50:0x01ee, B:136:0x045c, B:55:0x022c, B:58:0x0236, B:60:0x023a, B:84:0x02a4, B:81:0x029a, B:85:0x02a7, B:87:0x02ab, B:89:0x02e4, B:95:0x02f1, B:98:0x02fb, B:100:0x02ff, B:128:0x0373, B:125:0x0366, B:129:0x0376, B:131:0x037a, B:133:0x0453, B:147:0x04ac, B:101:0x030b, B:103:0x0313, B:113:0x0332, B:115:0x033d, B:117:0x0347, B:119:0x035c, B:120:0x035e, B:104:0x0318, B:106:0x031e, B:108:0x0322, B:109:0x0327, B:122:0x0362, B:123:0x0364, B:132:0x0383, B:145:0x04aa, B:51:0x01f7, B:53:0x022a, B:88:0x02b4, B:93:0x02ef, B:16:0x00fc, B:20:0x016e, B:19:0x0163, B:25:0x0189, B:61:0x0249, B:63:0x0251, B:73:0x0270, B:75:0x0290, B:76:0x0292, B:64:0x0256, B:66:0x025c, B:68:0x0260, B:69:0x0265, B:78:0x0296, B:79:0x0298, B:33:0x01a2, B:35:0x01ac, B:37:0x01cc, B:38:0x01ce, B:39:0x01d1, B:41:0x01d5, B:42:0x01d9), top: B:643:0x00eb, inners: #3, #8, #9, #11, #19, #27, #28 }] */
    /* JADX WARN: Type inference failed for: r0v226, types: [X.8W4] */
    /* JADX WARN: Type inference failed for: r0v236, types: [X.8W5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C178278Zr A01(final InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, InterfaceC22325Ajm interfaceC22325Ajm, C181488gO c181488gO, C6ZV c6zv, Capabilities capabilities, boolean z) throws PackageManager.NameNotFoundException {
        InterfaceC163777l0 interfaceC163777l0A00;
        Object obj;
        Object obj2;
        C178278Zr c178278ZrA03;
        C1GB c1gbA2N;
        boolean z2;
        C1GB c1gb;
        C186278pj c186278pj;
        Integer num;
        C1GB c1gbA2N2;
        FbUserSession fbUserSession;
        C1GB c1gb2;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        boolean z3;
        VideoAttachmentData videoAttachmentData;
        boolean z4;
        Integer num2;
        VideoAttachmentData videoAttachmentData2;
        boolean zA00;
        Boolean bool2;
        boolean[] zArr;
        String str;
        InterfaceC21999Adw interfaceC21999Adw;
        boolean z5;
        boolean zA0F;
        ThreadKey threadKey;
        C178278Zr c178278ZrA032;
        Integer num3;
        FNC fnc;
        long j2;
        long j3;
        boolean zA002;
        Boolean bool3;
        boolean zA003;
        Boolean bool4;
        int i2;
        C1GB c1gbA2N3;
        C1GB c1gb3;
        C1GB c1gbA2N4;
        C1GB c1gb4;
        SparseArray sparseArray;
        boolean zA0F2;
        C178488aG c178488aGA00 = null;
        boolean z6 = false;
        C6TD c6td = this.A0C;
        if (c6td != null) {
            final C41681s6 c41681s6 = this.A09;
            C6ZT c6zt = this.A02;
            InterfaceC165037nE interfaceC165037nE = this.A0A;
            C6T5 c6t5 = this.A0B;
            C0X0 c0x0 = this.A00;
            if (c0x0 == null) {
                throw AnonymousClass001.A0O();
            }
            C135486Wt c135486Wt = this.A03;
            C6E6 c6e6 = this.A04;
            boolean z7 = this.A06;
            C4H5 c4h5 = this.A05;
            C134776Tz c134776Tz = this.A01;
            C24750yX.A0G(c41681s6, 0);
            C24750yX.A0G(c181488gO, 3);
            C24750yX.A0G(c6t5, 9);
            Message message = c181488gO.A03;
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR == null) {
                interfaceC163777l0A00 = null;
            } else {
                C140846iN c140846iN = (C140846iN) AbstractC93744aC.A0c(c6td.A03, 1, 66562);
                c6td.A06.get();
                interfaceC163777l0A00 = c140846iN.A00(interfaceC22304AjR.BG0());
            }
            if (c6td.A0N.BWp(c181488gO, interfaceC163777l0A00)) {
                C0M4 c0m4 = c6td.A0K.A00;
                EnumC182458iJ enumC182458iJA00 = ((C6TM) c0m4.get()).A00(c181488gO);
                Context context = c41681s6.A0C;
                FbUserSession fbUserSession2 = c6td.A04;
                AbstractC90674Kz abstractC90674Kz = c6td.A05;
                C8ZX c8zx = ((C8ZW) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_content_MessageContentInterfaceSpec", "All", new Object[]{context, fbUserSession2, abstractC90674Kz, c181488gO, enumC182458iJA00, capabilities, interfaceC22325Ajm, c6zv, c6zt, interfaceC165037nE, c0x0})).A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c8zx.A09;
                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "getItem");
                try {
                    if (C8ZX.A00(c8zx)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.deletemessage.unsend.messagecontent.UnsendMessageContent", "getItem");
                        try {
                            try {
                                FbUserSession fbUserSession3 = c8zx.A06;
                                InterfaceC22325Ajm interfaceC22325Ajm2 = c8zx.A0B;
                                C6ZV c6zv2 = c8zx.A0F;
                                C181488gO c181488gO2 = c8zx.A0D;
                                EnumC182458iJ enumC182458iJ = c8zx.A0E;
                                Capabilities capabilities2 = c8zx.A0G;
                                InterfaceC165037nE interfaceC165037nE2 = c8zx.A0A;
                                C0X0 c0x02 = c8zx.A05;
                                AbstractC90674Kz abstractC90674Kz2 = c8zx.A08;
                                C24750yX.A0G(fbUserSession3, 2);
                                C24750yX.A0G(interfaceC22325Ajm2, 3);
                                C24750yX.A0G(c181488gO2, 5);
                                C24750yX.A0G(enumC182458iJ, 6);
                                C24750yX.A0G(capabilities2, 7);
                                C24750yX.A0G(interfaceC165037nE2, 8);
                                C24750yX.A0G(c0x02, 9);
                                C24750yX.A0G(abstractC90674Kz2, 10);
                                C178398a6 c178398a6A00 = A00(fbUserSession3, c41681s6, c181488gO2, enumC182458iJ, capabilities2);
                                c178398a6A00.A2S(new C96R(fbUserSession3, interfaceC187048r6, c181488gO2, false, false));
                                c178398a6A00.A2T(interfaceC187048r6);
                                c178398a6A00.A2V(interfaceC22325Ajm2);
                                c178398a6A00.A01.A0K = c6zv2;
                                c178398a6A00.A2U(interfaceC165037nE2);
                                String str2 = c181488gO2.A03.A1f;
                                if (str2 == null) {
                                    sparseArray = null;
                                } else {
                                    sparseArray = new SparseArray(1);
                                    sparseArray.put(R.id._name_removed__res_0x7f0b0df1, str2);
                                }
                                c178398a6A00.A1S(sparseArray);
                                c178398a6A00.A2P(c0x02);
                                c178398a6A00.A2R(abstractC90674Kz2);
                                c178398a6A00.A2F(false);
                                C1GB c1gbA2N5 = c178398a6A00.A2N();
                                if (zA0F2) {
                                    c1gb4 = c1gbA2N5;
                                    C0CT.A00(j3, 820237276);
                                    c1gb3 = c1gb4;
                                }
                                c1ye.A00();
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "shouldWrapRowWithGestureListener");
                                if (C8ZX.A00(c8zx)) {
                                    c1ye.A00();
                                    c1gbA2N4 = c1gb3;
                                } else {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.deletemessage.unsend.messagecontent.UnsendMessageContent", "shouldWrapRowWithGestureListener");
                                    AbstractC93754aD.A11(j3);
                                    c1ye.A00();
                                    C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
                                    c178498aHA05.A2P(fbUserSession2);
                                    c178498aHA05.A2Q(c1gb3);
                                    c178498aHA05.A2S(c181488gO);
                                    c178498aHA05.A2R(interfaceC22325Ajm);
                                    c1gbA2N4 = c178498aHA05.A2N();
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "uiThreadOnly");
                                c1gbA2N3 = c1gbA2N4;
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j2 = c1ye.A00;
                            if (!Systrace.A0F(j2)) {
                                throw th;
                            }
                            i2 = 820237276;
                            C0CT.A00(j2, i2);
                            throw th;
                        }
                    } else if (c8zx.A01 == null) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.messagecontentinterfacespec.CensoredBlockeeMessageContentImplementation");
                        try {
                            try {
                                if (C18Q.A0f(c8zx.A07, c1ye, atomicIntegerA15)) {
                                    C181488gO c181488gO3 = c8zx.A0D;
                                    FbUserSession fbUserSession4 = c8zx.A06;
                                    Context context2 = c8zx.A04;
                                    C24750yX.A0G(c181488gO3, 0);
                                    C24750yX.A0G(fbUserSession4, 1);
                                    C24750yX.A0G(context2, 2);
                                    Object obj3 = ((C182088hX) C28231Dh.A01(context2, 68367)).A01(fbUserSession4, c181488gO3, null) ? C1Y5.A02 : C1Y5.A03;
                                    c8zx.A01 = obj3;
                                    C18P.A17(c1ye);
                                    obj = c8zx.A01;
                                    obj2 = C1Y5.A03;
                                    if (obj == obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.messagecontentinterfacespec.CensoredBlockeeMessageContentImplementation", "getItem");
                                        try {
                                            try {
                                                C1GB c1gbA00 = CensoredBlockeeMessageContentImplementation.A00(c8zx.A05, c8zx.A06, c8zx.A08, c41681s6, interfaceC187048r6, c8zx.A0A, c8zx.A0B, c8zx.A0C, c8zx.A0D, c8zx.A0E, c8zx.A0F, c8zx.A0G);
                                                j3 = c1ye.A00;
                                                c1gb4 = c1gbA00;
                                                c1gb3 = c1gbA00;
                                                if (Systrace.A0F(j3)) {
                                                    C0CT.A00(j3, 820237276);
                                                    c1gb3 = c1gb4;
                                                }
                                                c1ye.A00();
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "shouldWrapRowWithGestureListener");
                                                if (C8ZX.A00(c8zx)) {
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "uiThreadOnly");
                                                c1gbA2N3 = c1gbA2N4;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j2 = c1ye.A00;
                                                if (!Systrace.A0F(j2)) {
                                                    throw th;
                                                }
                                                i2 = 820237276;
                                                C0CT.A00(j2, i2);
                                                throw th;
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } else if (c8zx.A00 == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        String strA00 = AbstractC165597oP.A00(176);
                                        c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.messagecontent.PostSendFrictionMessageContentImplementation");
                                        try {
                                            try {
                                                Boolean boolBZU = c8zx.A07.BZU(strA00);
                                                if (boolBZU != null) {
                                                    zA003 = boolBZU.booleanValue();
                                                } else {
                                                    int i3 = C1Y5.A00;
                                                    zA003 = (AbstractC183668kc.A00 != i3 || (bool4 = AbstractC183668kc.A01) == null) ? AbstractC183668kc.A00(c1ye, atomicIntegerA15, i3) : bool4.booleanValue();
                                                }
                                                if (zA003) {
                                                    FbUserSession fbUserSession5 = c8zx.A06;
                                                    C181488gO c181488gO4 = c8zx.A0D;
                                                    Context context3 = c8zx.A04;
                                                    C24750yX.A0G(fbUserSession5, 0);
                                                    C24750yX.A0G(c181488gO4, 1);
                                                    C24750yX.A0G(context3, 2);
                                                    Object obj4 = ((C182098hY) C28231Dh.A01(context3, 66930)).A00(fbUserSession5, c181488gO4, null) ? C1Y5.A02 : obj2;
                                                    c8zx.A00 = obj4;
                                                    C18P.A17(c1ye);
                                                    if (c8zx.A00 == obj2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.messagecontent.PostSendFrictionMessageContentImplementation", "getItem");
                                                        try {
                                                            try {
                                                                C1GB c1gbA002 = PostSendFrictionMessageContentImplementation.A00(c8zx.A05, c8zx.A06, c8zx.A08, c41681s6, interfaceC187048r6, c8zx.A0A, c8zx.A0B, c8zx.A0C, c8zx.A0D, c8zx.A0E, c8zx.A0F, c8zx.A0G);
                                                                j3 = c1ye.A00;
                                                                c1gb3 = c1gbA002;
                                                                if (Systrace.A0F(j3)) {
                                                                    c1gb4 = c1gbA002;
                                                                    C0CT.A00(j3, 820237276);
                                                                    c1gb3 = c1gb4;
                                                                }
                                                                c1ye.A00();
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "shouldWrapRowWithGestureListener");
                                                                if (C8ZX.A00(c8zx)) {
                                                                }
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "uiThreadOnly");
                                                                c1gbA2N3 = c1gbA2N4;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                j2 = c1ye.A00;
                                                                if (!Systrace.A0F(j2)) {
                                                                    throw th;
                                                                }
                                                                i2 = 820237276;
                                                                C0CT.A00(j2, i2);
                                                                throw th;
                                                            }
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    } else {
                                                        if (c8zx.A02 == null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A02("presence.note.mention.expiredmention.NoteExpiredMentionImplementation");
                                                            try {
                                                                try {
                                                                    Boolean boolBZU2 = c8zx.A07.BZU("com.facebook.presence.note.plugins.mention.NoteMentionKillSwitch");
                                                                    if (boolBZU2 != null) {
                                                                        zA002 = boolBZU2.booleanValue();
                                                                    } else {
                                                                        int i4 = C1Y5.A00;
                                                                        zA002 = (AbstractC178108Za.A00 != i4 || (bool3 = AbstractC178108Za.A01) == null) ? AbstractC178108Za.A00(c1ye, atomicIntegerA15, i4) : bool3.booleanValue();
                                                                    }
                                                                    if (zA002) {
                                                                        C181488gO c181488gO5 = c8zx.A0D;
                                                                        C24750yX.A0G(c181488gO5, 0);
                                                                        NoteMetadata noteMetadata = c181488gO5.A03.A0v;
                                                                        if (noteMetadata != null) {
                                                                            C190878yk c190878yk = noteMetadata.A00;
                                                                            Object obj5 = (c190878yk.A0D() != EnumC170697y2.MENTION || C18P.A0P().now() <= c190878yk.A00.optLong("expiration_timestamp_ms")) ? obj2 : C1Y5.A02;
                                                                            c8zx.A02 = obj5;
                                                                            C18P.A17(c1ye);
                                                                        }
                                                                    }
                                                                } catch (Exception e4) {
                                                                    c8zx.A02 = obj2;
                                                                    throw e4;
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j2 = c1ye.A00;
                                                                if (!Systrace.A0F(j2)) {
                                                                }
                                                                i2 = -1763805368;
                                                                C0CT.A00(j2, i2);
                                                                throw th;
                                                            }
                                                        }
                                                        if (c8zx.A02 != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("presence.note.mention.expiredmention.NoteExpiredMentionImplementation", "getItem");
                                                            try {
                                                                try {
                                                                    InterfaceC22325Ajm interfaceC22325Ajm3 = c8zx.A0B;
                                                                    C6ZV c6zv3 = c8zx.A0F;
                                                                    C6ZT c6zt2 = c8zx.A0C;
                                                                    C181488gO c181488gO6 = c8zx.A0D;
                                                                    EnumC182458iJ enumC182458iJ2 = c8zx.A0E;
                                                                    Capabilities capabilities3 = c8zx.A0G;
                                                                    InterfaceC165037nE interfaceC165037nE3 = c8zx.A0A;
                                                                    C0X0 c0x03 = c8zx.A05;
                                                                    AbstractC90674Kz abstractC90674Kz3 = c8zx.A08;
                                                                    FbUserSession fbUserSession6 = c8zx.A06;
                                                                    C24750yX.A0G(interfaceC22325Ajm3, 2);
                                                                    C24750yX.A0G(c181488gO6, 5);
                                                                    C24750yX.A0G(enumC182458iJ2, 6);
                                                                    C24750yX.A0G(capabilities3, 7);
                                                                    C24750yX.A0G(interfaceC165037nE3, 8);
                                                                    C24750yX.A0G(c0x03, 9);
                                                                    C24750yX.A0G(abstractC90674Kz3, 10);
                                                                    C24750yX.A0G(fbUserSession6, 11);
                                                                    Integer num4 = c181488gO6.A0F;
                                                                    C24750yX.A0B(num4);
                                                                    C178458aD c178458aD = new C178458aD(c181488gO6.A03.A0V, num4, 0, false, c181488gO6.A0a, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true);
                                                                    C178398a6 c178398a6A002 = A00(fbUserSession6, c41681s6, c181488gO6, enumC182458iJ2, capabilities3);
                                                                    C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
                                                                    c178478aFA05.A2P(fbUserSession6);
                                                                    C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
                                                                    c178438aBA05.A2P(fbUserSession6);
                                                                    c178438aBA05.A2R(c178458aD);
                                                                    c178438aBA05.A2Q(interfaceC187048r6);
                                                                    c178438aBA05.A2S(c41681s6.A0P(2132034513));
                                                                    c178478aFA05.A2Q(c178438aBA05.A2N());
                                                                    c178478aFA05.A2S(c178458aD);
                                                                    c178478aFA05.A2R(interfaceC187048r6);
                                                                    c178398a6A002.A2S(c178478aFA05.A2N());
                                                                    c178398a6A002.A2T(interfaceC187048r6);
                                                                    c178398a6A002.A2V(interfaceC22325Ajm3);
                                                                    C8a5 c8a5 = c178398a6A002.A01;
                                                                    c8a5.A0K = c6zv3;
                                                                    c8a5.A0G = c6zt2;
                                                                    c178398a6A002.A2U(interfaceC165037nE3);
                                                                    c178398a6A002.A2P(c0x03);
                                                                    c178398a6A002.A2R(abstractC90674Kz3);
                                                                    c178398a6A002.A2F(false);
                                                                    C1GB c1gbA2N6 = c178398a6A002.A2N();
                                                                    j3 = c1ye.A00;
                                                                    c1gb3 = c1gbA2N6;
                                                                    if (Systrace.A0F(j3)) {
                                                                        c1gb4 = c1gbA2N6;
                                                                        C0CT.A00(j3, 820237276);
                                                                        c1gb3 = c1gb4;
                                                                    }
                                                                    c1ye.A00();
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "shouldWrapRowWithGestureListener");
                                                                    if (C8ZX.A00(c8zx)) {
                                                                    }
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A05("messaging.threadview.message.content.MessageContentInterfaceSpec", "uiThreadOnly");
                                                                    c1gbA2N3 = c1gbA2N4;
                                                                } finally {
                                                                    th = th;
                                                                    j2 = c1ye.A00;
                                                                    if (!Systrace.A0F(j2)) {
                                                                    }
                                                                    i2 = 820237276;
                                                                    C0CT.A00(j2, i2);
                                                                    throw th;
                                                                }
                                                            } catch (Exception e5) {
                                                                throw e5;
                                                            }
                                                        } else {
                                                            c1ye.A00();
                                                            if (!message.A2E) {
                                                                int iOrdinal = enumC182458iJA00.ordinal();
                                                                if (iOrdinal == 0) {
                                                                    int size = ((C83343tv) C273418w.A0D(c6td.A08)).A0E(message).size();
                                                                    if (size <= 0 || (C2A9.A0Q == message.A04() && size == 1)) {
                                                                        C95Q c95q = new C95Q(c41681s6, new C30408ELs());
                                                                        C30408ELs c30408ELs = c95q.A01;
                                                                        c30408ELs.A00 = fbUserSession2;
                                                                        BitSet bitSet = c95q.A02;
                                                                        bitSet.set(2);
                                                                        c30408ELs.A03 = c181488gO;
                                                                        bitSet.set(3);
                                                                        c30408ELs.A01 = interfaceC187048r6;
                                                                        bitSet.set(4);
                                                                        c30408ELs.A04 = capabilities;
                                                                        bitSet.set(1);
                                                                        c30408ELs.A02 = new G1C(interfaceC22325Ajm, c6zv);
                                                                        bitSet.set(0);
                                                                        AbstractC88894Cm.A05(bitSet, c95q.A03, 5);
                                                                        C18Q.A0O(c95q);
                                                                        c1gbA2N3 = c30408ELs;
                                                                    } else {
                                                                        C18960nH.A0P("MessageComponentBinder", "Unhandled ADMIN_MESSAGE image rendering: %s", message);
                                                                    }
                                                                }
                                                                C179578cH c179578cH = null;
                                                                if (!(interfaceC163777l0A00 instanceof C140896iS)) {
                                                                    if (!(interfaceC163777l0A00 instanceof C140886iR)) {
                                                                        C24750yX.A0C(context);
                                                                        C178118Zb c178118Zb = (C178118Zb) AbstractC272018e.A07(context, 66982);
                                                                        C0M4 c0m42 = c6td.A09.A00;
                                                                        C178158Zf c178158Zf = (C178158Zf) c0m42.get();
                                                                        ContentAppAttribution contentAppAttribution = message.A0A;
                                                                        if (contentAppAttribution != null && !contentAppAttribution.A01.A01 && (fnc = contentAppAttribution.A02) != null && fnc != FNC.UNRECOGNIZED && fnc != FNC.APP) {
                                                                            num3 = C0RG.A0Y;
                                                                        } else if (!C18P.A1P(98455) || contentAppAttribution == null || contentAppAttribution.A01.A01) {
                                                                            ImmutableList immutableList = message.A14;
                                                                            if (!immutableList.isEmpty()) {
                                                                                if (!AbstractC33151Fko.A00(immutableList).isEmpty()) {
                                                                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                                                                    mobileConfigUnsafeContext.Bfl(37154937443975232L);
                                                                                    if (mobileConfigUnsafeContext.Ac5(36310512514105733L, false)) {
                                                                                        if (!c178158Zf.A00.isPresent()) {
                                                                                            c178158Zf.A00 = Optional.m407of(Double.valueOf(mobileConfigUnsafeContext.AkK(37154937443975232L, 1.0d)));
                                                                                        }
                                                                                        if (((P2PPaymentMetadata) r22.get(0)).A00 >= ((Number) c178158Zf.A00.get()).doubleValue()) {
                                                                                            C35291fi c35291fi = (C35291fi) C273418w.A0D(c178158Zf.A02);
                                                                                            if (C7CM.A00 == null) {
                                                                                                synchronized (C7CM.class) {
                                                                                                    if (C7CM.A00 == null) {
                                                                                                        C7CM.A00 = new C7CM(c35291fi);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            C7CM c7cm = C7CM.A00;
                                                                                            C45075LNs c45075LNs = new C45075LNs("p2p_meta_range_cta_displayed");
                                                                                            c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_metarange_cta");
                                                                                            c7cm.A03(c45075LNs);
                                                                                            num3 = C0RG.A0N;
                                                                                        }
                                                                                    } else {
                                                                                        num3 = C0RG.A00;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            num3 = C0RG.A01;
                                                                        }
                                                                        C24750yX.A0G(num3, 0);
                                                                        Integer num5 = C0RG.A0Y;
                                                                        if (num3 == num5 && contentAppAttribution != null) {
                                                                            C178158Zf c178158Zf2 = (C178158Zf) c0m42.get();
                                                                            FNC fnc2 = contentAppAttribution.A02;
                                                                            if (fnc2 != null) {
                                                                                int iOrdinal2 = fnc2.ordinal();
                                                                                if (iOrdinal2 == 2) {
                                                                                    C273418w.A0G(c178158Zf2.A01);
                                                                                    ThreadKey threadKey2 = message.A0V;
                                                                                    if (threadKey2 != null) {
                                                                                        String str3 = contentAppAttribution.A04;
                                                                                        C24750yX.A0B(str3);
                                                                                        if (str3.length() > 0 && threadKey2.A02 != Long.parseLong(str3) && threadKey2.A05 != Long.parseLong(str3)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C8W4 c8w4 = new C8W4();
                                                                                C7K4 c7k4 = new C7K4(c8w4, c41681s6, 0, 0);
                                                                                c7k4.A03 = new String[]{"fbUserSession", "listener"};
                                                                                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                                                                                c7k4.A02 = bitSetA1D;
                                                                                c7k4.A01 = c8w4;
                                                                                c7k4.A00 = c41681s6;
                                                                                bitSetA1D.clear();
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                c8w4.A00 = fbUserSession2;
                                                                                bitSetA1D.set(0);
                                                                                C9cU c9cUA00 = c178118Zb.A00(fbUserSession2, message, num3);
                                                                                C8W4 c8w42 = c7k4.A01;
                                                                                c8w42.A02 = c9cUA00;
                                                                                c8w42.A03 = interfaceC187048r6.Af5();
                                                                                c8w42.A01 = interfaceC22325Ajm;
                                                                                BitSet bitSet2 = c7k4.A02;
                                                                                bitSet2.set(1);
                                                                                AbstractC88894Cm.A05(bitSet2, c7k4.A03, 2);
                                                                                c7k4.A0D();
                                                                                c179578cH = c7k4.A01;
                                                                            }
                                                                            throw AnonymousClass001.A0L("contentAppAttribution.appType not recognized");
                                                                        }
                                                                        if (!C2A7.A0E(message) && num3 != C0RG.A00 && num3 != num5 && message.A1w == null) {
                                                                            C9cU c9cUA002 = c178118Zb.A00(fbUserSession2, message, num3);
                                                                            ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
                                                                            c179578cH = new C179578cH();
                                                                            c179578cH.A00 = fbUserSession2;
                                                                            c179578cH.A01 = interfaceC22325Ajm;
                                                                            c179578cH.A02 = c9cUA002;
                                                                            c179578cH.A03 = threadViewColorSchemeAf5;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        }
                                                                    } else if (message.A0A != null) {
                                                                        C8W5 c8w5 = new C8W5();
                                                                        C7K3 c7k3 = new C7K3(c8w5, c41681s6, 0, 0);
                                                                        String[] strArr = {"fbUserSession", "item"};
                                                                        c7k3.A03 = strArr;
                                                                        BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
                                                                        c7k3.A02 = bitSetA1D2;
                                                                        c7k3.A01 = c8w5;
                                                                        c7k3.A00 = c41681s6;
                                                                        bitSetA1D2.clear();
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c8w5.A00 = fbUserSession2;
                                                                        bitSetA1D2.set(0);
                                                                        c8w5.A01 = c181488gO;
                                                                        AbstractC93744aC.A1G(c7k3, bitSetA1D2, strArr, 1, 2);
                                                                        c179578cH = c7k3.A01;
                                                                    }
                                                                }
                                                                String strA0A = C2A7.A0A(message);
                                                                if (("ADMIN".equals(strA0A) || "FULLBLEED".equals(strA0A)) && iOrdinal == 22 && (c178278ZrA03 = C6TD.A03(c0x0, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO, interfaceC163777l0A00)) != null) {
                                                                    if (!C2A7.A0P(message) || ((C181278g2) C273418w.A0D(c6td.A0F)).A00(message) || C2A7.A0N(message)) {
                                                                        C273318u.A05(c6td.A03, 68195);
                                                                        if (C2A7.A0t(message) && C18N.A1X(C1CO.A08(), 36320811847664510L)) {
                                                                            c1gbA2N = C6TD.A00(c178278ZrA03.A00, c179578cH, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO);
                                                                        } else {
                                                                            c1gbA2N = c178278ZrA03.A00;
                                                                            if (c179578cH != null) {
                                                                                C26u c26uA00 = C26D.A00(c41681s6);
                                                                                c26uA00.A2P(c179578cH instanceof C8W4 ? c179578cH : null);
                                                                                c26uA00.A2P(c1gbA2N);
                                                                                if (!(c179578cH instanceof C179578cH) && !(c179578cH instanceof C8W5)) {
                                                                                    c179578cH = null;
                                                                                }
                                                                                c26uA00.A2P(c179578cH);
                                                                                c1gbA2N = c26uA00.A00;
                                                                            }
                                                                        }
                                                                    }
                                                                    C273418w.A0G(c6td.A0D);
                                                                    if (C178388a4.A00(c181488gO)) {
                                                                        C2GO c2goA00 = C2GL.A00(c41681s6);
                                                                        c2goA00.A2P(c1gbA2N);
                                                                        c2goA00.A15(interfaceC187048r6.BPT());
                                                                        c1gbA2N = c2goA00.A2N();
                                                                    }
                                                                    boolean z8 = c178278ZrA03.A01;
                                                                    C24750yX.A0G(c1gbA2N, 1);
                                                                    C1925095u c1925095u = new C1925095u(c41681s6, new C1924995t());
                                                                    C1924995t c1924995t = c1925095u.A01;
                                                                    c1924995t.A04 = c181488gO;
                                                                    BitSet bitSet3 = c1925095u.A02;
                                                                    bitSet3.set(4);
                                                                    c1924995t.A03 = interfaceC187048r6;
                                                                    bitSet3.set(5);
                                                                    c1924995t.A05 = capabilities;
                                                                    bitSet3.set(1);
                                                                    c1924995t.A02 = c1gbA2N.makeShallowCopy();
                                                                    bitSet3.set(0);
                                                                    c1924995t.A00 = c0x0;
                                                                    bitSet3.set(3);
                                                                    c1924995t.A01 = fbUserSession2;
                                                                    bitSet3.set(2);
                                                                    c1924995t.A06 = strA0A;
                                                                    bitSet3.set(6);
                                                                    AbstractC88894Cm.A05(bitSet3, c1925095u.A03, 7);
                                                                    C18Q.A0O(c1925095u);
                                                                    return new C178278Zr(c1924995t, z8);
                                                                }
                                                                C178178Zh c178178Zh = new C178178Zh();
                                                                C178188Zi c178188Zi = (C178188Zi) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_attachments_MessageAttachmentInterfaceSpec", "All", new Object[]{context, enumC182458iJA00, c181488gO, capabilities, c0x0, c179578cH, c6t5, c4h5, interfaceC22325Ajm, interfaceC22325Ajm, c178178Zh, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, interfaceC22325Ajm, fbUserSession2});
                                                                if (((C6TM) c0m4.get()).A00(c181488gO).ordinal() != 21 || (c178278ZrA032 = C6TD.A03(c0x0, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO, interfaceC163777l0A00)) == null) {
                                                                    z2 = false;
                                                                } else {
                                                                    c178488aGA00 = C6TD.A00(c178278ZrA032.A00, null, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO);
                                                                    z6 = c178278ZrA032.A01;
                                                                    z2 = true;
                                                                }
                                                                if (iOrdinal != 22) {
                                                                    switch (iOrdinal) {
                                                                        case 1:
                                                                            C9NC c9nc = new C9NC();
                                                                            c9nc.A00 = fbUserSession2;
                                                                            c9nc.A03 = c181488gO;
                                                                            c9nc.A01 = interfaceC187048r6;
                                                                            c9nc.A02 = interfaceC22325Ajm;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            AE9 ae9 = new AE9(interfaceC22325Ajm, c6td, 0);
                                                                            C178498aH c178498aHA052 = C178488aG.A05(c41681s6);
                                                                            c178498aHA052.A2P(fbUserSession2);
                                                                            c178498aHA052.A2Q(c9nc);
                                                                            c178498aHA052.A2S(c181488gO);
                                                                            c178498aHA052.A2R(interfaceC22325Ajm);
                                                                            c178498aHA052.A01.A04 = ae9;
                                                                            c1gbA2N2 = c178498aHA052.A2N();
                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                            c1gb = c178278Zr.A00;
                                                                            break;
                                                                        case 15:
                                                                            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c181488gO.A0R.get(0);
                                                                            AE9 ae92 = new AE9(imageAttachmentData, interfaceC22325Ajm, 1);
                                                                            C24750yX.A0F(imageAttachmentData);
                                                                            C24750yX.A0G(imageAttachmentData, 2);
                                                                            C195789Kz c195789Kz = new C195789Kz();
                                                                            c195789Kz.A00 = fbUserSession2;
                                                                            c195789Kz.A01 = imageAttachmentData;
                                                                            c195789Kz.A02 = message;
                                                                            c195789Kz.A03 = interfaceC22325Ajm;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            C178498aH c178498aHA053 = C178488aG.A05(c41681s6);
                                                                            c178498aHA053.A2P(fbUserSession2);
                                                                            c178498aHA053.A2Q(c195789Kz);
                                                                            c178498aHA053.A2S(c181488gO);
                                                                            c178498aHA053.A2R(interfaceC22325Ajm);
                                                                            C178488aG c178488aG = c178498aHA053.A01;
                                                                            c178488aG.A04 = ae92;
                                                                            c178488aG.A00 = imageAttachmentData;
                                                                            c1gbA2N2 = c178498aHA053.A2N();
                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                            c1gb = c178278Zr.A00;
                                                                            break;
                                                                        case 20:
                                                                            C9P4 c9p4 = new C9P4();
                                                                            C7KV c7kv = new C7KV(c9p4, c41681s6, 0, 0);
                                                                            c7kv.A03 = new String[]{"fbUserSession", "imageAttachmentData", "theme"};
                                                                            BitSet bitSetA1D3 = AbstractC93734aB.A1D(3);
                                                                            c7kv.A02 = bitSetA1D3;
                                                                            c7kv.A01 = c9p4;
                                                                            c7kv.A00 = c41681s6;
                                                                            bitSetA1D3.clear();
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c9p4.A00 = fbUserSession2;
                                                                            bitSetA1D3.set(0);
                                                                            ImageAttachmentData imageAttachmentData2 = (ImageAttachmentData) c181488gO.A0R.get(0);
                                                                            C9P4 c9p42 = c7kv.A01;
                                                                            c9p42.A01 = imageAttachmentData2;
                                                                            BitSet bitSet4 = c7kv.A02;
                                                                            bitSet4.set(1);
                                                                            c9p42.A02 = interfaceC187048r6;
                                                                            bitSet4.set(2);
                                                                            AbstractC88894Cm.A05(bitSet4, c7kv.A03, 3);
                                                                            c7kv.A0D();
                                                                            C1GB c1gb5 = c7kv.A01;
                                                                            C24750yX.A0C(c1gb5);
                                                                            fbUserSession = fbUserSession2;
                                                                            c1gb2 = c1gb5;
                                                                            c1gbA2N2 = AbstractC203309kY.A00(fbUserSession, c1gb2, c41681s6, interfaceC22325Ajm, null, c181488gO, false);
                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                            c1gb = c178278Zr.A00;
                                                                            break;
                                                                        case 25:
                                                                            C196909Pj c196909Pj = new C196909Pj();
                                                                            C154457Ji c154457Ji = new C154457Ji(c196909Pj, c41681s6, 0, 0);
                                                                            String[] strArr2 = {"fbUserSession", "fragmentManager", "item"};
                                                                            c154457Ji.A03 = strArr2;
                                                                            BitSet bitSetA1D4 = AbstractC93734aB.A1D(3);
                                                                            c154457Ji.A02 = bitSetA1D4;
                                                                            c154457Ji.A00 = c196909Pj;
                                                                            c154457Ji.A01 = c41681s6;
                                                                            bitSetA1D4.clear();
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c196909Pj.A01 = fbUserSession2;
                                                                            bitSetA1D4.set(0);
                                                                            c196909Pj.A02 = c181488gO;
                                                                            bitSetA1D4.set(2);
                                                                            c196909Pj.A00 = c0x0;
                                                                            AbstractC93744aC.A1G(c154457Ji, bitSetA1D4, strArr2, 1, 3);
                                                                            c1gbA2N2 = c154457Ji.A00;
                                                                            C24750yX.A0C(c1gbA2N2);
                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                            c1gb = c178278Zr.A00;
                                                                            break;
                                                                        case 26:
                                                                            c1gb = null;
                                                                            break;
                                                                        case 27:
                                                                            C9KI c9ki = new C9KI();
                                                                            c9ki.A00 = fbUserSession2;
                                                                            c9ki.A02 = c181488gO;
                                                                            c9ki.A01 = interfaceC187048r6;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            fbUserSession = fbUserSession2;
                                                                            c1gb2 = c9ki;
                                                                            c1gbA2N2 = AbstractC203309kY.A00(fbUserSession, c1gb2, c41681s6, interfaceC22325Ajm, null, c181488gO, false);
                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                            c1gb = c178278Zr.A00;
                                                                            break;
                                                                        default:
                                                                            C178198Zj c178198Zj = c178188Zi.A00;
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            C1YE c1ye2 = c178198Zj.A0E;
                                                                            c1ye2.A05("messaging.threadview.message.attachments.MessageAttachmentInterfaceSpec", "getComponent");
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (C178198Zj.A05(c178198Zj)) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye2.A04("messaging.stickers.core.messageattachment.StickerMessageAttachment", "getComponent");
                                                                                            C181488gO c181488gO7 = c178198Zj.A0O;
                                                                                            C6T5 c6t52 = c178198Zj.A0H;
                                                                                            C178178Zh c178178Zh2 = c178198Zj.A0G;
                                                                                            FbUserSession fbUserSession7 = c178198Zj.A0B;
                                                                                            C0X0 c0x04 = c178198Zj.A0A;
                                                                                            C24750yX.A0G(c181488gO7, 0);
                                                                                            C24750yX.A0G(c6t52, 1);
                                                                                            C24750yX.A0G(c178178Zh2, 2);
                                                                                            C24750yX.A0G(fbUserSession7, 3);
                                                                                            C24750yX.A0G(c0x04, 4);
                                                                                            C24750yX.A0C(context);
                                                                                            Message message2 = c181488gO7.A03;
                                                                                            StickerPackMetadata stickerPackMetadata = message2.A0w;
                                                                                            boolean zA01 = AbstractC184588mE.A01(stickerPackMetadata != null ? stickerPackMetadata.A05 : null);
                                                                                            if (!C5x9.A03(message2.A1w)) {
                                                                                                boolean z9 = zA01 ? false : true;
                                                                                                ThreadSummary threadSummary = c181488gO7.A05;
                                                                                                InterfaceC147926v3 interfaceC147926v3A00 = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? C21465ANt.A00 : ((C147916v2) C1C7.A02(null, fbUserSession7, 65996)).A00(threadKey);
                                                                                                InterfaceC21908AcS interfaceC21908AcS = c181488gO7.A0C;
                                                                                                if (interfaceC21908AcS == null) {
                                                                                                    C184618mH c184618mH = new C184618mH(c41681s6, new C184598mF());
                                                                                                    C184598mF c184598mF = c184618mH.A01;
                                                                                                    c184598mF.A01 = fbUserSession7;
                                                                                                    BitSet bitSet5 = c184618mH.A02;
                                                                                                    bitSet5.set(0);
                                                                                                    c184618mH.A2A("message_sticker");
                                                                                                    c184598mF.A06 = c181488gO7;
                                                                                                    bitSet5.set(1);
                                                                                                    c184598mF.A02 = interfaceC187048r6;
                                                                                                    bitSet5.set(2);
                                                                                                    c184598mF.A04 = c178178Zh2;
                                                                                                    c184598mF.A05 = c6t52;
                                                                                                    c1gbA2N2 = c184618mH.A2N();
                                                                                                    if (zA0F) {
                                                                                                        C0CT.A00(j, 820237276);
                                                                                                    }
                                                                                                    c1ye2.A00();
                                                                                                    break;
                                                                                                } else {
                                                                                                    if (z9) {
                                                                                                        AnonymousClass854 anonymousClass854 = new AnonymousClass854(null, null, null, new C96T(context), null, new C7p6(), null, new C96S(fbUserSession7, new AnonymousClass853()), interfaceC147926v3A00, null, AbstractC144746pK.A01, null);
                                                                                                        C44101wk c44101wk = new C44101wk(c41681s6);
                                                                                                        C6BA c6ba = C6BA.A00;
                                                                                                        C24750yX.A0D(c6ba);
                                                                                                        c1gbA2N2 = anonymousClass854.Cq3(c44101wk, c6ba, interfaceC21908AcS, C24750yX.A07(interfaceC21908AcS), 0);
                                                                                                    } else if (zA01 && (((C131016Ek) interfaceC21908AcS).A00 instanceof C6EA)) {
                                                                                                        C188768v2 c188768v2 = new C188768v2(AbstractC148466w3.A00, new C148026vD(), new C96T(context), null, new C7p6(), null, interfaceC147926v3A00, null, false);
                                                                                                        C44101wk c44101wk2 = new C44101wk(c41681s6);
                                                                                                        C6BA c6ba2 = C6BA.A00;
                                                                                                        C24750yX.A0D(c6ba2);
                                                                                                        c1gbA2N2 = c188768v2.Cq3(c44101wk2, c6ba2, interfaceC21908AcS, C24750yX.A07(interfaceC21908AcS), 0);
                                                                                                    }
                                                                                                    c1ye2.A00();
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            try {
                                                                                                try {
                                                                                                    if (C178198Zj.A01(c178198Zj)) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye2.A04("messaging.media.ephemeralmedia.core.threadview.messageattachment.FallbackEphemeralMessageAttachment", "getComponent");
                                                                                                        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
                                                                                                        anonymousClass837A05.A2R(interfaceC187048r6.B0P());
                                                                                                        String string = context.getString(2132034777);
                                                                                                        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
                                                                                                        anonymousClass835.A0P = string;
                                                                                                        anonymousClass835.A0O = context.getString(2132034776);
                                                                                                        c1gbA2N2 = anonymousClass837A05.A2N();
                                                                                                        j = c1ye2.A00;
                                                                                                        AbstractC93754aD.A11(j);
                                                                                                        c1ye2.A00();
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye2.A05("messaging.threadview.message.attachments.MessageAttachmentInterfaceSpec", "shouldSkipDefaultClickBehavior");
                                                                                                        if (C178198Zj.A01(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.ephemeralmedia.core.threadview.messageattachment.FallbackEphemeralMessageAttachment", "shouldSkipDefaultClickBehavior");
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                            break;
                                                                                                        } else if (C178198Zj.A06(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.wellbeing.unknowncontact.messagerequests.threadview.messageattachment.MessageRequestPhotoAttachment", "shouldSkipDefaultClickBehavior");
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                        } else if (C178198Zj.A03(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.threadview.informtreatmentphotomessageattachment.InformtreatmentPhotoMessageAttachment", "shouldSkipDefaultClickBehavior");
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                        } else if (C178198Zj.A02(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.threadview.dolphinphotomessageattachment.DolphinPhotoMessageAttachment", "shouldSkipDefaultClickBehavior");
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                        } else if (C178198Zj.A04(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.threadview.messageattachment.PhotoMessageAttachment", "shouldSkipDefaultClickBehavior");
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                        } else {
                                                                                                            c1ye2.A00();
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A05("messaging.threadview.message.attachments.MessageAttachmentInterfaceSpec", "getClickListener");
                                                                                                            if (C178198Zj.A05(c178198Zj)) {
                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                c1ye2.A04("messaging.stickers.core.messageattachment.StickerMessageAttachment", "getClickListener");
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        final Context context4 = c178198Zj.A09;
                                                                                                                        final Capabilities capabilities4 = c178198Zj.A0Q;
                                                                                                                        final FbUserSession fbUserSession8 = c178198Zj.A0B;
                                                                                                                        final C0X0 c0x05 = c178198Zj.A0A;
                                                                                                                        final InterfaceC21980Add interfaceC21980Add = c178198Zj.A0F;
                                                                                                                        C24750yX.A0G(context4, 0);
                                                                                                                        C24750yX.A0G(capabilities4, 1);
                                                                                                                        C24750yX.A0G(fbUserSession8, 2);
                                                                                                                        C24750yX.A0G(c0x05, 3);
                                                                                                                        C24750yX.A0G(interfaceC21980Add, 4);
                                                                                                                        interfaceC21999Adw = new InterfaceC21999Adw() { // from class: X.8mI
                                                                                                                            @Override // p000X.InterfaceC21999Adw
                                                                                                                            public final void Buw(C181488gO c181488gO8) {
                                                                                                                                interfaceC21980Add.CWX(context4, c0x05, fbUserSession8, c181488gO8, capabilities4);
                                                                                                                            }
                                                                                                                        };
                                                                                                                        AbstractC93754aD.A11(j);
                                                                                                                        c1ye2.A00();
                                                                                                                    } catch (Exception e6) {
                                                                                                                        throw e6;
                                                                                                                    }
                                                                                                                } catch (Throwable th4) {
                                                                                                                    th = th4;
                                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                    i = 820237276;
                                                                                                                    C0CT.A00(j, i);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } else {
                                                                                                                c1ye2.A00();
                                                                                                                interfaceC21999Adw = null;
                                                                                                            }
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A05("messaging.threadview.message.attachments.MessageAttachmentInterfaceSpec", "shouldInterceptLongClicksWithDefaultHandler");
                                                                                                            if (C178198Zj.A00(c178198Zj)) {
                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                c1ye2.A04("messaging.audio.threadview.messageattachment.AudioMessageAttachment", "shouldInterceptLongClicksWithDefaultHandler");
                                                                                                                z5 = true;
                                                                                                                AbstractC93754aD.A11(j);
                                                                                                                c1ye2.A00();
                                                                                                            } else {
                                                                                                                c1ye2.A00();
                                                                                                                z5 = false;
                                                                                                            }
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A05("messaging.threadview.message.attachments.MessageAttachmentInterfaceSpec", "getExtraData");
                                                                                                            c1ye2.A00();
                                                                                                            c1gbA2N2 = AbstractC203309kY.A00(fbUserSession2, c1gbA2N2, c41681s6, interfaceC22325Ajm, interfaceC21999Adw, c181488gO, z5);
                                                                                                            c178278Zr = new C178278Zr(c1gbA2N2, true);
                                                                                                            c1gb = c178278Zr.A00;
                                                                                                        }
                                                                                                    } else if (C178198Zj.A06(c178198Zj)) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye2.A04("messaging.wellbeing.unknowncontact.messagerequests.threadview.messageattachment.MessageRequestPhotoAttachment", "getComponent");
                                                                                                        C181488gO c181488gO8 = c178198Zj.A0O;
                                                                                                        C1GB c1gb6 = c178198Zj.A0D;
                                                                                                        InterfaceC22117Afz interfaceC22117Afz = c178198Zj.A0N;
                                                                                                        InterfaceC22326Ajn interfaceC22326Ajn = c178198Zj.A0L;
                                                                                                        FbUserSession fbUserSession9 = c178198Zj.A0B;
                                                                                                        C24750yX.A0G(c181488gO8, 0);
                                                                                                        C24750yX.A0G(interfaceC22117Afz, 2);
                                                                                                        C24750yX.A0G(interfaceC22326Ajn, 3);
                                                                                                        C24750yX.A0G(fbUserSession9, 4);
                                                                                                        C177498Vi c177498ViA00 = ((C177458Ve) C1C7.A02(null, fbUserSession9, 67159)).A00(c1gb6, c41681s6, interfaceC187048r6, interfaceC22326Ajn, interfaceC22117Afz, c181488gO8, null, null, true, false);
                                                                                                        C186908qo c186908qoA05 = C9Q3.A05(c41681s6);
                                                                                                        c186908qoA05.A2P(fbUserSession9);
                                                                                                        c186908qoA05.A2R(c181488gO8);
                                                                                                        c186908qoA05.A2Q(c177498ViA00);
                                                                                                        c1gbA2N2 = c186908qoA05.A2N();
                                                                                                        C24750yX.A0C(c1gbA2N2);
                                                                                                        j = c1ye2.A00;
                                                                                                        if (Systrace.A0F(j)) {
                                                                                                            C0CT.A00(j, 820237276);
                                                                                                        }
                                                                                                        c1ye2.A00();
                                                                                                    } else if (C178198Zj.A03(c178198Zj)) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye2.A04("messaging.media.threadview.informtreatmentphotomessageattachment.InformtreatmentPhotoMessageAttachment", "getComponent");
                                                                                                        Context context5 = c178198Zj.A09;
                                                                                                        C181488gO c181488gO9 = c178198Zj.A0O;
                                                                                                        C1GB c1gb7 = c178198Zj.A0D;
                                                                                                        InterfaceC22117Afz interfaceC22117Afz2 = c178198Zj.A0N;
                                                                                                        InterfaceC22326Ajn interfaceC22326Ajn2 = c178198Zj.A0L;
                                                                                                        FbUserSession fbUserSession10 = c178198Zj.A0B;
                                                                                                        C24750yX.A0G(context5, 0);
                                                                                                        C24750yX.A0G(c181488gO9, 1);
                                                                                                        C24750yX.A0G(interfaceC22117Afz2, 3);
                                                                                                        C24750yX.A0G(interfaceC22326Ajn2, 4);
                                                                                                        C24750yX.A0G(fbUserSession10, 5);
                                                                                                        C177458Ve c177458Ve = (C177458Ve) C1C7.A02(null, fbUserSession10, 67159);
                                                                                                        List listAsK = C94x.A0H.AsK(c181488gO9);
                                                                                                        Integer num6 = ((ImageAttachmentData) listAsK.get(0)).A00;
                                                                                                        if (num6 != null) {
                                                                                                            boolean z10 = A0D.A01.contains(num6);
                                                                                                            C177498Vi c177498ViA002 = c177458Ve.A00(c1gb7, c41681s6, interfaceC187048r6, interfaceC22326Ajn2, interfaceC22117Afz2, c181488gO9, null, null, z10, false);
                                                                                                            C9JY c9jyA05 = C196929Pl.A05(c41681s6);
                                                                                                            C196929Pl c196929Pl = c9jyA05.A01;
                                                                                                            c196929Pl.A00 = fbUserSession10;
                                                                                                            BitSet bitSet6 = c9jyA05.A02;
                                                                                                            bitSet6.set(1);
                                                                                                            c196929Pl.A04 = c181488gO9;
                                                                                                            bitSet6.set(2);
                                                                                                            ImageAttachmentData imageAttachmentData3 = (ImageAttachmentData) listAsK.get(0);
                                                                                                            C196929Pl c196929Pl2 = c9jyA05.A01;
                                                                                                            c196929Pl2.A01 = imageAttachmentData3;
                                                                                                            c196929Pl2.A02 = interfaceC187048r6;
                                                                                                            BitSet bitSet7 = c9jyA05.A02;
                                                                                                            bitSet7.set(3);
                                                                                                            c196929Pl2.A03 = c177498ViA002;
                                                                                                            bitSet7.set(0);
                                                                                                            c1gbA2N2 = c9jyA05.A2N();
                                                                                                            C24750yX.A0C(c1gbA2N2);
                                                                                                            j = c1ye2.A00;
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (C178198Zj.A02(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.threadview.dolphinphotomessageattachment.DolphinPhotoMessageAttachment", "getComponent");
                                                                                                            C272118f.A01(16758);
                                                                                                            throw AnonymousClass001.A0R("rowMessageItem");
                                                                                                        }
                                                                                                        if (C178198Zj.A04(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.media.threadview.messageattachment.PhotoMessageAttachment", "getComponent");
                                                                                                            Context context6 = c178198Zj.A09;
                                                                                                            C181488gO c181488gO10 = c178198Zj.A0O;
                                                                                                            C1GB c1gb8 = c178198Zj.A0D;
                                                                                                            InterfaceC22117Afz interfaceC22117Afz3 = c178198Zj.A0N;
                                                                                                            final C0X0 c0x06 = c178198Zj.A0A;
                                                                                                            InterfaceC22326Ajn interfaceC22326Ajn3 = c178198Zj.A0L;
                                                                                                            FbUserSession fbUserSession11 = c178198Zj.A0B;
                                                                                                            C24750yX.A0G(context6, 0);
                                                                                                            C24750yX.A0G(c181488gO10, 1);
                                                                                                            C24750yX.A0G(interfaceC22117Afz3, 3);
                                                                                                            C24750yX.A0G(c0x06, 4);
                                                                                                            C24750yX.A0G(interfaceC22326Ajn3, 5);
                                                                                                            C24750yX.A0G(fbUserSession11, 6);
                                                                                                            C1072752b c1072752b = (C1072752b) C1C7.A02(null, fbUserSession11, 49244);
                                                                                                            C177458Ve c177458Ve2 = (C177458Ve) C1C7.A02(null, fbUserSession11, 67159);
                                                                                                            C271918d c271918dA00 = C271918d.A00(82368);
                                                                                                            C2A6 c2a6 = (C2A6) C272118f.A01(16758);
                                                                                                            C144596p5 c144596p5 = (C144596p5) AbstractC272018e.A05(67730);
                                                                                                            C72q c72q = new C72q(new C149296xU(context6, new InterfaceC90084Ig() { // from class: X.8Vf
                                                                                                                @Override // p000X.InterfaceC90084Ig
                                                                                                                public C0X0 BjJ() {
                                                                                                                    return c0x06;
                                                                                                                }
                                                                                                            }), "semi_free_messenger_placeholder");
                                                                                                            C7p6 c7p6 = new C7p6();
                                                                                                            ImageAttachmentData imageAttachmentData4 = (ImageAttachmentData) c181488gO10.A0R.get(0);
                                                                                                            Integer num7 = (imageAttachmentData4 == null || imageAttachmentData4.A05 == null) ? C0RG.A00 : C0RG.A0Y;
                                                                                                            C24750yX.A0C(num7);
                                                                                                            boolean zA02 = c2a6.A02(imageAttachmentData4, num7, c181488gO10.A0a);
                                                                                                            C177498Vi c177498ViA003 = c177458Ve2.A00(c1gb8, c41681s6, interfaceC187048r6, interfaceC22326Ajn3, interfaceC22117Afz3, c181488gO10, c7p6, c72q, false, c144596p5.BZK(context6));
                                                                                                            C177518Vk c177518Vk = new C177518Vk(c41681s6, new C177508Vj());
                                                                                                            C177508Vj c177508Vj = c177518Vk.A01;
                                                                                                            c177508Vj.A00 = fbUserSession11;
                                                                                                            BitSet bitSet8 = c177518Vk.A02;
                                                                                                            bitSet8.set(1);
                                                                                                            c177508Vj.A01 = interfaceC187048r6;
                                                                                                            bitSet8.set(3);
                                                                                                            c177508Vj.A04 = new boolean[]{zA02};
                                                                                                            c177508Vj.A03 = c181488gO10;
                                                                                                            bitSet8.set(2);
                                                                                                            c177508Vj.A02 = c177498ViA003;
                                                                                                            bitSet8.set(0);
                                                                                                            c1gbA2N2 = c177518Vk.A2N();
                                                                                                            interfaceC22117Afz3.D5N(interfaceC187048r6);
                                                                                                            Message message3 = c181488gO10.A03;
                                                                                                            User userA02 = c1072752b.A02(message3.A0V);
                                                                                                            if (userA02 != null && userA02.A0D() && (str = imageAttachmentData4.A0A) != null && str.length() != 0) {
                                                                                                                c271918dA00.get();
                                                                                                                c1gbA2N2 = C27688Czx.A00(fbUserSession11, c1gbA2N2, c41681s6, message3);
                                                                                                                C24750yX.A0F(c1gbA2N2);
                                                                                                            }
                                                                                                            j = c1ye2.A00;
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                        } else if (C178198Zj.A00(c178198Zj)) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.audio.threadview.messageattachment.AudioMessageAttachment", "getComponent");
                                                                                                            C181488gO c181488gO11 = c178198Zj.A0O;
                                                                                                            InterfaceC21984Adh interfaceC21984Adh = c178198Zj.A0I;
                                                                                                            InterfaceC21985Adi interfaceC21985Adi = c178198Zj.A0J;
                                                                                                            InterfaceC22115Afx interfaceC22115Afx = c178198Zj.A0K;
                                                                                                            FbUserSession fbUserSession12 = c178198Zj.A0B;
                                                                                                            C24750yX.A0G(c181488gO11, 0);
                                                                                                            C24750yX.A0G(interfaceC21984Adh, 1);
                                                                                                            C24750yX.A0G(interfaceC21985Adi, 2);
                                                                                                            C24750yX.A0G(interfaceC22115Afx, 3);
                                                                                                            C24750yX.A0G(fbUserSession12, 4);
                                                                                                            c1gbA2N2 = new C95R(fbUserSession12, interfaceC187048r6, interfaceC21984Adh, interfaceC21985Adi, interfaceC22115Afx, c181488gO11);
                                                                                                            j = c1ye2.A00;
                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                C0CT.A00(j, 820237276);
                                                                                                            }
                                                                                                            c1ye2.A00();
                                                                                                        } else if (c178198Zj.A01 == null) {
                                                                                                            try {
                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                c1ye2.A02("messaging.photos.threadview.messageattachment.ImagesMessageAttachment");
                                                                                                                try {
                                                                                                                    Boolean boolBZU3 = c178198Zj.A0C.BZU("com.facebook.messaging.photos.plugins.threadview.PhotosThreadviewKillSwitch");
                                                                                                                    if (boolBZU3 != null) {
                                                                                                                        zBooleanValue = boolBZU3.booleanValue();
                                                                                                                    } else {
                                                                                                                        int i5 = C1Y5.A00;
                                                                                                                        int i6 = AbstractC178238Zn.A00;
                                                                                                                        if (i6 != i5 || (bool = AbstractC178238Zn.A01) == null) {
                                                                                                                            if (AbstractC178238Zn.A01 == null || i6 != i5) {
                                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                                c1ye2.A03("messaging.photos.threadview.PhotosThreadviewKillSwitch");
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        AbstractC178238Zn.A01 = true;
                                                                                                                                        AbstractC178238Zn.A00 = i5;
                                                                                                                                    } finally {
                                                                                                                                        c1ye2.A01();
                                                                                                                                    }
                                                                                                                                } catch (Exception e7) {
                                                                                                                                    throw e7;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            zBooleanValue = AbstractC178238Zn.A01.booleanValue();
                                                                                                                        } else {
                                                                                                                            zBooleanValue = bool.booleanValue();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (zBooleanValue) {
                                                                                                                        EnumC182458iJ enumC182458iJ3 = c178198Zj.A0P;
                                                                                                                        C24750yX.A0G(enumC182458iJ3, 0);
                                                                                                                        Object obj6 = enumC182458iJ3 == EnumC182458iJ.A0S ? C1Y5.A02 : obj2;
                                                                                                                        c178198Zj.A01 = obj6;
                                                                                                                        C18P.A17(c1ye2);
                                                                                                                        if (c178198Zj.A01 != obj2) {
                                                                                                                            if (c178198Zj.A00 == null) {
                                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                                c1ye2.A02("messaging.media.threadview.orcavideomessageattachment.OrcaVideoMessageAttachment");
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        Boolean boolBZU4 = c178198Zj.A0C.BZU("com.facebook.messaging.media.plugins.threadview.MediaThreadviewKillSwitch");
                                                                                                                                        if (boolBZU4 != null) {
                                                                                                                                            zA00 = boolBZU4.booleanValue();
                                                                                                                                        } else {
                                                                                                                                            int i7 = C1Y5.A00;
                                                                                                                                            zA00 = (AbstractC178218Zl.A00 != i7 || (bool2 = AbstractC178218Zl.A01) == null) ? AbstractC178218Zl.A00(c1ye2, atomicIntegerA15, i7) : bool2.booleanValue();
                                                                                                                                        }
                                                                                                                                        if (zA00) {
                                                                                                                                            EnumC182458iJ enumC182458iJ4 = c178198Zj.A0P;
                                                                                                                                            C24750yX.A0G(enumC182458iJ4, 0);
                                                                                                                                            Object obj7 = enumC182458iJ4 == EnumC182458iJ.A0W ? C1Y5.A02 : obj2;
                                                                                                                                            c178198Zj.A00 = obj7;
                                                                                                                                            C18P.A17(c1ye2);
                                                                                                                                        }
                                                                                                                                    } catch (Exception e8) {
                                                                                                                                        c178198Zj.A00 = obj2;
                                                                                                                                        throw e8;
                                                                                                                                    }
                                                                                                                                } finally {
                                                                                                                                    th = th;
                                                                                                                                    j = c1ye2.A00;
                                                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                                                    }
                                                                                                                                    i = -1763805368;
                                                                                                                                    C0CT.A00(j, i);
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (c178198Zj.A00 == obj2) {
                                                                                                                                c1gb = null;
                                                                                                                                break;
                                                                                                                            } else {
                                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                                c1ye2.A04("messaging.media.threadview.orcavideomessageattachment.OrcaVideoMessageAttachment", "getComponent");
                                                                                                                                C181488gO c181488gO12 = c178198Zj.A0O;
                                                                                                                                C1GB c1gb9 = c178198Zj.A0D;
                                                                                                                                InterfaceC22325Ajm interfaceC22325Ajm4 = c178198Zj.A0M;
                                                                                                                                C0X0 c0x07 = c178198Zj.A0A;
                                                                                                                                FbUserSession fbUserSession13 = c178198Zj.A0B;
                                                                                                                                C24750yX.A0G(c181488gO12, 2);
                                                                                                                                C24750yX.A0G(interfaceC22325Ajm4, 4);
                                                                                                                                C24750yX.A0G(c0x07, 5);
                                                                                                                                C24750yX.A0G(fbUserSession13, 6);
                                                                                                                                C24750yX.A0C(context);
                                                                                                                                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession13, 68333);
                                                                                                                                C178388a4 c178388a4 = (C178388a4) C1C7.A02(null, fbUserSession13, 68317);
                                                                                                                                boolean zA022 = c178388a4.A02(c181488gO12);
                                                                                                                                if (!c178388a4.A03(c181488gO12) || (videoAttachmentData2 = c181488gO12.A02) == null) {
                                                                                                                                    z3 = false;
                                                                                                                                    videoAttachmentData = c181488gO12.A02;
                                                                                                                                    if (videoAttachmentData != null || (num2 = videoAttachmentData.A00) == null) {
                                                                                                                                        z4 = false;
                                                                                                                                        if (interfaceC22325Ajm4 instanceof InterfaceC22118Ag0) {
                                                                                                                                            interfaceC22325Ajm4.D6Z(interfaceC187048r6);
                                                                                                                                        }
                                                                                                                                        if (zA022 || z3) {
                                                                                                                                            AE3 ae3 = new AE3(c0x07, fbUserSession13, c273418wA02, c1gb9, c41681s6, interfaceC22325Ajm4, c178388a4, c181488gO12, z4);
                                                                                                                                            if (z3) {
                                                                                                                                                C186908qo c186908qoA052 = C9Q3.A05(c41681s6);
                                                                                                                                                c186908qoA052.A2P(fbUserSession13);
                                                                                                                                                c186908qoA052.A2R(c181488gO12);
                                                                                                                                                c186908qoA052.A2Q(ae3);
                                                                                                                                                c1gbA2N2 = c186908qoA052.A2N();
                                                                                                                                            } else {
                                                                                                                                                C9JY c9jyA052 = C196929Pl.A05(c41681s6);
                                                                                                                                                C196929Pl c196929Pl3 = c9jyA052.A01;
                                                                                                                                                c196929Pl3.A00 = fbUserSession13;
                                                                                                                                                BitSet bitSet9 = c9jyA052.A02;
                                                                                                                                                bitSet9.set(1);
                                                                                                                                                c196929Pl3.A04 = c181488gO12;
                                                                                                                                                bitSet9.set(2);
                                                                                                                                                c196929Pl3.A02 = interfaceC187048r6;
                                                                                                                                                bitSet9.set(3);
                                                                                                                                                c196929Pl3.A03 = ae3;
                                                                                                                                                bitSet9.set(0);
                                                                                                                                                c1gbA2N2 = c9jyA052.A2N();
                                                                                                                                            }
                                                                                                                                            C24750yX.A0C(c1gbA2N2);
                                                                                                                                        } else {
                                                                                                                                            c1gbA2N2 = OrcaVideoMessageAttachment.A00(c0x07, fbUserSession13, c1gb9, c41681s6, interfaceC22325Ajm4, c178388a4, null, (C178518aJ) C273418w.A0D(c273418wA02), c181488gO12);
                                                                                                                                        }
                                                                                                                                        j = c1ye2.A00;
                                                                                                                                        AbstractC93754aD.A11(j);
                                                                                                                                        c1ye2.A00();
                                                                                                                                        break;
                                                                                                                                    } else {
                                                                                                                                        z4 = true;
                                                                                                                                        if (!A0D.A00.contains(num2)) {
                                                                                                                                        }
                                                                                                                                        if (interfaceC22325Ajm4 instanceof InterfaceC22118Ag0) {
                                                                                                                                        }
                                                                                                                                        if (zA022) {
                                                                                                                                            AE3 ae32 = new AE3(c0x07, fbUserSession13, c273418wA02, c1gb9, c41681s6, interfaceC22325Ajm4, c178388a4, c181488gO12, z4);
                                                                                                                                            if (z3) {
                                                                                                                                            }
                                                                                                                                            C24750yX.A0C(c1gbA2N2);
                                                                                                                                            j = c1ye2.A00;
                                                                                                                                            AbstractC93754aD.A11(j);
                                                                                                                                            c1ye2.A00();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    z3 = true;
                                                                                                                                    if (videoAttachmentData2.A00 == null) {
                                                                                                                                    }
                                                                                                                                    videoAttachmentData = c181488gO12.A02;
                                                                                                                                    if (videoAttachmentData != null) {
                                                                                                                                        z4 = false;
                                                                                                                                        if (interfaceC22325Ajm4 instanceof InterfaceC22118Ag0) {
                                                                                                                                        }
                                                                                                                                        if (zA022) {
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                                            c1ye2.A04("messaging.photos.threadview.messageattachment.ImagesMessageAttachment", "getComponent");
                                                                                                                            final FbUserSession fbUserSession14 = c178198Zj.A0B;
                                                                                                                            final C181488gO c181488gO13 = c178198Zj.A0O;
                                                                                                                            final C1GB c1gb10 = c178198Zj.A0D;
                                                                                                                            final InterfaceC22117Afz interfaceC22117Afz4 = c178198Zj.A0N;
                                                                                                                            final InterfaceC22326Ajn interfaceC22326Ajn4 = c178198Zj.A0L;
                                                                                                                            Context context7 = c178198Zj.A09;
                                                                                                                            C24750yX.A0G(fbUserSession14, 0);
                                                                                                                            C24750yX.A0G(c181488gO13, 1);
                                                                                                                            C24750yX.A0G(interfaceC22117Afz4, 3);
                                                                                                                            C24750yX.A0G(interfaceC22326Ajn4, 4);
                                                                                                                            C24750yX.A0G(context7, 5);
                                                                                                                            C2A6 c2a62 = (C2A6) C272118f.A01(16758);
                                                                                                                            C178388a4 c178388a42 = (C178388a4) C1C7.A02(null, fbUserSession14, 68317);
                                                                                                                            List list = c181488gO13.A0R;
                                                                                                                            boolean z11 = c181488gO13.A0a;
                                                                                                                            if (list.isEmpty()) {
                                                                                                                                zArr = null;
                                                                                                                            } else {
                                                                                                                                zArr = new boolean[list.size()];
                                                                                                                                for (int i8 = 0; i8 < list.size(); i8++) {
                                                                                                                                    zArr[i8] = c2a62.A02((ImageAttachmentData) list.get(i8), C0RG.A00, z11);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            boolean zA023 = c178388a42.A02(c181488gO13);
                                                                                                                            boolean zA03 = c178388a42.A03(c181488gO13);
                                                                                                                            interfaceC22117Afz4.D5N(interfaceC187048r6);
                                                                                                                            if (zA023 || zA03) {
                                                                                                                                c1gbA2N2 = ImagesMessageAttachment.A00(fbUserSession14, c41681s6, interfaceC187048r6, interfaceC22326Ajn4, interfaceC22117Afz4, null, null, c181488gO13, null, null, false, false, zA023, zA03);
                                                                                                                            } else {
                                                                                                                                InterfaceC22170Agy interfaceC22170Agy = new InterfaceC22170Agy() { // from class: X.94g
                                                                                                                                    @Override // p000X.InterfaceC22170Agy
                                                                                                                                    public C1GB ACX() {
                                                                                                                                        C1GB c1gb11 = c1gb10;
                                                                                                                                        if (c1gb11 instanceof C179578cH) {
                                                                                                                                            return c1gb11;
                                                                                                                                        }
                                                                                                                                        return null;
                                                                                                                                    }

                                                                                                                                    @Override // p000X.InterfaceC22170Agy
                                                                                                                                    public C1GB ACi() {
                                                                                                                                        C1GB c1gb11 = c1gb10;
                                                                                                                                        if (c1gb11 instanceof C8W4) {
                                                                                                                                            return c1gb11;
                                                                                                                                        }
                                                                                                                                        return null;
                                                                                                                                    }

                                                                                                                                    @Override // p000X.InterfaceC22170Agy
                                                                                                                                    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr2, boolean z12, boolean z13) {
                                                                                                                                        C24750yX.A0G(c8w1, 0);
                                                                                                                                        C41681s6 c41681s62 = c41681s6;
                                                                                                                                        C181488gO c181488gO14 = c181488gO13;
                                                                                                                                        return ImagesMessageAttachment.A00(fbUserSession14, c41681s62, interfaceC187048r6, interfaceC22326Ajn4, interfaceC22117Afz4, c8w2, c8w1, c181488gO14, c8w3Arr, zArr2, z13, z12, false, false);
                                                                                                                                    }
                                                                                                                                };
                                                                                                                                C177518Vk c177518Vk2 = new C177518Vk(c41681s6, new C177508Vj());
                                                                                                                                C177508Vj c177508Vj2 = c177518Vk2.A01;
                                                                                                                                c177508Vj2.A00 = fbUserSession14;
                                                                                                                                BitSet bitSet10 = c177518Vk2.A02;
                                                                                                                                bitSet10.set(1);
                                                                                                                                c177508Vj2.A01 = interfaceC187048r6;
                                                                                                                                bitSet10.set(3);
                                                                                                                                c177508Vj2.A04 = zArr;
                                                                                                                                c177508Vj2.A03 = c181488gO13;
                                                                                                                                bitSet10.set(2);
                                                                                                                                c177508Vj2.A02 = interfaceC22170Agy;
                                                                                                                                bitSet10.set(0);
                                                                                                                                c1gbA2N2 = c177518Vk2.A2N();
                                                                                                                            }
                                                                                                                            j = c1ye2.A00;
                                                                                                                            if (Systrace.A0F(j)) {
                                                                                                                                C0CT.A00(j, 820237276);
                                                                                                                            }
                                                                                                                            c1ye2.A00();
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (Exception e9) {
                                                                                                                    c178198Zj.A01 = obj2;
                                                                                                                    throw e9;
                                                                                                                }
                                                                                                            } catch (Throwable th5) {
                                                                                                                th = th5;
                                                                                                                j = c1ye2.A00;
                                                                                                                if (!Systrace.A0F(j)) {
                                                                                                                    throw th;
                                                                                                                }
                                                                                                                i = -1763805368;
                                                                                                                C0CT.A00(j, i);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } else if (c178198Zj.A01 != obj2) {
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Exception e10) {
                                                                                                    throw e10;
                                                                                                }
                                                                                            } catch (Throwable th6) {
                                                                                                th = th6;
                                                                                                j = c1ye2.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = 820237276;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } finally {
                                                                                        th = th;
                                                                                        j = c1ye2.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                        }
                                                                                        i = 820237276;
                                                                                        C0CT.A00(j, i);
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Exception e11) {
                                                                                    throw e11;
                                                                                }
                                                                            } finally {
                                                                                c1ye2.A00();
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    C273418w.A0G(c6td.A0H);
                                                                    C178278Zr c178278ZrA033 = C6TD.A03(c0x0, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO, interfaceC163777l0A00);
                                                                    c178278Zr = c178278ZrA033 != null ? new C178278Zr(C6TD.A00(c178278ZrA033.A00, c179578cH, c41681s6, interfaceC187048r6, interfaceC22325Ajm, c6td, c181488gO), c178278ZrA033.A01) : null;
                                                                    if (c178278Zr != null) {
                                                                        c1gb = c178278Zr.A00;
                                                                    }
                                                                }
                                                                C178488aG c178488aG2 = z2 ? c178488aGA00 : null;
                                                                boolean z12 = (c178278Zr == null || c178278Zr.A01) && (!z2 || z6);
                                                                AW5 aw5 = new AW5(c0x0, c41681s6, interfaceC187048r6, interfaceC141096ir, interfaceC165037nE, interfaceC22325Ajm, c6td, c181488gO, c135486Wt, c6e6, capabilities);
                                                                AW4 aw4 = new AW4(c0x0, c41681s6, interfaceC187048r6, interfaceC141096ir, interfaceC165037nE, interfaceC22325Ajm, c6td, c181488gO, c135486Wt, capabilities);
                                                                C209209wz c209209wz = new C209209wz(c1gb, c179578cH, c41681s6, interfaceC187048r6, c6t5, interfaceC22325Ajm, c6td, c181488gO, c178278Zr, interfaceC163777l0A00, capabilities);
                                                                C273418w.A0G(c6td.A0H);
                                                                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                                                                if (AbstractC182408iA.A05(message)) {
                                                                    num = C34781ei.A0e(fbUserSession2) ? AbstractC182408iA.A07(message) ? C0RG.A0Y : C0RG.A0N : C0RG.A01;
                                                                } else {
                                                                    ThreadKey threadKey3 = message.A0V;
                                                                    if (threadKey3 == null || !c34781ei.A1T(C18O.A0g(threadKey3)) || !((C181278g2) C273418w.A0D(c6td.A0F)).A00(message) || !C34781ei.A0e(fbUserSession2)) {
                                                                        c186278pj = null;
                                                                        C113205Sr c113205Sr = (C113205Sr) AbstractC29061Hl.A06(fbUserSession2, 82407);
                                                                        C178268Zq c178268Zq = new C178268Zq(c41681s6, new C178258Zp());
                                                                        C178258Zp c178258Zp = c178268Zq.A01;
                                                                        c178258Zp.A05 = fbUserSession2;
                                                                        BitSet bitSet11 = c178268Zq.A02;
                                                                        bitSet11.set(2);
                                                                        c178258Zp.A0H = c181488gO;
                                                                        bitSet11.set(4);
                                                                        c178258Zp.A0I = enumC182458iJA00;
                                                                        bitSet11.set(7);
                                                                        c178258Zp.A0L = capabilities;
                                                                        bitSet11.set(0);
                                                                        c178258Zp.A0N = aw5;
                                                                        bitSet11.set(9);
                                                                        c178258Zp.A0M = aw4;
                                                                        c178258Zp.A09 = interfaceC187048r6;
                                                                        bitSet11.set(10);
                                                                        c178258Zp.A0F = c209209wz;
                                                                        bitSet11.set(8);
                                                                        c178258Zp.A0E = interfaceC22325Ajm;
                                                                        bitSet11.set(5);
                                                                        c178258Zp.A0K = c6zv;
                                                                        c178258Zp.A0G = c6zt;
                                                                        c178258Zp.A0D = interfaceC165037nE;
                                                                        bitSet11.set(1);
                                                                        c178258Zp.A0A = c178178Zh;
                                                                        c178258Zp.A07 = c1gb != null ? null : c1gb.makeShallowCopy();
                                                                        c178258Zp.A08 = c178488aG2 != null ? null : c178488aG2.makeShallowCopy();
                                                                        String str4 = message.A1f;
                                                                        SparseArray sparseArray2 = new SparseArray(1);
                                                                        sparseArray2.put(R.id._name_removed__res_0x7f0b0df1, str4);
                                                                        c178258Zp.A03 = sparseArray2;
                                                                        bitSet11.set(6);
                                                                        c178258Zp.A0P = z7;
                                                                        c178258Zp.A04 = c0x0;
                                                                        bitSet11.set(3);
                                                                        c178258Zp.A06 = abstractC90674Kz;
                                                                        bitSet11.set(11);
                                                                        c178258Zp.A0J = c6td.A0O;
                                                                        c178268Zq.A27(c186278pj);
                                                                        c178268Zq.A2F(false);
                                                                        float f = c6td.A00;
                                                                        C41731sB c41731sB = ((AbstractC88894Cm) c178268Zq).A02;
                                                                        c178258Zp.A00 = c41731sB.A01(f);
                                                                        c178258Zp.A01 = c41731sB.A01(c6td.A01);
                                                                        c178258Zp.A02 = c41731sB.A01(c6td.A02);
                                                                        c178258Zp.A0Q = z;
                                                                        c178258Zp.A0C = c134776Tz;
                                                                        c178258Zp.A0B = interfaceC141096ir;
                                                                        c178258Zp.A0O = c113205Sr.A01();
                                                                        AbstractC88894Cm.A05(bitSet11, c178268Zq.A03, 12);
                                                                        C18Q.A0O(c178268Zq);
                                                                        return new C178278Zr(c178258Zp, z12);
                                                                    }
                                                                    num = C0RG.A0C;
                                                                }
                                                                c186278pj = new C186278pj(num, 7);
                                                                C113205Sr c113205Sr2 = (C113205Sr) AbstractC29061Hl.A06(fbUserSession2, 82407);
                                                                C178268Zq c178268Zq2 = new C178268Zq(c41681s6, new C178258Zp());
                                                                C178258Zp c178258Zp2 = c178268Zq2.A01;
                                                                c178258Zp2.A05 = fbUserSession2;
                                                                BitSet bitSet112 = c178268Zq2.A02;
                                                                bitSet112.set(2);
                                                                c178258Zp2.A0H = c181488gO;
                                                                bitSet112.set(4);
                                                                c178258Zp2.A0I = enumC182458iJA00;
                                                                bitSet112.set(7);
                                                                c178258Zp2.A0L = capabilities;
                                                                bitSet112.set(0);
                                                                c178258Zp2.A0N = aw5;
                                                                bitSet112.set(9);
                                                                c178258Zp2.A0M = aw4;
                                                                c178258Zp2.A09 = interfaceC187048r6;
                                                                bitSet112.set(10);
                                                                c178258Zp2.A0F = c209209wz;
                                                                bitSet112.set(8);
                                                                c178258Zp2.A0E = interfaceC22325Ajm;
                                                                bitSet112.set(5);
                                                                c178258Zp2.A0K = c6zv;
                                                                c178258Zp2.A0G = c6zt;
                                                                c178258Zp2.A0D = interfaceC165037nE;
                                                                bitSet112.set(1);
                                                                c178258Zp2.A0A = c178178Zh;
                                                                c178258Zp2.A07 = c1gb != null ? null : c1gb.makeShallowCopy();
                                                                c178258Zp2.A08 = c178488aG2 != null ? null : c178488aG2.makeShallowCopy();
                                                                String str42 = message.A1f;
                                                                SparseArray sparseArray22 = new SparseArray(1);
                                                                sparseArray22.put(R.id._name_removed__res_0x7f0b0df1, str42);
                                                                c178258Zp2.A03 = sparseArray22;
                                                                bitSet112.set(6);
                                                                c178258Zp2.A0P = z7;
                                                                c178258Zp2.A04 = c0x0;
                                                                bitSet112.set(3);
                                                                c178258Zp2.A06 = abstractC90674Kz;
                                                                bitSet112.set(11);
                                                                c178258Zp2.A0J = c6td.A0O;
                                                                c178268Zq2.A27(c186278pj);
                                                                c178268Zq2.A2F(false);
                                                                float f2 = c6td.A00;
                                                                C41731sB c41731sB2 = ((AbstractC88894Cm) c178268Zq2).A02;
                                                                c178258Zp2.A00 = c41731sB2.A01(f2);
                                                                c178258Zp2.A01 = c41731sB2.A01(c6td.A01);
                                                                c178258Zp2.A02 = c41731sB2.A01(c6td.A02);
                                                                c178258Zp2.A0Q = z;
                                                                c178258Zp2.A0C = c134776Tz;
                                                                c178258Zp2.A0B = interfaceC141096ir;
                                                                c178258Zp2.A0O = c113205Sr2.A01();
                                                                AbstractC88894Cm.A05(bitSet112, c178268Zq2.A03, 12);
                                                                C18Q.A0O(c178268Zq2);
                                                                return new C178278Zr(c178258Zp2, z12);
                                                            }
                                                            C178398a6 c178398a6A003 = A00(fbUserSession2, c41681s6, c181488gO, enumC182458iJA00, capabilities);
                                                            C154677Ke c154677Ke = new C154677Ke();
                                                            c154677Ke.A00 = fbUserSession2;
                                                            c154677Ke.A02 = c181488gO;
                                                            c154677Ke.A01 = interfaceC187048r6;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c178398a6A003.A2S(AbstractC203309kY.A00(fbUserSession2, c154677Ke, c41681s6, interfaceC22325Ajm, null, c181488gO, false));
                                                            c178398a6A003.A2T(interfaceC187048r6);
                                                            c178398a6A003.A2V(interfaceC22325Ajm);
                                                            C8a5 c8a52 = c178398a6A003.A01;
                                                            c8a52.A0K = c6zv;
                                                            c178398a6A003.A2U(interfaceC165037nE);
                                                            String str5 = message.A1f;
                                                            SparseArray sparseArray3 = new SparseArray(1);
                                                            sparseArray3.put(R.id._name_removed__res_0x7f0b0df1, str5);
                                                            c178398a6A003.A1S(sparseArray3);
                                                            c178398a6A003.A2P(c0x0);
                                                            c178398a6A003.A2R(abstractC90674Kz);
                                                            c8a52.A0J = c6td.A0O;
                                                            c178398a6A003.A2F(false);
                                                            c8a52.A0N = z;
                                                            c8a52.A0C = c134776Tz;
                                                            c1gbA2N3 = c178398a6A003.A2N();
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = c1ye.A00;
                                                if (!Systrace.A0F(j2)) {
                                                    throw th;
                                                }
                                                i2 = -1763805368;
                                                C0CT.A00(j2, i2);
                                                throw th;
                                            }
                                        } catch (Exception e12) {
                                            c8zx.A00 = obj2;
                                            throw e12;
                                        }
                                    } else if (c8zx.A00 == obj2) {
                                    }
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j2 = c1ye.A00;
                                if (!Systrace.A0F(j2)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j2, i2);
                                throw th;
                            }
                        } catch (Exception e13) {
                            c8zx.A01 = C1Y5.A03;
                            throw e13;
                        }
                    } else {
                        obj = c8zx.A01;
                        obj2 = C1Y5.A03;
                        if (obj == obj2) {
                        }
                    }
                    return new C178278Zr(c1gbA2N3, true);
                } finally {
                    c1ye.A00();
                }
            }
        }
        return null;
    }

    public final C1GB A02(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22325Ajm interfaceC22325Ajm, C181628gl c181628gl, InterfaceC22329Ajq interfaceC22329Ajq, Capabilities capabilities) {
        C1GB c1gbA04;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0j(1, interfaceC22329Ajq, interfaceC187048r6, c181628gl);
        C18O.A1P(interfaceC22325Ajm, 5, capabilities);
        EnumC181448gJ enumC181448gJBBO = interfaceC22329Ajq.BBO();
        C24750yX.A0F(enumC181448gJBBO);
        String strName = enumC181448gJBBO.name();
        if (this.A0D.BWo(enumC181448gJBBO) && (c1gbA04 = c181628gl.A04(this.A09, interfaceC187048r6, interfaceC22329Ajq, strName)) != null) {
            c181628gl.A05();
            return c1gbA04;
        }
        C178278Zr c178278ZrA04 = A04(interfaceC187048r6, null, interfaceC22325Ajm, interfaceC22329Ajq, null, capabilities, false);
        if (c178278ZrA04 == null || !c178278ZrA04.A01) {
            return null;
        }
        return c178278ZrA04.A00;
    }

    public AbstractC90204Iv A03(InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, InterfaceC22325Ajm interfaceC22325Ajm, C6TK c6tk, C181628gl c181628gl, InterfaceC22329Ajq interfaceC22329Ajq, C6ZV c6zv, Capabilities capabilities, boolean z) {
        int iIndexOfKey;
        InterfaceC51822Ri kag;
        C1GB c181688gr;
        boolean z2;
        C1GB c1gbA04;
        EnumC181448gJ enumC181448gJBBO = interfaceC22329Ajq.BBO();
        C24750yX.A0F(enumC181448gJBBO);
        String strName = enumC181448gJBBO.name();
        if (!this.A0D.BWo(enumC181448gJBBO) || (c1gbA04 = c181628gl.A04(this.A09, interfaceC187048r6, interfaceC22329Ajq, strName)) == null) {
            C178278Zr c178278ZrA04 = A04(interfaceC187048r6, interfaceC141096ir, interfaceC22325Ajm, interfaceC22329Ajq, c6zv, capabilities, z);
            if (c178278ZrA04 == null) {
                int iOrdinal = ((C6TM) C273418w.A0D(this.A08)).A00(interfaceC22329Ajq).ordinal();
                SparseArray sparseArray = this.A07;
                synchronized (sparseArray) {
                    iIndexOfKey = sparseArray.indexOfKey(iOrdinal);
                }
                if (iIndexOfKey >= 0) {
                    synchronized (sparseArray) {
                        Object objValueAt = sparseArray.valueAt(iIndexOfKey);
                        C24750yX.A0C(objValueAt);
                        kag = (InterfaceC51822Ri) objValueAt;
                    }
                    C24750yX.A0G(kag, 0);
                    C38748IXl c38748IXl = new C38748IXl(c6tk, interfaceC22329Ajq);
                    C154887Kz c154887Kz = new C154887Kz();
                    ((AbstractC90204Iv) c154887Kz).A00 = null;
                    c154887Kz.A01 = c38748IXl;
                    c154887Kz.A02 = kag;
                    c154887Kz.A03 = AbstractC10760Rg.A0R("View (viewType=", ')', c154887Kz.A00);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c154887Kz;
                }
                kag = new KAG(c6tk, iOrdinal);
                synchronized (sparseArray) {
                    sparseArray.put(iOrdinal, kag);
                }
                C24750yX.A0G(kag, 0);
                C38748IXl c38748IXl2 = new C38748IXl(c6tk, interfaceC22329Ajq);
                C154887Kz c154887Kz2 = new C154887Kz();
                ((AbstractC90204Iv) c154887Kz2).A00 = null;
                c154887Kz2.A01 = c38748IXl2;
                c154887Kz2.A02 = kag;
                c154887Kz2.A03 = AbstractC10760Rg.A0R("View (viewType=", ')', c154887Kz2.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c154887Kz2;
            }
            c181688gr = c178278ZrA04.A00;
            z2 = c178278ZrA04.A01;
        } else {
            c181688gr = new C181688gr(c1gbA04, interfaceC187048r6, this.A02, enumC181448gJBBO, capabilities);
            c181628gl.A05();
            z2 = true;
        }
        C2Q5 c2q5 = new C2Q5();
        c2q5.A00 = c181688gr;
        c2q5.A01(Boolean.valueOf(z2), "thread_safe");
        return new C2Q6(c2q5);
    }

    public final C178278Zr A04(InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, InterfaceC22325Ajm interfaceC22325Ajm, InterfaceC22329Ajq interfaceC22329Ajq, C6ZV c6zv, Capabilities capabilities, boolean z) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        C24750yX.A0G(interfaceC187048r6, 1);
        C24750yX.A0G(interfaceC22325Ajm, 4);
        EnumC181448gJ enumC181448gJBBO = interfaceC22329Ajq.BBO();
        InterfaceC163747kx interfaceC163747kx = this.A0D;
        if (enumC181448gJBBO == null) {
            C24750yX.A0F(enumC181448gJBBO);
        }
        if (interfaceC163747kx.BWo(enumC181448gJBBO) && enumC181448gJBBO == EnumC181448gJ.A0G) {
            return A01(interfaceC187048r6, interfaceC141096ir, interfaceC22325Ajm, (C181488gO) interfaceC22329Ajq, c6zv, capabilities, z);
        }
        return null;
    }
}
