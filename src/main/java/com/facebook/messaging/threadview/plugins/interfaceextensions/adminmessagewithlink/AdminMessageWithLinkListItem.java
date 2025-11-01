package com.facebook.messaging.threadview.plugins.interfaceextensions.adminmessagewithlink;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.theme.adminmessagewithlink.ChangeThemeAdminMessageWithLink;
import com.facebook.messaging.games.plugins.botfeedback.adminmessage.InstantGamesBotFeedbackAdminMessageWithLink;
import com.facebook.messaging.magicwords.plugins.production.adminmessagewithlink.MagicWordsAdminMessageWithLink;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.LinkCTAAdminTextProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagingOffersReminderAdminTextProperties;
import com.facebook.messaging.model.messages.P2BPrivacyDisclosureAdminTextProperties;
import com.facebook.messaging.model.messages.P2BSellerReviewPostSubmissionAdminTextProperties;
import com.facebook.messaging.model.messages.PaymentsSupportCaseProperties;
import com.facebook.messaging.model.messages.ServiceBookingLegalDisclaimerXMATProperties;
import com.facebook.messaging.model.messages.UGCAIProfileXMATProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.payments.plugins.core.adminmessagewithlink.b2cescalation.B2CMessengerEscalationAdminMessageWithLink;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.A7l;
import p000X.A7p;
import p000X.A7t;
import p000X.A7u;
import p000X.A8A;
import p000X.A8B;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC182488iM;
import p000X.AbstractC182518iQ;
import p000X.AbstractC182628ie;
import p000X.AbstractC199009am;
import p000X.AbstractC199059ar;
import p000X.AbstractC199099av;
import p000X.AbstractC199119ax;
import p000X.AbstractC204839nl;
import p000X.AbstractC204859nn;
import p000X.AbstractC204959nx;
import p000X.AbstractC204989o0;
import p000X.AbstractC205029o4;
import p000X.AbstractC47573Mkd;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0CT;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C178048Yr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C200769fo;
import p000X.C205269oa;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2A7;
import p000X.C4H2;
import p000X.C54182bI;
import p000X.C866741p;
import p000X.C8YY;
import p000X.C8ZT;
import p000X.D8A;
import p000X.DF0;
import p000X.ECE;
import p000X.GDs;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.ViewOnClickListenerC34483GaG;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class AdminMessageWithLinkListItem {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4 A[Catch: Exception -> 0x00ce, all -> 0x00d4, TRY_ENTER, TryCatch #27 {Exception -> 0x00ce, blocks: (B:8:0x0051, B:10:0x0055, B:12:0x005b, B:18:0x0073, B:20:0x0077, B:22:0x0085, B:25:0x00c7, B:26:0x00cb, B:24:0x00c4, B:13:0x0060, B:15:0x0068, B:16:0x006d), top: B:853:0x0051, outer: #37 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8 A[Catch: all -> 0x0c5c, TRY_LEAVE, TryCatch #43 {all -> 0x0c5c, blocks: (B:5:0x0040, B:7:0x0045, B:23:0x00c0, B:34:0x00df, B:31:0x00d5, B:813:0x0c54, B:814:0x0c57, B:35:0x00e2, B:37:0x00e8, B:71:0x01fd, B:804:0x0c3c, B:77:0x020a, B:80:0x0214, B:82:0x0218, B:108:0x026b, B:105:0x0261, B:109:0x026e, B:111:0x0272, B:802:0x0c34, B:516:0x08b3, B:128:0x02c9, B:130:0x02cd, B:146:0x0327, B:157:0x0343, B:154:0x0339, B:158:0x0346, B:160:0x034a, B:171:0x0390, B:174:0x039a, B:176:0x039e, B:217:0x041f, B:214:0x0415, B:218:0x0422, B:220:0x0426, B:227:0x045c, B:233:0x0469, B:236:0x0473, B:238:0x0477, B:262:0x04e3, B:278:0x0506, B:275:0x04fc, B:279:0x0509, B:281:0x050d, B:283:0x053d, B:810:0x0c49, B:286:0x0547, B:288:0x054b, B:306:0x059f, B:317:0x05bb, B:314:0x05b1, B:318:0x05be, B:320:0x05c2, B:322:0x05ee, B:325:0x05f8, B:327:0x05fc, B:357:0x066d, B:354:0x0663, B:358:0x0670, B:360:0x0674, B:362:0x0695, B:365:0x069f, B:367:0x06a3, B:401:0x0710, B:398:0x0706, B:402:0x0713, B:404:0x0717, B:411:0x0742, B:414:0x074c, B:416:0x0750, B:444:0x07a9, B:441:0x079f, B:445:0x07ac, B:447:0x07b0, B:461:0x07e3, B:464:0x07ed, B:466:0x07f1, B:505:0x0873, B:502:0x0869, B:506:0x0876, B:508:0x087a, B:510:0x08a6, B:519:0x08bd, B:521:0x08c1, B:549:0x0914, B:546:0x090a, B:550:0x0917, B:552:0x091b, B:561:0x0954, B:564:0x095e, B:566:0x0962, B:594:0x09bb, B:591:0x09b1, B:595:0x09be, B:597:0x09c2, B:611:0x09f3, B:614:0x09fd, B:616:0x0a01, B:655:0x0a7c, B:652:0x0a72, B:656:0x0a7f, B:658:0x0a83, B:681:0x0ac3, B:684:0x0acd, B:686:0x0ad1, B:714:0x0b26, B:711:0x0b1c, B:715:0x0b29, B:717:0x0b2d, B:740:0x0b6e, B:743:0x0b78, B:745:0x0b7c, B:773:0x0bd7, B:770:0x0bcb, B:774:0x0bda, B:776:0x0bde, B:799:0x0c2b, B:83:0x0224, B:85:0x0228, B:87:0x022e, B:95:0x0249, B:97:0x024f, B:99:0x0257, B:100:0x0259, B:88:0x0233, B:90:0x023b, B:91:0x0240, B:102:0x025d, B:103:0x025f, B:328:0x0608, B:330:0x060c, B:332:0x0612, B:340:0x062d, B:342:0x0643, B:344:0x0647, B:346:0x0651, B:348:0x0659, B:349:0x065b, B:333:0x0617, B:335:0x061f, B:336:0x0624, B:351:0x065f, B:352:0x0661, B:467:0x07fd, B:469:0x0801, B:471:0x0807, B:487:0x0848, B:489:0x084c, B:491:0x0858, B:492:0x085a, B:472:0x080c, B:474:0x0812, B:476:0x0816, B:477:0x081b, B:483:0x083d, B:480:0x0821, B:482:0x083a, B:496:0x0860, B:497:0x0863, B:499:0x0865, B:500:0x0867, B:221:0x042e, B:223:0x043a, B:226:0x0448, B:231:0x0467, B:567:0x096e, B:569:0x0972, B:571:0x0978, B:581:0x0995, B:583:0x099b, B:585:0x09a7, B:586:0x09a9, B:572:0x097d, B:574:0x0983, B:576:0x0987, B:577:0x098c, B:588:0x09ad, B:589:0x09af, B:289:0x0557, B:291:0x055b, B:293:0x0561, B:301:0x057b, B:303:0x0581, B:305:0x0589, B:308:0x05a5, B:309:0x05a9, B:294:0x0566, B:296:0x056c, B:298:0x0570, B:299:0x0575, B:311:0x05ad, B:312:0x05af, B:617:0x0a0d, B:619:0x0a11, B:621:0x0a17, B:637:0x0a4f, B:639:0x0a55, B:641:0x0a61, B:642:0x0a63, B:622:0x0a1c, B:624:0x0a22, B:626:0x0a26, B:627:0x0a2b, B:633:0x0a44, B:630:0x0a31, B:632:0x0a41, B:646:0x0a69, B:647:0x0a6c, B:649:0x0a6e, B:650:0x0a70, B:112:0x027a, B:114:0x028c, B:116:0x0290, B:118:0x029d, B:120:0x02a3, B:122:0x02a7, B:126:0x02b3, B:127:0x02ba, B:514:0x08b1, B:161:0x0352, B:163:0x0363, B:165:0x0367, B:169:0x037c, B:170:0x0383, B:509:0x0882, B:131:0x02d9, B:133:0x02dd, B:135:0x02e3, B:141:0x02fb, B:143:0x0306, B:145:0x0312, B:148:0x032d, B:149:0x0331, B:136:0x02e8, B:138:0x02f0, B:139:0x02f5, B:151:0x0335, B:152:0x0337, B:239:0x0483, B:241:0x0487, B:243:0x048d, B:257:0x04c2, B:259:0x04c8, B:261:0x04d0, B:264:0x04e9, B:265:0x04ed, B:244:0x0492, B:246:0x0498, B:248:0x049c, B:249:0x04a1, B:255:0x04ba, B:252:0x04a7, B:254:0x04b7, B:269:0x04f3, B:270:0x04f6, B:272:0x04f8, B:273:0x04fa, B:368:0x06af, B:370:0x06b3, B:372:0x06b9, B:382:0x06d6, B:384:0x06da, B:386:0x06e6, B:388:0x06f2, B:390:0x06f6, B:392:0x06fc, B:393:0x06fe, B:373:0x06be, B:375:0x06c4, B:377:0x06c8, B:378:0x06cd, B:395:0x0702, B:396:0x0704, B:282:0x0515, B:808:0x0c47, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e, B:522:0x08cd, B:524:0x08d1, B:526:0x08d7, B:536:0x08f4, B:538:0x08f8, B:540:0x0900, B:541:0x0902, B:527:0x08dc, B:529:0x08e2, B:531:0x08e6, B:532:0x08eb, B:543:0x0906, B:544:0x0908, B:38:0x00f0, B:40:0x011f, B:42:0x0123, B:44:0x0148, B:45:0x014c, B:66:0x01cf, B:68:0x01d3, B:69:0x01da, B:51:0x0158, B:53:0x0160, B:55:0x0168, B:56:0x016c, B:58:0x0185, B:57:0x016f, B:59:0x0188, B:61:0x0197, B:62:0x019b, B:64:0x019e, B:65:0x01b4, B:70:0x01df, B:75:0x0208, B:746:0x0b88, B:748:0x0b8c, B:750:0x0b92, B:760:0x0baf, B:762:0x0bb5, B:764:0x0bc1, B:765:0x0bc3, B:751:0x0b97, B:753:0x0b9d, B:755:0x0ba1, B:756:0x0ba6, B:767:0x0bc7, B:768:0x0bc9, B:177:0x03aa, B:179:0x03ae, B:181:0x03b4, B:197:0x03ec, B:199:0x03f2, B:201:0x03fc, B:203:0x0404, B:204:0x0406, B:182:0x03b9, B:184:0x03bf, B:186:0x03c3, B:187:0x03c8, B:193:0x03e1, B:190:0x03ce, B:192:0x03de, B:208:0x040c, B:209:0x040f, B:211:0x0411, B:212:0x0413, B:8:0x0051, B:10:0x0055, B:12:0x005b, B:18:0x0073, B:20:0x0077, B:22:0x0085, B:25:0x00c7, B:26:0x00cb, B:24:0x00c4, B:13:0x0060, B:15:0x0068, B:16:0x006d, B:28:0x00cf, B:29:0x00d3, B:687:0x0add, B:689:0x0ae1, B:691:0x0ae7, B:701:0x0b04, B:703:0x0b0a, B:705:0x0b12, B:706:0x0b14, B:692:0x0aec, B:694:0x0af2, B:696:0x0af6, B:697:0x0afb, B:708:0x0b18, B:709:0x0b1a, B:417:0x075c, B:419:0x0760, B:421:0x0766, B:431:0x0783, B:433:0x0789, B:435:0x0795, B:436:0x0797, B:422:0x076b, B:424:0x0771, B:426:0x0775, B:427:0x077a, B:438:0x079b, B:439:0x079d), top: B:870:0x0040, inners: #2, #3, #8, #9, #12, #13, #14, #17, #21, #24, #28, #30, #32, #33, #34, #36, #37, #41, #44 }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x07d9 A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x09e8 A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0ab1 A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0ab7  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0aba A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0b5b A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0b61  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0b64 A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:742:0x0b76  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0bfb  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0c09  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0c0e A[Catch: Exception -> 0x0c46, all -> 0x0c48, TryCatch #40 {Exception -> 0x0c46, blocks: (B:282:0x0515, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e), top: B:858:0x050b, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0214 A[Catch: all -> 0x0c5c, TryCatch #43 {all -> 0x0c5c, blocks: (B:5:0x0040, B:7:0x0045, B:23:0x00c0, B:34:0x00df, B:31:0x00d5, B:813:0x0c54, B:814:0x0c57, B:35:0x00e2, B:37:0x00e8, B:71:0x01fd, B:804:0x0c3c, B:77:0x020a, B:80:0x0214, B:82:0x0218, B:108:0x026b, B:105:0x0261, B:109:0x026e, B:111:0x0272, B:802:0x0c34, B:516:0x08b3, B:128:0x02c9, B:130:0x02cd, B:146:0x0327, B:157:0x0343, B:154:0x0339, B:158:0x0346, B:160:0x034a, B:171:0x0390, B:174:0x039a, B:176:0x039e, B:217:0x041f, B:214:0x0415, B:218:0x0422, B:220:0x0426, B:227:0x045c, B:233:0x0469, B:236:0x0473, B:238:0x0477, B:262:0x04e3, B:278:0x0506, B:275:0x04fc, B:279:0x0509, B:281:0x050d, B:283:0x053d, B:810:0x0c49, B:286:0x0547, B:288:0x054b, B:306:0x059f, B:317:0x05bb, B:314:0x05b1, B:318:0x05be, B:320:0x05c2, B:322:0x05ee, B:325:0x05f8, B:327:0x05fc, B:357:0x066d, B:354:0x0663, B:358:0x0670, B:360:0x0674, B:362:0x0695, B:365:0x069f, B:367:0x06a3, B:401:0x0710, B:398:0x0706, B:402:0x0713, B:404:0x0717, B:411:0x0742, B:414:0x074c, B:416:0x0750, B:444:0x07a9, B:441:0x079f, B:445:0x07ac, B:447:0x07b0, B:461:0x07e3, B:464:0x07ed, B:466:0x07f1, B:505:0x0873, B:502:0x0869, B:506:0x0876, B:508:0x087a, B:510:0x08a6, B:519:0x08bd, B:521:0x08c1, B:549:0x0914, B:546:0x090a, B:550:0x0917, B:552:0x091b, B:561:0x0954, B:564:0x095e, B:566:0x0962, B:594:0x09bb, B:591:0x09b1, B:595:0x09be, B:597:0x09c2, B:611:0x09f3, B:614:0x09fd, B:616:0x0a01, B:655:0x0a7c, B:652:0x0a72, B:656:0x0a7f, B:658:0x0a83, B:681:0x0ac3, B:684:0x0acd, B:686:0x0ad1, B:714:0x0b26, B:711:0x0b1c, B:715:0x0b29, B:717:0x0b2d, B:740:0x0b6e, B:743:0x0b78, B:745:0x0b7c, B:773:0x0bd7, B:770:0x0bcb, B:774:0x0bda, B:776:0x0bde, B:799:0x0c2b, B:83:0x0224, B:85:0x0228, B:87:0x022e, B:95:0x0249, B:97:0x024f, B:99:0x0257, B:100:0x0259, B:88:0x0233, B:90:0x023b, B:91:0x0240, B:102:0x025d, B:103:0x025f, B:328:0x0608, B:330:0x060c, B:332:0x0612, B:340:0x062d, B:342:0x0643, B:344:0x0647, B:346:0x0651, B:348:0x0659, B:349:0x065b, B:333:0x0617, B:335:0x061f, B:336:0x0624, B:351:0x065f, B:352:0x0661, B:467:0x07fd, B:469:0x0801, B:471:0x0807, B:487:0x0848, B:489:0x084c, B:491:0x0858, B:492:0x085a, B:472:0x080c, B:474:0x0812, B:476:0x0816, B:477:0x081b, B:483:0x083d, B:480:0x0821, B:482:0x083a, B:496:0x0860, B:497:0x0863, B:499:0x0865, B:500:0x0867, B:221:0x042e, B:223:0x043a, B:226:0x0448, B:231:0x0467, B:567:0x096e, B:569:0x0972, B:571:0x0978, B:581:0x0995, B:583:0x099b, B:585:0x09a7, B:586:0x09a9, B:572:0x097d, B:574:0x0983, B:576:0x0987, B:577:0x098c, B:588:0x09ad, B:589:0x09af, B:289:0x0557, B:291:0x055b, B:293:0x0561, B:301:0x057b, B:303:0x0581, B:305:0x0589, B:308:0x05a5, B:309:0x05a9, B:294:0x0566, B:296:0x056c, B:298:0x0570, B:299:0x0575, B:311:0x05ad, B:312:0x05af, B:617:0x0a0d, B:619:0x0a11, B:621:0x0a17, B:637:0x0a4f, B:639:0x0a55, B:641:0x0a61, B:642:0x0a63, B:622:0x0a1c, B:624:0x0a22, B:626:0x0a26, B:627:0x0a2b, B:633:0x0a44, B:630:0x0a31, B:632:0x0a41, B:646:0x0a69, B:647:0x0a6c, B:649:0x0a6e, B:650:0x0a70, B:112:0x027a, B:114:0x028c, B:116:0x0290, B:118:0x029d, B:120:0x02a3, B:122:0x02a7, B:126:0x02b3, B:127:0x02ba, B:514:0x08b1, B:161:0x0352, B:163:0x0363, B:165:0x0367, B:169:0x037c, B:170:0x0383, B:509:0x0882, B:131:0x02d9, B:133:0x02dd, B:135:0x02e3, B:141:0x02fb, B:143:0x0306, B:145:0x0312, B:148:0x032d, B:149:0x0331, B:136:0x02e8, B:138:0x02f0, B:139:0x02f5, B:151:0x0335, B:152:0x0337, B:239:0x0483, B:241:0x0487, B:243:0x048d, B:257:0x04c2, B:259:0x04c8, B:261:0x04d0, B:264:0x04e9, B:265:0x04ed, B:244:0x0492, B:246:0x0498, B:248:0x049c, B:249:0x04a1, B:255:0x04ba, B:252:0x04a7, B:254:0x04b7, B:269:0x04f3, B:270:0x04f6, B:272:0x04f8, B:273:0x04fa, B:368:0x06af, B:370:0x06b3, B:372:0x06b9, B:382:0x06d6, B:384:0x06da, B:386:0x06e6, B:388:0x06f2, B:390:0x06f6, B:392:0x06fc, B:393:0x06fe, B:373:0x06be, B:375:0x06c4, B:377:0x06c8, B:378:0x06cd, B:395:0x0702, B:396:0x0704, B:282:0x0515, B:808:0x0c47, B:321:0x05ca, B:361:0x067c, B:405:0x071f, B:407:0x072d, B:410:0x0738, B:409:0x0731, B:448:0x07b8, B:450:0x07c8, B:453:0x07cd, B:455:0x07d1, B:459:0x07d9, B:460:0x07df, B:553:0x0923, B:556:0x0937, B:559:0x0943, B:560:0x0950, B:598:0x09ca, B:600:0x09d7, B:603:0x09dc, B:605:0x09e0, B:609:0x09e8, B:610:0x09ef, B:659:0x0a8b, B:661:0x0a99, B:666:0x0aa2, B:668:0x0aa6, B:669:0x0aa8, B:672:0x0aad, B:674:0x0ab1, B:679:0x0aba, B:680:0x0abf, B:718:0x0b35, B:720:0x0b43, B:725:0x0b4c, B:727:0x0b50, B:728:0x0b52, B:731:0x0b57, B:733:0x0b5b, B:738:0x0b64, B:739:0x0b6a, B:777:0x0be6, B:779:0x0bf5, B:785:0x0bff, B:787:0x0c03, B:788:0x0c05, B:791:0x0c0a, B:793:0x0c0e, B:797:0x0c17, B:798:0x0c1e, B:522:0x08cd, B:524:0x08d1, B:526:0x08d7, B:536:0x08f4, B:538:0x08f8, B:540:0x0900, B:541:0x0902, B:527:0x08dc, B:529:0x08e2, B:531:0x08e6, B:532:0x08eb, B:543:0x0906, B:544:0x0908, B:38:0x00f0, B:40:0x011f, B:42:0x0123, B:44:0x0148, B:45:0x014c, B:66:0x01cf, B:68:0x01d3, B:69:0x01da, B:51:0x0158, B:53:0x0160, B:55:0x0168, B:56:0x016c, B:58:0x0185, B:57:0x016f, B:59:0x0188, B:61:0x0197, B:62:0x019b, B:64:0x019e, B:65:0x01b4, B:70:0x01df, B:75:0x0208, B:746:0x0b88, B:748:0x0b8c, B:750:0x0b92, B:760:0x0baf, B:762:0x0bb5, B:764:0x0bc1, B:765:0x0bc3, B:751:0x0b97, B:753:0x0b9d, B:755:0x0ba1, B:756:0x0ba6, B:767:0x0bc7, B:768:0x0bc9, B:177:0x03aa, B:179:0x03ae, B:181:0x03b4, B:197:0x03ec, B:199:0x03f2, B:201:0x03fc, B:203:0x0404, B:204:0x0406, B:182:0x03b9, B:184:0x03bf, B:186:0x03c3, B:187:0x03c8, B:193:0x03e1, B:190:0x03ce, B:192:0x03de, B:208:0x040c, B:209:0x040f, B:211:0x0411, B:212:0x0413, B:8:0x0051, B:10:0x0055, B:12:0x005b, B:18:0x0073, B:20:0x0077, B:22:0x0085, B:25:0x00c7, B:26:0x00cb, B:24:0x00c4, B:13:0x0060, B:15:0x0068, B:16:0x006d, B:28:0x00cf, B:29:0x00d3, B:687:0x0add, B:689:0x0ae1, B:691:0x0ae7, B:701:0x0b04, B:703:0x0b0a, B:705:0x0b12, B:706:0x0b14, B:692:0x0aec, B:694:0x0af2, B:696:0x0af6, B:697:0x0afb, B:708:0x0b18, B:709:0x0b1a, B:417:0x075c, B:419:0x0760, B:421:0x0766, B:431:0x0783, B:433:0x0789, B:435:0x0795, B:436:0x0797, B:422:0x076b, B:424:0x0771, B:426:0x0775, B:427:0x077a, B:438:0x079b, B:439:0x079d), top: B:870:0x0040, inners: #2, #3, #8, #9, #12, #13, #14, #17, #21, #24, #28, #30, #32, #33, #34, #36, #37, #41, #44 }] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r10v25, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r10v28, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r2v273, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v101 */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v108 */
    /* JADX WARN: Type inference failed for: r5v109 */
    /* JADX WARN: Type inference failed for: r5v110 */
    /* JADX WARN: Type inference failed for: r5v119 */
    /* JADX WARN: Type inference failed for: r5v120 */
    /* JADX WARN: Type inference failed for: r5v121 */
    /* JADX WARN: Type inference failed for: r5v122 */
    /* JADX WARN: Type inference failed for: r5v123 */
    /* JADX WARN: Type inference failed for: r5v126 */
    /* JADX WARN: Type inference failed for: r5v127 */
    /* JADX WARN: Type inference failed for: r5v128 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.facebook.messaging.games.plugins.botfeedback.adminmessage.InstantGamesBotFeedbackAdminMessageWithLink, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v27, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v38, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v41, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v55, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v63, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r5v64, types: [com.facebook.messaging.magicwords.plugins.production.adminmessagewithlink.MagicWordsAdminMessageWithLink, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v67, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v75, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r5v77, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.facebook.messaging.model.messages.GenericAdminMessageInfo] */
    /* JADX WARN: Type inference failed for: r5v94 */
    /* JADX WARN: Type inference failed for: r5v95 */
    /* JADX WARN: Type inference failed for: r5v96 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8ZT A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, C178048Yr c178048Yr) {
        Object obj;
        Object obj2;
        long j;
        boolean zBooleanValue;
        Boolean bool;
        ?? r5;
        Object obj3;
        Context context2;
        Boolean boolBZU;
        boolean zBooleanValue2;
        Boolean bool2;
        ?? r52;
        Object obj4;
        Context context3;
        Boolean boolBZU2;
        boolean zA0F;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        String str;
        A7u a7u;
        String str2;
        C8ZT c8zt;
        long j2;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        UGCAIProfileXMATProperties uGCAIProfileXMATProperties;
        boolean zA00;
        Boolean bool4;
        Boolean boolBZU4;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2;
        MessagingOffersReminderAdminTextProperties messagingOffersReminderAdminTextProperties;
        boolean zA002;
        Boolean bool5;
        Object obj6;
        Boolean boolBZU5;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData3;
        P2BSellerReviewPostSubmissionAdminTextProperties p2BSellerReviewPostSubmissionAdminTextProperties;
        String str3;
        boolean zA003;
        Boolean bool6;
        Object obj7;
        Boolean boolBZU6;
        boolean zA004;
        Boolean bool7;
        GenericAdminMessageInfo genericAdminMessageInfo;
        Boolean boolBZU7;
        boolean zBooleanValue4;
        Boolean bool8;
        GenericAdminMessageInfo genericAdminMessageInfo2;
        Boolean boolBZU8;
        String str4;
        boolean zA005;
        Boolean bool9;
        Object obj8;
        Boolean boolBZU9;
        String strA0t;
        boolean zA006;
        Boolean bool10;
        ?? r53;
        Object obj9;
        Context context4;
        GenericAdminMessageInfo genericAdminMessageInfo3;
        String str5;
        Boolean boolBZU10;
        boolean zA01;
        ?? r54;
        Object obj10;
        Context context5;
        Boolean boolBZU11;
        boolean zA007;
        Boolean bool11;
        ?? r55;
        Object obj11;
        Context context6;
        Boolean boolBZU12;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData4;
        boolean zA012;
        ?? r10;
        Object obj12;
        B2CMessengerEscalationAdminMessageWithLink b2CMessengerEscalationAdminMessageWithLink;
        Boolean boolBZU13;
        boolean z;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData5;
        String str6;
        boolean zA013;
        ?? r56;
        Object obj13;
        Context context7;
        Boolean boolBZU14;
        int i;
        int iA01;
        boolean zBooleanValue5;
        Object obj14;
        ThreadKey threadKey2;
        GenericAdminMessageInfo genericAdminMessageInfo4;
        Boolean boolBZU15;
        String str7 = null;
        Message message = c178048Yr.A00;
        String str8 = message.A1f;
        if (str8 == null) {
            throw AnonymousClass001.A0O();
        }
        Context context8 = context;
        ThreadKey threadKey3 = threadKey;
        C200769fo c200769fo = ((C205269oa) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_adminmessagewithlink_AdminMessageWithLinkInterfaceSpec", "AdminMessages", new Object[]{context8, str8, message.A0D, AbstractC93734aB.A13(message), message.A04(), threadKey3, threadSummary, c0x0, interfaceC165037nE, interfaceC187048r6, fbUserSession})).A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c200769fo.A0C;
        c1ye.A05("messaging.threadview.adminmessagewithlink.AdminMessageWithLinkInterfaceSpec", "getAdminMessageViewModel");
        try {
            Context context9 = context8;
            ThreadKey threadKey4 = threadKey3;
            if (c200769fo.A0J == null) {
                atomicIntegerA15.getAndIncrement();
                ?? r57 = c200769fo.A0C;
                r57.A02("messaging.customthreads.core.theme.adminmessagewithlink.ChangeThemeAdminMessageWithLink");
                try {
                    try {
                        C4H2 c4h2 = c200769fo.A03;
                        if (c4h2 == null || (boolBZU15 = c4h2.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            Boolean boolA00 = AbstractC182628ie.A00(i2);
                            zBooleanValue5 = boolA00 != null ? boolA00.booleanValue() : AbstractC182628ie.A01(r57, atomicIntegerA15, i2);
                        } else {
                            zBooleanValue5 = boolBZU15.booleanValue();
                        }
                        if (!zBooleanValue5 || (genericAdminMessageInfo4 = c200769fo.A08) == null) {
                            obj14 = C1Y5.A03;
                            threadKey2 = threadKey3;
                            c200769fo.A0J = obj14;
                            C18P.A17(r57);
                            context9 = r57;
                            threadKey4 = threadKey2;
                            obj = c200769fo.A0J;
                            obj2 = C1Y5.A03;
                            if (obj != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.customthreads.core.theme.adminmessagewithlink.ChangeThemeAdminMessageWithLink", "getAdminMessageViewModel");
                                try {
                                    try {
                                        ChangeThemeAdminMessageWithLink changeThemeAdminMessageWithLink = c200769fo.A05;
                                        Context context10 = c200769fo.A00;
                                        GenericAdminMessageInfo genericAdminMessageInfo5 = c200769fo.A08;
                                        String str9 = c200769fo.A0T;
                                        ThreadKey threadKey5 = c200769fo.A09;
                                        ThreadSummary threadSummary2 = c200769fo.A0A;
                                        C0X0 c0x02 = c200769fo.A01;
                                        InterfaceC187048r6 interfaceC187048r62 = c200769fo.A04;
                                        AbstractC93754aD.A1L(context10, threadKey5);
                                        C24750yX.A0G(c0x02, 5);
                                        C273418w c273418wA00 = C273518x.A00(68283);
                                        C273418w c273418wA002 = C273518x.A00(100075);
                                        Drawable drawable = null;
                                        drawable = null;
                                        String string = context10.getString(2132027076);
                                        if (genericAdminMessageInfo5 != null && genericAdminMessageInfo5.A0O) {
                                            GDs gDs = (GDs) C273418w.A0D(changeThemeAdminMessageWithLink.A01);
                                            C273418w.A0G(((C866741p) C273418w.A0D(changeThemeAdminMessageWithLink.A03)).A00);
                                            ImmutableList immutableListA00 = gDs.A00(genericAdminMessageInfo5.A0D);
                                            Drawable drawable2 = context10.getDrawable(C01903.customization_color_change_icon);
                                            Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
                                            if (!immutableListA00.isEmpty() || drawableMutate == null) {
                                                int size = immutableListA00.size();
                                                int[] iArr = new int[size];
                                                for (int i3 = 0; i3 < size; i3++) {
                                                    Object obj15 = immutableListA00.get(i3);
                                                    if (obj15 instanceof Integer) {
                                                        iA01 = AnonymousClass001.A01(obj15);
                                                    } else {
                                                        Object obj16 = immutableListA00.get(i3);
                                                        C24750yX.A0K(obj16, C18M.A00(5));
                                                        iA01 = (int) Long.parseLong((String) obj16, 16);
                                                    }
                                                    iArr[i3] = iA01;
                                                }
                                                int iA03 = C0CS.A03(C18N.A0F(context10), 8.0f);
                                                Rect rect = D8A.A00;
                                                if (size == 0) {
                                                    throw C18N.A0k();
                                                }
                                                if (size > 1) {
                                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
                                                    gradientDrawable.mutate();
                                                    gradientDrawable.setShape(1);
                                                    int i4 = iA03 * 2;
                                                    gradientDrawable.setSize(i4, i4);
                                                    gradientDrawable.setGradientType(0);
                                                    drawable = gradientDrawable;
                                                } else {
                                                    int i5 = iArr[0];
                                                    ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                                                    shapeDrawable.setPadding(D8A.A00);
                                                    shapeDrawable.mutate().setColorFilter(i5, PorterDuff.Mode.SRC_IN);
                                                    drawable = shapeDrawable;
                                                }
                                            } else {
                                                int color = genericAdminMessageInfo5.A01;
                                                if (color == 0) {
                                                    color = context10.getColor(C01872._name_removed__res_0x7f1802a5);
                                                }
                                                drawableMutate.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                                                drawable = drawableMutate;
                                            }
                                        }
                                        c8zt = new C8ZT(drawable, new DF0(0, c273418wA002, c0x02, c273418wA00, changeThemeAdminMessageWithLink, threadSummary2, interfaceC187048r62, threadKey5), string, str9, false);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        return c8zt;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            Context context11 = context9;
                            ThreadKey threadKey6 = threadKey4;
                            if (c200769fo.A0R == null) {
                                atomicIntegerA15.getAndIncrement();
                                ?? r102 = c200769fo.A0C;
                                r102.A02("messaging.payments.core.adminmessagewithlink.paymentscta.PaymentsCTAAdminMessageWithLink");
                                try {
                                    try {
                                        C4H2 c4h22 = c200769fo.A03;
                                        if (c4h22 == null || (boolBZU14 = c4h22.BZU("com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch")) == null) {
                                            int i6 = C1Y5.A00;
                                            Boolean boolA002 = AbstractC182518iQ.A00(i6);
                                            if (boolA002 != null) {
                                                zA013 = boolA002.booleanValue();
                                                r56 = i6;
                                            } else {
                                                zA013 = AbstractC182518iQ.A01(r102, atomicIntegerA15, i6);
                                                r56 = i6;
                                            }
                                        } else {
                                            zA013 = boolBZU14.booleanValue();
                                            r56 = "com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch";
                                        }
                                        if (zA013) {
                                            r56 = c200769fo.A08;
                                            ImmutableList immutableList = C2A7.A06;
                                            if (r56 != 0 && AbstractC165607oQ.A1Y(r56, "LINK_CTA")) {
                                                obj13 = C1Y5.A02;
                                                context7 = r56;
                                            }
                                            c200769fo.A0R = obj13;
                                            C18P.A17(r102);
                                            context11 = context7;
                                            threadKey6 = r102;
                                        }
                                        obj13 = obj2;
                                        context7 = r56;
                                        c200769fo.A0R = obj13;
                                        C18P.A17(r102);
                                        context11 = context7;
                                        threadKey6 = r102;
                                    } catch (Exception e2) {
                                        c200769fo.A0R = obj2;
                                        throw e2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = r102.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            try {
                                try {
                                    if (c200769fo.A0R != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.payments.core.adminmessagewithlink.paymentscta.PaymentsCTAAdminMessageWithLink", "getAdminMessageViewModel");
                                        Context context12 = c200769fo.A00;
                                        GenericAdminMessageInfo genericAdminMessageInfo6 = c200769fo.A08;
                                        FbUserSession fbUserSession2 = c200769fo.A02;
                                        AbstractC93754aD.A1K(context12, fbUserSession2);
                                        C273418w c273418wA0Q = AbstractC165607oQ.A0Q();
                                        ViewOnClickListenerC34483GaG viewOnClickListenerC34483GaG = null;
                                        String str10 = null;
                                        String str11 = null;
                                        if (genericAdminMessageInfo6 == null || (genericAdminMessageExtensibleData5 = genericAdminMessageInfo6.A03) == null) {
                                            z = true;
                                        } else {
                                            z = true;
                                            LinkCTAAdminTextProperties linkCTAAdminTextProperties = (LinkCTAAdminTextProperties) genericAdminMessageExtensibleData5;
                                            C24750yX.A0F(linkCTAAdminTextProperties);
                                            str11 = linkCTAAdminTextProperties.A04;
                                            str10 = linkCTAAdminTextProperties.A01;
                                            if (str10 != null && str10.length() != 0 && (str6 = linkCTAAdminTextProperties.A02) != null && str6.length() != 0) {
                                                z = false;
                                            }
                                            viewOnClickListenerC34483GaG = new ViewOnClickListenerC34483GaG(8, context12, fbUserSession2, c273418wA0Q, genericAdminMessageInfo6);
                                        }
                                        c8zt = new C8ZT(null, viewOnClickListenerC34483GaG, str10, str11, z);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        Context context13 = context11;
                                        ?? r103 = threadKey6;
                                        if (c200769fo.A0Q == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            ?? r58 = c200769fo.A0C;
                                            r58.A02("messaging.payments.core.adminmessagewithlink.b2cescalation.B2CMessengerEscalationAdminMessageWithLink");
                                            try {
                                                try {
                                                    C4H2 c4h23 = c200769fo.A03;
                                                    if (c4h23 == null || (boolBZU13 = c4h23.BZU("com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch")) == null) {
                                                        int i7 = C1Y5.A00;
                                                        Boolean boolA003 = AbstractC182518iQ.A00(i7);
                                                        if (boolA003 != null) {
                                                            zA012 = boolA003.booleanValue();
                                                            r10 = i7;
                                                        } else {
                                                            zA012 = AbstractC182518iQ.A01(r58, atomicIntegerA15, i7);
                                                            r10 = i7;
                                                        }
                                                    } else {
                                                        zA012 = boolBZU13.booleanValue();
                                                        r10 = "com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch";
                                                    }
                                                    if (zA012) {
                                                        r10 = c200769fo.A08;
                                                        C272118f.A01(16759);
                                                        ImmutableList immutableList2 = C2A7.A06;
                                                        if (r10 != 0 && AbstractC165607oQ.A1Y(r10, ECE.A00(44))) {
                                                            FbUserSession fbUserSession3 = c200769fo.A02;
                                                            C24750yX.A0G(fbUserSession3, 1);
                                                            B2CMessengerEscalationAdminMessageWithLink b2CMessengerEscalationAdminMessageWithLink2 = new B2CMessengerEscalationAdminMessageWithLink();
                                                            b2CMessengerEscalationAdminMessageWithLink2.A00 = fbUserSession3;
                                                            b2CMessengerEscalationAdminMessageWithLink2.A01 = C273318u.A00(131714);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c200769fo.A0B = b2CMessengerEscalationAdminMessageWithLink2;
                                                            obj12 = C1Y5.A02;
                                                            b2CMessengerEscalationAdminMessageWithLink = b2CMessengerEscalationAdminMessageWithLink2;
                                                        }
                                                        c200769fo.A0Q = obj12;
                                                        C18P.A17(r58);
                                                        context13 = r58;
                                                        r103 = b2CMessengerEscalationAdminMessageWithLink;
                                                    }
                                                    obj12 = obj2;
                                                    b2CMessengerEscalationAdminMessageWithLink = r10;
                                                    c200769fo.A0Q = obj12;
                                                    C18P.A17(r58);
                                                    context13 = r58;
                                                    r103 = b2CMessengerEscalationAdminMessageWithLink;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    j = r58.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                c200769fo.A0Q = obj2;
                                                throw e3;
                                            }
                                        }
                                        if (c200769fo.A0Q != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.payments.core.adminmessagewithlink.b2cescalation.B2CMessengerEscalationAdminMessageWithLink", "getAdminMessageViewModel");
                                            B2CMessengerEscalationAdminMessageWithLink b2CMessengerEscalationAdminMessageWithLink3 = c200769fo.A0B;
                                            Context context14 = c200769fo.A00;
                                            GenericAdminMessageInfo genericAdminMessageInfo7 = c200769fo.A08;
                                            C24750yX.A0G(context14, 0);
                                            A7p a7p = null;
                                            String str12 = null;
                                            String str13 = null;
                                            boolean z2 = true;
                                            if (genericAdminMessageInfo7 != null && (genericAdminMessageExtensibleData4 = genericAdminMessageInfo7.A03) != null) {
                                                PaymentsSupportCaseProperties paymentsSupportCaseProperties = (PaymentsSupportCaseProperties) genericAdminMessageExtensibleData4;
                                                C24750yX.A0F(paymentsSupportCaseProperties);
                                                str13 = paymentsSupportCaseProperties.A03;
                                                str12 = paymentsSupportCaseProperties.A00;
                                                boolean z3 = paymentsSupportCaseProperties.A04;
                                                String str14 = paymentsSupportCaseProperties.A01;
                                                String str15 = paymentsSupportCaseProperties.A02;
                                                if (z3 && str14 != null && str15 != null) {
                                                    a7p = new A7p(context14, b2CMessengerEscalationAdminMessageWithLink3, str14, str15);
                                                    z2 = false;
                                                }
                                            }
                                            c8zt = new C8ZT(null, a7p, str12, str13, z2);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            Context context15 = context13;
                                            C1YE c1ye2 = r103;
                                            if (c200769fo.A0O == null) {
                                                try {
                                                    atomicIntegerA15.getAndIncrement();
                                                    r103 = c200769fo.A0C;
                                                    r103.A02("messaging.marketplace.marketplaceassistant.adminmessage.MarketplaceAssistantAdminMessage");
                                                    try {
                                                        C4H2 c4h24 = c200769fo.A03;
                                                        if (c4h24 == null || (boolBZU = c4h24.BZU("com.facebook.messaging.marketplace.plugins.marketplaceassistant.MarketplaceMarketplaceassistantKillSwitch")) == null) {
                                                            int i8 = C1Y5.A00;
                                                            int i9 = AbstractC199119ax.A00;
                                                            if (i9 != i8 || (bool = AbstractC199119ax.A01) == null) {
                                                                if (AbstractC199119ax.A01 == null || i9 != i8) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    r103.A03("messaging.marketplace.marketplaceassistant.MarketplaceMarketplaceassistantKillSwitch");
                                                                    try {
                                                                        try {
                                                                            AbstractC199119ax.A01 = true;
                                                                            AbstractC199119ax.A00 = i8;
                                                                        } finally {
                                                                        }
                                                                    } catch (Exception e4) {
                                                                        throw e4;
                                                                    }
                                                                }
                                                                zBooleanValue = AbstractC199119ax.A01.booleanValue();
                                                                r5 = i9;
                                                            } else {
                                                                zBooleanValue = bool.booleanValue();
                                                                r5 = i9;
                                                            }
                                                        } else {
                                                            zBooleanValue = boolBZU.booleanValue();
                                                            r5 = "com.facebook.messaging.marketplace.plugins.marketplaceassistant.MarketplaceMarketplaceassistantKillSwitch";
                                                        }
                                                        if (zBooleanValue) {
                                                            r5 = c200769fo.A08;
                                                            ImmutableList immutableList3 = C2A7.A06;
                                                            if (r5 != 0) {
                                                                r5 = r5.A09;
                                                                if ("MARKETPLACE_ASSISTANT_SUPPORT_CASE_START".equals(r5) || "MARKETPLACE_ASSISTANT_SUPPORT_CASE_END".equals(r5)) {
                                                                    obj3 = C1Y5.A02;
                                                                    context2 = r5;
                                                                }
                                                                c200769fo.A0O = obj3;
                                                                C18P.A17(r103);
                                                                context15 = context2;
                                                                c1ye2 = r103;
                                                            }
                                                        }
                                                        obj3 = obj2;
                                                        context2 = r5;
                                                        c200769fo.A0O = obj3;
                                                        C18P.A17(r103);
                                                        context15 = context2;
                                                        c1ye2 = r103;
                                                    } catch (Exception e5) {
                                                        c200769fo.A0O = obj2;
                                                        throw e5;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    j = r103.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                            if (c200769fo.A0O != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.marketplace.marketplaceassistant.adminmessage.MarketplaceAssistantAdminMessage", "getAdminMessageViewModel");
                                                try {
                                                    try {
                                                        Context context16 = c200769fo.A00;
                                                        GenericAdminMessageInfo genericAdminMessageInfo8 = c200769fo.A08;
                                                        C24750yX.A0G(context16, 0);
                                                        ImmutableList immutableList4 = C2A7.A06;
                                                        if (genericAdminMessageInfo8 != null) {
                                                            int i10 = AbstractC165607oQ.A1Y(genericAdminMessageInfo8, "MARKETPLACE_ASSISTANT_SUPPORT_CASE_START") ? 2132027045 : 2132027044;
                                                            String string2 = context16.getString(i10);
                                                            C24750yX.A0F(string2);
                                                            c8zt = new C8ZT(null, null, null, string2, true);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        }
                                                    } catch (Exception e6) {
                                                        throw e6;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } else {
                                                Context context17 = context15;
                                                if (c200769fo.A0K == null) {
                                                    try {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye2 = c200769fo.A0C;
                                                        c1ye2.A02("messaging.games.botfeedback.adminmessage.InstantGamesBotFeedbackAdminMessageWithLink");
                                                        try {
                                                            C4H2 c4h25 = c200769fo.A03;
                                                            if (c4h25 == null || (boolBZU2 = c4h25.BZU("com.facebook.messaging.games.plugins.botfeedback.GamesBotfeedbackKillSwitch")) == null) {
                                                                int i11 = C1Y5.A00;
                                                                int i12 = AbstractC199099av.A00;
                                                                if (i12 != i11 || (bool2 = AbstractC199099av.A01) == null) {
                                                                    if (AbstractC199099av.A01 == null || i12 != i11) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye2.A03("messaging.games.botfeedback.GamesBotfeedbackKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC199099av.A01 = true;
                                                                                AbstractC199099av.A00 = i11;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e7) {
                                                                            throw e7;
                                                                        }
                                                                    }
                                                                    zBooleanValue2 = AbstractC199099av.A01.booleanValue();
                                                                    r52 = i12;
                                                                } else {
                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                    r52 = i12;
                                                                }
                                                            } else {
                                                                zBooleanValue2 = boolBZU2.booleanValue();
                                                                r52 = "com.facebook.messaging.games.plugins.botfeedback.GamesBotfeedbackKillSwitch";
                                                            }
                                                            if (zBooleanValue2) {
                                                                r52 = c200769fo.A08;
                                                                ImmutableList immutableList5 = C2A7.A06;
                                                                if (r52 != 0 && AbstractC165607oQ.A1Y(r52, "INSTANT_GAME_BOT_FEEDBACK")) {
                                                                    Context context18 = c200769fo.A00;
                                                                    C24750yX.A0G(context18, 1);
                                                                    ?? instantGamesBotFeedbackAdminMessageWithLink = new InstantGamesBotFeedbackAdminMessageWithLink();
                                                                    instantGamesBotFeedbackAdminMessageWithLink.A00 = C273318u.A01(context18, 65696);
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c200769fo.A06 = instantGamesBotFeedbackAdminMessageWithLink;
                                                                    obj4 = C1Y5.A02;
                                                                    context3 = instantGamesBotFeedbackAdminMessageWithLink;
                                                                }
                                                                c200769fo.A0K = obj4;
                                                                C18P.A17(c1ye2);
                                                                context17 = context3;
                                                            }
                                                            obj4 = obj2;
                                                            context3 = r52;
                                                            c200769fo.A0K = obj4;
                                                            C18P.A17(c1ye2);
                                                            context17 = context3;
                                                        } catch (Exception e8) {
                                                            c200769fo.A0K = obj2;
                                                            throw e8;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j = c1ye2.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (c200769fo.A0K != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.games.botfeedback.adminmessage.InstantGamesBotFeedbackAdminMessageWithLink", "getAdminMessageViewModel");
                                                            InstantGamesBotFeedbackAdminMessageWithLink instantGamesBotFeedbackAdminMessageWithLink2 = c200769fo.A06;
                                                            Context context19 = c200769fo.A00;
                                                            FbUserSession fbUserSession4 = c200769fo.A02;
                                                            ThreadSummary threadSummary3 = c200769fo.A0A;
                                                            C0X0 c0x03 = c200769fo.A01;
                                                            String str16 = c200769fo.A0T;
                                                            C24750yX.A0G(context19, 0);
                                                            C18O.A1L(fbUserSession4, 1, c0x03);
                                                            c8zt = A01(new A8A(1, c0x03, threadSummary3, fbUserSession4, instantGamesBotFeedbackAdminMessageWithLink2), context19.getString(2132024245), str16);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } else {
                                                            Context context20 = context17;
                                                            if (c200769fo.A0N == null) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                C1YE c1ye3 = c200769fo.A0C;
                                                                c1ye3.A02("messaging.magicwords.production.adminmessagewithlink.MagicWordsAdminMessageWithLink");
                                                                try {
                                                                    try {
                                                                        C4H2 c4h26 = c200769fo.A03;
                                                                        if (c4h26 == null || (boolBZU12 = c4h26.BZU("com.facebook.messaging.magicwords.plugins.production.MagicWordsProductionKillSwitch")) == null) {
                                                                            int i13 = C1Y5.A00;
                                                                            if (AbstractC47573Mkd.A00 != i13 || (bool11 = AbstractC47573Mkd.A01) == null) {
                                                                                zA007 = AbstractC47573Mkd.A00(c1ye3, atomicIntegerA15, i13);
                                                                                r55 = i13;
                                                                            } else {
                                                                                zA007 = bool11.booleanValue();
                                                                                r55 = i13;
                                                                            }
                                                                        } else {
                                                                            zA007 = boolBZU12.booleanValue();
                                                                            r55 = "com.facebook.messaging.magicwords.plugins.production.MagicWordsProductionKillSwitch";
                                                                        }
                                                                        if (zA007) {
                                                                            r55 = c200769fo.A08;
                                                                            ImmutableList immutableList6 = C2A7.A06;
                                                                            if (r55 != 0 && AbstractC165607oQ.A1Y(r55, "MAGIC_WORDS")) {
                                                                                FbUserSession fbUserSession5 = c200769fo.A02;
                                                                                C24750yX.A0G(fbUserSession5, 2);
                                                                                ?? magicWordsAdminMessageWithLink = new MagicWordsAdminMessageWithLink();
                                                                                magicWordsAdminMessageWithLink.A00 = fbUserSession5;
                                                                                magicWordsAdminMessageWithLink.A01 = C273318u.A00(69163);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                c200769fo.A07 = magicWordsAdminMessageWithLink;
                                                                                obj11 = C1Y5.A02;
                                                                                context6 = magicWordsAdminMessageWithLink;
                                                                            }
                                                                            c200769fo.A0N = obj11;
                                                                            C18P.A17(c1ye3);
                                                                            context20 = context6;
                                                                        }
                                                                        obj11 = obj2;
                                                                        context6 = r55;
                                                                        c200769fo.A0N = obj11;
                                                                        C18P.A17(c1ye3);
                                                                        context20 = context6;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        j = c1ye3.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e9) {
                                                                    c200769fo.A0N = obj2;
                                                                    throw e9;
                                                                }
                                                            }
                                                            if (c200769fo.A0N != obj2) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.magicwords.production.adminmessagewithlink.MagicWordsAdminMessageWithLink", "getAdminMessageViewModel");
                                                                MagicWordsAdminMessageWithLink magicWordsAdminMessageWithLink2 = c200769fo.A07;
                                                                Context context21 = c200769fo.A00;
                                                                ThreadKey threadKey7 = c200769fo.A09;
                                                                c8zt = new C8ZT(null, new A7l(magicWordsAdminMessageWithLink2, threadKey7, 7), context21.getString(2132025022), c200769fo.A0T, AbstractC165627oS.A1X(1, context21, threadKey7));
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                            } else {
                                                                Context context22 = context20;
                                                                if (c200769fo.A0S == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    C1YE c1ye4 = c200769fo.A0C;
                                                                    c1ye4.A02("messaging.pinnedmessages.production.adminmessagewithlink.PinnedMessagesV2AdminMessageWithLink");
                                                                    try {
                                                                        try {
                                                                            C4H2 c4h27 = c200769fo.A03;
                                                                            if (c4h27 == null || (boolBZU11 = c4h27.BZU("com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch")) == null) {
                                                                                int i14 = C1Y5.A00;
                                                                                Boolean boolA004 = C8YY.A00(i14);
                                                                                if (boolA004 != null) {
                                                                                    zA01 = boolA004.booleanValue();
                                                                                    r54 = i14;
                                                                                } else {
                                                                                    zA01 = C8YY.A01(c1ye4, atomicIntegerA15, i14);
                                                                                    r54 = i14;
                                                                                }
                                                                            } else {
                                                                                zA01 = boolBZU11.booleanValue();
                                                                                r54 = "com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch";
                                                                            }
                                                                            if (zA01) {
                                                                                ThreadKey threadKey8 = c200769fo.A09;
                                                                                r54 = c200769fo.A08;
                                                                                C24750yX.A0G(threadKey8, 1);
                                                                                if (!((C54182bI) C272118f.A01(67425)).A00(threadKey8)) {
                                                                                    ImmutableList immutableList7 = C2A7.A06;
                                                                                    if (r54 != 0) {
                                                                                        r54 = r54.A09;
                                                                                        if ("PIN_MESSAGES_V2".equals(r54) || "UNPIN_MESSAGES_V2".equals(r54)) {
                                                                                            obj10 = C1Y5.A02;
                                                                                            context5 = r54;
                                                                                        }
                                                                                        c200769fo.A0S = obj10;
                                                                                        C18P.A17(c1ye4);
                                                                                        context22 = context5;
                                                                                    }
                                                                                }
                                                                            }
                                                                            obj10 = obj2;
                                                                            context5 = r54;
                                                                            c200769fo.A0S = obj10;
                                                                            C18P.A17(c1ye4);
                                                                            context22 = context5;
                                                                        } catch (Exception e10) {
                                                                            c200769fo.A0S = obj2;
                                                                            throw e10;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        j = c1ye4.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (c200769fo.A0S != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.pinnedmessages.production.adminmessagewithlink.PinnedMessagesV2AdminMessageWithLink", "getAdminMessageViewModel");
                                                                    Context context23 = c200769fo.A00;
                                                                    ThreadSummary threadSummary4 = c200769fo.A0A;
                                                                    String str17 = c200769fo.A0T;
                                                                    C24750yX.A0G(context23, 1);
                                                                    c8zt = A01(new A7l(threadSummary4, context23, 10), context23.getString(2132030546), str17);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    Context context24 = context22;
                                                                    if (c200769fo.A0M == null) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        C1YE c1ye5 = c200769fo.A0C;
                                                                        c1ye5.A02("messaging.groups.invitelink.core.adminmessagewithlink.InviteLinkAdminMessageWithLink");
                                                                        try {
                                                                            try {
                                                                                C4H2 c4h28 = c200769fo.A03;
                                                                                if (c4h28 == null || (boolBZU10 = c4h28.BZU("com.facebook.messaging.groups.invitelink.plugins.core.GroupsInvitelinkCoreKillSwitch")) == null) {
                                                                                    int i15 = C1Y5.A00;
                                                                                    if (AbstractC204989o0.A00 != i15 || (bool10 = AbstractC204989o0.A01) == null) {
                                                                                        zA006 = AbstractC204989o0.A00(c1ye5, atomicIntegerA15, i15);
                                                                                        r53 = i15;
                                                                                    } else {
                                                                                        zA006 = bool10.booleanValue();
                                                                                        r53 = i15;
                                                                                    }
                                                                                } else {
                                                                                    zA006 = boolBZU10.booleanValue();
                                                                                    r53 = "com.facebook.messaging.groups.invitelink.plugins.core.GroupsInvitelinkCoreKillSwitch";
                                                                                }
                                                                                if (zA006 && (genericAdminMessageInfo3 = c200769fo.A08) != null) {
                                                                                    ImmutableList immutableList8 = C2A7.A06;
                                                                                    r53 = genericAdminMessageInfo3.A09;
                                                                                    if (("JOINABLE_GROUP_LINK_RESET".equals(r53) || ECE.A00(111).equals(r53)) && (str5 = genericAdminMessageInfo3.A0A) != null && str5.length() != 0) {
                                                                                        obj9 = C1Y5.A02;
                                                                                        context4 = r53;
                                                                                    }
                                                                                    c200769fo.A0M = obj9;
                                                                                    C18P.A17(c1ye5);
                                                                                    context24 = context4;
                                                                                }
                                                                                obj9 = obj2;
                                                                                context4 = r53;
                                                                                c200769fo.A0M = obj9;
                                                                                C18P.A17(c1ye5);
                                                                                context24 = context4;
                                                                            } catch (Exception e11) {
                                                                                c200769fo.A0M = obj2;
                                                                                throw e11;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            j = c1ye5.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (c200769fo.A0M != obj2) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.groups.invitelink.core.adminmessagewithlink.InviteLinkAdminMessageWithLink", "getAdminMessageViewModel");
                                                                        Context context25 = c200769fo.A00;
                                                                        String str18 = c200769fo.A0T;
                                                                        GenericAdminMessageInfo genericAdminMessageInfo9 = c200769fo.A08;
                                                                        InterfaceC165037nE interfaceC165037nE2 = c200769fo.A0D;
                                                                        C18O.A1M(context25, 0, interfaceC165037nE2);
                                                                        if (genericAdminMessageInfo9 == null || (strA0t = genericAdminMessageInfo9.A0A) == null) {
                                                                            strA0t = C18N.A0t(context25, 2132023310);
                                                                        }
                                                                        c8zt = A01(A8B.A00(interfaceC165037nE2, 13), strA0t, str18);
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else {
                                                                        Context context26 = context24;
                                                                        if (c200769fo.A0H == null) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            ?? r59 = c200769fo.A0C;
                                                                            r59.A02("messaging.business.p2bdifferentiation.adminmessagewithlink.P2BPrivacyDisclosureAdminMessageWithLink");
                                                                            try {
                                                                                try {
                                                                                    C4H2 c4h29 = c200769fo.A03;
                                                                                    if (c4h29 == null || (boolBZU9 = c4h29.BZU("com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch")) == null) {
                                                                                        int i16 = C1Y5.A00;
                                                                                        zA005 = (AbstractC182488iM.A00 != i16 || (bool9 = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(r59, atomicIntegerA15, i16) : bool9.booleanValue();
                                                                                    } else {
                                                                                        zA005 = boolBZU9.booleanValue();
                                                                                    }
                                                                                    if (zA005) {
                                                                                        GenericAdminMessageInfo genericAdminMessageInfo10 = c200769fo.A08;
                                                                                        ImmutableList immutableList9 = C2A7.A06;
                                                                                        if (genericAdminMessageInfo10 != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo10, ECE.A00(117))) {
                                                                                            obj8 = C1Y5.A02;
                                                                                        }
                                                                                        c200769fo.A0H = obj8;
                                                                                        C18P.A17(r59);
                                                                                        context26 = r59;
                                                                                    }
                                                                                    obj8 = obj2;
                                                                                    c200769fo.A0H = obj8;
                                                                                    C18P.A17(r59);
                                                                                    context26 = r59;
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    j = r59.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e12) {
                                                                                c200769fo.A0H = obj2;
                                                                                throw e12;
                                                                            }
                                                                        }
                                                                        if (c200769fo.A0H != obj2) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.business.p2bdifferentiation.adminmessagewithlink.P2BPrivacyDisclosureAdminMessageWithLink", "getAdminMessageViewModel");
                                                                            Context context27 = c200769fo.A00;
                                                                            String str19 = c200769fo.A0T;
                                                                            GenericAdminMessageInfo genericAdminMessageInfo11 = c200769fo.A08;
                                                                            C0X0 c0x04 = c200769fo.A01;
                                                                            FbUserSession fbUserSession6 = c200769fo.A02;
                                                                            AbstractC93764aE.A0k(0, context27, c0x04, fbUserSession6);
                                                                            if (genericAdminMessageInfo11 == null) {
                                                                                str4 = null;
                                                                                A7t a7t = null;
                                                                                String str20 = null;
                                                                                if (str4 != null) {
                                                                                    str20 = str4;
                                                                                    a7t = new A7t(0, context27, c0x04, fbUserSession6);
                                                                                }
                                                                                c8zt = A01(a7t, str20, str19);
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else {
                                                                                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData6 = genericAdminMessageInfo11.A03;
                                                                                if (genericAdminMessageExtensibleData6 == null) {
                                                                                    genericAdminMessageExtensibleData6 = null;
                                                                                }
                                                                                P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = (P2BPrivacyDisclosureAdminTextProperties) genericAdminMessageExtensibleData6;
                                                                                if (p2BPrivacyDisclosureAdminTextProperties != null) {
                                                                                    str4 = p2BPrivacyDisclosureAdminTextProperties.A00;
                                                                                }
                                                                                A7t a7t2 = null;
                                                                                String str202 = null;
                                                                                if (str4 != null) {
                                                                                }
                                                                                c8zt = A01(a7t2, str202, str19);
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (c200769fo.A0I == null) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                C1YE c1ye6 = c200769fo.A0C;
                                                                                c1ye6.A02("messaging.business.threadresolutionsignal.adminmessagewithlink.CustomQuestionsResolutionSignalAdminMessageWithLink");
                                                                                try {
                                                                                    try {
                                                                                        C4H2 c4h210 = c200769fo.A03;
                                                                                        if (c4h210 == null || (boolBZU8 = c4h210.BZU("com.facebook.messaging.business.plugins.threadresolutionsignal.CustomQuestionsResolutionSignalKillSwitch")) == null) {
                                                                                            int i17 = C1Y5.A00;
                                                                                            int i18 = AbstractC199059ar.A00;
                                                                                            if (i18 != i17 || (bool8 = AbstractC199059ar.A01) == null) {
                                                                                                if (AbstractC199059ar.A01 == null || i18 != i17) {
                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                    c1ye6.A03("messaging.business.threadresolutionsignal.CustomQuestionsResolutionSignalKillSwitch");
                                                                                                    try {
                                                                                                        try {
                                                                                                            AbstractC199059ar.A01 = C18P.A0b(C1CO.A08(), 2342161218309011033L);
                                                                                                            AbstractC199059ar.A00 = i17;
                                                                                                        } finally {
                                                                                                        }
                                                                                                    } catch (Exception e13) {
                                                                                                        throw e13;
                                                                                                    }
                                                                                                }
                                                                                                zBooleanValue4 = AbstractC199059ar.A01.booleanValue();
                                                                                            } else {
                                                                                                zBooleanValue4 = bool8.booleanValue();
                                                                                            }
                                                                                        } else {
                                                                                            zBooleanValue4 = boolBZU8.booleanValue();
                                                                                        }
                                                                                        c200769fo.A0I = (zBooleanValue4 && (genericAdminMessageInfo2 = c200769fo.A08) != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo2, ECE.A00(116))) ? C1Y5.A02 : obj2;
                                                                                        C18P.A17(c1ye6);
                                                                                    } catch (Exception e14) {
                                                                                        c200769fo.A0I = obj2;
                                                                                        throw e14;
                                                                                    }
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                    j = c1ye6.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            if (c200769fo.A0I != obj2) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.business.threadresolutionsignal.adminmessagewithlink.CustomQuestionsResolutionSignalAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                Context context28 = c200769fo.A00;
                                                                                C0X0 c0x05 = c200769fo.A01;
                                                                                FbUserSession fbUserSession7 = c200769fo.A02;
                                                                                C24750yX.A0G(context28, 0);
                                                                                C24750yX.A0H(c0x05, 1, fbUserSession7);
                                                                                c8zt = A01(new A7t(1, context28, c0x05, fbUserSession7), context28.getString(2132022541), context28.getString(2132022540));
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else {
                                                                                Context context29 = context26;
                                                                                if (c200769fo.A0L == null) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    ?? r510 = c200769fo.A0C;
                                                                                    r510.A02("messaging.games.customupdatemute.adminmessagewithlink.CustomUpdateMuteAdminMessageWithLink");
                                                                                    try {
                                                                                        try {
                                                                                            C4H2 c4h211 = c200769fo.A03;
                                                                                            if (c4h211 == null || (boolBZU7 = c4h211.BZU("com.facebook.messaging.games.plugins.customupdatemute.GamesCustomupdatemuteKillSwitch")) == null) {
                                                                                                int i19 = C1Y5.A00;
                                                                                                zA004 = (AbstractC204959nx.A00 != i19 || (bool7 = AbstractC204959nx.A01) == null) ? AbstractC204959nx.A00(r510, atomicIntegerA15, i19) : bool7.booleanValue();
                                                                                            } else {
                                                                                                zA004 = boolBZU7.booleanValue();
                                                                                            }
                                                                                            c200769fo.A0L = (zA004 && (genericAdminMessageInfo = c200769fo.A08) != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo, "INSTANT_GAME_CUSTOM_UPDATE_MUTE_MANAGEMENT")) ? C1Y5.A02 : obj2;
                                                                                            C18P.A17(r510);
                                                                                            context29 = r510;
                                                                                        } catch (Exception e15) {
                                                                                            c200769fo.A0L = obj2;
                                                                                            throw e15;
                                                                                        }
                                                                                    } catch (Throwable th12) {
                                                                                        th = th12;
                                                                                        j = r510.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i = -1763805368;
                                                                                        C0CT.A00(j, i);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (c200769fo.A0L != obj2) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.games.customupdatemute.adminmessagewithlink.CustomUpdateMuteAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                    Context context30 = c200769fo.A00;
                                                                                    GenericAdminMessageInfo genericAdminMessageInfo12 = c200769fo.A08;
                                                                                    ThreadSummary threadSummary5 = c200769fo.A0A;
                                                                                    String str21 = c200769fo.A0T;
                                                                                    FbUserSession fbUserSession8 = c200769fo.A02;
                                                                                    C18O.A1M(context30, 0, fbUserSession8);
                                                                                    ViewOnClickListenerC34483GaG viewOnClickListenerC34483GaG2 = null;
                                                                                    String string3 = null;
                                                                                    if (genericAdminMessageInfo12 != null && threadSummary5 != null) {
                                                                                        string3 = context30.getString(genericAdminMessageInfo12.A07 == C0RG.A00 ? 2132018087 : 2132018103);
                                                                                        C24750yX.A0F(string3);
                                                                                        viewOnClickListenerC34483GaG2 = new ViewOnClickListenerC34483GaG(2, context30, fbUserSession8, threadSummary5, genericAdminMessageInfo12);
                                                                                    }
                                                                                    c8zt = A01(viewOnClickListenerC34483GaG2, string3, str21);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                } else {
                                                                                    ?? r511 = context29;
                                                                                    if (c200769fo.A0F == null) {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        C1YE c1ye7 = c200769fo.A0C;
                                                                                        c1ye7.A02("messaging.appointments.xmactas.gqldisclosurecta.ServiceBookingLegalDisclaimerAdminMessageWithLink");
                                                                                        try {
                                                                                            try {
                                                                                                C4H2 c4h212 = c200769fo.A03;
                                                                                                if (c4h212 == null || (boolBZU6 = c4h212.BZU("com.facebook.messaging.appointments.plugins.xmactas.AppointmentsXmactasKillSwitch")) == null) {
                                                                                                    int i20 = C1Y5.A00;
                                                                                                    zA003 = (AbstractC204859nn.A00 != i20 || (bool6 = AbstractC204859nn.A01) == null) ? AbstractC204859nn.A00(c1ye7, atomicIntegerA15, i20) : bool6.booleanValue();
                                                                                                } else {
                                                                                                    zA003 = boolBZU6.booleanValue();
                                                                                                }
                                                                                                if (zA003) {
                                                                                                    GenericAdminMessageInfo genericAdminMessageInfo13 = c200769fo.A08;
                                                                                                    ImmutableList immutableList10 = C2A7.A06;
                                                                                                    if (genericAdminMessageInfo13 != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo13, ECE.A00(124))) {
                                                                                                        obj7 = C1Y5.A02;
                                                                                                    }
                                                                                                    c200769fo.A0F = obj7;
                                                                                                    C18P.A17(c1ye7);
                                                                                                    r511 = c1ye7;
                                                                                                }
                                                                                                obj7 = obj2;
                                                                                                c200769fo.A0F = obj7;
                                                                                                C18P.A17(c1ye7);
                                                                                                r511 = c1ye7;
                                                                                            } catch (Throwable th13) {
                                                                                                th = th13;
                                                                                                j = c1ye7.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e16) {
                                                                                            c200769fo.A0F = obj2;
                                                                                            throw e16;
                                                                                        }
                                                                                    }
                                                                                    if (c200769fo.A0F != obj2) {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye.A04("messaging.appointments.xmactas.gqldisclosurecta.ServiceBookingLegalDisclaimerAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                        Context context31 = c200769fo.A00;
                                                                                        String str22 = c200769fo.A0T;
                                                                                        GenericAdminMessageInfo genericAdminMessageInfo14 = c200769fo.A08;
                                                                                        C0X0 c0x06 = c200769fo.A01;
                                                                                        C18O.A1M(context31, 1, c0x06);
                                                                                        if (genericAdminMessageInfo14 == null) {
                                                                                            str3 = null;
                                                                                            A7l a7l = null;
                                                                                            String str23 = null;
                                                                                            if (str3 != null) {
                                                                                                str23 = str3;
                                                                                                a7l = new A7l(context31, c0x06, 0);
                                                                                            }
                                                                                            c8zt = A01(a7l, str23, str22);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                        } else {
                                                                                            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData7 = genericAdminMessageInfo14.A03;
                                                                                            if (genericAdminMessageExtensibleData7 == null) {
                                                                                                genericAdminMessageExtensibleData7 = null;
                                                                                            }
                                                                                            ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = (ServiceBookingLegalDisclaimerXMATProperties) genericAdminMessageExtensibleData7;
                                                                                            if (serviceBookingLegalDisclaimerXMATProperties != null) {
                                                                                                str3 = serviceBookingLegalDisclaimerXMATProperties.A00;
                                                                                            }
                                                                                            A7l a7l2 = null;
                                                                                            String str232 = null;
                                                                                            if (str3 != null) {
                                                                                            }
                                                                                            c8zt = A01(a7l2, str232, str22);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        if (c200769fo.A0G == null) {
                                                                                            try {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                r511 = c200769fo.A0C;
                                                                                                r511.A02("messaging.business.bmcconsiderationgrowth.xmactas.gqleditcta.PostReviewAdminMessageWithLink");
                                                                                                try {
                                                                                                    C4H2 c4h213 = c200769fo.A03;
                                                                                                    if (c4h213 == null || (boolBZU3 = c4h213.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.plugins.xmactas.BusinessBmcconsiderationgrowthXmactasKillSwitch")) == null) {
                                                                                                        int i21 = C1Y5.A00;
                                                                                                        int i22 = AbstractC199009am.A00;
                                                                                                        if (i22 != i21 || (bool3 = AbstractC199009am.A01) == null) {
                                                                                                            if (AbstractC199009am.A01 == null || i22 != i21) {
                                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                                r511.A03("messaging.business.bmcconsiderationgrowth.xmactas.BusinessBmcconsiderationgrowthXmactasKillSwitch");
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        AbstractC199009am.A01 = true;
                                                                                                                        AbstractC199009am.A00 = i21;
                                                                                                                    } catch (Exception e17) {
                                                                                                                        throw e17;
                                                                                                                    }
                                                                                                                } finally {
                                                                                                                }
                                                                                                            }
                                                                                                            zBooleanValue3 = AbstractC199009am.A01.booleanValue();
                                                                                                        } else {
                                                                                                            zBooleanValue3 = bool3.booleanValue();
                                                                                                        }
                                                                                                    } else {
                                                                                                        zBooleanValue3 = boolBZU3.booleanValue();
                                                                                                    }
                                                                                                    if (zBooleanValue3) {
                                                                                                        GenericAdminMessageInfo genericAdminMessageInfo15 = c200769fo.A08;
                                                                                                        ImmutableList immutableList11 = C2A7.A06;
                                                                                                        if (genericAdminMessageInfo15 != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo15, ECE.A00(37))) {
                                                                                                            obj5 = C1Y5.A02;
                                                                                                        }
                                                                                                        c200769fo.A0G = obj5;
                                                                                                        C18P.A17(r511);
                                                                                                    }
                                                                                                    obj5 = obj2;
                                                                                                    c200769fo.A0G = obj5;
                                                                                                    C18P.A17(r511);
                                                                                                } catch (Exception e18) {
                                                                                                    c200769fo.A0G = obj2;
                                                                                                    throw e18;
                                                                                                }
                                                                                            } catch (Throwable th14) {
                                                                                                th = th14;
                                                                                                j = r511.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        if (c200769fo.A0G != obj2) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.business.bmcconsiderationgrowth.xmactas.gqleditcta.PostReviewAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                            Context context32 = c200769fo.A00;
                                                                                            String str24 = c200769fo.A0T;
                                                                                            GenericAdminMessageInfo genericAdminMessageInfo16 = c200769fo.A08;
                                                                                            C0X0 c0x07 = c200769fo.A01;
                                                                                            C18O.A1M(context32, 1, c0x07);
                                                                                            String str25 = null;
                                                                                            if (genericAdminMessageInfo16 == null) {
                                                                                                if (genericAdminMessageInfo16 != null) {
                                                                                                    genericAdminMessageExtensibleData3 = genericAdminMessageInfo16.A03;
                                                                                                    if (genericAdminMessageExtensibleData3 == null) {
                                                                                                        genericAdminMessageExtensibleData3 = null;
                                                                                                    }
                                                                                                    p2BSellerReviewPostSubmissionAdminTextProperties = (P2BSellerReviewPostSubmissionAdminTextProperties) genericAdminMessageExtensibleData3;
                                                                                                    if (p2BSellerReviewPostSubmissionAdminTextProperties != null) {
                                                                                                        str25 = p2BSellerReviewPostSubmissionAdminTextProperties.A01;
                                                                                                    }
                                                                                                }
                                                                                                c8zt = A01(str25 != null ? new A7u(context32, c0x07, str25, 1) : null, str7 != null ? str7 : null, str24);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                            } else {
                                                                                                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData8 = genericAdminMessageInfo16.A03;
                                                                                                if (genericAdminMessageExtensibleData8 == null) {
                                                                                                    genericAdminMessageExtensibleData8 = null;
                                                                                                }
                                                                                                P2BSellerReviewPostSubmissionAdminTextProperties p2BSellerReviewPostSubmissionAdminTextProperties2 = (P2BSellerReviewPostSubmissionAdminTextProperties) genericAdminMessageExtensibleData8;
                                                                                                if (p2BSellerReviewPostSubmissionAdminTextProperties2 != null) {
                                                                                                    str7 = p2BSellerReviewPostSubmissionAdminTextProperties2.A00;
                                                                                                }
                                                                                                genericAdminMessageExtensibleData3 = genericAdminMessageInfo16.A03;
                                                                                                if (genericAdminMessageExtensibleData3 == null) {
                                                                                                }
                                                                                                p2BSellerReviewPostSubmissionAdminTextProperties = (P2BSellerReviewPostSubmissionAdminTextProperties) genericAdminMessageExtensibleData3;
                                                                                                if (p2BSellerReviewPostSubmissionAdminTextProperties != null) {
                                                                                                }
                                                                                                c8zt = A01(str25 != null ? new A7u(context32, c0x07, str25, 1) : null, str7 != null ? str7 : null, str24);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if (c200769fo.A0P == null) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                C1YE c1ye8 = c200769fo.A0C;
                                                                                                c1ye8.A02("messaging.pageoffers.core.xmatviewoffercta.OffersReminderAdminMessageWithLink");
                                                                                                try {
                                                                                                    try {
                                                                                                        C4H2 c4h214 = c200769fo.A03;
                                                                                                        if (c4h214 == null || (boolBZU5 = c4h214.BZU("com.facebook.messaging.pageoffers.plugins.core.PageoffersCoreKillSwitch")) == null) {
                                                                                                            int i23 = C1Y5.A00;
                                                                                                            zA002 = (AbstractC205029o4.A00 != i23 || (bool5 = AbstractC205029o4.A01) == null) ? AbstractC205029o4.A00(c1ye8, atomicIntegerA15, i23) : bool5.booleanValue();
                                                                                                        } else {
                                                                                                            zA002 = boolBZU5.booleanValue();
                                                                                                        }
                                                                                                        if (zA002) {
                                                                                                            GenericAdminMessageInfo genericAdminMessageInfo17 = c200769fo.A08;
                                                                                                            ImmutableList immutableList12 = C2A7.A06;
                                                                                                            if (genericAdminMessageInfo17 != null && AbstractC165607oQ.A1Y(genericAdminMessageInfo17, "MESSAGING_OFFERS_REMINDER")) {
                                                                                                                obj6 = C1Y5.A02;
                                                                                                            }
                                                                                                            c200769fo.A0P = obj6;
                                                                                                            C18P.A17(c1ye8);
                                                                                                        }
                                                                                                        obj6 = obj2;
                                                                                                        c200769fo.A0P = obj6;
                                                                                                        C18P.A17(c1ye8);
                                                                                                    } catch (Throwable th15) {
                                                                                                        th = th15;
                                                                                                        j = c1ye8.A00;
                                                                                                        if (!Systrace.A0F(j)) {
                                                                                                            throw th;
                                                                                                        }
                                                                                                        i = -1763805368;
                                                                                                        C0CT.A00(j, i);
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (Exception e19) {
                                                                                                    c200769fo.A0P = obj2;
                                                                                                    throw e19;
                                                                                                }
                                                                                            }
                                                                                            if (c200769fo.A0P != obj2) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.pageoffers.core.xmatviewoffercta.OffersReminderAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                                Context context33 = c200769fo.A00;
                                                                                                String str26 = c200769fo.A0T;
                                                                                                GenericAdminMessageInfo genericAdminMessageInfo18 = c200769fo.A08;
                                                                                                C0X0 c0x08 = c200769fo.A01;
                                                                                                C18O.A1M(context33, 1, c0x08);
                                                                                                String str27 = null;
                                                                                                if (genericAdminMessageInfo18 == null) {
                                                                                                    if (genericAdminMessageInfo18 != null) {
                                                                                                        genericAdminMessageExtensibleData2 = genericAdminMessageInfo18.A03;
                                                                                                        if (genericAdminMessageExtensibleData2 == null) {
                                                                                                            genericAdminMessageExtensibleData2 = null;
                                                                                                        }
                                                                                                        messagingOffersReminderAdminTextProperties = (MessagingOffersReminderAdminTextProperties) genericAdminMessageExtensibleData2;
                                                                                                        if (messagingOffersReminderAdminTextProperties != null) {
                                                                                                            str27 = messagingOffersReminderAdminTextProperties.A01;
                                                                                                        }
                                                                                                    }
                                                                                                    c8zt = A01(str27 != null ? new A7u(context33, c0x08, str27, 3) : null, str7 != null ? str7 : null, str26);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                } else {
                                                                                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData9 = genericAdminMessageInfo18.A03;
                                                                                                    if (genericAdminMessageExtensibleData9 == null) {
                                                                                                        genericAdminMessageExtensibleData9 = null;
                                                                                                    }
                                                                                                    MessagingOffersReminderAdminTextProperties messagingOffersReminderAdminTextProperties2 = (MessagingOffersReminderAdminTextProperties) genericAdminMessageExtensibleData9;
                                                                                                    if (messagingOffersReminderAdminTextProperties2 != null) {
                                                                                                        str7 = messagingOffersReminderAdminTextProperties2.A00;
                                                                                                    }
                                                                                                    genericAdminMessageExtensibleData2 = genericAdminMessageInfo18.A03;
                                                                                                    if (genericAdminMessageExtensibleData2 == null) {
                                                                                                    }
                                                                                                    messagingOffersReminderAdminTextProperties = (MessagingOffersReminderAdminTextProperties) genericAdminMessageExtensibleData2;
                                                                                                    if (messagingOffersReminderAdminTextProperties != null) {
                                                                                                    }
                                                                                                    c8zt = A01(str27 != null ? new A7u(context33, c0x08, str27, 3) : null, str7 != null ? str7 : null, str26);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                if (c200769fo.A0E == null) {
                                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                                    C1YE c1ye9 = c200769fo.A0C;
                                                                                                    c1ye9.A02("messaging.aibot.aiprofile.xmatctagql.UGCAIProfileAdminMessageWithLink");
                                                                                                    try {
                                                                                                        try {
                                                                                                            C4H2 c4h215 = c200769fo.A03;
                                                                                                            if (c4h215 == null || (boolBZU4 = c4h215.BZU("com.facebook.messaging.aibot.plugins.aiprofile.AibotAiprofileKillSwitch")) == null) {
                                                                                                                int i24 = C1Y5.A00;
                                                                                                                zA00 = (AbstractC204839nl.A00 != i24 || (bool4 = AbstractC204839nl.A01) == null) ? AbstractC204839nl.A00(c1ye9, atomicIntegerA15, i24) : bool4.booleanValue();
                                                                                                            } else {
                                                                                                                zA00 = boolBZU4.booleanValue();
                                                                                                            }
                                                                                                            if (zA00) {
                                                                                                                GenericAdminMessageInfo genericAdminMessageInfo19 = c200769fo.A08;
                                                                                                                ImmutableList immutableList13 = C2A7.A06;
                                                                                                                Object obj17 = (genericAdminMessageInfo19 == null || !AbstractC165607oQ.A1Y(genericAdminMessageInfo19, ECE.A00(107))) ? obj2 : C1Y5.A02;
                                                                                                                c200769fo.A0E = obj17;
                                                                                                                C18P.A17(c1ye9);
                                                                                                            }
                                                                                                        } catch (Exception e20) {
                                                                                                            c200769fo.A0E = obj2;
                                                                                                            throw e20;
                                                                                                        }
                                                                                                    } finally {
                                                                                                        th = th;
                                                                                                        j = c1ye9.A00;
                                                                                                        if (!Systrace.A0F(j)) {
                                                                                                        }
                                                                                                        i = -1763805368;
                                                                                                        C0CT.A00(j, i);
                                                                                                        throw th;
                                                                                                    }
                                                                                                }
                                                                                                if (c200769fo.A0E == obj2) {
                                                                                                    return null;
                                                                                                }
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.aibot.aiprofile.xmatctagql.UGCAIProfileAdminMessageWithLink", "getAdminMessageViewModel");
                                                                                                FbUserSession fbUserSession9 = c200769fo.A02;
                                                                                                Context context34 = c200769fo.A00;
                                                                                                String str28 = c200769fo.A0T;
                                                                                                GenericAdminMessageInfo genericAdminMessageInfo20 = c200769fo.A08;
                                                                                                boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession9, context34);
                                                                                                String str29 = null;
                                                                                                if (genericAdminMessageInfo20 == null) {
                                                                                                    str = null;
                                                                                                    if (genericAdminMessageInfo20 != null) {
                                                                                                        genericAdminMessageExtensibleData = genericAdminMessageInfo20.A03;
                                                                                                        if (genericAdminMessageExtensibleData == null) {
                                                                                                            genericAdminMessageExtensibleData = null;
                                                                                                        }
                                                                                                        uGCAIProfileXMATProperties = (UGCAIProfileXMATProperties) genericAdminMessageExtensibleData;
                                                                                                        if (uGCAIProfileXMATProperties != null) {
                                                                                                            str29 = uGCAIProfileXMATProperties.A00;
                                                                                                        }
                                                                                                    }
                                                                                                    a7u = null;
                                                                                                    str2 = null;
                                                                                                    if (str29 != null && str != null) {
                                                                                                        str2 = str29;
                                                                                                        a7u = new A7u(fbUserSession9, context34, str, zA1X ? 1 : 0);
                                                                                                    }
                                                                                                    c8zt = new C8ZT(null, a7u, str2, str28, zA1X);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                } else {
                                                                                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData10 = genericAdminMessageInfo20.A03;
                                                                                                    if (genericAdminMessageExtensibleData10 == null) {
                                                                                                        genericAdminMessageExtensibleData10 = null;
                                                                                                    }
                                                                                                    UGCAIProfileXMATProperties uGCAIProfileXMATProperties2 = (UGCAIProfileXMATProperties) genericAdminMessageExtensibleData10;
                                                                                                    if (uGCAIProfileXMATProperties2 != null) {
                                                                                                        str = uGCAIProfileXMATProperties2.A01;
                                                                                                    }
                                                                                                    genericAdminMessageExtensibleData = genericAdminMessageInfo20.A03;
                                                                                                    if (genericAdminMessageExtensibleData == null) {
                                                                                                    }
                                                                                                    uGCAIProfileXMATProperties = (UGCAIProfileXMATProperties) genericAdminMessageExtensibleData;
                                                                                                    if (uGCAIProfileXMATProperties != null) {
                                                                                                    }
                                                                                                    a7u = null;
                                                                                                    str2 = null;
                                                                                                    if (str29 != null) {
                                                                                                        str2 = str29;
                                                                                                        a7u = new A7u(fbUserSession9, context34, str, zA1X ? 1 : 0);
                                                                                                    }
                                                                                                    c8zt = new C8ZT(null, a7u, str2, str28, zA1X);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e21) {
                                                        throw e21;
                                                    }
                                                } finally {
                                                    th = th;
                                                    if (!zA0F) {
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                    return c8zt;
                                } catch (Throwable th16) {
                                    th = th16;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e22) {
                                throw e22;
                            }
                        } else {
                            ImmutableList immutableList14 = C2A7.A06;
                            if (AbstractC165607oQ.A1Y(genericAdminMessageInfo4, ECE.A00(39))) {
                                FbUserSession fbUserSession10 = c200769fo.A02;
                                ?? r104 = c200769fo.A00;
                                C24750yX.A0H(fbUserSession10, 1, r104);
                                ChangeThemeAdminMessageWithLink changeThemeAdminMessageWithLink2 = new ChangeThemeAdminMessageWithLink();
                                changeThemeAdminMessageWithLink2.A00 = fbUserSession10;
                                changeThemeAdminMessageWithLink2.A02 = C273318u.A00(100163);
                                changeThemeAdminMessageWithLink2.A04 = C273318u.A00(69174);
                                changeThemeAdminMessageWithLink2.A01 = C273318u.A00(100692);
                                changeThemeAdminMessageWithLink2.A05 = C273318u.A01(r104, 66203);
                                changeThemeAdminMessageWithLink2.A03 = C273318u.A00(67388);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c200769fo.A05 = changeThemeAdminMessageWithLink2;
                                obj14 = C1Y5.A02;
                                threadKey2 = r104;
                            }
                            c200769fo.A0J = obj14;
                            C18P.A17(r57);
                            context9 = r57;
                            threadKey4 = threadKey2;
                            obj = c200769fo.A0J;
                            obj2 = C1Y5.A03;
                            if (obj != obj2) {
                            }
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        j = r57.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } catch (Exception e23) {
                    c200769fo.A0J = C1Y5.A03;
                    throw e23;
                }
            } else {
                obj = c200769fo.A0J;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public static C8ZT A01(View.OnClickListener onClickListener, String str, String str2) {
        return new C8ZT(null, onClickListener, str, str2, false);
    }
}
