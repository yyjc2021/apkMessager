package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.dextricksdi.ClassLoadsRecorderJob;
import com.facebook.contacts.ccudefault.DefaultCcuDatabaseHelper;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AICharacterCreateProfileIntentHandler;
import com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackAsyncControllerDeeplinkHandler;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackBloksControllerDeeplinkHandler;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationQualityFeedbackDeeplinkIntentHandler;
import com.facebook.messaging.business.shared.deeplink.P2BThreadEventAsyncControllerDeeplinkHandler;
import com.facebook.messaging.business.shared.deeplink.P2BThreadEventBloksControllerDeeplinkHandler;
import com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler;
import com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler;
import com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler;
import com.facebook.messaging.contactacquisition.PhoneNumberAcquisitionIntentHandler;
import com.facebook.messaging.cuckoo.intents.InteropGroupThreadIntentHandler;
import com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler;
import com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsAppSelectionDeepLinkHandler;
import com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsOnboardingFlowDeepLinkHandler;
import com.facebook.messaging.dma.intenthandler.MsplitContactImportDeeplinkHandler;
import com.facebook.messaging.dma.intenthandler.MsplitSecureWebviewLauncher;
import com.facebook.messaging.groups.create.GroupComposeIntentHandler;
import com.facebook.messaging.invites.intent.MessengerContactInviteIntentHandler;
import com.facebook.messaging.invites.intent.MessengerShareUsernameIntentHandler;
import com.facebook.messaging.leadgen.intents.autoleadsetting.AutomaticMarkAsLeadSettingIntentHandler;
import com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler;
import com.facebook.messaging.leadgen.intents.autoleadsetting.InThreadCallingBannerIntentHandler;
import com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler;
import com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoGroupThreadIntentHandler;
import com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoOneToOneThreadIntentHandler;
import com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler;
import com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler;
import com.facebook.messaging.omnipicker.ThirdPartyComposeIntentHandler;
import com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler;
import com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsSecondNuxIntentHandler;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaBatchEngineBackgroundJob;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaLightweightEngineBackgroundJob;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaSyntheticLoggingBackgroundJob;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stall.contframes.ContiguousFramesTracker;
import com.facebook.stickers.store.StickerStoreIntentHandler;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.vesta.VestaClient;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ryk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56236Ryk {
    public static Object A00(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 230:
                return new ThirdPartyChatsAppSelectionDeepLinkHandler();
            case 231:
                return new ThirdPartyChatsOnboardingFlowDeepLinkHandler();
            case 232:
                return new Sp7();
            case 233:
                return new SpC();
            case 234:
                return new MsplitContactImportDeeplinkHandler();
            case 235:
                return new MsplitSecureWebviewLauncher();
            case 236:
                return new MessengerContactInviteIntentHandler();
            case 237:
                return new MessengerShareUsernameIntentHandler();
            case 238:
                return new SpL();
            case 239:
                return new SpM();
            case 240:
                return new SpN();
            case 241:
                return new SpO();
            case 242:
                return new C7M3();
            case 243:
                return new Spg();
            case 244:
                return new Spf();
            case 245:
                return new C57516Spv();
            case 246:
                return new C57517Spw();
            case 247:
                return new Sq3();
            case 248:
                return new Sq4();
            case 249:
                return new C57531SqM();
            case 250:
                return new C57532SqN();
            case 251:
                return new C57554Sql();
            case 252:
                return new C57553Sqk();
            case 253:
                return new MsysAdvancedCryptoGroupThreadIntentHandler();
            case 254:
                return new MsysAdvancedCryptoOneToOneThreadIntentHandler();
            case 255:
                return new C57542SqX();
            case 256:
                return new C57543SqY();
            case 257:
                return new C57545Sqa();
            case 258:
                return new C57570Sr4();
            case 259:
                return new C57602Src();
            case 260:
                return new C57603Srd();
            case 261:
                return new C57608Sri();
            case 262:
                return new C57607Srh();
            case 263:
                return new CommunityAdminSetupGeneralChatIntentHandler();
            case 264:
                return new CommunityMessagingJoinCommunityIntentHandler();
            case 265:
                return new C57571Sr7();
            case 266:
                return new C57572Sr8();
            case 267:
                return new C57591SrR();
            case 268:
                return new C57592SrS();
            case 269:
                return new C57598SrY();
            case 270:
                return new C57597SrX();
            case 271:
                return new C57586SrM();
            case 272:
                return new C57587SrN();
            case 273:
                return new C57609Srj();
            case 274:
                return new C57610Srk();
            case 275:
                return new C57628Ss2();
            case 276:
                return new C57627Ss1();
            case 277:
                return new C57636SsB();
            case 278:
                return new C57637SsC();
            case 279:
                return new C57644SsL();
            case 280:
                return new C57645SsM();
            case 281:
                return new C57650SsT();
            case 282:
                return new C57651SsU();
            case 283:
                return new C57649SsQ();
            case 284:
                return new C57648SsP();
            case 285:
                return new YouthDefaultsFirstNuxIntentHandler();
            case 286:
                return new YouthDefaultsSecondNuxIntentHandler();
            case 287:
                return new C57671Ssx();
            case 288:
                return new C57672Ssy();
            case 289:
                return new C57673St6();
            case 290:
                return new C57674St7();
            case 291:
                return new C57678StB();
            case 292:
                return new C57679StC();
            case 293:
                return new C57688StO();
            case 294:
                return new C57687StN();
            case 295:
                return new C57699StZ();
            case 296:
                return new C57698StY();
            case 297:
                return new C59130Tii();
            case 298:
                return new ConversationFeedbackAsyncControllerDeeplinkHandler();
            case 299:
                return new ConversationFeedbackBloksControllerDeeplinkHandler();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return new ConversationQualityFeedbackDeeplinkIntentHandler();
            case 301:
                return new Sp8();
            case 302:
                return new SpA();
            case 303:
                return new Sp9();
            case 304:
                return new SpB();
            case 305:
                return new AutomaticMarkAsLeadSettingIntentHandler();
            case 306:
                return new BusinessInitiatedCallingIntentHandler();
            case 307:
                return new InThreadCallingBannerIntentHandler();
            case 308:
                return new C57530SqL();
            case 309:
                return new C57528SqJ();
            case 310:
                return new C57529SqK();
            case 311:
                return new C57595SrV();
            case 312:
                return new C57593SrT();
            case 313:
                return new C57594SrU();
            case 314:
                return new C57604Sre();
            case 315:
                return new C57605Srf();
            case 316:
                return new C57606Srg();
            case 317:
                return new SsF();
            case 318:
                return new C33373FoS();
            case 319:
                return new SsE();
            case 320:
                return new C57639SsG();
            case 321:
                return new C57665Ssq();
            case 322:
                return new C57666Ssr();
            case 323:
                return new C57667Sss();
            case 324:
                return T84.A00;
            case 325:
                return new C57445SnQ();
            case 326:
                return new C57444SnP();
            case 327:
                return new C57491SoR();
            case 328:
                return new C57489SoP();
            case 329:
                return new C57490SoQ();
            case 330:
                return new C57492SoS();
            case 331:
                return new C57533SqO();
            case 332:
                return new C57534SqP();
            case 333:
                return new C57535SqQ();
            case 334:
                return new C57536SqR();
            case 335:
                return new C57626Ss0();
            case 336:
                return new C57623Srx();
            case 337:
                return new C57624Sry();
            case 338:
                return new C57625Srz();
            case 339:
                return new SpT();
            case 340:
                return new SpR();
            case 341:
                return new SpP();
            case 342:
                return new SpS();
            case 343:
                return new SpQ();
            case 344:
                return new D0S();
            case 345:
                return new C57518Spx();
            case 346:
                return new Sq1();
            case 347:
                return new C57519Spy();
            case 348:
                return new C57520Spz();
            case 349:
                return new Sq0();
            case 350:
                return new C40422JDr();
            case 351:
                return new Sq5();
            case 352:
                return new Sq6();
            case 353:
                return new Sq7();
            case 354:
                return new Sq8();
            case 355:
                return new Sq9();
            case 356:
                return new C57537SqS();
            case 357:
                return new C57538SqT();
            case 358:
                return new C57539SqU();
            case 359:
                return new C57540SqV();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new C57541SqW();
            case 361:
                return new C57562Sqt();
            case 362:
                return new C57560Sqr();
            case 363:
                return new C57561Sqs();
            case 364:
                return new C57559Sqq();
            case 365:
                return new C57558Sqp();
            case 366:
                return new C35367Gqo();
            case 367:
                return new C33115FkE();
            case 368:
                return new Spi();
            case 369:
                return new Spj();
            case 370:
                return new Spk();
            case 371:
                return new C57511Spl();
            case 372:
                return new C57512Spm();
            case 373:
                return new C57513Spn();
            case 374:
                return new C57630Ss4();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new C34266GFl();
            case 376:
                return new GFk();
            case 377:
                return new C57629Ss3();
            case 378:
                return new C57631Ss5();
            case 379:
                return new C57632Ss6();
            case 380:
                return new C57633Ss7();
            case 381:
                return new C57634Ss8();
            case 382:
                return new C57546Sqb();
            case 383:
                return new C57547Sqc();
            case 384:
                return new C57550Sqf();
            case 385:
                return new C57551Sqg();
            case 386:
                return new C57552Sqh();
            case 387:
                return new C57548Sqd();
            case 388:
                return new C57549Sqe();
            case 389:
                return new C57582SrI();
            case 390:
                return new C57585SrL();
            case 391:
                return new C57578SrE();
            case 392:
                return new C57584SrK();
            case 393:
                return new C57573Sr9();
            case 394:
                return new C57575SrB();
            case 395:
                return new C57576SrC();
            case 396:
                return new C57577SrD();
            case 397:
                return new C57579SrF();
            case 398:
                return new C57580SrG();
            case 399:
                return new C57581SrH();
            case 400:
                return new C57574SrA();
            case 401:
                return new C57583SrJ();
            case 402:
                return new Object() { // from class: X.5zU
                };
            case 403:
                return new C57458Sno();
            case 404:
                C57105Sdw c57105Sdw = new C57105Sdw();
                c57105Sdw.A00 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c57105Sdw;
            case 405:
                return new C57448SnT();
            case 406:
                return new C57455Snl();
            case 407:
                return new ClassLoadsRecorderJob();
            case 408:
                return new C57472So3();
            case 409:
                return new C57466Snw();
            case 410:
                return new C57469So0();
            case 411:
                return new C57495SoV();
            case 412:
                return new C117215f5();
            case 413:
                return new C57496SoW();
            case 414:
                return new C57502Sos();
            case 415:
                return new C57497Soa();
            case 416:
                return new C57499Soc();
            case 417:
                return new GmailAcquisitionIntentHandler();
            case 418:
                return new Sp2();
            case 419:
                return new PhoneNumberAcquisitionIntentHandler();
            case 420:
                return new Sp4();
            case 421:
                return new Sp5();
            case 422:
                return new SpD();
            case 423:
                return new GroupComposeIntentHandler();
            case 424:
                return new MontageMediaPickerIntentHandler();
            case 425:
                return new Sq2();
            case 426:
                return new C57527SqH();
            case 427:
                return new C57526SqG();
            case 428:
                return new C57525SqF();
            case 429:
                return new C57524SqE();
            case 430:
                return new C57523SqD();
            case 431:
                return new C57522SqC();
            case 432:
                return new C57521SqB();
            case 433:
                return new ThirdPartyComposeIntentHandler();
            case 434:
                return new ContactUploadOptInIntentHandler();
            case 435:
                return new VerifyPhoneNuxIntentHandler();
            case 436:
                return new C57638SsD();
            case 437:
                return new C57640SsH();
            case 438:
                return new C57611Srl();
            case 439:
                return new C57612Srm();
            case 440:
                return new Ss9();
            case 441:
                return new C57613Srn();
            case 442:
                return new C57614Sro();
            case 443:
                return new C57615Srp();
            case 444:
                return new C57616Srq();
            case 445:
                return new C57617Srr();
            case 446:
                return new C57618Srs();
            case 447:
                return new C57619Srt();
            case 448:
                return new C57620Sru();
            case 449:
                return new C57621Srv();
            case 450:
                return new C57622Srw();
            case 451:
                return new C57635SsA();
            case 452:
                return new C57643SsK();
            case 453:
                return new C57663Ssk();
            case 454:
                return new MessengerPapayaBatchEngineBackgroundJob();
            case 455:
                return new MessengerPapayaLightweightEngineBackgroundJob();
            case 456:
                return new MessengerPapayaSyntheticLoggingBackgroundJob();
            case 457:
                return new StickerStoreIntentHandler();
            case 458:
                return new C57680StE();
            case 459:
                return new C57684StK();
            case 460:
                return new C57700Sta();
            default:
                throw AnonymousClass001.A0T(AnonymousClass000.A00(5).concat(String.valueOf(i2)));
        }
    }

    public static Object A01(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 151:
                return new C57556Sqn();
            case 152:
                return new C57557Sqo();
            case 153:
                return new TI6();
            case 154:
                return new C209859yg();
            case 155:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 0);
                Integer num = C0RG.A00;
                C24750yX.A0C(FbInjector.A00());
                C271818c c271818cA00 = C271818c.A00(16436);
                C271818c c271818cA002 = C271818c.A00(16413);
                C22A c22a = (C22A) C1C7.A05(fbUserSession, 66213);
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                C24750yX.A0C(c1obA02);
                AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
                InterfaceC90164Io interfaceC90164IoA06 = anonymousClass223.A06();
                C1DO c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                C271818c c271818c = c271818cA00;
                if (C18N.A1V(c1do, interfaceC90164IoA06, 36316727343787447L)) {
                    c271818c = c271818cA002;
                }
                Executor executor = (Executor) c271818c.get();
                if (C18N.A1V(c1do, anonymousClass223.A06(), 36316727343918521L)) {
                    c271818cA00 = c271818cA002;
                }
                Executor executor2 = (Executor) c271818cA00.get();
                L72 l72 = new L72(anonymousClass223, 3);
                L72 l722 = new L72(anonymousClass223, 4);
                L72 l723 = new L72(anonymousClass223, 5);
                L72 l724 = new L72(anonymousClass223, 6);
                L72 l725 = new L72(anonymousClass223, 7);
                L72 l726 = new L72(anonymousClass223, 8);
                AbstractC22363AkO.A1U(quickPerformanceLogger, c22a, executor, executor2);
                C24750yX.A0G(num, 6);
                C58416TEh c58416TEh = new C58416TEh();
                c58416TEh.A00 = quickPerformanceLogger;
                c58416TEh.A01 = new AtomicInteger(0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int apiVersionNative = VestaClient.getApiVersionNative();
                C59135Tiw c59135Tiw = new C59135Tiw();
                c59135Tiw.A03 = executor;
                c59135Tiw.A02 = c1obA02;
                c59135Tiw.A01 = apiVersionNative;
                c59135Tiw.A04 = false;
                c59135Tiw.A05 = false;
                c59135Tiw.A00 = 10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C58564TSs c58564TSs = new C58564TSs();
                c58564TSs.A00 = c59135Tiw;
                c58564TSs.A03 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TDC tdc = new TDC();
                tdc.A02 = c58564TSs;
                tdc.A01 = c22a;
                tdc.A03 = false;
                tdc.A04 = false;
                tdc.A00 = 10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int apiVersionNative2 = VestaClient.getApiVersionNative();
                C57178Si0 c57178Si0 = new C57178Si0();
                c57178Si0.A03 = executor2;
                c57178Si0.A02 = c1obA02;
                c57178Si0.A01 = apiVersionNative2;
                c57178Si0.A04 = false;
                c57178Si0.A05 = false;
                c57178Si0.A00 = 10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C58560TSl c58560TSl = new C58560TSl();
                c58560TSl.A00 = c57178Si0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C57179Si1 c57179Si1 = new C57179Si1();
                c57179Si1.A02 = c58560TSl;
                c57179Si1.A01 = c22a;
                c57179Si1.A03 = num;
                c57179Si1.A04 = false;
                c57179Si1.A05 = false;
                c57179Si1.A00 = 10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TUy tUy = new TUy();
                tUy.A01 = c58416TEh;
                tUy.A00 = c22a;
                tUy.A02 = tdc;
                tUy.A03 = c57179Si1;
                tUy.A04 = quickPerformanceLogger;
                tUy.A05 = executor;
                tUy.A06 = executor2;
                tUy.isLoginHighPriorityEnabled = l72;
                tUy.isRegisterHighPriorityEnabled = l722;
                tUy.isLoginLongLivedRetryEnabled = l723;
                tUy.isRegisterLongLivedRetryEnabled = l724;
                tUy.hardTimeoutInSecondsForLogin = l725;
                tUy.hardTimeoutInSecondsForRegister = l726;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tUy;
            case 156:
                return new C158067bB();
            case 157:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                Se5 se5 = new Se5();
                se5.A00 = fbUserSessionA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return se5;
            case 158:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                C57136SgL c57136SgL = new C57136SgL();
                c57136SgL.A00 = fbUserSessionA0A2;
                c57136SgL.A01 = C18N.A0L();
                c57136SgL.A02 = (Se5) C1C7.A05(fbUserSessionA0A2, 163997);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c57136SgL;
            case 159:
                return new C56326S0u();
            case 160:
                return new C56328S0w();
            case 161:
                return new ContiguousFramesTracker();
            case 162:
                return new C58353TBf();
            case 163:
                return new TB8();
            case 164:
                return new C126175wi();
            case 165:
                C0NH c0nhA0D = C18O.A0D();
                C24750yX.A0G(c0nhA0D, 2);
                C58443TFz c58443TFz = new C58443TFz();
                c58443TFz.A03 = false;
                c58443TFz.A00 = c0nhA0D;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58443TFz;
            case 166:
                C0NH c0nhA0D2 = C18O.A0D();
                C24750yX.A0G(c0nhA0D2, 2);
                C58443TFz c58443TFz2 = new C58443TFz();
                c58443TFz2.A03 = true;
                c58443TFz2.A00 = c0nhA0D2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58443TFz2;
            case 167:
                return AbstractC272018e.A06(69140);
            case 168:
            case 169:
                return null;
            case 170:
                return AbstractC272018e.A06(164011);
            case 171:
                L70 l70 = new L70(3);
                C056302e c056302e = (C056302e) C272118f.A01(66309);
                C24750yX.A0G(c056302e, 2);
                Sl5 sl5 = new Sl5();
                sl5.A01 = l70;
                sl5.A00 = c056302e.A00("continuous_contact_upload");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return sl5;
            case 172:
                FbUserSession fbUserSessionA02 = C18O.A0C().A02();
                AbstractC272018e.A0F((C4MP) AbstractC272018e.A06(667));
                try {
                    DefaultCcuDatabaseHelper defaultCcuDatabaseHelper = new DefaultCcuDatabaseHelper();
                    defaultCcuDatabaseHelper.A01 = C271818c.A00(16424);
                    defaultCcuDatabaseHelper.A00 = (C103974tc) C1C7.A04(fbUserSessionA02, 49192);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return defaultCcuDatabaseHelper;
                } finally {
                    AbstractC272018e.A0D();
                }
            case 173:
                Context context = (Context) AbstractC272018e.A09(null, 66026);
                QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) C272118f.A01(16494);
                Object objA01 = C272118f.A01(65570);
                Sl5 sl52 = (Sl5) AbstractC272018e.A09(null, 164010);
                A1n a1n = (A1n) AbstractC272018e.A09(null, 164007);
                C1MV c1mv = (C1MV) C272118f.A01(66303);
                UAW uaw = (UAW) AbstractC272018e.A09(null, 164012);
                Object objA09 = AbstractC272018e.A09(null, 164009);
                Object objA092 = AbstractC272018e.A09(null, 164008);
                AbstractC272018e.A09(null, 659);
                AbstractC272018e.A09(null, 660);
                AbstractC272018e.A09(null, 661);
                AbstractC272018e.A09(null, 662);
                AbstractC272018e.A09(null, 665);
                AbstractC272018e.A09(null, 663);
                AbstractC272018e.A09(null, 664);
                AbstractC272018e.A09(null, 666);
                Boolean bool = (Boolean) C272118f.A01(131142);
                C0NH c0nhA0O = C18P.A0O();
                if (bool.booleanValue()) {
                    c0nhA0O.DBI("CcuDefaultModule", "Tried to use default ContinuousContactUploader within Workplace");
                }
                if (context == null) {
                    throw AnonymousClass001.A0L("context");
                }
                Context applicationContext = context.getApplicationContext();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                C44818L6z c44818L6z = new C44818L6z(objA01, 10);
                C24750yX.A0G(c1mv, 1);
                C57234SjL c57234SjL = new C57234SjL();
                c57234SjL.A00 = c1mv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hashSetA0x.add(objA09);
                hashSetA0x2.add(objA092);
                C24750yX.A0G(quickPerformanceLogger2, 1);
                Sl4 sl4 = new Sl4();
                sl4.A00 = quickPerformanceLogger2;
                sl4.A01 = AbstractC93744aC.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C57218Sj3 c57218Sj3 = new C57218Sj3();
                c57218Sj3.A05 = applicationContext;
                C57233SjK c57233SjK = new C57233SjK();
                c57233SjK.A00 = c44818L6z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c57218Sj3.A07 = c57233SjK;
                if (sl52 == null) {
                    throw new NullPointerException();
                }
                c57218Sj3.A0A = sl52;
                if (a1n == null) {
                    throw new NullPointerException();
                }
                c57218Sj3.A0C = a1n;
                C58809Td2 c58809Td2 = new C58809Td2();
                c58809Td2.A00 = c57234SjL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c57218Sj3.A09 = c58809Td2;
                c57218Sj3.A0B = uaw;
                TGX tgx = new TGX();
                c57218Sj3.A08 = tgx;
                tgx.A01.add(c58809Td2);
                TGX tgx2 = c57218Sj3.A08;
                tgx2.A00.add(c57218Sj3.A09);
                Iterator it = hashSetA0x.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        c57218Sj3.A08.A01.add(next);
                    }
                }
                Iterator it2 = hashSetA0x2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (next2 != null) {
                        c57218Sj3.A08.A00.add(next2);
                    }
                }
                c57218Sj3.A00 = 50;
                c57218Sj3.A01 = 1;
                c57218Sj3.A02 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c57218Sj3.A03 = 3;
                c57218Sj3.A04 = 86400000L;
                C57233SjK c57233SjK2 = c57218Sj3.A07;
                Context context2 = c57218Sj3.A05;
                Sl5 sl53 = c57218Sj3.A0A;
                A1n a1n2 = c57218Sj3.A0C;
                UAW uaw2 = c57218Sj3.A0B;
                TGX tgx3 = c57218Sj3.A08;
                C58809Td2 c58809Td22 = c57218Sj3.A09;
                TVm tVm = new TVm();
                tVm.A08 = null;
                tVm.A0G = null;
                tVm.A0I = null;
                tVm.A03 = -1L;
                tVm.A07 = c57233SjK2;
                tVm.A04 = context2;
                tVm.A0D = sl53;
                tVm.A06 = c57218Sj3;
                tVm.A0J = a1n2;
                tVm.A0A = tgx3;
                tVm.A0B = c58809Td22;
                tVm.A05 = (TelephonyManager) context2.getSystemService("phone");
                C48329MzO c48329MzO = new C48329MzO();
                c48329MzO.A00 = context2;
                c48329MzO.A01 = tgx3;
                int i3 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tVm.A09 = c48329MzO;
                UAW uaw3 = uaw2;
                if (uaw2 == null) {
                    C56349S2e c56349S2e = new C56349S2e(context2, "contacts_db2", null, 201);
                    c56349S2e.A00 = AnonymousClass001.A0S();
                    i3 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    uaw3 = c56349S2e;
                }
                tVm.A0E = uaw3;
                C57235SjM c57235SjM = new C57235SjM();
                c57235SjM.A00 = uaw3;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                tVm.A0F = c57235SjM;
                TCK tck = new TCK();
                tck.A01 = uaw3;
                tck.A00 = tgx3;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                tVm.A0H = tck;
                tVm.A0C = sl4;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                c57218Sj3.A06 = tVm;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c57218Sj3;
            case 174:
                return AbstractC272018e.A06(164016);
            case 175:
                C57676St9 c57676St9 = (C57676St9) AbstractC272018e.A06(164014);
                SeX seX = new SeX();
                seX.A00 = c57676St9;
                return seX;
            case 176:
                return new C57676St9();
            case 177:
                return new C58335TAj();
            case 178:
                return new C57464Snu();
            case 179:
                SKC skc = new SKC();
                skc.A00 = (C57464Snu) AbstractC272018e.A05(164018);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return skc;
            case 180:
                return new C57662Ssj();
            case 181:
                SKD skd = new SKD();
                skd.A00 = (C57662Ssj) AbstractC272018e.A05(164020);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return skd;
            case 182:
                return C3KN.A00();
            case 183:
                return C3KN.A01();
            case 184:
                return new C58336TAk();
            case 185:
                return new C57515Spu();
            case 186:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C49137NhK c49137NhK = new C49137NhK();
                c49137NhK.A00 = c1AeA0D;
                c49137NhK.A01 = (C57135SgK) AbstractC93744aC.A0f(c1AeA0D, 164030);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49137NhK;
            case 187:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C58793Tcl c58793Tcl = new C58793Tcl();
                c58793Tcl.A00 = c1AeA0D2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58793Tcl;
            case 188:
                return new C49146NhW();
            case 189:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                NhL nhL = new NhL();
                nhL.A01 = c1AeA0D3;
                nhL.A00 = ECJ.A04(c1AeA0D3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhL;
            case 190:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C57135SgK c57135SgK = new C57135SgK();
                c57135SgK.A01 = c1AeA0D4;
                c57135SgK.A02 = AbstractC165607oQ.A0O();
                c57135SgK.A00 = ECJ.A04(c1AeA0D4);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c57135SgK;
            case 191:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C57196SiS c57196SiS = new C57196SiS();
                c57196SiS.A00 = contextA0C;
                C59162TjQ c59162TjQ = new C59162TjQ(c57196SiS);
                c57196SiS.A06 = c59162TjQ;
                C59163TjR c59163TjR = new C59163TjR(c57196SiS);
                c57196SiS.A07 = c59163TjR;
                C59165TjT c59165TjT = new C59165TjT(c57196SiS);
                c57196SiS.A03 = c59165TjT;
                C59160TjO c59160TjO = new C59160TjO(c57196SiS);
                c57196SiS.A04 = c59160TjO;
                C59161TjP c59161TjP = new C59161TjP(c57196SiS);
                c57196SiS.A05 = c59161TjP;
                C63012tB c63012tB = new C63012tB();
                C0SJ c0sj = new C0SJ(5);
                ((C0ym) c63012tB).A01 = c0sj;
                c0sj.put("com.facebook.instantexperiences.payment.ACTION_SHIPPING_ADDRESS_UPDATED", c59162TjQ);
                C0SJ c0sj2 = ((C0ym) c63012tB).A01;
                if (c0sj2 != null) {
                    c0sj2.put("com.facebook.instantexperiences.payment.ACTION_SHIPPING_OPTION_UPDATED", c59163TjR);
                    C0SJ c0sj3 = ((C0ym) c63012tB).A01;
                    if (c0sj3 != null) {
                        c0sj3.put("com.facebook.instantexperiences.payment.ACTION_CHARGE_REQUEST", c59165TjT);
                        C0SJ c0sj4 = ((C0ym) c63012tB).A01;
                        if (c0sj4 != null) {
                            c0sj4.put("intent_messenger_checkout_canceled", c59160TjO);
                            C0SJ c0sj5 = ((C0ym) c63012tB).A01;
                            if (c0sj5 != null) {
                                c0sj5.put("intent_messenger_checkout_ended", c59161TjP);
                                c57196SiS.A02 = c63012tB;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c57196SiS;
                            }
                        }
                    }
                }
                C24750yX.A0O("actionMap");
                throw C0RU.createAndThrow();
            case 192:
                return new TS1();
            case 193:
                return new C58276T7n();
            case 194:
                return new TNq();
            case 195:
                return new C57599SrZ();
            case 196:
                return new C57600Sra();
            case 197:
                return new C58522TKt();
            case 198:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                SeD seD = new SeD();
                seD.A00 = contextA0C2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seD;
            case 199:
                return C58500TJt.A00;
            case 200:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                SeG seG = new SeG();
                seG.A00 = fbUserSessionA0A3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seG;
            case 201:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                SeQ seQ = new SeQ();
                seQ.A00 = fbUserSessionA0A4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seQ;
            case 202:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                SeH seH = new SeH();
                seH.A00 = fbUserSessionA0A5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seH;
            case 203:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                SeK seK = new SeK();
                seK.A00 = fbUserSessionA0A6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seK;
            case 204:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                SeJ seJ = new SeJ();
                seJ.A00 = fbUserSessionA0A7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seJ;
            case 205:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                SeN seN = new SeN();
                seN.A00 = fbUserSessionA0A8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seN;
            case 206:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                SeR seR = new SeR();
                seR.A00 = contextA0C3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seR;
            case 207:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                SeW seW = new SeW();
                seW.A00 = contextA0C4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return seW;
            case 208:
                return new C59269TlD();
            case 209:
                return new SB1();
            case 210:
                return new C57463Snt();
            case 211:
                return new C56490SAe();
            case 212:
                return new C56491SAf();
            case 213:
                return new C57461Snr();
            case 214:
                return new C57462Sns();
            case 215:
                return new C58473THw();
            case 216:
                return new C57468Sny();
            case 217:
                return new C58362TBo();
            case 218:
                return new AICharacterCreateProfileIntentHandler();
            case 219:
                return new AIStudioEditCharacterIntentHandler();
            case 220:
                return new C57493SoT();
            case 221:
                return new C57494SoU();
            case 222:
                return new Sp0();
            case 223:
                return new C57507Soz();
            case 224:
                return new CommunityMessagingTopLevelEventCreationIntentHandler();
            case 225:
                return new LegacyCommunityMessagingEventCreationIntentHandler();
            case 226:
                return new P2BThreadEventAsyncControllerDeeplinkHandler();
            case 227:
                return new P2BThreadEventBloksControllerDeeplinkHandler();
            case 228:
                return new InteropGroupThreadIntentHandler();
            case 229:
                return new InteropOneToOneThreadIntentHandler();
            default:
                return A00(i, i2, c45u, obj);
        }
    }

    public static Object A02(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 138:
                return new C58888TeT();
            case 139:
                return new C59303Tlr();
            case 140:
                return new C1068750f();
            case 141:
                return new C57704Ste();
            case 142:
                return new C57705Stf();
            case 143:
                return new C58889TeU();
            case 144:
                return new AnonymousClass511();
            case 145:
                return new TBF();
            case 146:
                return new C4FU() { // from class: X.34u
                    public final C1JV A00 = (C1JV) C272118f.A01(16498);
                    public final Random A01 = (Random) AbstractC272018e.A05(131137);

                    @Override // p000X.C0L7
                    public long B0H(int i3) {
                        return 0L;
                    }

                    @Override // p000X.C0L7
                    public long BBe(int i3) {
                        return AbstractC063205p.A00(this.A00.A00(i3), 3, 1);
                    }

                    @Override // p000X.C0L7
                    public int Ckb(int i3) {
                        return C1KN.A00(this.A01, i3);
                    }
                };
            case 147:
                return new C56670SOb();
            case 148:
                return new C56669SOa();
            case 149:
                return new C57555Sqm();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new GFH();
            default:
                return A01(i, i2, c45u, obj);
        }
    }

    public static Object A03(int i, C45U c45u, Object obj) {
        C57162hE c57162hE;
        int i2 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i2) {
            case 0:
                return new C57501Sor();
            case 1:
                return new C1Df();
            case 2:
                return C272118f.A01(163841);
            case 3:
                GoogleApiAvailability googleApiAvailabilityA01 = GoogleApiAvailability.A01();
                C24750yX.A0C(googleApiAvailabilityA01);
                return new C066807l(googleApiAvailabilityA01);
            case 4:
                return C272118f.A01(16584);
            case 5:
                return new TCC();
            case 6:
                return new InterfaceC93454Zf() { // from class: X.4zb
                    public static final String __redex_internal_original_name = "ZeroSDKPeriodicPingConditionalWorkerInfo";
                    public final C273418w A00 = C273518x.A00(16582);
                    public final InterfaceC12750aj A01 = new InterfaceC12750aj() { // from class: X.4zc
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(163978);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 600000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(453586272481763L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.FOREGROUND);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return ((ZeroSDKServiceProvider) this.A00.A00.get()).A00 != null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 7:
                return new InterfaceC93454Zf() { // from class: X.4zA
                    public static final C106134yn A02;
                    public static final String __redex_internal_original_name = "FailedUploadRetryConditionalWorkerInfo";
                    public final C273418w A00 = C273518x.A00(163984);
                    public final InterfaceC12750aj A01 = new InterfaceC12750aj() { // from class: X.4zB
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return C272118f.A01(163983);
                        }
                    };

                    static {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        A02 = c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        throw AnonymousClass001.A0p();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(496463117678580L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        return A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.ON_DEMAND;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return ((AnonymousClass511) C273418w.A0D(this.A00)).A00();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return "FailedUploadRetryTask";
                    }
                };
            case 8:
                return new C57544SqZ();
            case 9:
                return new TBC();
            case 10:
                return new C57686StM();
            case 11:
                return new C58800Tct();
            case 12:
                return new C58801Tcu();
            case 13:
                return new C58802Tcv();
            case 14:
                return new C57652SsV();
            case 15:
                return new C57588SrO();
            case 16:
                return new C57589SrP();
            case 17:
                return new C57590SrQ();
            case 18:
                return new C57596SrW();
            case 19:
                return new C56340S1n();
            case 20:
                return new Sp6();
            case 21:
                return new C57456Snm();
            case 22:
                return new TBE();
            case 23:
                return new C56280RzY();
            case 24:
                return new C57685StL();
            case 25:
                return SGw.A00(c45u);
            case 26:
                return SGw.A01(c45u);
            case 27:
                return SGv.A00();
            case 28:
                return TCW.A00();
            case 29:
                return new C63I();
            case 30:
                return new C186048pM();
            case 31:
                return new C186078pP();
            case 32:
                return new TAQ();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C875645t();
            case 34:
                return new C157117Yd();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new TDL();
            case 36:
                return IEO.A00(c45u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return SGu.A00(c45u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C5JE();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return LIf.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return S32.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return S31.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return S35.A00(c45u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return S34.A00(c45u);
            case 44:
                return S33.A00(c45u);
            case 45:
                return new C181608gj();
            case 46:
                return SGm.A00(c45u);
            case 47:
                return new C58340TAo();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Se4 se4 = new Se4();
                se4.A00 = c45u.BBz();
                return se4;
            case 49:
                return SGp.A00(c45u);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new TCB();
            case 51:
                return SGx.A00(c45u);
            case 52:
                return SGx.A01(c45u);
            case 53:
                return new TBJ();
            case 54:
                return new C58420TEo();
            case 55:
                return new C58374TCa();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new C5VG();
            case 57:
                return new C38823Iad();
            case 58:
                return new C3IV();
            case 59:
                return G3B.A00(obj);
            case 60:
                return SGn.A00(c45u);
            case 61:
                return new C58958Tfh();
            case 62:
                return new C53079Q0z();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return GBX.A00(obj);
            case 64:
                return new C8VR((FbUserSession) obj);
            case 65:
                return new C205929pn();
            case 66:
                return C56321S0p.A00(c45u);
            case 67:
                return TVv.A00(obj);
            case 68:
                return new C58540TMl();
            case 69:
                return new C48396N2n();
            case 70:
                return new C27825D8f();
            case 71:
                return SGy.A00(c45u);
            case 72:
                return new GPe();
            case 73:
                return SGy.A01(c45u);
            case 74:
                return SKM.A00(c45u);
            case 75:
                return AbstractC154287Ip.A00(obj);
            case 76:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 0);
                return C1C7.A05(anonymousClass473, 163915);
            case 77:
                return SGl.A00(obj);
            case 78:
                return new C58339TAn();
            case 79:
                return C58368TBu.A00(obj);
            case 80:
                return C272118f.A01(163921);
            case 81:
                return new C676935e();
            case 82:
                return new TL6();
            case 83:
                return AbstractC57451SnX.A00();
            case 84:
                return new CallableC64862wj();
            case 85:
                return new SKT();
            case 86:
                return new SKS();
            case 87:
                synchronized (TKQ.A01) {
                    WeakReference weakReference = TKQ.A00;
                    if (weakReference == null || (c57162hE = (C57162hE) weakReference.get()) == null) {
                        c57162hE = new C57162hE();
                    }
                    TKQ.A00 = AbstractC93734aB.A1C(c57162hE);
                }
                return c57162hE;
            case 88:
                return C34422GQo.A00(obj);
            case 89:
                return SGo.A00(obj);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return SGr.A00(obj);
            case 91:
                return SGq.A00(obj);
            case 92:
                return new TTy();
            case 93:
                return new D0A();
            case 94:
                return new C57503Sov();
            case 95:
                return new C57453Snh();
            case 96:
                return new C58377TCd();
            case 97:
                return new C35701gQ();
            case 98:
                return new Sph();
            case 99:
                return new C58781TcZ();
            case 100:
                return SGj.A00(obj);
            case 101:
                return new C58370TBw();
            case 102:
                return SGz.A00(obj);
            case 103:
                return new TM8();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new TL1();
            case 105:
                return new TL2();
            case 106:
                return new C58829TdN();
            case 107:
                return C58360TBm.A00(obj);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return SB0.A00(obj);
            case 109:
                return TeX.A00(c45u);
            case 110:
                return C58533TMd.A00(c45u);
            case 111:
                return new TEV();
            case 112:
                return new C57675St8();
            case 113:
                return SGt.A00(obj);
            case 114:
                return new C58517TKn();
            case 115:
                return TLI.A00(c45u);
            case 116:
                return new C57467Snx();
            case 117:
                return new C59350Tmm();
            case 118:
                return new C3I1();
            case 119:
                return new C59310Tly();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new C59311Tlz();
            case 121:
                return C272118f.A01(131300);
            case 122:
                return C272118f.A01(132733);
            case 123:
                return C272118f.A01(98830);
            case 124:
                return C272118f.A01(163893);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return C272118f.A01(163922);
            case 126:
                return AbstractC272018e.A06(99061);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return AbstractC272018e.A06(163982);
            case 128:
                return AbstractC272018e.A07(FbInjector.A00(), 131511);
            case 129:
                return AbstractC272018e.A06(163890);
            case 130:
                return AbstractC272018e.A06(131533);
            case 131:
                return AbstractC272018e.A07(FbInjector.A00(), 99794);
            case 132:
                return C272118f.A01(132044);
            case 133:
                return C272118f.A01(163898);
            case 134:
                return C272118f.A01(131509);
            case 135:
                return C272118f.A01(163958);
            case 136:
                return AbstractC272018e.A06(163981);
            case 137:
                return new TG1();
            default:
                return A02(i2, i, c45u, obj);
        }
    }
}
