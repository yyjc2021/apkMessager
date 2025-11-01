package com.facebook.messaging.msys.advancedcrypto.mobileconfig;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import p000X.AbstractC1519478z;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4A5;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class MEMMobileConfigPlatformMessengerAndroidPluginPremailbox extends Premailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MEMMobileConfigPlatformMessengerAndroidPluginPremailbox.class, "userIdMc", "getUserIdMc()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;"), new C072509z(MEMMobileConfigPlatformMessengerAndroidPluginPremailbox.class, "actingAccountMc", "getActingAccountMc()Lcom/facebook/mobileconfig/factory/module/ActingAccountIdMetaConfig;")};
    public final C273418w actingAccountMc$delegate;
    public final C273418w userIdMc$delegate;

    public MEMMobileConfigPlatformMessengerAndroidPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        this.userIdMc$delegate = C273518x.A00(131091);
        this.actingAccountMc$delegate = C273518x.A00(131089);
    }

    public static boolean A00(MEMMobileConfigPlatformMessengerAndroidPluginPremailbox mEMMobileConfigPlatformMessengerAndroidPluginPremailbox, int i, boolean z, boolean z2) {
        InterfaceC88924Cq userIdMc;
        long j;
        switch (i) {
            case 381:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739502553335L;
                break;
            case 382:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321052385428690L;
                break;
            case 383:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323960056927248L;
                break;
            case 384:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603979066L;
                break;
            case 385:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346277842L;
                break;
            case 386:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348833773L;
                break;
            case 388:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324879180060634L;
                break;
            case 389:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324879179995097L;
                break;
            case 390:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212007398084L;
                break;
            case 393:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212005431987L;
                break;
            case 396:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212006021815L;
                break;
            case 397:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165221219781304L;
                break;
            case 398:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345753548L;
                break;
            case 401:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727339724180L;
                break;
            case 402:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313652139859489L;
                break;
            case 403:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313652139531807L;
                break;
            case 404:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342582298092437L;
                break;
            case 405:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609324305052L;
                break;
            case 408:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789604568895L;
                break;
            case 410:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740910445L;
                break;
            case 411:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322572782292060L;
                break;
            case 412:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322572782357597L;
                break;
            case 414:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326498382273668L;
                break;
            case 415:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495474518951L;
                break;
            case 416:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736556498351L;
                break;
            case 417:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789604372286L;
                break;
            case 418:
            case 419:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342168502573619754L;
                break;
            case 420:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320652934005383L;
                break;
            case 422:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665158486702L;
                break;
            case 423:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405810028L;
                break;
            case 424:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348309481L;
                break;
            case 426:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739494951090L;
                break;
            case 427:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326498382339205L;
                break;
            case 429:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325484769925666L;
                break;
            case 430:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325484770384419L;
                break;
            case 434:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342156798798929581L;
                break;
            case 435:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323367351374006L;
                break;
            case 436:
            case 770:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324338013591035L;
                break;
            case 437:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740517223L;
                break;
            case 438:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741741041519L;
                break;
            case 439:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740975982L;
                break;
            case 440:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740582760L;
                break;
            case 441:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740648297L;
                break;
            case 442:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740713834L;
                break;
            case 443:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740779371L;
                break;
            case 444:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324741740844908L;
                break;
            case 445:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495484349433L;
                break;
            case 446:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727339593107L;
                break;
            case 447:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165504689654702L;
                break;
            case 448:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323023756480256L;
                break;
            case 449:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323023756545793L;
                break;
            case 450:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008577744L;
                break;
            case 451:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008643281L;
                break;
            case 452:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313287069211644L;
                break;
            case 453:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324758920845187L;
                break;
            case 454:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322551307193425L;
                break;
            case 455:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324548468561590L;
                break;
            case 456:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324548467578540L;
                break;
            case 457:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324548467250858L;
                break;
            case 459:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324548467840687L;
                break;
            case 460:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341478492150736L;
                break;
            case 461:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324376668296719L;
                break;
            case 462:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287928744982L;
                break;
            case 467:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748705892508L;
                break;
            case 468:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748705826971L;
                break;
            case 469:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748717820166L;
                break;
            case 470:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739503995140L;
                break;
            case 471:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342818521097395L;
                break;
            case 472:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342818521162932L;
                break;
            case 473:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342990320117131L;
                break;
            case 474:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342990320182668L;
                break;
            case 475:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748707268776L;
                break;
            case 476:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748707334313L;
                break;
            case 478:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158748706023582L;
                break;
            case 480:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342157096132948L;
                break;
            case 481:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789598736139L;
                break;
            case 482:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313287068294131L;
                break;
            case 483:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316448160164975L;
                break;
            case 484:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342164297804301765L;
                break;
            case 485:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342736916718653L;
                break;
            case 486:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789605289800L;
                break;
            case 487:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326086065347497L;
                break;
            case 488:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789588774596L;
                break;
            case 489:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323766786085509L;
                break;
            case 490:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323766786019972L;
                break;
            case 491:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320665817924274L;
                break;
            case 492:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789605355337L;
                break;
            case 493:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347391968L;
                break;
            case 494:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342156798819180363L;
                break;
            case 521:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342156798813150992L;
                break;
            case 522:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342762687833174L;
                break;
            case 523:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405547881L;
                break;
            case 525:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325244251756765L;
                break;
            case 526:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72340331735290626L;
                break;
            case 528:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315726624925811L;
                break;
            case 531:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320670111843028L;
                break;
            case 532:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345294792L;
                break;
            case 533:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320670112236246L;
                break;
            case 534:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345360329L;
                break;
            case 535:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315726621845593L;
                break;
            case 536:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36314927742723167L;
                break;
            case 537:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347129820L;
                break;
            case 538:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342809931228328L;
                break;
            case 539:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324758920779650L;
                break;
            case 541:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345229255L;
                break;
            case 542:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315726622500959L;
                break;
            case 543:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320670111580883L;
                break;
            case 544:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727335267722L;
                break;
            case 545:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495472815006L;
                break;
            case 546:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341581571497223L;
                break;
            case 547:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315726625777786L;
                break;
            case 548:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342158735825119247L;
                break;
            case 549:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72339571526207598L;
                break;
            case 551:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342668197241865L;
                break;
            case 553:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322018733279749L;
                break;
            case 554:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495476681654L;
                break;
            case 555:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495476812728L;
                break;
            case 556:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495476747191L;
                break;
            case 557:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663903061000L;
                break;
            case 558:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902274558L;
                break;
            case 559:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902536705L;
                break;
            case 560:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902471168L;
                break;
            case 561:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902733316L;
                break;
            case 562:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902667779L;
                break;
            case 563:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902405631L;
                break;
            case 564:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902864390L;
                break;
            case 566:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342663902995463L;
                break;
            case 568:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324058841961618L;
                break;
            case 570:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325450410187250L;
                break;
            case 571:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325008028555307L;
                break;
            case 572:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405416807L;
                break;
            case 573:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343209363121876L;
                break;
            case 574:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343209363384022L;
                break;
            case 575:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495481793505L;
                break;
            case 576:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342745506849860L;
                break;
            case 577:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789604765506L;
                break;
            case 578:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736555515301L;
                break;
            case 579:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727341886886L;
                break;
            case 581:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325089632933982L;
                break;
            case 582:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325089632868445L;
                break;
            case 584:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324123265881289L;
                break;
            case 585:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324123266012362L;
                break;
            case 586:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159928505L;
                break;
            case 587:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665158748848L;
                break;
            case 588:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160714945L;
                break;
            default:
                return A01(mEMMobileConfigPlatformMessengerAndroidPluginPremailbox, i, z, z2);
        }
        return ((MobileConfigUnsafeContext) userIdMc).AcD(mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.GetMobileConfigOptions(z2), j);
    }

    public static boolean A01(MEMMobileConfigPlatformMessengerAndroidPluginPremailbox mEMMobileConfigPlatformMessengerAndroidPluginPremailbox, int i, boolean z, boolean z2) {
        InterfaceC88924Cq userIdMc;
        long j;
        switch (i) {
            case 589:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160846019L;
                break;
            case 590:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160911556L;
                break;
            case 591:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160059579L;
                break;
            case 592:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160321724L;
                break;
            case 593:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160387261L;
                break;
            case 594:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160518335L;
                break;
            case 595:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665160583872L;
                break;
            case 596:
            case 597:
            case 601:
            case 604:
            case 607:
            case 608:
            case 613:
            case 623:
            case 626:
            case 629:
            case 630:
            case 633:
            case 645:
            case 646:
            case 650:
            case 658:
            case 661:
            case 663:
            case 677:
            case 678:
            case 679:
            case 688:
            case 690:
            case 694:
            case 707:
            case 708:
            case 709:
            case 716:
            case 717:
            case 720:
            case 721:
            case 731:
            case 737:
            case 739:
            case 742:
            case 744:
            case 746:
            case 747:
            case 748:
            case 749:
            case 751:
            case 752:
            case 754:
            case 765:
            case 766:
            case 767:
            case 769:
            case 770:
            case 771:
            case 775:
            case 777:
            case 778:
            case 779:
            case 780:
            case 783:
            case 784:
            case 785:
            case 787:
            case 788:
            case 792:
            default:
                return z;
            case 598:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346998746L;
                break;
            case 599:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347785187L;
                break;
            case 600:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346212305L;
                break;
            case 602:
            case 603:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72339408317187348L;
                break;
            case 605:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342163760929719065L;
                break;
            case 606:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320751716090650L;
                break;
            case 609:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739499342035L;
                break;
            case 610:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739499407572L;
                break;
            case 611:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165534751935531L;
                break;
            case 612:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322525538176042L;
                break;
            case 614:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342164091642070274L;
                break;
            case 615:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342164091642135811L;
                break;
            case 616:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165813924220285L;
                break;
            case 617:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165813924154748L;
                break;
            case 618:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323023755824890L;
                break;
            case 619:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323023755562744L;
                break;
            case 620:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322667272686876L;
                break;
            case 621:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322667272752413L;
                break;
            case 622:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325123993589881L;
                break;
            case 624:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323002280791773L;
                break;
            case 625:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323002280464090L;
                break;
            case 627:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343179299661472L;
                break;
            case 628:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325875611884351L;
                break;
            case 631:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342517873386331L;
                break;
            case 632:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325055275751497L;
                break;
            case 634:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343179298809494L;
                break;
            case 635:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343286672926514L;
                break;
            case 636:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326008756067218L;
                break;
            case 637:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907790528021L;
                break;
            case 638:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36310581239480987L;
                break;
            case 639:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405154660L;
                break;
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405089123L;
                break;
            case 641:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326360943189052L;
                break;
            case 642:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325390281365854L;
                break;
            case 643:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325390280710484L;
                break;
            case 644:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325390280644947L;
                break;
            case 647:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907790855702L;
                break;
            case 648:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343866493184237L;
                break;
            case 649:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907789676047L;
                break;
            case 651:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342582297961363L;
                break;
            case 652:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325149762476184L;
                break;
            case 653:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325149763393701L;
                break;
            case 654:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325149763524775L;
                break;
            case 655:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325867021949744L;
                break;
            case 656:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907790396948L;
                break;
            case 657:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907790921239L;
                break;
            case 659:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342582297895826L;
                break;
            case 660:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322907789544974L;
                break;
            case 662:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342358959661769L;
                break;
            case 664:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326103245151155L;
                break;
            case 665:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495484546044L;
                break;
            case 666:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326086065281960L;
                break;
            case 667:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313652139204122L;
                break;
            case 668:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324690200909628L;
                break;
            case 669:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342167699414734653L;
                break;
            case 670:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320077408124918L;
                break;
            case 671:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342852881687760L;
                break;
            case 672:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342852881491149L;
                break;
            case 673:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342852881753297L;
                break;
            case 674:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342852881229003L;
                break;
            case 675:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321696612042776L;
                break;
            case 676:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342852881622223L;
                break;
            case 680:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739497638087L;
                break;
            case 681:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739497834697L;
                break;
            case 682:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321864112621971L;
                break;
            case 683:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739493116070L;
                break;
            case 684:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287929072665L;
                break;
            case 685:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287929203738L;
                break;
            case 686:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287929269275L;
                break;
            case 687:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287929334812L;
                break;
            case 689:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495480155092L;
                break;
            case 691:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315121015465438L;
                break;
            case 692:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739504191751L;
                break;
            case 693:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342164130298283302L;
                break;
            case 695:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342560823321483L;
                break;
            case 696:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789604110140L;
                break;
            case 697:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342539348222824L;
                break;
            case 698:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 2378185548561982313L;
                break;
            case 699:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342539348353898L;
                break;
            case 700:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495482973162L;
                break;
            case 701:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495485398020L;
                break;
            case 702:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495484087286L;
                break;
            case 703:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495483694068L;
                break;
            case 704:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323212732223505L;
                break;
            case 705:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323212732289042L;
                break;
            case 706:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324685905942331L;
                break;
            case 710:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324879179864024L;
                break;
            case 711:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320738831778574L;
                break;
            case 712:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324913539209223L;
                break;
            case 713:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405482344L;
                break;
            case 714:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736554859936L;
                break;
            case 715:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736554532252L;
                break;
            case 718:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320811847336828L;
                break;
            case 719:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320811847533437L;
                break;
            case 722:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36312956351748288L;
                break;
            case 723:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324947899013148L;
                break;
            case 724:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324947898947611L;
                break;
            case 725:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325390281234780L;
                break;
            case 726:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159076529L;
                break;
            case 727:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159142066L;
                break;
            case 728:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159469750L;
                break;
            case 729:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342745506718786L;
                break;
            case 730:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342311714955881L;
                break;
            case 732:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347457505L;
                break;
            case 733:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603258160L;
                break;
            case 734:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341757664304739L;
                break;
            case 735:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346802136L;
                break;
            case 736:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346736599L;
                break;
            case 738:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343806363642055L;
                break;
            case 740:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495478516673L;
                break;
            case 741:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602799402L;
                break;
            case 743:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343059039528410L;
                break;
            case 745:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324041661502590L;
                break;
            case 750:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495486118923L;
                break;
            case 753:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325244251691228L;
                break;
            case 755:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789590019790L;
                break;
            case 756:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326704540572874L;
                break;
            case 757:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326648706063549L;
                break;
            case 758:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343681809524876L;
                break;
            case 759:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343776298805434L;
                break;
            case 760:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343776298870971L;
                break;
            case 761:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321288589297090L;
                break;
            case 762:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321288589755843L;
                break;
            case 763:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321288590804424L;
                break;
            case 764:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324058842158228L;
                break;
            case 768:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341903693324191L;
                break;
            case 772:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342779866588272L;
                break;
            case 773:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326670180834499L;
                break;
            case 774:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341517146004465L;
                break;
            case 776:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72340331735618309L;
                break;
            case 781:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326244979137544L;
                break;
            case 782:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495486053386L;
                break;
            case 786:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789599850262L;
                break;
            case 789:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36314700109324985L;
                break;
            case 790:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727339789717L;
                break;
            case 791:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323023753596645L;
                break;
            case 793:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789599063821L;
                break;
            case 794:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321288590673350L;
                break;
        }
        return ((MobileConfigUnsafeContext) userIdMc).AcD(mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.GetMobileConfigOptions(z2), j);
    }

    public static boolean A02(MEMMobileConfigPlatformMessengerAndroidPluginPremailbox mEMMobileConfigPlatformMessengerAndroidPluginPremailbox, int i, boolean z, boolean z2) {
        InterfaceC88924Cq userIdMc;
        long j;
        switch (i) {
            case 194:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36319892722761486L;
                break;
            case 195:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739496065209L;
                break;
            case 196:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739489380488L;
                break;
            case 197:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72340361799865108L;
                break;
            case 198:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36319811118055097L;
                break;
            case 199:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325282906527987L;
                break;
            case 200:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325282906462450L;
                break;
            case 201:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739498817743L;
                break;
            case 202:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36319892722499339L;
                break;
            case 203:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36315739497769160L;
                break;
            case 204:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727344901571L;
                break;
            case 205:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345950158L;
                break;
            case 206:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727339396498L;
                break;
            case 207:
            case 211:
            case 220:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
            case 227:
            case 229:
            case 230:
            case 236:
            case 237:
            case 239:
            case 240:
            case 241:
            case 243:
            case 245:
            case 255:
            case 264:
            case 265:
            case 266:
            case 267:
            case 269:
            case 281:
            case 295:
            case 298:
            case 304:
            case 305:
            case 306:
            case 308:
            case 309:
            case 311:
            case 324:
            case 329:
            case 331:
            case 349:
            case 358:
            case 362:
            case 366:
            case 374:
            case 378:
            case 381:
            case 382:
            case 383:
            case 384:
            case 385:
            case 386:
            case 387:
            case 388:
            case 389:
            case 390:
            case 391:
            case 392:
            case 393:
            case 394:
            case 395:
            case 396:
            case 397:
            case 398:
            case 399:
            case 400:
            case 401:
            case 402:
            case 403:
            case 404:
            case 405:
            case 406:
            case 407:
            case 408:
            case 409:
            case 410:
            case 411:
            case 412:
            default:
                return A00(mEMMobileConfigPlatformMessengerAndroidPluginPremailbox, i, z, z2);
            case 208:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346015695L;
                break;
            case 209:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789599588114L;
                break;
            case 210:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789599391503L;
                break;
            case 212:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323955761566734L;
                break;
            case 213:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603782455L;
                break;
            case 214:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347981797L;
                break;
            case 215:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324041661043835L;
                break;
            case 216:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727342869936L;
                break;
            case 217:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348178407L;
                break;
            case 218:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727349358067L;
                break;
            case 219:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324041661174909L;
                break;
            case 221:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008905429L;
                break;
            case 228:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343385456846748L;
                break;
            case 231:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609324173978L;
                break;
            case 232:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36314927743640676L;
                break;
            case 233:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347326431L;
                break;
            case 234:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495483562994L;
                break;
            case 235:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348506092L;
                break;
            case 238:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316538353560775L;
                break;
            case 242:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789597884161L;
                break;
            case 244:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212006546107L;
                break;
            case 246:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323066703269712L;
                break;
            case 247:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346671062L;
                break;
            case 248:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789605093189L;
                break;
            case 249:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789596114674L;
                break;
            case 250:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316229116505033L;
                break;
            case 251:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789577764480L;
                break;
            case 252:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789595066088L;
                break;
            case 253:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789577698943L;
                break;
            case 254:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789578485380L;
                break;
            case 256:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789592313558L;
                break;
            case 257:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089104823827L;
                break;
            case 258:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495484480507L;
                break;
            case 259:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495485070336L;
                break;
            case 260:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609324239515L;
                break;
            case 261:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089105020438L;
                break;
            case 262:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008839892L;
                break;
            case 263:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008774355L;
                break;
            case 268:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727346343379L;
                break;
            case 270:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321421731776094L;
                break;
            case 271:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789598146308L;
                break;
            case 272:
            case 413:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325282906396913L;
                break;
            case 273:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325493359860265L;
                break;
            case 274:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324041661633664L;
                break;
            case 275:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736561610212L;
                break;
            case 276:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348047334L;
                break;
            case 277:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727345819085L;
                break;
            case 278:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326223504497659L;
                break;
            case 279:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326498382208131L;
                break;
            case 280:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727340903837L;
                break;
            case 282:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341637405744491L;
                break;
            case 283:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495483038699L;
                break;
            case 284:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495482907625L;
                break;
            case 285:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341624520449368L;
                break;
            case 286:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008184524L;
                break;
            case 287:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341336757705525L;
                break;
            case 288:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089105085975L;
                break;
            case 289:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089104168461L;
                break;
            case 290:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089104299535L;
                break;
            case 291:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089104037387L;
                break;
            case 292:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343089104954901L;
                break;
            case 293:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348375018L;
                break;
            case 294:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322212008970966L;
                break;
            case 296:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342159736558464450L;
                break;
            case 297:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36319136812645369L;
                break;
            case 299:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495477009337L;
                break;
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789599784725L;
                break;
            case 301:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789594279647L;
                break;
            case 302:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324909244438522L;
                break;
            case 303:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72342745506980933L;
                break;
            case 307:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323491905097985L;
                break;
            case 310:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72341336757443378L;
                break;
            case 312:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603323697L;
                break;
            case 313:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325978691230571L;
                break;
            case 314:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36320850500273038L;
                break;
            case 315:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325596439403155L;
                break;
            case 316:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727349161456L;
                break;
            case 317:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727348899310L;
                break;
            case 318:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727347523042L;
                break;
            case 319:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789582483105L;
                break;
            case 320:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321421730793045L;
                break;
            case 321:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36321421731120728L;
                break;
            case 322:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 2378182443300554112L;
                break;
            case 323:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789595393772L;
                break;
            case 325:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609323911830L;
                break;
            case 326:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609324108441L;
                break;
            case 327:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325609323977367L;
                break;
            case 328:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325282906659061L;
                break;
            case 330:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324758920910724L;
                break;
            case 332:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789600440089L;
                break;
            case 333:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602340644L;
                break;
            case 334:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602537255L;
                break;
            case 335:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602996012L;
                break;
            case 336:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603061549L;
                break;
            case 337:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602471718L;
                break;
            case 338:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602406181L;
                break;
            case 339:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603127086L;
                break;
            case 340:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789603192623L;
                break;
            case 341:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789604831043L;
                break;
            case 342:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789582941861L;
                break;
            case 343:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495482645479L;
                break;
            case 344:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495486708750L;
                break;
            case 345:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287928810519L;
                break;
            case 346:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36326287928876056L;
                break;
            case 347:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325888496786245L;
                break;
            case 348:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72340593729017432L;
                break;
            case 350:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343557255604246L;
                break;
            case 351:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getActingAccountMc();
                j = 72343557255669783L;
                break;
            case 352:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159207603L;
                break;
            case 353:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159273140L;
                break;
            case 354:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36325665159404213L;
                break;
            case 355:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602668328L;
                break;
            case 356:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789580189327L;
                break;
            case 357:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789582352031L;
                break;
            case 359:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789595918064L;
                break;
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789600505626L;
                break;
            case 361:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789600571163L;
                break;
            case 363:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 2342165504696077286L;
                break;
            case 364:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789602930475L;
                break;
            case 365:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789600243480L;
                break;
            case 367:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727341231521L;
                break;
            case 368:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727349226993L;
                break;
            case 369:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495474322341L;
                break;
            case 370:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322495473666977L;
                break;
            case 371:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323947171697660L;
                break;
            case 372:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36322259250858776L;
                break;
            case 373:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789600898844L;
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36316727343525301L;
                break;
            case 376:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36324887769405410L;
                break;
            case 377:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789580910231L;
                break;
            case 379:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36323951467582470L;
                break;
            case 380:
                userIdMc = mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.getUserIdMc();
                j = 36313789582614178L;
                break;
        }
        return ((MobileConfigUnsafeContext) userIdMc).AcD(mEMMobileConfigPlatformMessengerAndroidPluginPremailbox.GetMobileConfigOptions(z2), j);
    }

    private final C1DO GetMobileConfigOptions(boolean z) {
        C1DO c1do = z ? C1DO.A09 : C1DO.A0A;
        C24750yX.A0E(c1do);
        return c1do;
    }

    private final C4A5 getActingAccountMc() {
        return (C4A5) this.actingAccountMc$delegate.A00.get();
    }

    private final InterfaceC90164Io getUserIdMc() {
        return (InterfaceC90164Io) this.userIdMc$delegate.A00.get();
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformCopyString */
    public String mo80x98f4799b(int i, String str, boolean z) {
        InterfaceC88924Cq actingAccountMc;
        long j;
        switch (i) {
            case 971:
                actingAccountMc = getUserIdMc();
                j = 36887708874049279L;
                break;
            case 972:
                return "msgrMobile";
            case 973:
                actingAccountMc = getActingAccountMc();
                j = 72904647488045445L;
                break;
            case 974:
                actingAccountMc = getUserIdMc();
                j = 36885192022951506L;
                break;
            case 975:
                actingAccountMc = getUserIdMc();
                j = 36884968685241928L;
                break;
            case 976:
                actingAccountMc = getUserIdMc();
                j = 36884968685373001L;
                break;
            case 977:
                actingAccountMc = getUserIdMc();
                j = 36883688784922071L;
                break;
            case 978:
            case 979:
            default:
                return str;
            case 980:
                actingAccountMc = getUserIdMc();
                j = 36887008795494088L;
                break;
            case 981:
                actingAccountMc = getActingAccountMc();
                j = 72905759884706293L;
                break;
            case 982:
                actingAccountMc = getUserIdMc();
                j = 36888615113656104L;
                break;
            case 983:
                actingAccountMc = getActingAccountMc();
                j = 72904402674909551L;
                break;
            case 984:
                actingAccountMc = getUserIdMc();
                j = 36888928644499265L;
                break;
        }
        return ((MobileConfigUnsafeContext) actingAccountMc).BGU(GetMobileConfigOptions(z), j);
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetBoolean */
    public boolean mo81x10fa51a7(int i, boolean z, boolean z2) {
        InterfaceC88924Cq userIdMc;
        long j;
        switch (i) {
            case 2:
                userIdMc = getUserIdMc();
                j = 36322495483956213L;
                break;
            case 3:
                userIdMc = getUserIdMc();
                j = 36316727347195357L;
                break;
            case 4:
                userIdMc = getActingAccountMc();
                j = 72343862198151403L;
                break;
            case 5:
                userIdMc = getActingAccountMc();
                j = 72342406204760831L;
                break;
            case 6:
                userIdMc = getActingAccountMc();
                j = 72342406204826368L;
                break;
            case 8:
                userIdMc = getActingAccountMc();
                j = 72343059040183779L;
                break;
            case 9:
                userIdMc = getActingAccountMc();
                j = 72343565845538845L;
                break;
            case 10:
                userIdMc = getActingAccountMc();
                j = 72343565845604382L;
                break;
            case 11:
                userIdMc = getActingAccountMc();
                j = 72343565845669919L;
                break;
            case 12:
                userIdMc = getActingAccountMc();
                j = 72343565845473308L;
                break;
            case 13:
                userIdMc = getUserIdMc();
                j = 36326219209268213L;
                break;
            case 14:
                userIdMc = getActingAccountMc();
                j = 72343621679982676L;
                break;
            case 15:
                userIdMc = getUserIdMc();
                j = 36315739490035851L;
                break;
            case 16:
                userIdMc = getUserIdMc();
                j = 36324007301239909L;
                break;
            case 20:
                userIdMc = getActingAccountMc();
                j = 72342358959596232L;
                break;
            case 22:
                userIdMc = getUserIdMc();
                j = 36315121015006684L;
                break;
            case 24:
                userIdMc = getUserIdMc();
                j = 36324879180191708L;
                break;
            case 27:
                userIdMc = getUserIdMc();
                j = 2342156798801813183L;
                break;
            case 28:
                userIdMc = getUserIdMc();
                j = 36322551307258962L;
                break;
            case 31:
                userIdMc = getUserIdMc();
                j = 36322018733869578L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 65:
            case 97:
            case 103:
            case 112:
            case 113:
            case 114:
            case 118:
            case 119:
            case 163:
            case 169:
            case 184:
            case 185:
            case 191:
            case 207:
            case 211:
            case 222:
            case 226:
            case 237:
            case 239:
            case 240:
            case 241:
            case 305:
            case 306:
            case 331:
            case 349:
            case 366:
            case 378:
            case 391:
            case 400:
            case 406:
            case 425:
            case 428:
            case 433:
            case 465:
            case 466:
            case 477:
            case 540:
            case 569:
            case 607:
            case 608:
            case 645:
            case 646:
            case 661:
            case 688:
            case 690:
            case 694:
            case 708:
            case 709:
            case 737:
            case 744:
            case 752:
            case 784:
                return true;
            case 34:
                userIdMc = getUserIdMc();
                j = 36323066704121692L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                userIdMc = getUserIdMc();
                j = 36323066703990618L;
                break;
            case 36:
                userIdMc = getUserIdMc();
                j = 36323066703728470L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                userIdMc = getActingAccountMc();
                j = 72341242268228269L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                userIdMc = getActingAccountMc();
                j = 72341242268097196L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                userIdMc = getUserIdMc();
                j = 36322212006611644L;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                userIdMc = getUserIdMc();
                j = 36325398871628145L;
                break;
            case 44:
                userIdMc = getUserIdMc();
                j = 36325398871234923L;
                break;
            case 45:
                userIdMc = getUserIdMc();
                j = 36325398871431534L;
                break;
            case 46:
                userIdMc = getUserIdMc();
                j = 36326674475801796L;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                userIdMc = getUserIdMc();
                j = 36316448163048580L;
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                userIdMc = getUserIdMc();
                j = 36322018733607431L;
                break;
            case 51:
                userIdMc = getUserIdMc();
                j = 36322628620733641L;
                break;
            case 55:
                userIdMc = getUserIdMc();
                j = 36322018733738504L;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                userIdMc = getUserIdMc();
                j = 36322212006283961L;
                break;
            case 57:
                userIdMc = getUserIdMc();
                j = 2342159457374383217L;
                break;
            case 58:
                userIdMc = getUserIdMc();
                j = 36324879179798487L;
                break;
            case 59:
                userIdMc = getUserIdMc();
                j = 36324879180126171L;
                break;
            case 60:
            case 77:
            case 126:
            case 177:
            case 224:
            case 243:
            case 264:
            case 266:
            case 281:
            case 362:
            case 524:
            case 527:
            case 530:
            case 707:
            case 747:
            case 754:
                return false;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                userIdMc = getUserIdMc();
                j = 36320738831123210L;
                break;
            case 64:
                userIdMc = getUserIdMc();
                j = 36316727347064283L;
                break;
            case 66:
                userIdMc = getUserIdMc();
                j = 36316727345032644L;
                break;
            case 67:
                userIdMc = getUserIdMc();
                j = 36313789596442359L;
                break;
            case 68:
                userIdMc = getUserIdMc();
                j = 36316727348440555L;
                break;
            case 69:
                userIdMc = getUserIdMc();
                j = 36313789604044603L;
                break;
            case 70:
                userIdMc = getUserIdMc();
                j = 36326244979203081L;
                break;
            case 71:
                userIdMc = getUserIdMc();
                j = 36326244979268618L;
                break;
            case 72:
                userIdMc = getUserIdMc();
                j = 36324879180388317L;
                break;
            case 73:
                userIdMc = getUserIdMc();
                j = 36313789604634432L;
                break;
            case 74:
                userIdMc = getUserIdMc();
                j = 36316727348243944L;
                break;
            case 75:
                userIdMc = getUserIdMc();
                j = 36322495484414970L;
                break;
            case 79:
                userIdMc = getActingAccountMc();
                j = 72341637405285733L;
                break;
            case 80:
                userIdMc = getUserIdMc();
                j = 36313287068425204L;
                break;
            case 81:
                userIdMc = getUserIdMc();
                j = 2342158748715657455L;
                break;
            case 82:
                userIdMc = getUserIdMc();
                j = 2342158748716837117L;
                break;
            case 83:
                userIdMc = getUserIdMc();
                j = 2342158748716706043L;
                break;
            case 84:
                userIdMc = getUserIdMc();
                j = 36315739503077628L;
                break;
            case 85:
                userIdMc = getUserIdMc();
                j = 2342158748715722992L;
                break;
            case 86:
                userIdMc = getUserIdMc();
                j = 2342158748715788529L;
                break;
            case 87:
                userIdMc = getUserIdMc();
                j = 2342158748716050677L;
                break;
            case 88:
                userIdMc = getUserIdMc();
                j = 2342158748716116214L;
                break;
            case 89:
                userIdMc = getUserIdMc();
                j = 2342158748715133163L;
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                userIdMc = getUserIdMc();
                j = 2342158748715198700L;
                break;
            case 91:
                userIdMc = getUserIdMc();
                j = 36324664431105844L;
                break;
            case 92:
                userIdMc = getUserIdMc();
                j = 36326171964627938L;
                break;
            case 93:
                userIdMc = getUserIdMc();
                j = 36325106812737635L;
                break;
            case 94:
                userIdMc = getUserIdMc();
                j = 2342158748714019038L;
                break;
            case 95:
                userIdMc = getUserIdMc();
                j = 2342158748715919603L;
                break;
            case 96:
                userIdMc = getUserIdMc();
                j = 36315739502291188L;
                break;
            case 98:
                userIdMc = getActingAccountMc();
                j = 72341336757639988L;
                break;
            case 99:
                userIdMc = getUserIdMc();
                j = 36326124719987641L;
                break;
            case 100:
                userIdMc = getUserIdMc();
                j = 36313789602275107L;
                break;
            case 101:
                userIdMc = getUserIdMc();
                j = 36313789605027652L;
                break;
            case 102:
                userIdMc = getUserIdMc();
                j = 2342156798803975888L;
                break;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                userIdMc = getUserIdMc();
                j = 2342158748715002090L;
                break;
            case 105:
                userIdMc = getUserIdMc();
                j = 2342158748714739943L;
                break;
            case 106:
                userIdMc = getUserIdMc();
                j = 36324286473983451L;
                break;
            case 107:
                userIdMc = getUserIdMc();
                j = 2342158748713953501L;
                break;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                userIdMc = getUserIdMc();
                j = 2342158748714805480L;
                break;
            case 109:
                userIdMc = getUserIdMc();
                j = 36321121085179180L;
                break;
            case 110:
                userIdMc = getUserIdMc();
                j = 36313789583138470L;
                break;
            case 115:
                userIdMc = getUserIdMc();
                j = 36316847591468744L;
                break;
            case 116:
                userIdMc = getUserIdMc();
                j = 36320652932170366L;
                break;
            case 117:
                userIdMc = getUserIdMc();
                j = 36316847591534281L;
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                userIdMc = getUserIdMc();
                j = 36314721583768294L;
                break;
            case 121:
                userIdMc = getUserIdMc();
                j = 36321121085244717L;
                break;
            case 122:
                userIdMc = getUserIdMc();
                j = 36323393121046723L;
                break;
            case 123:
                userIdMc = getUserIdMc();
                j = 36323393120850113L;
                break;
            case 124:
                userIdMc = getUserIdMc();
                j = 36316727346539988L;
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                userIdMc = getActingAccountMc();
                j = 72343488535996390L;
                break;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                userIdMc = getUserIdMc();
                j = 36322212008708818L;
                break;
            case 129:
                userIdMc = getUserIdMc();
                j = 36313789604699969L;
                break;
            case 130:
                userIdMc = getUserIdMc();
                j = 36323526264836383L;
                break;
            case 131:
                userIdMc = getUserIdMc();
                j = 36323526264901920L;
                break;
            case 132:
                userIdMc = getUserIdMc();
                j = 36322212008053451L;
                break;
            case 135:
                userIdMc = getUserIdMc();
                j = 36313789600112407L;
                break;
            case 136:
                userIdMc = getUserIdMc();
                j = 36325978691165034L;
                break;
            case 137:
                userIdMc = getUserIdMc();
                j = 36322018732558851L;
                break;
            case 139:
                userIdMc = getUserIdMc();
                j = 36313287069080570L;
                break;
            case 140:
                userIdMc = getUserIdMc();
                j = 36313287068949496L;
                break;
            case 141:
                userIdMc = getUserIdMc();
                j = 36322018733410822L;
                break;
            case 142:
                userIdMc = getUserIdMc();
                j = 36313287069015033L;
                break;
            case 143:
                userIdMc = getUserIdMc();
                j = 36313287068883959L;
                break;
            case 144:
                userIdMc = getUserIdMc();
                j = 36322018732034562L;
                break;
            case 145:
                userIdMc = getUserIdMc();
                j = 2342159736555056547L;
                break;
            case 146:
                userIdMc = getUserIdMc();
                j = 2342159736554991010L;
                break;
            case 147:
                userIdMc = getUserIdMc();
                j = 36313789599522577L;
                break;
            case 148:
                userIdMc = getUserIdMc();
                j = 36313789598080771L;
                break;
            case 149:
                userIdMc = getUserIdMc();
                j = 36322495478975430L;
                break;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                userIdMc = getUserIdMc();
                j = 36322212007135937L;
                break;
            case 153:
                userIdMc = getUserIdMc();
                j = 36313789594672867L;
                break;
            case 154:
                userIdMc = getUserIdMc();
                j = 36322495483169773L;
                break;
            case 155:
                userIdMc = getUserIdMc();
                j = 36325390280776021L;
                break;
            case 156:
                userIdMc = getUserIdMc();
                j = 36322212007922377L;
                break;
            case 157:
                userIdMc = getUserIdMc();
                j = 36322212007987914L;
                break;
            case 158:
                userIdMc = getUserIdMc();
                j = 36313789603389234L;
                break;
            case 159:
                userIdMc = getUserIdMc();
                j = 36322212007856840L;
                break;
            case 160:
                userIdMc = getUserIdMc();
                j = 36322495485594631L;
                break;
            case 161:
                userIdMc = getUserIdMc();
                j = 36322212007332547L;
                break;
            case 162:
                userIdMc = getUserIdMc();
                j = 36322212007201474L;
                break;
            case 166:
                userIdMc = getUserIdMc();
                j = 36313789606797135L;
                break;
            case 167:
                userIdMc = getUserIdMc();
                j = 36322212006415034L;
                break;
            case 168:
                userIdMc = getUserIdMc();
                j = 2342159736558267840L;
                break;
            case 170:
                userIdMc = getUserIdMc();
                j = 36316448161868921L;
                break;
            case 171:
                userIdMc = getUserIdMc();
                j = 2342169254192765959L;
                break;
            case 172:
                userIdMc = getUserIdMc();
                j = 36313789597359868L;
                break;
            case 173:
                userIdMc = getUserIdMc();
                j = 36313789581827740L;
                break;
            case 174:
                userIdMc = getUserIdMc();
                j = 36313789597753087L;
                break;
            case 175:
                userIdMc = getUserIdMc();
                j = 36313789598998284L;
                break;
            case 176:
                userIdMc = getUserIdMc();
                j = 36324879180847071L;
                break;
            case 178:
                userIdMc = getUserIdMc();
                j = 36321013708964919L;
                break;
            case 179:
                userIdMc = getActingAccountMc();
                j = 72342582298026900L;
                break;
            case 180:
                userIdMc = getUserIdMc();
                j = 36326498382404742L;
                break;
            case 181:
                userIdMc = getUserIdMc();
                j = 36316538353233092L;
                break;
            case 182:
                userIdMc = getUserIdMc();
                j = 36316538353364165L;
                break;
            case 183:
                userIdMc = getActingAccountMc();
                j = 72341577275546884L;
                break;
            case 186:
                userIdMc = getUserIdMc();
                j = 36325282906593524L;
                break;
            case 187:
                userIdMc = getUserIdMc();
                j = 36325282906724598L;
                break;
            case 188:
                userIdMc = getUserIdMc();
                j = 36316229117160398L;
                break;
            case 189:
                userIdMc = getUserIdMc();
                j = 2342159238329609156L;
                break;
            case 190:
                userIdMc = getUserIdMc();
                j = 2342159238329674693L;
                break;
            case 192:
                userIdMc = getUserIdMc();
                j = 2342156798802992842L;
                break;
            case 193:
                userIdMc = getUserIdMc();
                j = 36315739490297997L;
                break;
            default:
                return A02(this, i, z, z2);
        }
        return ((MobileConfigUnsafeContext) userIdMc).AcD(GetMobileConfigOptions(z2), j);
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetDouble */
    public double mo82xfbb66a72(int i, double d, boolean z) {
        InterfaceC88924Cq userIdMc;
        long j;
        switch (i) {
            case 797:
                userIdMc = getUserIdMc();
                j = 37166920414134988L;
                break;
            case 798:
                userIdMc = getUserIdMc();
                j = 37168483772007165L;
                break;
            case 799:
            case 811:
            default:
                return d;
            case 800:
                userIdMc = getActingAccountMc();
                j = 73187187617300784L;
                break;
            case 801:
                userIdMc = getActingAccountMc();
                j = 73187187617431858L;
                break;
            case 802:
                userIdMc = getActingAccountMc();
                j = 73187187617366321L;
                break;
            case 803:
                userIdMc = getUserIdMc();
                j = 37168548196057854L;
                break;
            case 804:
                userIdMc = getUserIdMc();
                j = 37163561742959183L;
                break;
            case 805:
                userIdMc = getUserIdMc();
                j = 37163561742893646L;
                break;
            case 806:
                userIdMc = getActingAccountMc();
                j = 73187234861547830L;
                break;
            case 807:
                return 305.0d;
            case 808:
                return 2.5d;
            case 809:
                userIdMc = getActingAccountMc();
                j = 73187277811089719L;
                break;
            case 810:
                userIdMc = getUserIdMc();
                j = 37170090089710381L;
                break;
            case 812:
                userIdMc = getUserIdMc();
                j = 37165236777517714L;
                break;
            case 813:
                userIdMc = getUserIdMc();
                j = 37165236777583251L;
                break;
        }
        return ((MobileConfigUnsafeContext) userIdMc).AkV(GetMobileConfigOptions(z), j);
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt32 */
    public int mo83x844397cd(int i, int i2, boolean z) {
        int i3;
        switch (i) {
            case 814:
                long jAxU = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603970462489626L);
                i3 = (int) jAxU;
                if (jAxU != i3) {
                    return AbstractC1519478z.A00(jAxU);
                }
                return i3;
            case 815:
                long jAxU2 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264579308233L);
                i3 = (int) jAxU2;
                if (jAxU2 != i3) {
                    return AbstractC1519478z.A00(jAxU2);
                }
                return i3;
            case 816:
                long jAxU3 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602127909329020L);
                i3 = (int) jAxU3;
                if (jAxU3 != i3) {
                    return AbstractC1519478z.A00(jAxU3);
                }
                return i3;
            case 817:
                return 500;
            case 818:
                long jAxU4 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602127909132410L);
                i3 = (int) jAxU4;
                if (jAxU4 != i3) {
                    return AbstractC1519478z.A00(jAxU4);
                }
                return i3;
            case 819:
                long jAxU5 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602127908935801L);
                i3 = (int) jAxU5;
                if (jAxU5 != i3) {
                    return AbstractC1519478z.A00(jAxU5);
                }
                return i3;
            case 820:
                long jAxU6 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602127909263483L);
                i3 = (int) jAxU6;
                if (jAxU6 != i3) {
                    return AbstractC1519478z.A00(jAxU6);
                }
                return i3;
            case 821:
                long jAxU7 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36596175085112332L);
                i3 = (int) jAxU7;
                if (jAxU7 != i3) {
                    return AbstractC1519478z.A00(jAxU7);
                }
                return i3;
            case 822:
            case 824:
            case 825:
            case 826:
            case 827:
            case 828:
            case 848:
            case 850:
            case 852:
            case 859:
            case 861:
            case 863:
            case 865:
            case 868:
            case 870:
            case 875:
            case 878:
            case 879:
            case 886:
            case 891:
            case 896:
            case 946:
            case 947:
            case 948:
            default:
                return i2;
            case 823:
                long jAxU8 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36592331093246736L);
                i3 = (int) jAxU8;
                if (jAxU8 != i3) {
                    return AbstractC1519478z.A00(jAxU8);
                }
                return i3;
            case 829:
                long jAxU9 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36605533818920646L);
                i3 = (int) jAxU9;
                if (jAxU9 != i3) {
                    return AbstractC1519478z.A00(jAxU9);
                }
                return i3;
            case 830:
                long jAxU10 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264573868734L);
                i3 = (int) jAxU10;
                if (jAxU10 != i3) {
                    return AbstractC1519478z.A00(jAxU10);
                }
                return i3;
            case 831:
                long jAxU11 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603686984817625L);
                i3 = (int) jAxU11;
                if (jAxU11 != i3) {
                    return AbstractC1519478z.A00(jAxU11);
                }
                return i3;
            case 832:
                long jAxU12 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279688076411L);
                i3 = (int) jAxU12;
                if (jAxU12 != i3) {
                    return AbstractC1519478z.A00(jAxU12);
                }
                return i3;
            case 833:
                long jAxU13 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279688141948L);
                i3 = (int) jAxU13;
                if (jAxU13 != i3) {
                    return AbstractC1519478z.A00(jAxU13);
                }
                return i3;
            case 834:
                long jAxU14 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687945337L);
                i3 = (int) jAxU14;
                if (jAxU14 != i3) {
                    return AbstractC1519478z.A00(jAxU14);
                }
                return i3;
            case 835:
                long jAxU15 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279688010874L);
                i3 = (int) jAxU15;
                if (jAxU15 != i3) {
                    return AbstractC1519478z.A00(jAxU15);
                }
                return i3;
            case 836:
                long jAxU16 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687552116L);
                i3 = (int) jAxU16;
                if (jAxU16 != i3) {
                    return AbstractC1519478z.A00(jAxU16);
                }
                return i3;
            case 837:
                long jAxU17 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687486579L);
                i3 = (int) jAxU17;
                if (jAxU17 != i3) {
                    return AbstractC1519478z.A00(jAxU17);
                }
                return i3;
            case 838:
                long jAxU18 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687421042L);
                i3 = (int) jAxU18;
                if (jAxU18 != i3) {
                    return AbstractC1519478z.A00(jAxU18);
                }
                return i3;
            case 839:
                long jAxU19 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687289968L);
                i3 = (int) jAxU19;
                if (jAxU19 != i3) {
                    return AbstractC1519478z.A00(jAxU19);
                }
                return i3;
            case 840:
                long jAxU20 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687814264L);
                i3 = (int) jAxU20;
                if (jAxU20 != i3) {
                    return AbstractC1519478z.A00(jAxU20);
                }
                return i3;
            case 841:
                long jAxU21 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687617653L);
                i3 = (int) jAxU21;
                if (jAxU21 != i3) {
                    return AbstractC1519478z.A00(jAxU21);
                }
                return i3;
            case 842:
                long jAxU22 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687683190L);
                i3 = (int) jAxU22;
                if (jAxU22 != i3) {
                    return AbstractC1519478z.A00(jAxU22);
                }
                return i3;
            case 843:
                long jAxU23 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687355505L);
                i3 = (int) jAxU23;
                if (jAxU23 != i3) {
                    return AbstractC1519478z.A00(jAxU23);
                }
                return i3;
            case 844:
                long jAxU24 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687748727L);
                i3 = (int) jAxU24;
                if (jAxU24 != i3) {
                    return AbstractC1519478z.A00(jAxU24);
                }
                return i3;
            case 845:
                long jAxU25 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602596061419867L);
                i3 = (int) jAxU25;
                if (jAxU25 != i3) {
                    return AbstractC1519478z.A00(jAxU25);
                }
                return i3;
            case 846:
                long jAxU26 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602596061354330L);
                i3 = (int) jAxU26;
                if (jAxU26 != i3) {
                    return AbstractC1519478z.A00(jAxU26);
                }
                return i3;
            case 847:
                return 2;
            case 849:
                long jAxU27 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708798827L);
                i3 = (int) jAxU27;
                if (jAxU27 != i3) {
                    return AbstractC1519478z.A00(jAxU27);
                }
                return i3;
            case 851:
                long jAxU28 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708929901L);
                i3 = (int) jAxU28;
                if (jAxU28 != i3) {
                    return AbstractC1519478z.A00(jAxU28);
                }
                return i3;
            case 853:
                long jAxU29 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708864364L);
                i3 = (int) jAxU29;
                if (jAxU29 != i3) {
                    return AbstractC1519478z.A00(jAxU29);
                }
                return i3;
            case 854:
                long jAxU30 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264572295867L);
                i3 = (int) jAxU30;
                if (jAxU30 != i3) {
                    return AbstractC1519478z.A00(jAxU30);
                }
                return i3;
            case 855:
                long jAxU31 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602763567569306L);
                i3 = (int) jAxU31;
                if (jAxU31 != i3) {
                    return AbstractC1519478z.A00(jAxU31);
                }
                return i3;
            case 856:
                long jAxU32 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708208997L);
                i3 = (int) jAxU32;
                if (jAxU32 != i3) {
                    return AbstractC1519478z.A00(jAxU32);
                }
                return i3;
            case 857:
                long jAxU33 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606873847472129L);
                i3 = (int) jAxU33;
                if (jAxU33 != i3) {
                    return AbstractC1519478z.A00(jAxU33);
                }
                return i3;
            case 858:
                long jAxU34 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606873847603203L);
                i3 = (int) jAxU34;
                if (jAxU34 != i3) {
                    return AbstractC1519478z.A00(jAxU34);
                }
                return i3;
            case 860:
                long jAxU35 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603686983965654L);
                i3 = (int) jAxU35;
                if (jAxU35 != i3) {
                    return AbstractC1519478z.A00(jAxU35);
                }
                return i3;
            case 862:
                long jAxU36 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606354157215668L);
                i3 = (int) jAxU36;
                if (jAxU36 != i3) {
                    return AbstractC1519478z.A00(jAxU36);
                }
                return i3;
            case 864:
                long jAxU37 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606221012574093L);
                i3 = (int) jAxU37;
                if (jAxU37 != i3) {
                    return AbstractC1519478z.A00(jAxU37);
                }
                return i3;
            case 866:
                long jAxU38 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602213807888534L);
                i3 = (int) jAxU38;
                if (jAxU38 != i3) {
                    return AbstractC1519478z.A00(jAxU38);
                }
                return i3;
            case 867:
                long jAxU39 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264554994342L);
                i3 = (int) jAxU39;
                if (jAxU39 != i3) {
                    return AbstractC1519478z.A00(jAxU39);
                }
                return i3;
            case 869:
                long jAxU40 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264561416878L);
                i3 = (int) jAxU40;
                if (jAxU40 != i3) {
                    return AbstractC1519478z.A00(jAxU40);
                }
                return i3;
            case 871:
                long jAxU41 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606354156363698L);
                i3 = (int) jAxU41;
                if (jAxU41 != i3) {
                    return AbstractC1519478z.A00(jAxU41);
                }
                return i3;
            case 872:
                long jAxU42 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36605516637675198L);
                i3 = (int) jAxU42;
                if (jAxU42 != i3) {
                    return AbstractC1519478z.A00(jAxU42);
                }
                return i3;
            case 873:
                long jAxU43 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36605516637937343L);
                i3 = (int) jAxU43;
                if (jAxU43 != i3) {
                    return AbstractC1519478z.A00(jAxU43);
                }
                return i3;
            case 874:
                return 100;
            case 876:
                long jAxU44 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606023445323627L);
                i3 = (int) jAxU44;
                if (jAxU44 != i3) {
                    return AbstractC1519478z.A00(jAxU44);
                }
                return i3;
            case 877:
                long jAxU45 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264571837114L);
                i3 = (int) jAxU45;
                if (jAxU45 != i3) {
                    return AbstractC1519478z.A00(jAxU45);
                }
                return i3;
            case 880:
                long jAxU46 = ((MobileConfigUnsafeContext) getActingAccountMc()).AxU(GetMobileConfigOptions(z), 72623632072902071L);
                i3 = (int) jAxU46;
                if (jAxU46 != i3) {
                    return AbstractC1519478z.A00(jAxU46);
                }
                return i3;
            case 881:
                long jAxU47 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36597820056670335L);
                i3 = (int) jAxU47;
                if (jAxU47 != i3) {
                    return AbstractC1519478z.A00(jAxU47);
                }
                return i3;
            case 882:
                long jAxU48 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264555977386L);
                i3 = (int) jAxU48;
                if (jAxU48 != i3) {
                    return AbstractC1519478z.A00(jAxU48);
                }
                return i3;
            case 883:
                long jAxU49 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264555387561L);
                i3 = (int) jAxU49;
                if (jAxU49 != i3) {
                    return AbstractC1519478z.A00(jAxU49);
                }
                return i3;
            case 884:
                long jAxU50 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264555322024L);
                i3 = (int) jAxU50;
                if (jAxU50 != i3) {
                    return AbstractC1519478z.A00(jAxU50);
                }
                return i3;
            case 885:
                long jAxU51 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264570854073L);
                i3 = (int) jAxU51;
                if (jAxU51 != i3) {
                    return AbstractC1519478z.A00(jAxU51);
                }
                return i3;
            case 887:
                long jAxU52 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264582519499L);
                i3 = (int) jAxU52;
                if (jAxU52 != i3) {
                    return AbstractC1519478z.A00(jAxU52);
                }
                return i3;
            case 888:
                long jAxU53 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493710240634L);
                i3 = (int) jAxU53;
                if (jAxU53 != i3) {
                    return AbstractC1519478z.A00(jAxU53);
                }
                return i3;
            case 889:
                long jAxU54 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493710371707L);
                i3 = (int) jAxU54;
                if (jAxU54 != i3) {
                    return AbstractC1519478z.A00(jAxU54);
                }
                return i3;
            case 890:
                long jAxU55 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36605602537676503L);
                i3 = (int) jAxU55;
                if (jAxU55 != i3) {
                    return AbstractC1519478z.A00(jAxU55);
                }
                return i3;
            case 892:
                long jAxU56 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36608188107268507L);
                i3 = (int) jAxU56;
                if (jAxU56 != i3) {
                    return AbstractC1519478z.A00(jAxU56);
                }
                return i3;
            case 893:
                long jAxU57 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36608188107202970L);
                i3 = (int) jAxU57;
                if (jAxU57 != i3) {
                    return AbstractC1519478z.A00(jAxU57);
                }
                return i3;
            case 894:
                long jAxU58 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264577407683L);
                i3 = (int) jAxU58;
                if (jAxU58 != i3) {
                    return AbstractC1519478z.A00(jAxU58);
                }
                return i3;
            case 895:
                long jAxU59 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264578063047L);
                i3 = (int) jAxU59;
                if (jAxU59 != i3) {
                    return AbstractC1519478z.A00(jAxU59);
                }
                return i3;
            case 897:
                long jAxU60 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604842328268181L);
                i3 = (int) jAxU60;
                if (jAxU60 != i3) {
                    return AbstractC1519478z.A00(jAxU60);
                }
                return i3;
            case 898:
                long jAxU61 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202310529396L);
                i3 = (int) jAxU61;
                if (jAxU61 != i3) {
                    return AbstractC1519478z.A00(jAxU61);
                }
                return i3;
            case 899:
                long jAxU62 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603970459540504L);
                i3 = (int) jAxU62;
                if (jAxU62 != i3) {
                    return AbstractC1519478z.A00(jAxU62);
                }
                return i3;
            case 900:
                long jAxU63 = ((MobileConfigUnsafeContext) getActingAccountMc()).AxU(GetMobileConfigOptions(z), 72624684339955393L);
                i3 = (int) jAxU63;
                if (jAxU63 != i3) {
                    return AbstractC1519478z.A00(jAxU63);
                }
                return i3;
            case 901:
                long jAxU64 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36596595991842250L);
                i3 = (int) jAxU64;
                if (jAxU64 != i3) {
                    return AbstractC1519478z.A00(jAxU64);
                }
                return i3;
            case 902:
                long jAxU65 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264570395319L);
                i3 = (int) jAxU65;
                if (jAxU65 != i3) {
                    return AbstractC1519478z.A00(jAxU65);
                }
                return i3;
            case 903:
                long jAxU66 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202318131613L);
                i3 = (int) jAxU66;
                if (jAxU66 != i3) {
                    return AbstractC1519478z.A00(jAxU66);
                }
                return i3;
            case 904:
                long jAxU67 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202318197150L);
                i3 = (int) jAxU67;
                if (jAxU67 != i3) {
                    return AbstractC1519478z.A00(jAxU67);
                }
                return i3;
            case 905:
                long jAxU68 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202318459295L);
                i3 = (int) jAxU68;
                if (jAxU68 != i3) {
                    return AbstractC1519478z.A00(jAxU68);
                }
                return i3;
            case 906:
                long jAxU69 = ((MobileConfigUnsafeContext) getActingAccountMc()).AxU(GetMobileConfigOptions(z), 72623670727542212L);
                i3 = (int) jAxU69;
                if (jAxU69 != i3) {
                    return AbstractC1519478z.A00(jAxU69);
                }
                return i3;
            case 907:
                long jAxU70 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140138197079L);
                i3 = (int) jAxU70;
                if (jAxU70 != i3) {
                    return AbstractC1519478z.A00(jAxU70);
                }
                return i3;
            case 908:
                long jAxU71 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140138131542L);
                i3 = (int) jAxU71;
                if (jAxU71 != i3) {
                    return AbstractC1519478z.A00(jAxU71);
                }
                return i3;
            case 909:
                long jAxU72 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135641164L);
                i3 = (int) jAxU72;
                if (jAxU72 != i3) {
                    return AbstractC1519478z.A00(jAxU72);
                }
                return i3;
            case 910:
                long jAxU73 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135706701L);
                i3 = (int) jAxU73;
                if (jAxU73 != i3) {
                    return AbstractC1519478z.A00(jAxU73);
                }
                return i3;
            case 911:
                long jAxU74 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140136558673L);
                i3 = (int) jAxU74;
                if (jAxU74 != i3) {
                    return AbstractC1519478z.A00(jAxU74);
                }
                return i3;
            case 912:
                long jAxU75 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135575627L);
                i3 = (int) jAxU75;
                if (jAxU75 != i3) {
                    return AbstractC1519478z.A00(jAxU75);
                }
                return i3;
            case 913:
                long jAxU76 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135510090L);
                i3 = (int) jAxU76;
                if (jAxU76 != i3) {
                    return AbstractC1519478z.A00(jAxU76);
                }
                return i3;
            case 914:
                long jAxU77 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202325275047L);
                i3 = (int) jAxU77;
                if (jAxU77 != i3) {
                    return AbstractC1519478z.A00(jAxU77);
                }
                return i3;
            case 915:
                long jAxU78 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604279687027823L);
                i3 = (int) jAxU78;
                if (jAxU78 != i3) {
                    return AbstractC1519478z.A00(jAxU78);
                }
                return i3;
            case 916:
                long jAxU79 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604382766570659L);
                i3 = (int) jAxU79;
                if (jAxU79 != i3) {
                    return AbstractC1519478z.A00(jAxU79);
                }
                return i3;
            case 917:
                long jAxU80 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36604382766308514L);
                i3 = (int) jAxU80;
                if (jAxU80 != i3) {
                    return AbstractC1519478z.A00(jAxU80);
                }
                return i3;
            case 918:
                return 7;
            case 919:
                long jAxU81 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264580946634L);
                i3 = (int) jAxU81;
                if (jAxU81 != i3) {
                    return AbstractC1519478z.A00(jAxU81);
                }
                return i3;
            case 920:
                long jAxU82 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264577080002L);
                i3 = (int) jAxU82;
                if (jAxU82 != i3) {
                    return AbstractC1519478z.A00(jAxU82);
                }
                return i3;
            case 921:
                long jAxU83 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264582716109L);
                i3 = (int) jAxU83;
                if (jAxU83 != i3) {
                    return AbstractC1519478z.A00(jAxU83);
                }
                return i3;
            case 922:
                return 65;
            case 923:
                return 15;
            case 924:
                long jAxU84 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135313481L);
                i3 = (int) jAxU84;
                if (jAxU84 != i3) {
                    return AbstractC1519478z.A00(jAxU84);
                }
                return i3;
            case 925:
                long jAxU85 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140136362063L);
                i3 = (int) jAxU85;
                if (jAxU85 != i3) {
                    return AbstractC1519478z.A00(jAxU85);
                }
                return i3;
            case 926:
                long jAxU86 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607140135247944L);
                i3 = (int) jAxU86;
                if (jAxU86 != i3) {
                    return AbstractC1519478z.A00(jAxU86);
                }
                return i3;
            case 927:
                long jAxU87 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264570657464L);
                i3 = (int) jAxU87;
                if (jAxU87 != i3) {
                    return AbstractC1519478z.A00(jAxU87);
                }
                return i3;
            case 928:
                long jAxU88 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708012386L);
                i3 = (int) jAxU88;
                if (jAxU88 != i3) {
                    return AbstractC1519478z.A00(jAxU88);
                }
                return i3;
            case 929:
                long jAxU89 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36607762905833767L);
                i3 = (int) jAxU89;
                if (jAxU89 != i3) {
                    return AbstractC1519478z.A00(jAxU89);
                }
                return i3;
            case 930:
                long jAxU90 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264577014465L);
                i3 = (int) jAxU90;
                if (jAxU90 != i3) {
                    return AbstractC1519478z.A00(jAxU90);
                }
                return i3;
            case 931:
                long jAxU91 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264582781646L);
                i3 = (int) jAxU91;
                if (jAxU91 != i3) {
                    return AbstractC1519478z.A00(jAxU91);
                }
                return i3;
            case 932:
                long jAxU92 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36605435033165473L);
                i3 = (int) jAxU92;
                if (jAxU92 != i3) {
                    return AbstractC1519478z.A00(jAxU92);
                }
                return i3;
            case 933:
                long jAxU93 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264577800900L);
                i3 = (int) jAxU93;
                if (jAxU93 != i3) {
                    return AbstractC1519478z.A00(jAxU93);
                }
                return i3;
            case 934:
                long jAxU94 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603686984358872L);
                i3 = (int) jAxU94;
                if (jAxU94 != i3) {
                    return AbstractC1519478z.A00(jAxU94);
                }
                return i3;
            case 935:
                long jAxU95 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264578718408L);
                i3 = (int) jAxU95;
                if (jAxU95 != i3) {
                    return AbstractC1519478z.A00(jAxU95);
                }
                return i3;
            case 936:
                long jAxU96 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264582650572L);
                i3 = (int) jAxU96;
                if (jAxU96 != i3) {
                    return AbstractC1519478z.A00(jAxU96);
                }
                return i3;
            case 937:
                long jAxU97 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603686982327253L);
                i3 = (int) jAxU97;
                if (jAxU97 != i3) {
                    return AbstractC1519478z.A00(jAxU97);
                }
                return i3;
            case 938:
                long jAxU98 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603686984227799L);
                i3 = (int) jAxU98;
                if (jAxU98 != i3) {
                    return AbstractC1519478z.A00(jAxU98);
                }
                return i3;
            case 939:
                long jAxU99 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202317279642L);
                i3 = (int) jAxU99;
                if (jAxU99 != i3) {
                    return AbstractC1519478z.A00(jAxU99);
                }
                return i3;
            case 940:
                long jAxU100 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202316558744L);
                i3 = (int) jAxU100;
                if (jAxU100 != i3) {
                    return AbstractC1519478z.A00(jAxU100);
                }
                return i3;
            case 941:
                long jAxU101 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606354157281205L);
                i3 = (int) jAxU101;
                if (jAxU101 != i3) {
                    return AbstractC1519478z.A00(jAxU101);
                }
                return i3;
            case 942:
                long jAxU102 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606354157346742L);
                i3 = (int) jAxU102;
                if (jAxU102 != i3) {
                    return AbstractC1519478z.A00(jAxU102);
                }
                return i3;
            case 943:
                long jAxU103 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708143460L);
                i3 = (int) jAxU103;
                if (jAxU103 != i3) {
                    return AbstractC1519478z.A00(jAxU103);
                }
                return i3;
            case 944:
                long jAxU104 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603970450693135L);
                i3 = (int) jAxU104;
                if (jAxU104 != i3) {
                    return AbstractC1519478z.A00(jAxU104);
                }
                return i3;
            case 945:
                long jAxU105 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264573475517L);
                i3 = (int) jAxU105;
                if (jAxU105 != i3) {
                    return AbstractC1519478z.A00(jAxU105);
                }
                return i3;
            case 949:
                long jAxU106 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708274534L);
                i3 = (int) jAxU106;
                if (jAxU106 != i3) {
                    return AbstractC1519478z.A00(jAxU106);
                }
                return i3;
            case 950:
                long jAxU107 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708405608L);
                i3 = (int) jAxU107;
                if (jAxU107 != i3) {
                    return AbstractC1519478z.A00(jAxU107);
                }
                return i3;
            case 951:
                long jAxU108 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36603493708340071L);
                i3 = (int) jAxU108;
                if (jAxU108 != i3) {
                    return AbstractC1519478z.A00(jAxU108);
                }
                return i3;
            case 952:
                long jAxU109 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36602763565865369L);
                i3 = (int) jAxU109;
                if (jAxU109 != i3) {
                    return AbstractC1519478z.A00(jAxU109);
                }
                return i3;
            case 953:
                long jAxU110 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36606354157477815L);
                i3 = (int) jAxU110;
                if (jAxU110 != i3) {
                    return AbstractC1519478z.A00(jAxU110);
                }
                return i3;
            case 954:
                long jAxU111 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202324816294L);
                i3 = (int) jAxU111;
                if (jAxU111 != i3) {
                    return AbstractC1519478z.A00(jAxU111);
                }
                return i3;
            case 955:
                long jAxU112 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264577866437L);
                i3 = (int) jAxU112;
                if (jAxU112 != i3) {
                    return AbstractC1519478z.A00(jAxU112);
                }
                return i3;
            case 956:
                long jAxU113 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264562727601L);
                i3 = (int) jAxU113;
                if (jAxU113 != i3) {
                    return AbstractC1519478z.A00(jAxU113);
                }
                return i3;
            case 957:
                long jAxU114 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36595264572361404L);
                i3 = (int) jAxU114;
                if (jAxU114 != i3) {
                    return AbstractC1519478z.A00(jAxU114);
                }
                return i3;
            case 958:
                long jAxU115 = ((MobileConfigUnsafeContext) getUserIdMc()).AxU(GetMobileConfigOptions(z), 36598202317083033L);
                i3 = (int) jAxU115;
                if (jAxU115 != i3) {
                    return AbstractC1519478z.A00(jAxU115);
                }
                return i3;
        }
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidImpl_MEMMobileConfigPlatformGetInt64 */
    public long mo84x8443982c(int i, long j, boolean z) {
        InterfaceC88924Cq userIdMc;
        long j2;
        switch (i) {
            case AppLinksTransportProvider.DATAX_OUTGOING_MTU /* 960 */:
                userIdMc = getUserIdMc();
                j2 = 36597704094191694L;
                break;
            case 961:
                userIdMc = getUserIdMc();
                j2 = 36595264575310528L;
                break;
            case 962:
                userIdMc = getUserIdMc();
                j2 = 36606023445389164L;
                break;
            case 963:
            case 965:
            default:
                return j;
            case 964:
                userIdMc = getUserIdMc();
                j2 = 36595264555059879L;
                break;
            case 966:
                userIdMc = getUserIdMc();
                j2 = 36607698481062168L;
                break;
            case 967:
                userIdMc = getActingAccountMc();
                j2 = 72624327858062938L;
                break;
            case 968:
                userIdMc = getUserIdMc();
                j2 = 36607140136034382L;
                break;
            case 969:
                userIdMc = getUserIdMc();
                j2 = 36598202317410715L;
                break;
            case 970:
                userIdMc = getUserIdMc();
                j2 = 36598202322194850L;
                break;
        }
        return ((MobileConfigUnsafeContext) userIdMc).AxU(GetMobileConfigOptions(z), j2);
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.mobileconfig.Premailbox
    /* renamed from: MEMMobileConfigPlatformMessengerAndroidPluginPremailboxExtensionsDestroy */
    public void mo85x6a698dda() {
    }
}
