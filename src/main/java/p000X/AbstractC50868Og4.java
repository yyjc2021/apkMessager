package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.media.AudioManager;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.SpectrumImageResizer;
import com.facebook.bitmaps.SpectrumImageResizerImpl;
import com.facebook.blescan.BleScanOperation;
import com.facebook.bloks.messenger.internal.BloksScreenIntentHandler;
import com.facebook.bloks.messenger.internal.screenqueries.MsgBloksScreenQueryDeeplink;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.appchoreographer.USLTaskInstrumentation;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.dextricksdi.MlockModule;
import com.facebook.common.lsplugins.accountchangecachecleaner.AccountChangeCacheCleaner;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.images.encoder.AndroidSystemEncoder;
import com.facebook.images.encoder.EncoderShim;
import com.facebook.images.encoder.SpectrumJpegEncoder;
import com.facebook.inject.FbInjector;
import com.facebook.libyuv.YUVColorConverter;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountrecovery.deeplink.PushToSessionDeepLink;
import com.facebook.messaging.accountswitch.SwitchAccountIntentHandler;
import com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerDeeplinkHandler;
import com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob;
import com.facebook.messaging.aibot.aiplugins.search.intent.AISearchSourceBottomSheetIntentHandler;
import com.facebook.messaging.aibot.customization.deeplink.AiTextCustomizationIntentHandler;
import com.facebook.messaging.aibot.memory.deeplink.ManageAiMemoryDeeplinkHandler;
import com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler;
import com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler;
import com.facebook.messaging.avatar.deeplink.AvatarEditorDeeplinkHandler;
import com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler;
import com.facebook.messaging.business.ads.orderhistory.intents.InboxOrderHistoryDeeplinkIntentHandler;
import com.facebook.messaging.business.bizrtc.deeplink.PageSettingsNotificationHandler;
import com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler;
import com.facebook.messaging.business.upsell.BizAppInboxUpsellIntentHandler;
import com.facebook.messaging.chatheads.channel.ChatHeadsChannelSettingsIntentHandler;
import com.facebook.messaging.communitymessaging.ccdeprecation.intent.MessengerCommunitiesCCDeprecationNUXDeeplinkIntentHandler;
import com.facebook.messaging.communitymessaging.mccoreevents.intent.MessengerCommunityCoreEventCreationIntentHandler;
import com.facebook.messaging.contacts.settings.mesettings.intent.UploadContactsSettingsIntentHandler;
import com.facebook.messaging.dogfooding.p042ui.intent.DogfoodingAssistantBottomSheetIntentHandler;
import com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler;
import com.facebook.messaging.followup.sessiontracker.InboxFollowupAppStateTrackerAppJob;
import com.facebook.messaging.fxcal.settings.FxCalSettingsIntentHandler;
import com.facebook.messaging.fxcal.transferyourinformation.TYIRedirectUrlHandler;
import com.facebook.messaging.groups.tab.GroupsTabIntentHandler;
import com.facebook.messaging.history.intent.ChatHistoryDeletionIntentHandler;
import com.facebook.messaging.history.nux.handler.ChatHistoryDeletionNuxDeeplinkHandler;
import com.facebook.messaging.horizonaccountlinkdeeplink.HorizonAccountLinkDeepLinkHandler;
import com.facebook.messaging.inbox2.activenow.tab.ActiveNowTabIntentHandler;
import com.facebook.messaging.leadgen.intents.markaslead.LeadIntentDetectionIntentHandler;
import com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler;
import com.facebook.messaging.magicmessenger.deeplinks.MetaAiTaskResponseIntentHandler;
import com.facebook.messaging.marketingmessages.intent.MarketingMessagePushReminderDeepLinkHandler;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler;
import com.facebook.messaging.msys.notificationengine.jobs.NotificationEngineOpenPathPushNotificationCleaner;
import com.facebook.messaging.msys.thread.perftest.burner.BurnerIntentHandler;
import com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler;
import com.facebook.messaging.nativepagereply.notification.notificationtoaccountswitch.handler.SilentAccountSwitchIntentHandler;
import com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink.BiiMAutoReplyIntentHandler;
import com.facebook.messaging.nativepagereply.privatereply.intent.PrivateReplyTabIntentHandler;
import com.facebook.messaging.nativepagereply.toolstab.intent.BusinessToolsTabIntentHandler;
import com.facebook.messaging.notify.permissions.deeplink.NotificationUnmuteIntentHandler;
import com.facebook.messaging.privacycheckup.plugins.deeplink.PrivacyCheckupIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.bestpractices.BestPracticesQPIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiimAutoPinQPUnpinIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.biimmanualpin.BiiMManualPinQPPinIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityQPIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.showchannelinpersonalinbox.ShowChannelInPersonalInboxIntentHandler;
import com.facebook.messaging.publicidentity.usernames.quickpromotion.intent.MessengerPublicIdentityUsernamesUpsellNuxIntentHandler;
import com.facebook.messaging.qrcode.deeplink.QrCodeIntentHandler;
import com.facebook.messaging.quickpromotion.feta.FxFetaTosSheetIntentHandler;
import com.facebook.messaging.quicksnap.intenthandler.QuicksnapIntentHandler;
import com.facebook.messaging.secretconversations.intents.SecretConversationsEducationNUXDeeplinkIntentHandler;
import com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler;
import com.facebook.messaging.supporthome.SupportHomeControllerDeeplinkHandler;
import com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler;
import com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler;
import com.facebook.messaging.systemsettings.StorageSettingsIntentHandler;
import com.facebook.messaging.threadlist.pin.intent.PinThreadIntentHandler;
import com.facebook.messaging.threadlist.pin.nux.PinThreadNuxIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupThreadIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationHardBlockIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.SavedReplyIntentHandler;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.nido.nux.deeplink.NidoEnrollmentAndGraduationNuxIntentHandler;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.deeplink.NudityProtectionDefaultOnNuxIntentHandler;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.actions.inboxfolderrollback.MessageRequestFolderInboxRollbackHandler;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsIntentHandler;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.deeplink.ReachabilitySettingsIntentHandler;
import com.facebook.messagingconnectivitylogger.mclbase.MCLAppJobDelegate;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob;
import com.facebook.papaya.store.PapayaStore;
import com.facebook.payments.p2p.messenger.opg.P2pOpgUniversalLinkHandler;
import com.facebook.photos.base.debug.DebugImageTracker;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacypermissionsnapshots.core.PrivacyPermissionStatusesFetcher;
import com.facebook.privacypermissionsnapshots.p097fb.FBPrivacyPermissionLastLookupStore;
import com.facebook.privacypermissionsnapshots.p097fb.PrivacyPermissionSnapshotsLoggerController;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob;
import com.facebook.rtc.helpers.rtcinitializer.dgwplatformizedsignalingproxyinit.DgwPlatformizedSignalingProxyInitializerAppJob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.facebook.FacebookSpectrumLogger;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.storage.keystats.fbapps.KeyStatsConditionalWorker;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.traffic.monitor.impl.TrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.mwarelay.MwaRelayConnection;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.widget.hscrollrecyclerview.HScrollLinearLayoutManager;
import com.facebook.zero.messenger.internal.deeplink.ZeroIntentHandler;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.p127fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob;
import com.meta.p127fb.fborphansignalprovider.FBOrphanSignalProvider;
import com.meta.p127fb.fborphansignalprovider.FBScreenshotDetectorAppJob;
import java.io.File;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.SocketFactory;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.Og4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50868Og4 {
    /* JADX WARN: Type inference failed for: r0v250, types: [X.675] */
    public static Object A00(int i, int i2, C45U c45u, Object obj) throws NumberFormatException {
        switch (i) {
            case 558:
                return new Q4Q();
            case 559:
                return new Q4M();
            case 560:
                return new Q4Y();
            case 561:
                return new Q40();
            case 562:
                return new Q4C();
            case 563:
                return new Q41();
            case 564:
                return new Q42();
            case 565:
                return new Q43();
            case 566:
                return new Q4Z();
            case 567:
                return new Q4P();
            case 568:
                return new Q44();
            case 569:
                return new Q45();
            case 570:
                return new C53150Q4d();
            case 571:
                return new Q46();
            case 572:
                return new Q49();
            case 573:
                return new Q47();
            case 574:
                return new C53158Q4p();
            case 575:
                return new PinThreadIntentHandler();
            case 576:
                return new PinThreadNuxIntentHandler();
            case 577:
                return new Q5H();
            case 578:
                return new C53160Q4x();
            case 579:
                return new Q5K();
            case 580:
                return new Q5E();
            case 581:
                return new Q51();
            case 582:
                return new Q52();
            case 583:
                return new Q53();
            case 584:
                return new Q54();
            case 585:
                return new Q55();
            case 586:
                return new Q56();
            case 587:
                return new Q57();
            case 588:
                return new Q58();
            case 589:
                return new Q5F();
            case 590:
                return new Q59();
            case 591:
                return new Q5A();
            case 592:
                return new Q5B();
            case 593:
                return new Q5C();
            case 594:
                return new Q5I();
            case 595:
                return new Q5G();
            case 596:
                return new Q5D();
            case 597:
                return new Q5L();
            case 598:
                return new Q5M();
            case 599:
                return new Q5N();
            case 600:
                return new Q5O();
            case 601:
                return new Q5P();
            case 602:
                return new Q5Q();
            case 603:
                return new Q5R();
            case 604:
                return new Q5S();
            case 605:
                return new Q5T();
            case 606:
                return new Q5U();
            case 607:
                return new Q5V();
            case 608:
                return new Q5X();
            case 609:
                return new NidoEnrollmentAndGraduationNuxIntentHandler();
            case 610:
                return new NudityProtectionDefaultOnNuxIntentHandler();
            case 611:
                return new C53163Q5a();
            case 612:
                return new C53164Q5b();
            case 613:
                return new C53165Q5c();
            case 614:
                return new C53167Q5e();
            case 615:
                return new C53168Q5f();
            case 616:
                return new C53169Q5g();
            case 617:
                return new C53170Q5h();
            case 618:
                return new C53171Q5i();
            case 619:
                return new MessageRequestFolderInboxRollbackHandler();
            case 620:
                return new C53179Q5t();
            case 621:
                return new C53176Q5q();
            case 622:
                return new C53173Q5l();
            case 623:
                return new ReachabilitySettingsIntentHandler();
            case 624:
                return new C53181Q5v();
            case 625:
                return new C53180Q5u();
            case 626:
                return new Q60();
            case 627:
                return new Q5y();
            case 628:
                return new Q5z();
            case 629:
                return new C38935Icf();
            case 630:
                return new Q6X();
            case 631:
                return new Q6W();
            case 632:
                return new Q6U();
            case 633:
                return new Q6S();
            case 634:
                return new C53184Q6a();
            case 635:
                return new C99594ky();
            case 636:
                return new P2pOpgUniversalLinkHandler();
            case 637:
                return new C53187Q6d();
            case 638:
                return new C53188Q6e();
            case 639:
                return new C53189Q6g();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                return new C53207Q6y();
            case 641:
                return new Q70();
            case 642:
                return new C53199Q6q();
            case 643:
                return new C53204Q6v();
            case 644:
                return new Q72();
            case 645:
                return new C53208Q6z();
            case 646:
                return new C53206Q6x();
            case 647:
                return new Q71();
            case 648:
                return new Q76();
            case 649:
                return new Q7H();
            case 650:
                return new Q77();
            case 651:
                return new Q78();
            case 652:
                return new Q79();
            case 653:
                return new Q7G();
            case 654:
                return new Q7F();
            case 655:
                return new PregenerateSdpAppJob();
            case 656:
                return new Q7B();
            case 657:
                return new Q7A();
            case 658:
                return new C139356fl();
            case 659:
                return new Q7N();
            case 660:
                return new Q7T();
            case 661:
                return new DgwPlatformizedSignalingProxyInitializerAppJob();
            case 662:
                return new Q7R();
            case 663:
                return new C53211Q7c();
            case 664:
                return new C53212Q7d();
            case 665:
                return new C53213Q7e();
            case 666:
                return new C53214Q7f();
            case 667:
                return new C53215Q7g();
            case 668:
                return new C53216Q7h();
            case 669:
                return new Q7i();
            case 670:
                return new Q7k();
            case 671:
                return new Q7l();
            case 672:
                return new C53226Q7z();
            case 673:
                return new C53219Q7s();
            case 674:
                return new C53234Q8h();
            case 675:
                return new Q9O();
            case 676:
                return new Q9P();
            case 677:
                return new Q9M();
            case 678:
                return new Q9S();
            case 679:
                return new Q9R();
            case 680:
                return new Q9N();
            case 681:
                return new Q9A();
            case 682:
                return new Q9T();
            case 683:
                return new Q9B();
            case 684:
                return new Q9C();
            case 685:
                return new Q9D();
            case 686:
                return new Q9E();
            case 687:
                return new Q9G();
            case 688:
                return new Q9H();
            case 689:
                return new Q9Q();
            case 690:
                return new Q9L();
            case 691:
                return new Q9V();
            case 692:
                return new Q9W();
            case 693:
                return new Q9X();
            case 694:
                return new Q9Y();
            case 695:
                return new Q9Z();
            case 696:
                return new C53250Q9b();
            case 697:
                return new C53251Q9c();
            case 698:
                return new C53257Q9i();
            case 699:
                return new ZeroIntentHandler();
            case 700:
                return new C53253Q9e();
            case 701:
                return new C53255Q9g();
            case 702:
                return new C69N();
            case 703:
                return new C53256Q9h();
            case 704:
                return new QB3();
            case 705:
                return new QER();
            case 706:
                return new M4APsiIndexingScheduler();
            case 707:
                return new QFD();
            case 708:
                return AbstractC272018e.A05(148163);
            case 709:
                return new QFM();
            case 710:
                return AbstractC272018e.A05(148165);
            case 711:
                return new QEQ();
            case 712:
                return new QEZ();
            case 713:
                return new C53367QEc();
            case 714:
                return new CleanDisappearingMessagePrefKeyAppJob();
            case 715:
                return new C157127Ye();
            case 716:
                return new C53373QEj();
            case 717:
                return new C53374QEk();
            case 718:
                return new C53375QEl();
            case 719:
                return new C7XP();
            case 720:
                return new C53378QEo();
            case 721:
                return new C53381QEs();
            case 722:
                return new C7Yu();
            case 723:
                return new C3HN();
            case 724:
                return new QF4();
            case 725:
                return new QF5();
            case 726:
                return new C156917Xa();
            case 727:
                return new QFC();
            case 728:
                return new C4U6();
            case 729:
                return new QFE();
            case 730:
                return new DateTimeSettingsIntentHandler();
            case 731:
                return new DrawOverOtherAppsSettingsIntentHandler();
            case 732:
                return new StorageSettingsIntentHandler();
            case 733:
                return new C157137Ym();
            case 734:
                return new C53394QFj();
            case 735:
                return new Q6T();
            case 736:
                return new C156967Xg();
            case 737:
                return new C157027Xn();
            case 738:
                return new QGQ();
            case 739:
                return new QGP();
            case 740:
                return new QGR();
            case 741:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                R5F r5f = new R5F();
                r5f.A00 = fbUserSessionA0A;
                r5f.A01 = C273518x.A00(67791);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r5f;
            case 742:
                return new QEU();
            case 743:
                return new CEA(AbstractC93764aE.A0A(obj));
            case 744:
                return new C51812P3u(AbstractC93764aE.A0A(obj));
            case 745:
                return new C98364im();
            case 746:
                return new C53657QVl();
            case 747:
                return new MsgBloksScreenQueryDeeplink();
            case 748:
                return new BloksScreenIntentHandler();
            case 749:
                return new C35365Gqm();
            case 750:
                return new Q0Q();
            case 751:
                return new QEp();
            case 752:
                return new Q0n();
            case 753:
                return new C53379QEq();
            case 754:
                return new SilentAccountSwitchIntentHandler();
            case 755:
                return new ArmadilloGroupThreadIntentHandler();
            case 756:
                return new ArmadilloGroupJidIntentHandler();
            case 757:
                return new ArmadilloOneToOneJidIntentHandler();
            case 758:
                return new LeadGenBulkOutreachIntentHandler();
            case 759:
                return new MessengerUpdateIntentHandler();
            case 760:
                return new PeriodicDeprecationHardBlockIntentHandler();
            case 761:
                return new PeriodicDeprecationSoftBlockIntentHandler();
            case 762:
                return new SavedReplyIntentHandler();
            case 763:
                return new QFJ();
            case 764:
                return new MCLAppJobDelegate();
            case 765:
                return new C53395QFk();
            case 766:
                return new C98564j6();
            case 767:
                return new C53676QWi();
            case 768:
                return new C97684hd();
            case 769:
                return new C53666QVw();
            case 770:
                return new RtcInitializerAppJob();
            case 771:
                return C272118f.A01(148231);
            case 772:
                return new Q7j();
            case 773:
                return new C118045gr();
            case 774:
                return new KeyStatsConditionalWorker();
            case 775:
                return new C118055gt();
            case 776:
                return new C53217Q7n();
            case 777:
                return new C53399QFq();
            case 778:
                return new C98384io();
            case 779:
                return new C53667QVx();
            case 780:
                return new C97744hj();
            case 781:
                return new C97754hk();
            case 782:
                return new C97764hl();
            case 783:
                return new C97774hm();
            case 784:
                return new C97784hn();
            case 785:
                return new C97794ho();
            case 786:
                return new C97804hp();
            case 787:
                return new C97814hq();
            case 788:
                return new C97824hr();
            case 789:
                return new C97834hs();
            case 790:
                return new C97844ht();
            case 791:
                return new C97854hu();
            case 792:
                return new C97864hv();
            case 793:
                return new C97874hw();
            case 794:
                return new C97884hx();
            case 795:
                return new C97894hy();
            case 796:
                return new C97904hz();
            case 797:
                return new C97914i0();
            case 798:
                return new C97924i1();
            case 799:
                return new C97934i2();
            case 800:
                return new C97944i3();
            case 801:
                return new C4i4();
            case 802:
                return new C97954i5();
            case 803:
                return new C159007cv();
            case 804:
                return new C97964i6();
            case 805:
                return new QXR();
            case 806:
                return new QW1();
            case 807:
                return new QW0();
            case 808:
                return new QW2();
            case 809:
                C0NH c0nh = (C0NH) C272118f.A01(65727);
                AbstractC93764aE.A0i();
                if (C18N.A1X(C1CO.A08(), 2342153813793441241L)) {
                    SpectrumImageResizer spectrumImageResizer = (SpectrumImageResizer) AbstractC272018e.A06(148452);
                    if (!C18N.A1X(C1CO.A08(), 36310804582237660L) && ((SpectrumImageResizerImpl) spectrumImageResizer.A01.get()).A05.BVY()) {
                        return Ph9.NATIVE_SPECTRUM;
                    }
                    c0nh.DBI("SpectrumImageResizer", "Failed to load native library");
                }
                return Ph9.JAVA_RESIZER;
            case 810:
                return AbstractC272018e.A06(148265) == Ph9.NATIVE_SPECTRUM ? AbstractC272018e.A06(148452) : AbstractC272018e.A06(148477);
            case 811:
                return new C98664jI();
            case 812:
                return new C98674jJ();
            case 813:
                return new C98684jK();
            case 814:
                return new C98694jL();
            case 815:
                return new C98704jM();
            case 816:
                return new C98714jN();
            case 817:
                return new C4jO();
            case 818:
                return new C98724jP();
            case 819:
                return new C98734jQ();
            case 820:
                return new OzZ();
            case 821:
                return new C53655QVj();
            case 822:
                return new C97414hC();
            case 823:
                return new C53656QVk();
            case 824:
                return new C98624jC();
            case 825:
                return new C98634jD();
            case 826:
                return new C53658QVm();
            case 827:
                return new C53659QVn();
            case 828:
                return new C98494iz();
            case 829:
                return new C98504j0();
            case 830:
                return new C98514j1();
            case 831:
                return new C98524j2();
            case 832:
                return new C98534j3();
            case 833:
                return new C70363Kr();
            case 834:
                return new C53402QFt();
            case 835:
                return new C53664QVu();
            case 836:
                return new C53401QFs();
            case 837:
                return new C53662QVs();
            case 838:
                return new C53661QVr();
            case 839:
                return new C53663QVt();
            case 840:
                return new C98394ip();
            case 841:
                return new C98404iq();
            case 842:
                return new C98414ir();
            case 843:
                return new C98424is();
            case 844:
                return new C53668QVy();
            case 845:
                return new QG8();
            case 846:
                return new QG6();
            case 847:
                return new QG7();
            case 848:
                return new C98434it();
            case 849:
                return new C53669QVz();
            case 850:
                return new C97714hg();
            case 851:
                return new QG9();
            case 852:
                return new C4i7();
            case 853:
                return new QW3();
            case 854:
                return new C98554j5();
            case 855:
                return new QGA();
            case 856:
                return new C98444iu();
            case 857:
                return new C98454iv();
            case 858:
                return new C98464iw();
            case 859:
                return new QGB();
            case 860:
                return new QGD();
            case 861:
                return new QGC();
            case 862:
                return AbstractC272018e.A06(148319);
            case 863:
                return new Q7S();
            case 864:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                C52480Po4 c52480Po4 = new C52480Po4();
                c52480Po4.A00 = fbUserSessionA0A2;
                c52480Po4.A01 = AbstractC29061Hl.A02(fbUserSessionA0A2, 83158);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52480Po4;
            case 865:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                C52451Pnb c52451Pnb = new C52451Pnb();
                c52451Pnb.A00 = fbUserSessionA0A3;
                c52451Pnb.A01 = C1CO.A08();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52451Pnb;
            case 866:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                C51325Oqd c51325Oqd = new C51325Oqd();
                c51325Oqd.A00 = fbUserSessionA0A4;
                c51325Oqd.A02 = C273318u.A00(148166);
                c51325Oqd.A01 = AbstractC29061Hl.A02(fbUserSessionA0A4, 83054);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51325Oqd;
            case 867:
                return new MessageRequestsIntentHandler();
            case 868:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                Po5 po5 = new Po5();
                po5.A00 = fbUserSessionA0A5;
                po5.A01 = AbstractC29061Hl.A02(fbUserSessionA0A5, 65744);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return po5;
            case 869:
                return new QTM();
            case 870:
                return new C53990QkW();
            case 871:
                return new C54058QnI();
            case 872:
                return new C54079Qo6();
            case 873:
                return new QWP();
            case 874:
                return new QMR();
            case 875:
                return BPU.A00(obj);
            case 876:
                return new C53891Qi7();
            case 877:
                return new QMP();
            case 878:
                C52449PnZ c52449PnZ = new C52449PnZ();
                c52449PnZ.A00 = AnonymousClass001.A0S();
                c52449PnZ.A01 = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52449PnZ;
            case 879:
                return C272118f.A01(148336);
            case 880:
                return new QP1();
            case 881:
                return new C97974i8();
            case 882:
                return new C4i9();
            case 883:
                return new C97984iA();
            case 884:
                return new C97994iB();
            case 885:
                return new C98004iC();
            case 886:
                return new C98014iD();
            case 887:
                return new C98024iE();
            case 888:
                return new C98034iF();
            case 889:
                return new C98044iG();
            case 890:
                return new C98054iH();
            case 891:
                return new C98064iI();
            case 892:
                return new C98074iJ();
            case 893:
                return new C98084iK();
            case 894:
                return new C98094iL();
            case 895:
                return new C98104iM();
            case 896:
                return new C98114iN();
            case 897:
                return new C98124iO();
            case 898:
                return new C98134iP();
            case 899:
                return new C159037cy();
            case 900:
                return new C98144iQ();
            case 901:
                return new C98154iR();
            case 902:
                return new C159027cx();
            case 903:
                return new C98164iS();
            case 904:
                return new C98174iT();
            case 905:
                return new C98184iU();
            case 906:
                return new C98194iV();
            case 907:
                return new C98204iW();
            case 908:
                return new C98214iX();
            case 909:
                return new C98224iY();
            case 910:
                return new C98234iZ();
            case 911:
                return new C98244ia();
            case 912:
                return new C98254ib();
            case 913:
                return new C98264ic();
            case 914:
                return new C98274id();
            case 915:
                return new C98284ie();
            case 916:
                return new C98294if();
            case 917:
                return new C98304ig();
            case 918:
                return new C159017cw();
            case 919:
                return new QXS();
            case 920:
                return new QW5();
            case 921:
                return new QXW();
            case 922:
                return new C53691QWz();
            case 923:
                return new QW6();
            case 924:
                return new QW4();
            case 925:
                return new C41608JkO();
            case 926:
                return new C53365QEa();
            case 927:
                return new C54010Qlk();
            case 928:
                return new PxS();
            case 929:
                return new C3IF();
            case 930:
                return new C3L9();
            case 931:
                return new C51039Oiz();
            case 932:
                return new FBAppSessionForegroundTimeMarkAppJob();
            case 933:
                return new FBOrphanSignalProvider();
            case 934:
                return new FBScreenshotDetectorAppJob();
            case 935:
                return new C48326MzL();
            case 936:
                return new C47857MpS();
            case 937:
                return new C45200LWw();
            case 938:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                AbstractC272018e.A05(148093);
                C54494R8b c54494R8b = new C54494R8b();
                c54494R8b.A00 = fbUserSession;
                c54494R8b.A01 = AbstractC165607oQ.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                File file = (File) C1C7.A02(null, fbUserSession, 115514);
                AtomicInteger atomicInteger = PapayaStore.sSequenceId;
                String absolutePath = file.getAbsolutePath();
                QVH.A00();
                ImmutableMap immutableMap = QVH.A00;
                QVH.A00();
                return new PapayaStore(absolutePath, "ccs", scheduledExecutorService, immutableMap, QVH.A01, null, c54494R8b);
            case 939:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession2, 0);
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) C272118f.A01(16431);
                AbstractC272018e.A05(148093);
                C54494R8b c54494R8b2 = new C54494R8b();
                c54494R8b2.A00 = fbUserSession2;
                c54494R8b2.A01 = AbstractC165607oQ.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                File file2 = (File) C1C7.A02(null, fbUserSession2, 115514);
                AtomicInteger atomicInteger2 = PapayaStore.sSequenceId;
                return new PapayaStore(file2.getAbsolutePath(), "d4g", scheduledExecutorService2, null, null, null, c54494R8b2);
            case 940:
                return new C53380QEr();
            case 941:
                return new C53704QYf();
            case 942:
                return new C49830O0i();
            case 943:
                return new InterfaceC55958RtE() { // from class: X.3U0
                    public final C273418w A00 = C273518x.A00(16831);

                    @Override // p000X.InterfaceC55958RtE
                    public double Ab4() {
                        return ((FbDataConnectionManager) C273418w.A0D(this.A00)).A02();
                    }

                    @Override // p000X.InterfaceC55958RtE
                    public String Ab6() {
                        return ((FbDataConnectionManager) C273418w.A0D(this.A00)).A04().name();
                    }

                    @Override // p000X.InterfaceC55958RtE
                    public String Ag1() {
                        return ((FbDataConnectionManager) C273418w.A0D(this.A00)).A07();
                    }

                    @Override // p000X.InterfaceC55958RtE
                    public String Avg() {
                        return ((FbDataConnectionManager) C273418w.A0D(this.A00)).A05().name();
                    }

                    @Override // p000X.InterfaceC55958RtE
                    public double BBS() {
                        return ((FbDataConnectionManager) C273418w.A0D(this.A00)).A03();
                    }

                    @Override // p000X.InterfaceC55958RtE
                    public long BJi() {
                        Object objMo10or = ((FbNetworkManager) ((FbDataConnectionManager) C273418w.A0D(this.A00)).A07.get()).A0D().mo10or((Object) (-1L));
                        C24750yX.A0C(objMo10or);
                        return AnonymousClass001.A07(objMo10or);
                    }
                };
            case 944:
                return new C53968Qk4();
            case 945:
                return new QEY();
            case 946:
                return new QEW();
            case 947:
                return new C54536R9x();
            case 948:
                return new C53886Qi0();
            case 949:
                return new QK0();
            case 950:
                return new Q8C();
            case 951:
                return new P4r();
            case 952:
                return new YUVColorConverter();
            case 953:
                return new RAW();
            case 954:
                return new C53443QHp();
            case 955:
                return new C47987Mrc();
            case 956:
                return new QXT();
            case 957:
                C28051Cd c28051Cd = QLB.A0I;
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                QLB qlb = new QLB();
                qlb.A07 = c1AeA0D;
                qlb.A04 = (L9S) C272118f.A01(131280);
                qlb.A0C = (C53443QHp) C272118f.A01(148410);
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                qlb.A06 = (QEY) AbstractC272018e.A09(interfaceC76673fl, 148401);
                qlb.A08 = C18N.A0L();
                Context contextA00 = AbstractC272018e.A00();
                C24750yX.A0C(contextA00);
                qlb.A01 = contextA00;
                Context context = (Context) AbstractC272018e.A07(contextA00, 66026);
                InterfaceC55713RnE interfaceC55713RnE = (InterfaceC55713RnE) C272118f.A01(114781);
                C53894QiA c53894QiA = (C53894QiA) C272118f.A01(114958);
                InterfaceC55978Rte interfaceC55978Rte = (InterfaceC55978Rte) AbstractC272018e.A09(interfaceC76673fl, 148409);
                C47987Mrc c47987Mrc = (C47987Mrc) AbstractC272018e.A09(interfaceC76673fl, 148411);
                C1CI c1ciA0N = AbstractC165627oS.A0N();
                C0NH c0nhA0O = C18P.A0O();
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                qlb.A00 = context;
                qlb.A09 = interfaceC55713RnE;
                qlb.A0A = c53894QiA;
                qlb.A0D = c47987Mrc;
                qlb.A03 = c1ciA0N;
                qlb.A02 = c0nhA0O;
                qlb.A05 = interfaceC17960lNA0P;
                qlb.A0B = interfaceC55978Rte;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qlb;
            case 958:
                return new RAY();
            case 959:
                return new RAZ();
            case AppLinksTransportProvider.DATAX_OUTGOING_MTU /* 960 */:
                return new C53519QMg();
            case 961:
                C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                AutoComposeAuthorityIntentHandler autoComposeAuthorityIntentHandler = new AutoComposeAuthorityIntentHandler();
                autoComposeAuthorityIntentHandler.A01 = c1Ae;
                autoComposeAuthorityIntentHandler.A03 = AbstractC165607oQ.A0O();
                InterfaceC76673fl interfaceC76673fl2 = c1Ae.A00.A00;
                autoComposeAuthorityIntentHandler.A02 = C273318u.A03(interfaceC76673fl2, 100942);
                Context context2 = (Context) AbstractC272018e.A09(interfaceC76673fl2, 66026);
                autoComposeAuthorityIntentHandler.A00 = context2;
                autoComposeAuthorityIntentHandler.A04 = C27791Ba.A00(context2, 65901);
                autoComposeAuthorityIntentHandler.A05 = new C92884Wz(autoComposeAuthorityIntentHandler, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return autoComposeAuthorityIntentHandler;
            case 962:
                return new C53372QEh();
            case 963:
                return new C54493R8a();
            case 964:
                return P0G.A00(c45u);
            case 965:
                return new C139016fC(AbstractC93764aE.A0D(c45u));
            case 966:
                return new RYK();
            case 967:
                return new C53688QWw();
            case 968:
                return new MlockModule();
            case 969:
                return new C52987Pwp();
            case 970:
                return new QKn();
            case 971:
                return new C52988Pwq();
            case 972:
                return new C52989Pwr();
            case 973:
                return new C52990Pws();
            case 974:
                return new C52991Pwt();
            case 975:
                return new QSk();
            case 976:
                QX1 qx1 = AbstractC52352Plf.A00;
                if (qx1 != null) {
                    return qx1;
                }
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                C24750yX.A0G(quickPerformanceLogger, 1);
                QX1 qx12 = new QX1();
                qx12.A01 = quickPerformanceLogger;
                qx12.A03 = AbstractC50863Ofy.A15();
                qx12.A02 = AnonymousClass001.A0w();
                qx12.A00 = new C1P1(100);
                qx12.A04 = new ReentrantLock();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC52352Plf.A00 = qx12;
                return qx12;
            case 977:
                return new C50899Ogd();
            case 978:
                return new QHY();
            case 979:
                return new C47180Mdm();
            case 980:
                return new C54003QlR();
            case 981:
                return new Object() { // from class: X.3sE
                    public final Context A00;
                    public final AudioManager A01;

                    {
                        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A00 = contextA002;
                        C24750yX.A0C(contextA002);
                        this.A01 = (AudioManager) C28231Dh.A01(contextA002, 131211);
                    }
                };
            case 982:
                return new C82503sC();
            case 983:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                P4G p4g = new P4G();
                p4g.A00 = fbUserSessionA0A6;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0A6, 68177);
                p4g.A01 = c273418wA02;
                C188518uc c188518uc = new C188518uc(p4g, 3);
                p4g.A02 = c188518uc;
                ((C40561pr) C273418w.A0D(c273418wA02)).A03(c188518uc, C18170lm.A00);
                c188518uc.CFc(((C40561pr) C273418w.A0D(p4g.A01)).A01());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return p4g;
            case 984:
                return new C51312OqD();
            case 985:
                return new MwaRelayConnection();
            case 986:
                return new P1s();
            case 987:
                return new C51708Oyb();
            case 988:
                return new QL4();
            case 989:
                return new R9Q();
            case 990:
                return new C4NT();
            case 991:
                return new C51814P3x();
            case 992:
                return new C51813P3w();
            case 993:
                return new AnonymousClass351();
            case 994:
                return new C676434z();
            case 995:
                return new P40();
            case 996:
                SpectrumImageResizer spectrumImageResizer2 = new SpectrumImageResizer();
                spectrumImageResizer2.A00 = new C271918d((InterfaceC76673fl) null, 148477);
                spectrumImageResizer2.A01 = new C271918d((InterfaceC76673fl) null, 148480);
                spectrumImageResizer2.A02 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return spectrumImageResizer2;
            case 997:
                return new C54035Qmg();
            case 998:
                return new C53888Qi3();
            case 999:
                return new C54074Qnm();
            case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                return new C53910QiS();
            case 1001:
                return new RE1();
            case 1002:
                return new C54034Qmf();
            case 1003:
                return new C54495R8c();
            case 1004:
                return C272118f.A01(148459);
            case 1005:
                return new GQU();
            case 1006:
                return new QEX();
            case 1007:
                return new QHT();
            case 1008:
                return new C51815P3y();
            case 1009:
                return new C98374in();
            case 1010:
                C272118f.A01(67762);
                Context contextA002 = FbInjector.A00();
                FbUserSession fbUserSessionA02 = C1BN.A02();
                C24750yX.A0F(contextA002);
                long jA0B = C18N.A0B(C1CO.A0A(fbUserSessionA02), 36602527341549844L);
                C24750yX.A0G(contextA002, 2);
                C52789PtP c52789PtP = new C52789PtP();
                c52789PtP.A02 = fbUserSessionA02;
                c52789PtP.A01 = contextA002;
                c52789PtP.A00 = jA0B;
                c52789PtP.A04 = C273318u.A00(148114);
                c52789PtP.A05 = new C54517R9e(c52789PtP);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                long jA0B2 = C18N.A0B(C1CO.A08(), 36602527341418771L);
                C52794PtU c52794PtU = new C52794PtU();
                c52794PtU.A04 = c52789PtP;
                c52794PtU.A00 = jA0B2;
                C53900QiG c53900QiG = new C53900QiG();
                c53900QiG.A04 = c52789PtP;
                c52789PtP.A03 = c53900QiG;
                Set setA16 = ECH.A16();
                C24750yX.A0C(setA16);
                c53900QiG.A05 = setA16;
                c53900QiG.A07 = new ConcurrentLinkedQueue();
                c53900QiG.A06 = new Timer();
                P1N p1n = new P1N(null, null, null, null, 63);
                c53900QiG.A03 = p1n;
                c53900QiG.A01 = QlV.A00(p1n, null, null, 0L);
                c53900QiG.A00 = new LruCache(20);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52794PtU.A03 = c53900QiG;
                C42451tj c42451tj = new C42451tj(null);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                c52794PtU.A05 = AbstractC42831uN.A02(c42451tj.plus(AbstractC42631u1.A00));
                c52794PtU.A02 = EnumC52199Pfh.A08;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52794PtU;
            case 1011:
                return new Q24();
            case 1012:
                return new RDA();
            case 1013:
                return new C53898QiE();
            case 1014:
                return new QVq();
            case 1015:
                return new C52336Pkt();
            case 1016:
                return new JFW();
            case 1017:
                return new QG5();
            case 1018:
                return new C51105OkB();
            case 1019:
                return new Q7q();
            case 1020:
                return new TLH();
            case 1021:
                C54331R1c c54331R1c = new C54331R1c();
                c54331R1c.A00 = FbInjector.A00();
                c54331R1c.A01 = (C54035Qmg) AbstractC272018e.A06(148453);
                c54331R1c.A03 = C271818c.A00(65750);
                c54331R1c.A02 = C271818c.A00(148501);
                c54331R1c.A04 = C271818c.A00(65723);
                c54331R1c.A05 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54331R1c;
            case 1022:
                return new AndroidSystemEncoder();
            case 1023:
                return new FacebookSpectrumLogger();
            case 1024:
                SpectrumImageResizerImpl spectrumImageResizerImpl = new SpectrumImageResizerImpl();
                spectrumImageResizerImpl.A05 = (InterfaceC55940Rsr) C272118f.A01(148486);
                spectrumImageResizerImpl.A00 = (Context) AbstractC272018e.A09(null, 66026);
                spectrumImageResizerImpl.A01 = new C271918d((InterfaceC76673fl) null, 148477);
                spectrumImageResizerImpl.A02 = C271818c.A00(148501);
                spectrumImageResizerImpl.A06 = ResizeRequirement.Mode.EXACT_OR_SMALLER;
                spectrumImageResizerImpl.A03 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return spectrumImageResizerImpl;
            case 1025:
                return new SpectrumJpegEncoder();
            case 1026:
                return new C54510R8t();
            case 1027:
                return new EncoderShim();
            case 1028:
                return new Configuration(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            case 1029:
                return C272118f.A01(148479);
            case 1030:
                return C272118f.A01(148482);
            case 1031:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C54036Qmh c54036Qmh = new C54036Qmh();
                c54036Qmh.A04 = c1AeA0D2;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D2.A00.A00;
                c54036Qmh.A02 = (Context) AbstractC272018e.A09(interfaceC76673fl3, 66026);
                c54036Qmh.A0F = C273518x.A00(16421);
                c54036Qmh.A0A = C273518x.A00(16414);
                c54036Qmh.A06 = C273518x.A00(16422);
                c54036Qmh.A07 = C273518x.A00(65728);
                c54036Qmh.A0B = AbstractC165607oQ.A0O();
                c54036Qmh.A0E = C273318u.A03(interfaceC76673fl3, 49277);
                c54036Qmh.A0C = C273318u.A03(interfaceC76673fl3, 49521);
                c54036Qmh.A0D = C273318u.A03(interfaceC76673fl3, 16425);
                c54036Qmh.A05 = C273518x.A00(16424);
                c54036Qmh.A09 = C273518x.A00(132865);
                c54036Qmh.A08 = AbstractC93734aB.A0d();
                c54036Qmh.A0G = C273518x.A00(131880);
                c54036Qmh.A00 = -1;
                c54036Qmh.A01 = -1;
                c54036Qmh.A03 = AnonymousClass001.A09();
                c54036Qmh.A0Z = C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                c54036Qmh.A0V = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54036Qmh;
            case 1032:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                C52593Pq0 c52593Pq0 = new C52593Pq0();
                c52593Pq0.A00 = c1AeA0D3;
                c52593Pq0.A02 = new QF9(c52593Pq0);
                c52593Pq0.A03 = new CopyOnWriteArraySet();
                c52593Pq0.A01 = C273318u.A03(c1AeA0D3.A00.A00, 148487);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52593Pq0;
            case 1033:
                return new C53464QIn();
            case 1034:
                return new C54039Qmn();
            case 1035:
                return new R3Z();
            case 1036:
                return new QX9();
            case 1037:
                return new USLTaskInstrumentation();
            case 1038:
                return new C53899QiF();
            case 1039:
                return new C58421TEp();
            case 1040:
                return new C57462ho();
            case 1041:
                return new C54333R1f();
            case 1042:
                return new C51809P3r();
            case 1043:
                return new QMd();
            case 1044:
                return new C53885Qhz();
            case 1045:
                return new C54081QoA();
            case 1046:
                return new C53665QVv();
            case 1047:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                Random random = QOH.A05;
                C24750yX.A0G(fbUserSession3, 1);
                P5A p5a = new P5A();
                ((QOH) p5a).A01 = fbUserSession3;
                ((QOH) p5a).A03 = C18N.A11();
                ((QOH) p5a).A00 = 3;
                ((QOH) p5a).A02 = new RNV(p5a);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((P5B) p5a).A00 = fbUserSession3;
                ((P5B) p5a).A01 = new QMe(p5a);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                p5a.A00 = fbUserSession3;
                p5a.A04 = C273318u.A00(148502);
                p5a.A05 = C273518x.A00(16421);
                p5a.A06 = C273518x.A00(65729);
                p5a.A03 = C273318u.A00(16417);
                p5a.A07 = new RNW(p5a);
                Context contextA003 = FbInjector.A00();
                C24750yX.A0F(contextA003);
                p5a.A01 = C27791Ba.A00(contextA003, 148471);
                ((QOH) p5a).A00 = 15;
                p5a.A02 = AbstractC29061Hl.A02(fbUserSession3, 148504);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return p5a;
            case 1048:
                return new C53506QKr((FbUserSession) obj);
            case 1049:
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C53703QYe c53703QYe = new C53703QYe();
                List list = RK7.A0O;
                List list2 = RK7.A0N;
                C53422QGp c53422QGp = new C53422QGp(C53830Qgu.A00);
                ProxySelector c55209RcZ = ProxySelector.getDefault();
                if (c55209RcZ == null) {
                    c55209RcZ = new C55209RcZ();
                }
                InterfaceC56048Ruw interfaceC56048Ruw = InterfaceC56048Ruw.A00;
                SocketFactory socketFactory = SocketFactory.getDefault();
                C55040RYd c55040RYd = C55040RYd.A00;
                C53746QaC c53746QaC = C53746QaC.A02;
                InterfaceC56047Ruv interfaceC56047Ruv = InterfaceC56047Ruv.A00;
                QGo qGo = new QGo();
                InterfaceC56049Rux interfaceC56049Rux = InterfaceC56049Rux.A00;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return new RK7(c55209RcZ, list2, arrayListA0t, arrayListA0t2, list, socketFactory, c55040RYd, interfaceC56047Ruv, interfaceC56047Ruv, c53746QaC, qGo, interfaceC56048Ruw, c53703QYe, interfaceC56049Rux, c53422QGp, AbstractC54088QoN.A02(timeUnit), AbstractC54088QoN.A02(timeUnit), AbstractC54088QoN.A02(timeUnit));
            case 1050:
                Context context3 = (Context) obj;
                C24750yX.A0G(context3, 1);
                Qm2 qm2 = new Qm2();
                qm2.A00 = context3;
                qm2.A01 = C273518x.A00(16406);
                qm2.A04 = C273318u.A00(16396);
                qm2.A02 = C273518x.A00(148505);
                qm2.A03 = C273518x.A00(67578);
                qm2.A06 = AnonymousClass001.A0x();
                qm2.A07 = AbstractC50863Ofy.A15();
                qm2.A05 = AnonymousClass001.A0S();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qm2;
            case 1051:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                QIM qim = new QIM();
                qim.A01 = c1AeA0D4;
                qim.A00 = (Context) AbstractC93744aC.A0f(c1AeA0D4, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qim;
            case 1052:
                return new C49291NlR();
            case 1053:
                return new C54332R1e();
            case 1054:
                boolean z = C54090QoX.A0M;
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                C54090QoX c54090QoX = new C54090QoX();
                c54090QoX.A06 = c1AeA0D5;
                c54090QoX.A0D = C273318u.A03(c1AeA0D5.A00.A00, 65552);
                c54090QoX.A0C = C273518x.A00(65723);
                c54090QoX.A0B = C273518x.A00(65824);
                c54090QoX.A0A = C273518x.A00(65750);
                c54090QoX.A07 = C273518x.A00(65725);
                c54090QoX.A09 = AbstractC93734aB.A0X();
                c54090QoX.A0I = new C50879OgG(c1AeA0D5, 9);
                c54090QoX.A08 = C273518x.A00(148515);
                c54090QoX.A0J = new C50879OgG(c1AeA0D5, 10);
                c54090QoX.A0E = XplatRemoteAsset.UNKNOWN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54090QoX;
            case 1055:
                return new C53193Q6k();
            case 1056:
                return new C53194Q6l();
            case 1057:
                return new C53195Q6m();
            case 1058:
                return new C53196Q6n();
            case 1059:
                return new QHk();
            case 1060:
                return new C53190Q6h();
            case 1061:
                return AbstractC272018e.A07(C18N.A0D(), 148510);
            case 1062:
                return new InterfaceC161947hw() { // from class: X.3NX
                    public final C2FI A00;

                    {
                        C2FI c2fi = (C2FI) C272118f.A01(147532);
                        C24750yX.A0G(c2fi, 1);
                        this.A00 = c2fi;
                    }

                    @Override // p000X.InterfaceC161947hw
                    public C2R7 AVk(String str, long j) {
                        Optional optionalM407of;
                        Optional present;
                        C2FI c2fi = this.A00;
                        synchronized (c2fi) {
                            C2FI.A00(c2fi);
                            if (!c2fi.A00.isPresent() || c2fi.A02.now() - ((C57852iT) c2fi.A00.get()).A01 < 86400000) {
                                optionalM407of = Absent.INSTANCE;
                            } else {
                                C57852iT c57852iT = (C57852iT) c2fi.A00.get();
                                C2FG c2fg = c2fi.A04;
                                synchronized (c2fg) {
                                    C48c c48cEdit = c2fg.A00.edit();
                                    c48cEdit.Cph(c2fg.A0A);
                                    c48cEdit.commit();
                                }
                                c2fi.A00 = Absent.INSTANCE;
                                optionalM407of = Optional.m407of(c57852iT);
                            }
                        }
                        if (optionalM407of.isPresent()) {
                            C2R7 c2r7 = new C2R7("android_image_fetch_efficiency");
                            c2r7.A0E("pigeon_reserved_keyword_module", "photo");
                            c2r7.A0E("calling_class", ((C57852iT) optionalM407of.get()).A05);
                            c2r7.A0E("analytics_tag", ((C57852iT) optionalM407of.get()).A04);
                            c2r7.A0E("feature_tag", ((C57852iT) optionalM407of.get()).A06);
                            c2r7.A0C(TraceFieldType.ContentLength, ((C57852iT) optionalM407of.get()).A00);
                            c2r7.A0G("is_prefetch", ((C57852iT) optionalM407of.get()).A08);
                            c2r7.A0G("is_cancellation_requested", ((C57852iT) optionalM407of.get()).A07);
                            c2r7.A0G("ui_requested", ((C57852iT) optionalM407of.get()).A03.isPresent());
                            if (((C57852iT) optionalM407of.get()).A03.isPresent()) {
                                c2r7.A0D("prefetch_to_ui_time", AnonymousClass001.A07(((C57852iT) optionalM407of.get()).A03.get()) - ((C57852iT) optionalM407of.get()).A01);
                            }
                            present = new Present(c2r7);
                        } else {
                            present = Absent.INSTANCE;
                        }
                        return (C2R7) present.orNull();
                    }
                };
            case 1063:
                return new C140236hH(true);
            case 1064:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C52366Pm4 c52366Pm4 = new C52366Pm4();
                c52366Pm4.A00 = fbUserSessionA0A7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52366Pm4;
            case 1065:
                return new QQU();
            case 1066:
                return new C52973Pwb();
            case 1067:
                return new C51712Oyg();
            case 1068:
                return new C51747P0e();
            case 1069:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C51752P0k c51752P0k = new C51752P0k();
                c51752P0k.A00 = FbInjector.A00();
                c51752P0k.A02 = C271818c.A00(49285);
                c51752P0k.A01 = fbUserSession4;
                c51752P0k.A03 = new C51724OzK(fbUserSession4, c51752P0k);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51752P0k;
            case 1070:
                return new C54411R4s();
            case 1071:
                return new C54413R4u();
            case 1072:
                return new C54412R4t();
            case 1073:
                return AbstractC272018e.A07(FbInjector.A00(), 98660);
            case 1074:
                return AbstractC272018e.A06(148527);
            case 1075:
                return C272118f.A01(148539);
            case 1076:
                return C272118f.A01(148551);
            case 1077:
                return AbstractC272018e.A06(115195);
            case 1078:
                return C272118f.A01(132506);
            case 1079:
                return AbstractC272018e.A06(148526);
            case 1080:
                return AbstractC272018e.A06(114864);
            case 1081:
                return AbstractC272018e.A06(148528);
            case 1082:
                return new C50887OgO();
            case 1083:
                return new QGS();
            case 1084:
                return new P0X();
            case 1085:
                return new P0W();
            case 1086:
                return new C51749P0g();
            case 1087:
                return new C54401R4c();
            case 1088:
                return new P0Y();
            case 1089:
                return new C51744P0b();
            case 1090:
                return new C51748P0f();
            case 1091:
                return new C51743P0a();
            case 1092:
                return new C51746P0d();
            case 1093:
                return new P0Z();
            case 1094:
                return new C51745P0c();
            case 1095:
                return new QGT();
            case 1096:
                return new C53368QEd();
            case 1097:
                return new C53371QEg();
            case 1098:
                InterfaceC76673fl interfaceC76673fl4 = AbstractC93764aE.A0D(c45u).A00.A00;
                final HScrollLinearLayoutManager hScrollLinearLayoutManager = new HScrollLinearLayoutManager((Context) AbstractC272018e.A09(interfaceC76673fl4, 66026));
                Context context4 = (Context) AbstractC272018e.A09(interfaceC76673fl4, 66026);
                hScrollLinearLayoutManager.A0j();
                hScrollLinearLayoutManager.A00 = context4;
                hScrollLinearLayoutManager.A01 = new C4O8(context4) { // from class: X.675
                    @Override // p000X.C4O7
                    public PointF A00(int i3) {
                        return hScrollLinearLayoutManager.AHO(i3);
                    }

                    @Override // p000X.C4O8
                    public float A06(DisplayMetrics displayMetrics) {
                        C24750yX.A0G(displayMetrics, 0);
                        return 50.0f / displayMetrics.densityDpi;
                    }

                    @Override // p000X.C4O8
                    public int A07() {
                        return -1;
                    }

                    @Override // p000X.C4O8
                    public int A0B(View view, int i3) {
                        C24750yX.A0G(view, 0);
                        return super.A0B(view, i3);
                    }
                };
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return hScrollLinearLayoutManager;
            case 1099:
                return AbstractC194799Gt.A00(c45u);
            case 1100:
                return new R3L();
            case 1101:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                R3M r3m = new R3M();
                r3m.A00 = fbUserSessionA0A8;
                r3m.A02 = new CopyOnWriteArraySet();
                r3m.A01 = new C53396QFl(r3m);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r3m;
            case 1102:
                return new C51536Ov0();
            case 1103:
                return new QHU();
            case 1104:
                return new C54046Qn1();
            case 1105:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                C54376R3b c54376R3b = new C54376R3b();
                c54376R3b.A04 = c1AeA0D6;
                c54376R3b.A0A = C273518x.A00(147540);
                InterfaceC76673fl interfaceC76673fl5 = c1AeA0D6.A00.A00;
                c54376R3b.A03 = C273318u.A03(interfaceC76673fl5, 148562);
                c54376R3b.A05 = C273518x.A00(148560);
                c54376R3b.A07 = AbstractC165607oQ.A0O();
                c54376R3b.A08 = C273518x.A00(132848);
                c54376R3b.A09 = C273518x.A00(132858);
                c54376R3b.A0C = C273518x.A00(147541);
                c54376R3b.A02 = C273318u.A03(interfaceC76673fl5, 69306);
                c54376R3b.A06 = C273518x.A00(65725);
                c54376R3b.A0B = C273518x.A00(65750);
                c54376R3b.A0D = C273518x.A00(147542);
                c54376R3b.A01 = C273318u.A03(interfaceC76673fl5, 82073);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54376R3b;
            case 1106:
                return P0A.A00(c45u);
            case 1107:
                C42F c42f = (C42F) C272118f.A01(147542);
                Context context5 = c42f.A01;
                C42A c42a = c42f.A05;
                C0Js c0Js = c42f.A03;
                InterfaceC17960lN interfaceC17960lN = c42f.A02;
                C42D c42d = c42f.A06;
                ScheduledExecutorService scheduledExecutorService3 = c42f.A00;
                C51717Oym c51717Oym = new C51717Oym();
                c51717Oym.A04 = c42f;
                c51717Oym.A01 = context5;
                c51717Oym.A05 = c42a;
                c51717Oym.A02 = interfaceC17960lN;
                c51717Oym.A07 = c42d;
                c51717Oym.A03 = c0Js;
                c51717Oym.A08 = scheduledExecutorService3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51717Oym;
            case 1108:
                C0Js c0Js2 = (C0Js) C272118f.A01(65750);
                C52435PnG c52435PnG = new C52435PnG();
                c52435PnG.A01 = AnonymousClass001.A0w();
                c52435PnG.A00 = c0Js2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52435PnG;
            case 1109:
                InterfaceC17960lN interfaceC17960lN2 = (InterfaceC17960lN) C272118f.A01(131160);
                C0Js c0Js3 = (C0Js) C272118f.A01(65750);
                C52435PnG c52435PnG2 = (C52435PnG) C272118f.A01(148564);
                QWt qWt = (QWt) C272118f.A01(148566);
                C53564QOg c53564QOg = new C53564QOg();
                c53564QOg.A0A = AnonymousClass001.A0t();
                c53564QOg.A09 = C18N.A11();
                c53564QOg.A07 = interfaceC17960lN2;
                c53564QOg.A08 = c0Js3;
                c53564QOg.A04 = c52435PnG2;
                c53564QOg.A06 = qWt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c53564QOg;
            case 1110:
                return AbstractC52923Pvl.A00();
            case 1111:
                return new QWt();
            case 1112:
                ScheduledExecutorService scheduledExecutorService4 = (ScheduledExecutorService) C272118f.A01(16431);
                Context context6 = (Context) AbstractC272018e.A06(66026);
                C53564QOg c53564QOg2 = (C53564QOg) AbstractC272018e.A06(148565);
                BleScanOperation bleScanOperation = new BleScanOperation();
                bleScanOperation.A03 = scheduledExecutorService4;
                bleScanOperation.A00 = context6;
                bleScanOperation.A02 = c53564QOg2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bleScanOperation;
            case 1113:
                return new FBPrivacyPermissionLastLookupStore();
            case 1114:
                PrivacyPermissionSnapshotsLoggerController privacyPermissionSnapshotsLoggerController = new PrivacyPermissionSnapshotsLoggerController();
                privacyPermissionSnapshotsLoggerController.A01 = C271818c.A00(148569);
                privacyPermissionSnapshotsLoggerController.A00 = new C271918d((InterfaceC76673fl) null, 148571);
                privacyPermissionSnapshotsLoggerController.A02 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return privacyPermissionSnapshotsLoggerController;
            case 1115:
                C52596Pq3 c52596Pq3 = new C52596Pq3();
                c52596Pq3.A03 = C52596Pq3.class.getCanonicalName();
                c52596Pq3.A00 = C271818c.A00(148569);
                C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
                c52596Pq3.A01 = c45u.BBz();
                Context context7 = (Context) c271918d.get();
                PrivacyPermissionStatusesFetcher privacyPermissionStatusesFetcher = new PrivacyPermissionStatusesFetcher();
                privacyPermissionStatusesFetcher.A00 = context7;
                privacyPermissionStatusesFetcher.A01 = context7.getPackageName();
                c52596Pq3.A02 = privacyPermissionStatusesFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52596Pq3;
            default:
                throw AnonymousClass001.A0T(AnonymousClass000.A00(5).concat(String.valueOf(i2)));
        }
    }

    public static Object A01(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 279:
                return new PzW();
            case 280:
                return new C53045Pzh();
            case 281:
                return new UploadContactsSettingsIntentHandler();
            case 282:
                return new PzV();
            case 283:
                return new PzR();
            case 284:
                return new C53043Pzf();
            case 285:
                return new PzY();
            case 286:
                return new PzX();
            case 287:
                return new C53042Pze();
            case 288:
                return new PzT();
            case 289:
                return new C53041Pzd();
            case 290:
                return new Q18();
            case 291:
                return new DogfoodingAssistantBottomSheetIntentHandler();
            case 292:
                return new C53050Pzn();
            case 293:
                return new Q15();
            case 294:
                return new C53051Pzo();
            case 295:
                return new MarketingMessagePushReminderDeepLinkHandler();
            case 296:
                return new C53052Pzp();
            case 297:
                return new Pzq();
            case 298:
                return new C53053Pzr();
            case 299:
                return new Q17();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return new C53054Pzs();
            case 301:
                return new C53055Pzt();
            case 302:
                return new C53056Pzu();
            case 303:
                return new Q2o();
            case 304:
                return new LeadIntentDetectionIntentHandler();
            case 305:
                return new C53057Pzv();
            case 306:
                return new C53117Q2n();
            case 307:
                return new C53058Pzw();
            case 308:
                return new C53059Pzx();
            case 309:
                return new C53060Pzy();
            case 310:
                return new PrivacyCheckupIntentHandler();
            case 311:
                return new C53078Q0y();
            case 312:
                return new C53061Pzz();
            case 313:
                return new Q00();
            case 314:
                return new Q01();
            case 315:
                return new Q02();
            case 316:
                return new Q03();
            case 317:
                return new Q04();
            case 318:
                return new Q05();
            case 319:
                return new Q06();
            case 320:
                return new Q07();
            case 321:
                return new Q08();
            case 322:
                return new Q09();
            case 323:
                return new Q0A();
            case 324:
                return new Q0B();
            case 325:
                return new Q0C();
            case 326:
                return new Q0D();
            case 327:
                return new Q0E();
            case 328:
                return new Q0F();
            case 329:
                return new LocationSharingUriIntentHandler();
            case 330:
                return new MetaAiTaskResponseIntentHandler();
            case 331:
                return new Q0R();
            case 332:
                return new Q0G();
            case 333:
                return new FamilyCenterIntentHandler();
            case 334:
                return new Q0I();
            case 335:
                return new InboxFollowupAppStateTrackerAppJob();
            case 336:
                return new C53075Q0u();
            case 337:
                return new C53077Q0x();
            case 338:
                return new Q14();
            case 339:
                return new Q0V();
            case 340:
                return new Q0U();
            case 341:
                return new Q0T();
            case 342:
                return new Q0K();
            case 343:
                return new Q0L();
            case 344:
                return new FxCalSettingsIntentHandler();
            case 345:
                return new TYIRedirectUrlHandler();
            case 346:
                return new Q0O();
            case 347:
                return new Q0P();
            case 348:
                return new Q13();
            case 349:
                return new Q19();
            case 350:
                return new Q0S();
            case 351:
                return new C53076Q0w();
            case 352:
                return new Q1A();
            case 353:
                return new C53074Q0t();
            case 354:
                return new C53073Q0s();
            case 355:
                return new C53063Q0b();
            case 356:
                return new C53072Q0r();
            case 357:
                return new C53071Q0q();
            case 358:
                return new Q0W();
            case 359:
                return new C53067Q0g();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new ChatHistoryDeletionIntentHandler();
            case 361:
                return new Q0Z();
            case 362:
                return new Q0Y();
            case 363:
                return new Q0X();
            case 364:
                return new C53070Q0p();
            case 365:
                return new GroupsTabIntentHandler();
            case 366:
                return new Q0m();
            case 367:
                return new ActiveNowTabIntentHandler();
            case 368:
                return new ChatHistoryDeletionNuxDeeplinkHandler();
            case 369:
                return new C53068Q0k();
            case 370:
                return new C53066Q0f();
            case 371:
                return new HorizonAccountLinkDeepLinkHandler();
            case 372:
                return new C53069Q0l();
            case 373:
                return new Q1T();
            case 374:
                return new MontageAudiencePickerIntentHandler();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new Q1B();
            case 376:
                return new Q1C();
            case 377:
                return new C53093Q1n();
            case 378:
                return new Q1D();
            case 379:
                return new Q1E();
            case 380:
                return new Q1F();
            case 381:
                return new Q1G();
            case 382:
                return new C53092Q1m();
            case 383:
                return new Q1H();
            case 384:
                return new Q1I();
            case 385:
                return new Q1J();
            case 386:
                return new Q1K();
            case 387:
                return new C53091Q1l();
            case 388:
                return new Q1N();
            case 389:
                return new Q1O();
            case 390:
                return new Q1P();
            case 391:
                return new C53090Q1k();
            case 392:
                return new C53089Q1j();
            case 393:
                return new C53088Q1i();
            case 394:
                return new C53087Q1h();
            case 395:
                return new C53086Q1g();
            case 396:
                return new C53085Q1f();
            case 397:
                return new C53084Q1e();
            case 398:
                return new C53083Q1d();
            case 399:
                return new C53082Q1c();
            case 400:
                return new C53081Q1b();
            case 401:
                return new C53080Q1a();
            case 402:
                return new Q1Z();
            case 403:
                return new Q1Y();
            case 404:
                return new Q1X();
            case 405:
                return new Q1W();
            case 406:
                return new Q1V();
            case 407:
                return new Q1U();
            case 408:
                return new Q1Q();
            case 409:
                return new C53104Q1z();
            case 410:
                return new Q27();
            case 411:
                return new C146576sn();
            case 412:
                return new Q26();
            case 413:
                return new C53103Q1y();
            case 414:
                return new Q25();
            case 415:
                return new Q23();
            case 416:
                return new Q22();
            case 417:
                return new NotificationEngineOpenPathPushNotificationCleaner();
            case 418:
                return new Q20();
            case 419:
                return new C53102Q1x();
            case 420:
                return new Q21();
            case 421:
                return new C53100Q1v();
            case 422:
                return new C53094Q1o();
            case 423:
                return new C53095Q1p();
            case 424:
                return new C53096Q1q();
            case 425:
                return new C53097Q1r();
            case 426:
                return new Q1s();
            case 427:
                return new C53098Q1t();
            case 428:
                return new BurnerIntentHandler();
            case 429:
                return new C53108Q2d();
            case 430:
                return new C53106Q2b();
            case 431:
                return new Q29();
            case 432:
                return new Q2A();
            case 433:
                return new Q2D();
            case 434:
                return new Q2E();
            case 435:
                return new Q2F();
            case 436:
                return new Q2Z();
            case 437:
                return new Q2G();
            case 438:
                return new Q2H();
            case 439:
                return new C53109Q2e();
            case 440:
                return new Q2J();
            case 441:
                return new Q2K();
            case 442:
                return new Q2L();
            case 443:
                return new C53107Q2c();
            case 444:
                return new BusinessInboxFAQIntentHandler();
            case 445:
                return new Q2N();
            case 446:
                return new BiiMAutoReplyIntentHandler();
            case 447:
                return new NotificationUnmuteIntentHandler();
            case 448:
                return new Q2P();
            case 449:
                return new Q2Q();
            case 450:
                return new PrivateReplyTabIntentHandler();
            case 451:
                return new Q2S();
            case 452:
                return new BusinessToolsTabIntentHandler();
            case 453:
                return new Q2U();
            case 454:
                return new Q2V();
            case 455:
                return new C53115Q2k();
            case 456:
                return new C53112Q2h();
            case 457:
                return new C53110Q2f();
            case 458:
                return new C53114Q2j();
            case 459:
                return new C53113Q2i();
            case 460:
                return new C53105Q2a();
            case 461:
                return new C53133Q3m();
            case 462:
                return new Q3R();
            case 463:
                return new Q3Z();
            case 464:
                return new C53128Q3h();
            case 465:
                return new C53126Q3f();
            case 466:
                return new C53125Q3e();
            case 467:
                return new Q3Y();
            case 468:
                return new C53129Q3i();
            case 469:
                return new C53119Q2q();
            case 470:
                return new Q2r();
            case 471:
                return new Q3V();
            case 472:
                return new Q3Q();
            case 473:
                return new Q3P();
            case 474:
                return new C53132Q3l();
            case 475:
                return new BestPracticesQPIntentHandler();
            case 476:
                return new BiimAutoPinQPUnpinIntentHandler();
            case 477:
                return new BiiMManualPinQPPinIntentHandler();
            case 478:
                return new PollsDiscoverabilityQPIntentHandler();
            case 479:
                return new ShowChannelInPersonalInboxIntentHandler();
            case 480:
                return new Q2x();
            case 481:
                return new C53131Q3k();
            case 482:
                return new C53120Q2y();
            case 483:
                return new MessengerPublicIdentityUsernamesUpsellNuxIntentHandler();
            case 484:
                return new C53122Q3b();
            case 485:
                return new QrCodeIntentHandler();
            case 486:
                return new C53124Q3d();
            case 487:
                return new Q31();
            case 488:
                return new Q32();
            case 489:
                return new Q33();
            case 490:
                return new C53130Q3j();
            case 491:
                return new Q3X();
            case 492:
                return new C53127Q3g();
            case 493:
                return new FxFetaTosSheetIntentHandler();
            case 494:
                return new Q35();
            case 495:
                return new C53121Q3a();
            case 496:
                return new Q36();
            case 497:
                return new Q37();
            case 498:
                return new Q38();
            case 499:
                return new C53123Q3c();
            case 500:
                return new Q3W();
            case 501:
                return new QuicksnapIntentHandler();
            case 502:
                return new Q3A();
            case 503:
                return new Q3B();
            case 504:
                return new Q3T();
            case 505:
                return new Q3S();
            case 506:
                return new Q3O();
            case 507:
                return new Q3C();
            case 508:
                return new Q3D();
            case 509:
                return new Q3E();
            case 510:
                return new Q3F();
            case 511:
                return new Q3G();
            case 512:
                return new Q3H();
            case 513:
                return new Q3I();
            case 514:
                return new Q3J();
            case 515:
                return new Q3K();
            case 516:
                return new Q3L();
            case 517:
                return new Q3M();
            case 518:
                return new Q3N();
            case 519:
                return new Q73();
            case 520:
                return new SupportHomeControllerDeeplinkHandler();
            case 521:
                return new C53134Q3n();
            case 522:
                return new C53147Q4a();
            case 523:
                return new Q4S();
            case 524:
                return new C53155Q4j();
            case 525:
                return new C53154Q4i();
            case 526:
                return new Q4L();
            case 527:
                return new C53135Q3o();
            case 528:
                return new C53136Q3p();
            case 529:
                return new Q4T();
            case 530:
                return new C53137Q3q();
            case 531:
                return new C53149Q4c();
            case 532:
                return new C53138Q3r();
            case 533:
                return new Q4U();
            case 534:
                return new Q4K();
            case 535:
                return new Q4J();
            case 536:
                return new C53153Q4h();
            case 537:
                return new Q4I();
            case 538:
                return new MessengerReshareHubIntentHandler();
            case 539:
                return new C53152Q4f();
            case 540:
                return new C53139Q3s();
            case 541:
                return new Q4V();
            case 542:
                return new SecretConversationsEducationNUXDeeplinkIntentHandler();
            case 543:
                return new Q4O();
            case 544:
                return new Q4W();
            case 545:
                return new Q4A();
            case 546:
                return new C53141Q3u();
            case 547:
                return new Q4H();
            case 548:
                return new Q4G();
            case 549:
                return new C53142Q3v();
            case 550:
                return new Q4F();
            case 551:
                return new C53143Q3w();
            case 552:
                return new Q4E();
            case 553:
                return new C53144Q3x();
            case 554:
                return new Q4N();
            case 555:
                return new Q4X();
            case 556:
                return new Q4R();
            case 557:
                return new C53151Q4e();
            default:
                return A00(i, i2, c45u, obj);
        }
    }

    public static Object A02(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 158:
                return new C52992Pwu();
            case 159:
                return new C52996Pwy();
            case 160:
                return new Px4();
            case 161:
                return new Px0();
            case 162:
                return new C52993Pwv();
            case 163:
                return new C52994Pww();
            case 164:
                return new C52997Pwz();
            case 165:
                return new C6IY();
            case 166:
                return new C52995Pwx();
            case 167:
                return new Px3();
            case 168:
                return new Px1();
            case 169:
                return new Px7();
            case 170:
                return new PxG();
            case 171:
                return new PxE();
            case 172:
                return new PxC();
            case 173:
                return new Px8();
            case 174:
                return new Px9();
            case 175:
                return new PxN();
            case 176:
                return new C5YY();
            case 177:
                return new C53000Pxc();
            case 178:
                return new C53005Pxh();
            case 179:
                return new MessengerAccountThemePickerDeeplinkHandler();
            case 180:
                return new C53015Pxu();
            case 181:
                return new SwitchAccountIntentHandler();
            case 182:
                return new C53007Pxk();
            case 183:
                return new PushToSessionDeepLink();
            case 184:
                return new Pxi();
            case 185:
                return new C53014Pxr();
            case 186:
                return new C53013Pxq();
            case 187:
                return new C53012Pxp();
            case 188:
                return new C53016Pxw();
            case 189:
                return new C53049Pzl();
            case 190:
                return new C53018Pxy();
            case 191:
                return new C53019Pxz();
            case 192:
                return new AISearchSourceBottomSheetIntentHandler();
            case 193:
                return new PyJ();
            case 194:
                return new Py1();
            case 195:
                return new PzK();
            case 196:
                return new PyQ();
            case 197:
                return new PzJ();
            case 198:
                return new PzI();
            case 199:
                return new PyS();
            case 200:
                return new PyF();
            case 201:
                return new PzH();
            case 202:
                return new AvatarEditorDeeplinkHandler();
            case 203:
                return new PyI();
            case 204:
                return new PzG();
            case 205:
                return new Py2();
            case 206:
                return new PyN();
            case 207:
                return new AiTextCustomizationIntentHandler();
            case 208:
                return new PyM();
            case 209:
                return new Py4();
            case 210:
                return new PzF();
            case 211:
                return new PyH();
            case 212:
                return new ManageAiMemoryDeeplinkHandler();
            case 213:
                return new PyR();
            case 214:
                return new Py7();
            case 215:
                return new Py8();
            case 216:
                return new Py9();
            case 217:
                return new PzE();
            case 218:
                return new PyA();
            case 219:
                return new PzD();
            case 220:
                return new PzC();
            case 221:
                return new PyW();
            case 222:
                return new PyG();
            case 223:
                return new PyL();
            case 224:
                return new PyV();
            case 225:
                return new AvatarPrivacySettingsDeeplinkHandler();
            case 226:
                return new PyB();
            case 227:
                return new PyC();
            case 228:
                return new PyD();
            case 229:
                return new PyE();
            case 230:
                return new PyX();
            case 231:
                return new PyY();
            case 232:
                return new InboxOrderHistoryDeeplinkIntentHandler();
            case 233:
                return new C53020Pya();
            case 234:
                return new Pz1();
            case 235:
                return new PageSettingsNotificationHandler();
            case 236:
                return new PageIncomingCallNotificationIntentHandler();
            case 237:
                return new C53033Pyt();
            case 238:
                return new Pz0();
            case 239:
                return new Pz7();
            case 240:
                return new PzA();
            case 241:
                return new Pz2();
            case 242:
                return new C53021Pyd();
            case 243:
                return new Pz5();
            case 244:
                return new C53022Pye();
            case 245:
                return new C53023Pyf();
            case 246:
                return new Pyz();
            case 247:
                return new C53024Pyg();
            case 248:
                return new C53025Pyh();
            case 249:
                return new C53026Pyi();
            case 250:
                return new C53027Pyj();
            case 251:
                return new Pz6();
            case 252:
                return new MessengerCommunityCoreEventCreationIntentHandler();
            case 253:
                return new C53028Pyk();
            case 254:
                return new C53029Pyl();
            case 255:
                return new MessengerCommunitiesCCDeprecationNUXDeeplinkIntentHandler();
            case 256:
                return new C53037Pyx();
            case 257:
                return new Pz8();
            case 258:
                return new Pz4();
            case 259:
                return new Pz3();
            case 260:
                return new C53036Pyw();
            case 261:
                return new C53030Pym();
            case 262:
                return new C53032Pys();
            case 263:
                return new BizAppInboxUpsellIntentHandler();
            case 264:
                return new C53034Pyu();
            case 265:
                return new Pyo();
            case 266:
                return new PzB();
            case 267:
                return new Pyp();
            case 268:
                return new C53031Pyq();
            case 269:
                return new ChatHeadsChannelSettingsIntentHandler();
            case 270:
                return new PzL();
            case 271:
                return new PzM();
            case 272:
                return new PzN();
            case 273:
                return new C53040Pzc();
            case 274:
                return new C53039Pzb();
            case 275:
                return new C53038Pza();
            case 276:
                return new PzZ();
            case 277:
                return new PzO();
            case 278:
                return new PzP();
            default:
                return A01(i, i2, c45u, obj);
        }
    }

    public static Object A03(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 139:
                return new C52913Pvb();
            case 140:
                return new C52976Pwe();
            case 141:
                return new C52974Pwc();
            case 142:
                return new C52912Pva();
            case 143:
                return new C52916Pve();
            case 144:
                return new C52917Pvf();
            case 145:
                return new C52918Pvg();
            case 146:
                return new C52925Pvn();
            case 147:
                return new C52919Pvh();
            case 148:
                return new QE5();
            case 149:
                return new C52924Pvm();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C52921Pvj();
            case 151:
                return new C52920Pvi();
            case 152:
                return new C52928Pvq();
            case 153:
                return new QES();
            case 154:
                return new C52980Pwi();
            case 155:
                return new AccountChangeCacheCleaner();
            case 156:
                return new PxF();
            case 157:
                return new Px2();
            default:
                return A02(i, i2, c45u, obj);
        }
    }

    public static Object A04(int i, C45U c45u, Object obj) {
        int i2 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i2) {
            case 0:
                return new C52922Pvk();
            case 1:
                return new C52927Pvp();
            case 2:
                return new PxJ();
            case 3:
                return new PxA();
            case 4:
                return new PxB();
            case 5:
                return new PxV();
            case 6:
                return new C53259Q9k();
            case 7:
                return new C53017Pxx();
            case 8:
                return new PyK();
            case 9:
                return new Py5();
            case 10:
                return new PyT();
            case 11:
                return new PyU();
            case 12:
                return new C53035Pyv();
            case 13:
                return new C53047Pzj();
            case 14:
                return new C53046Pzi();
            case 15:
                return new PzU();
            case 16:
                return new C53044Pzg();
            case 17:
                return new PzS();
            case 18:
                return new C53062Q0a();
            case 19:
                return new C53065Q0e();
            case 20:
                return new C53064Q0c();
            case 21:
                return new Q2B();
            case 22:
                return new Q2C();
            case 23:
                return new Q2W();
            case 24:
                return new Q2Y();
            case 25:
                return new C53148Q4b();
            case 26:
                return new C53140Q3t();
            case 27:
                return new C53145Q3y();
            case 28:
                return new C53146Q3z();
            case 29:
                return new Q4D();
            case 30:
                return new Q4B();
            case 31:
                return new C53157Q4m();
            case 32:
                return new C53159Q4w();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C53161Q4y();
            case 34:
                return new C53162Q4z();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new Q50();
            case 36:
                return new C53177Q5r();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new Q5W();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C53166Q5d();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C53172Q5j();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C53182Q5w();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C53178Q5s();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C53174Q5m();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C53175Q5o();
            case 44:
                return new Q6Z();
            case 45:
                return new Q6Y();
            case 46:
                return new Q63();
            case 47:
                return new Q6P();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C53201Q6s();
            case 49:
                return new Q7C();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new Q7m();
            case 51:
                return new C53220Q7t();
            case 52:
                return new Q7o();
            case 53:
                return new Q7p();
            case 54:
                return new Q9I();
            case 55:
                return new Q9J();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new Q9K();
            case 57:
                return new Q9U();
            case 58:
                return new C53252Q9d();
            case 59:
                return new C53254Q9f();
            case 60:
                return new QAS();
            case 61:
                return new C53274QAa();
            case 62:
                return new N0U() { // from class: X.5ac
                    public final C273418w A00 = C273518x.A00(66303);
                    public final C36591i1 A01 = new C36591i1(C0RG.A00, null, C18M.A00(1810), false);

                    @Override // p000X.N0U
                    public void A00(String str, String str2) {
                        C24750yX.A0I(str, str2);
                        C63082tI c63082tIA05 = ((C1MV) C273418w.A0D(this.A00)).A05(this.A01);
                        C24750yX.A0C(c63082tIA05);
                        String strA03 = ((C30851Pw) C273418w.A0D(super.A00)).A03();
                        if (c63082tIA05.A0F()) {
                            c63082tIA05.A0D("data", str);
                            c63082tIA05.A0D("flags", str2);
                            c63082tIA05.A0D("device_id", strA03);
                            c63082tIA05.A09();
                        }
                    }
                };
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new C34I();
            case 64:
                return new C8Qg();
            case 65:
                return new InterfaceC93454Zf() { // from class: X.4yf
                    public static final String __redex_internal_original_name = "KeyStatsConditionalWorkerInfo";
                    public final C0M4 A00 = C273518x.A00(131091);
                    public final InterfaceC12750aj A01 = new InterfaceC12750aj() { // from class: X.4yg
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(148230);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(2290718554416090L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return C18N.A1X(C18N.A0N(this.A00), 36312312108094327L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return "KeyStatsConditionalWorker";
                    }
                };
            case 66:
                return new C42411tf();
            case 67:
                return new C69913Ie();
            case 68:
                return C32k.A00();
            case 69:
                return new TrafficTransportMonitor();
            case 70:
                return new C1070450z();
            case 71:
                return new QE2();
            case 72:
            case 74:
                return C272118f.A01(C27901Bl.A00((C02P) C272118f.A01(131141)).A00 ? 148491 : 16462);
            case 73:
                return C272118f.A01(16700);
            case 75:
                return new C473826l();
            case 76:
                AbstractC272018e.A05(148511);
                AbstractC272018e.A05(148512);
                return new C2FI(C2FF.A00, new C2FG());
            case 77:
                AbstractC272018e.A05(148513);
                AbstractC272018e.A05(148514);
                final FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(C18P.A0H());
                return new C2FT(new C4Lm() { // from class: X.2FR
                    @Override // p000X.C4Lm
                    public final boolean Cgb(C2CD c2cd) {
                        return c2cd.hashCode() % C1Vd.A00(C3FT.A00, C1CO.A08(), 200) == 0;
                    }
                }, new C2FS(fbUserSessionA0G));
            case 78:
                return new DebugImageTracker();
            case 79:
                return new C4J3() { // from class: X.5Gq
                    public static final C28051Cd A09;
                    public static final C28051Cd A0A;
                    public static final C28051Cd A0B;
                    public static final C28051Cd A0C;
                    public static final C28051Cd A0D;
                    public static final C28051Cd A0E;
                    public static final C28051Cd A0F;
                    public static final C28051Cd A0G;
                    public static final C28051Cd A0H;
                    public static final C28051Cd A0I;
                    public static final C28051Cd A0J;
                    public static final C28051Cd A0K;
                    public static final C28051Cd A0L;
                    public static final C28051Cd A0M;
                    public static final C28051Cd A0N;
                    public static final C28051Cd A0O;
                    public static final C28051Cd A0P;
                    public static final C28051Cd A0Q;
                    public static final C28051Cd A0R;
                    public final long A00;
                    public final C273418w A02;
                    public final C273418w A04;
                    public final long A07;
                    public final boolean A08;
                    public final C273418w A03 = C273518x.A00(16494);
                    public final C273418w A05 = C273518x.A00(65663);
                    public final C273418w A06 = C273518x.A00(131160);
                    public final C273418w A01 = C273518x.A00(32822);

                    static {
                        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("refetch_efficiency_qpl");
                        C24750yX.A0C(c4jcA06);
                        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
                        A0Q = c28051Cd;
                        C4JC c4jcA062 = c28051Cd.A06("tracked_state");
                        C24750yX.A0C(c4jcA062);
                        C28051Cd c28051Cd2 = (C28051Cd) c4jcA062;
                        A0P = c28051Cd2;
                        C4JC c4jcA063 = c28051Cd2.A06("cache_key");
                        C24750yX.A0C(c4jcA063);
                        A09 = (C28051Cd) c4jcA063;
                        C4JC c4jcA064 = c28051Cd2.A06("FETCH_TIME");
                        C24750yX.A0C(c4jcA064);
                        A0F = (C28051Cd) c4jcA064;
                        C4JC c4jcA065 = c28051Cd2.A06("FETCH_CONTEXT_CHAIN");
                        C24750yX.A0C(c4jcA065);
                        A0D = (C28051Cd) c4jcA065;
                        C4JC c4jcA066 = c28051Cd2.A06("IS_FETCH_A_PREFETCH");
                        C24750yX.A0C(c4jcA066);
                        A0G = (C28051Cd) c4jcA066;
                        C4JC c4jcA067 = c28051Cd2.A06("CONTENT_LENGTH");
                        C24750yX.A0C(c4jcA067);
                        A0A = (C28051Cd) c4jcA067;
                        C4JC c4jcA068 = c28051Cd2.A06("FETCH_ANALYTICS");
                        C24750yX.A0C(c4jcA068);
                        A0B = (C28051Cd) c4jcA068;
                        C4JC c4jcA069 = c28051Cd2.A06("FETCH_ENDPOINT");
                        C24750yX.A0C(c4jcA069);
                        A0E = (C28051Cd) c4jcA069;
                        C4JC c4jcA0610 = c28051Cd2.A06("FETCH_CALLING_CLASS");
                        C24750yX.A0C(c4jcA0610);
                        A0C = (C28051Cd) c4jcA0610;
                        C4JC c4jcA0611 = c28051Cd2.A06("HAS_REFETCHED");
                        C24750yX.A0C(c4jcA0611);
                        A0R = (C28051Cd) c4jcA0611;
                        C4JC c4jcA0612 = c28051Cd2.A06("REFETCH_TIME");
                        C24750yX.A0C(c4jcA0612);
                        A0O = (C28051Cd) c4jcA0612;
                        C4JC c4jcA0613 = c28051Cd2.A06("REFETCH_ENDPOINT");
                        C24750yX.A0C(c4jcA0613);
                        A0N = (C28051Cd) c4jcA0613;
                        C4JC c4jcA0614 = c28051Cd2.A06("REFETCH_DURATION");
                        C24750yX.A0C(c4jcA0614);
                        A0M = (C28051Cd) c4jcA0614;
                        C4JC c4jcA0615 = c28051Cd2.A06("REFETCH_CONTEXT_CHAIN");
                        C24750yX.A0C(c4jcA0615);
                        A0K = (C28051Cd) c4jcA0615;
                        C4JC c4jcA0616 = c28051Cd2.A06("REFETCH_ANALYTICS");
                        C24750yX.A0C(c4jcA0616);
                        A0I = (C28051Cd) c4jcA0616;
                        C4JC c4jcA0617 = c28051Cd2.A06("IS_REFFETCH_A_PREFETCH");
                        C24750yX.A0C(c4jcA0617);
                        A0H = (C28051Cd) c4jcA0617;
                        C4JC c4jcA0618 = c28051Cd2.A06("CALLING_CLASS");
                        C24750yX.A0C(c4jcA0618);
                        A0J = (C28051Cd) c4jcA0618;
                        C4JC c4jcA0619 = c28051Cd2.A06("REFETCH_COUNT");
                        C24750yX.A0C(c4jcA0619);
                        A0L = (C28051Cd) c4jcA0619;
                    }

                    {
                        C273418w c273418wA00 = C273518x.A00(131091);
                        this.A02 = c273418wA00;
                        this.A04 = C273318u.A00(131137);
                        this.A08 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36312419479721121L);
                        this.A07 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).AxJ(36593894456559502L, TimeUnit.DAYS.toMillis(3L));
                        this.A00 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).AxJ(36593894456493965L, 30L);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:47:0x01de A[Catch: all -> 0x0280, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x002c, B:10:0x004a, B:12:0x0056, B:15:0x0083, B:18:0x00b6, B:21:0x00c9, B:23:0x00dc, B:26:0x00f7, B:29:0x011a, B:32:0x012d, B:57:0x025c, B:59:0x0279, B:60:0x027d, B:56:0x0259, B:33:0x0158, B:34:0x015e, B:36:0x0173, B:38:0x017d, B:40:0x019e, B:43:0x01b8, B:44:0x01c6, B:45:0x01cc, B:47:0x01de, B:49:0x01f4, B:52:0x023f, B:54:0x024f, B:55:0x0254), top: B:66:0x0003 }] */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x0254 A[Catch: all -> 0x0280, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x002c, B:10:0x004a, B:12:0x0056, B:15:0x0083, B:18:0x00b6, B:21:0x00c9, B:23:0x00dc, B:26:0x00f7, B:29:0x011a, B:32:0x012d, B:57:0x025c, B:59:0x0279, B:60:0x027d, B:56:0x0259, B:33:0x0158, B:34:0x015e, B:36:0x0173, B:38:0x017d, B:40:0x019e, B:43:0x01b8, B:44:0x01c6, B:45:0x01cc, B:47:0x01de, B:49:0x01f4, B:52:0x023f, B:54:0x024f, B:55:0x0254), top: B:66:0x0003 }] */
                    @Override // p000X.C4J3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public synchronized void CH5(CallerContext callerContext, C2CD c2cd, int i3, boolean z, boolean z2) {
                        C24750yX.A0G(c2cd, 0);
                        if (this.A08) {
                            InterfaceC90034Hy interfaceC90034HyAm0 = ((C4KP) C273418w.A0D(this.A01)).Am0(c2cd, callerContext);
                            C273418w c273418w = this.A05;
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c273418w);
                            C28051Cd c28051Cd = A09;
                            if (fbSharedPreferencesA0B.BRj(c28051Cd)) {
                                C0M4 c0m4 = this.A06.A00;
                                long jA0F = C18P.A0F(c0m4);
                                C1BN.A09();
                                FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c273418w);
                                C28051Cd c28051Cd2 = A0F;
                                if (jA0F - fbSharedPreferencesA0B2.AxM(c28051Cd2, 0L) <= this.A07) {
                                    String strA0q = AbstractC93754aD.A0q(C273418w.A0B(c273418w), c28051Cd);
                                    C24750yX.A0F(interfaceC90034HyAm0);
                                    if (strA0q.equals(interfaceC90034HyAm0.toString())) {
                                        if (!C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                            throw C18N.A0k();
                                        }
                                        C48c c48cEdit = C273418w.A0B(c273418w).edit();
                                        C28051Cd c28051Cd3 = A0L;
                                        C18O.A1H(c48cEdit, c28051Cd3, C273418w.A0B(c273418w).Atr(c28051Cd3, 0));
                                        FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(c273418w);
                                        C28051Cd c28051Cd4 = A0O;
                                        if (!fbSharedPreferencesA0B3.BRj(c28051Cd4)) {
                                            C48c c48cEdit2 = C273418w.A0B(c273418w).edit();
                                            c48cEdit2.CkF(A0J, callerContext.A0G());
                                            C28051Cd c28051Cd5 = A0I;
                                            String str = callerContext.A02;
                                            if (str == null) {
                                                str = XplatRemoteAsset.UNKNOWN;
                                            }
                                            c48cEdit2.CkF(c28051Cd5, str);
                                            C18P.A13(c0m4, c48cEdit2.putBoolean(A0H, z), c28051Cd4);
                                        }
                                    }
                                } else {
                                    if (!C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                        throw AnonymousClass001.A0P("Check failed.");
                                    }
                                    EventBuilder eventBuilderMarkEventBuilder = C273418w.A0C(this.A03).markEventBuilder(46399490, "refetch_efficiency");
                                    EventBuilder eventBuilderAnnotate = eventBuilderMarkEventBuilder.annotate("FETCH_TIME", C273418w.A0B(c273418w).AxM(c28051Cd2, 0L));
                                    String strBGH = C273418w.A0B(c273418w).BGH(A0D);
                                    if (strBGH == null) {
                                        strBGH = "";
                                    }
                                    EventBuilder eventBuilderAnnotate2 = eventBuilderAnnotate.annotate("FETCH_CONTEXT_CHAIN", strBGH).annotate("IS_FETCH_A_PREFETCH", C273418w.A0B(c273418w).Ac7(A0G, false)).annotate("CONTENT_LENGTH", C273418w.A0B(c273418w).AxM(A0A, 0L));
                                    String strBGH2 = C273418w.A0B(c273418w).BGH(A0B);
                                    if (strBGH2 == null) {
                                        strBGH2 = "";
                                    }
                                    EventBuilder eventBuilderAnnotate3 = eventBuilderAnnotate2.annotate("FETCH_ANALYTICS", strBGH2);
                                    String strBGH3 = C273418w.A0B(c273418w).BGH(A0E);
                                    if (strBGH3 == null) {
                                        strBGH3 = "";
                                    }
                                    eventBuilderAnnotate3.annotate("FETCH_ENDPOINT", strBGH3);
                                    FbSharedPreferences fbSharedPreferencesA0B4 = C273418w.A0B(c273418w);
                                    C28051Cd c28051Cd6 = A0O;
                                    if (fbSharedPreferencesA0B4.BRj(c28051Cd6)) {
                                        EventBuilder eventBuilderAnnotate4 = eventBuilderMarkEventBuilder.annotate("REFETCH_TIME", C273418w.A0B(c273418w).AxM(c28051Cd6, 0L));
                                        String strBGH4 = C273418w.A0B(c273418w).BGH(A0N);
                                        if (strBGH4 == null) {
                                            strBGH4 = "";
                                        }
                                        EventBuilder eventBuilderAnnotate5 = eventBuilderAnnotate4.annotate("REFETCH_ENDPOINT", strBGH4).annotate("REFETCH_DURATION", C273418w.A0B(c273418w).AxM(A0M, 0L));
                                        String strBGH5 = C273418w.A0B(c273418w).BGH(A0K);
                                        if (strBGH5 == null) {
                                            strBGH5 = "";
                                        }
                                        EventBuilder eventBuilderAnnotate6 = eventBuilderAnnotate5.annotate("REFETCH_CONTEXT_CHAIN", strBGH5);
                                        String strBGH6 = C273418w.A0B(c273418w).BGH(A0I);
                                        eventBuilderAnnotate6.annotate("REFETCH_ANALYTICS", strBGH6 != null ? strBGH6 : "").annotate("IS_REFFETCH_A_PREFETCH", C273418w.A0B(c273418w).Ac7(A0H, false)).annotate("HAS_REFETCHED", true).annotate("REFETCH_COUNT", C273418w.A0B(c273418w).Atr(A0L, 0));
                                    } else {
                                        eventBuilderMarkEventBuilder.annotate("HAS_REFETCHED", false);
                                    }
                                    eventBuilderMarkEventBuilder.report();
                                    C48c c48cEdit3 = C273418w.A0B(c273418w).edit();
                                    c48cEdit3.Cph(A0P);
                                    c48cEdit3.commit();
                                    if (C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                        throw AnonymousClass001.A0P("Check failed.");
                                    }
                                    C24750yX.A0F(interfaceC90034HyAm0);
                                    long j = i3;
                                    if (!C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                        throw AnonymousClass001.A0P("Check failed.");
                                    }
                                    if (((Random) C273418w.A0D(this.A04)).nextInt() % this.A00 == 0) {
                                        long jA00 = C273418w.A00(this.A06);
                                        String strA01 = C19510oB.A01();
                                        C48c c48cEdit4 = C273418w.A0B(c273418w).edit();
                                        c48cEdit4.CkF(c28051Cd, interfaceC90034HyAm0.toString());
                                        c48cEdit4.CkF(A0C, callerContext.A0G());
                                        c48cEdit4.CkF(A0D, String.valueOf(callerContext.A01));
                                        c48cEdit4.CkB(A0F, jA00);
                                        C48c c48cPutBoolean = c48cEdit4.putBoolean(A0G, z);
                                        c48cPutBoolean.CkB(A0A, j);
                                        c48cPutBoolean.CkF(A0E, strA01);
                                        C28051Cd c28051Cd7 = A0B;
                                        String str2 = callerContext.A02;
                                        if (str2 == null) {
                                            str2 = XplatRemoteAsset.UNKNOWN;
                                        }
                                        c48cPutBoolean.CkF(c28051Cd7, str2);
                                        c48cPutBoolean.commit();
                                        if (!C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                        }
                                    }
                                }
                            } else {
                                C24750yX.A0F(interfaceC90034HyAm0);
                                long j2 = i3;
                                if (!C273418w.A0B(c273418w).BRj(c28051Cd)) {
                                }
                            }
                        }
                    }
                };
            case 80:
                return new Object() { // from class: X.2FU
                    public final C2F0 A00;
                    public final InterfaceC90384Js A01;
                    public final InterfaceC88864Cj A02;
                    public final InterfaceC88864Cj A03 = (InterfaceC88864Cj) C272118f.A01(32787);
                    public final C2DE A04;

                    {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        this.A04 = (C2DE) AbstractC272018e.A08(contextA00, null, 32808);
                        this.A01 = (InterfaceC90384Js) C272118f.A01(32820);
                        this.A00 = (C2F0) C272118f.A01(32818);
                        this.A02 = (InterfaceC88864Cj) C272118f.A01(32833);
                    }
                };
            case 81:
                return true;
            case 82:
                return new ForegroundLocationFrameworkController();
            case 83:
                return new AbstractC62102rf() { // from class: X.2qd
                    public final C273418w A00 = C273518x.A00(147541);
                    public final int A01;

                    {
                        C272118f.A01(147540);
                        this.A01 = C61442qW.A00();
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
                        C24750yX.A0G(httpResponse, 0);
                        C24750yX.A0G(httpContext, 1);
                        super.ClJ(httpResponse, httpContext);
                        if (this.A01 == 0) {
                            return;
                        }
                        try {
                            C42H c42h = (C42H) this.A00.A00.get();
                            C61462qZ c61462qZ = super.A00;
                            C24750yX.A0C(c61462qZ);
                            synchronized (c42h) {
                                c42h.A02.put(c61462qZ.A04, new C42J(c61462qZ, ((InterfaceC17960lN) c42h.A01.A00.get()).now()));
                            }
                        } catch (Exception unused) {
                        }
                    }
                };
            case 84:
                return new C61442qW();
            case 85:
                return new C42H();
            case 86:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                C0Js c0Js = (C0Js) C272118f.A01(65751);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16427);
                return new C42F(contextA00, interfaceC17960lN, c0Js, C59512ms.A00(contextA00), (C42B) AbstractC272018e.A06(131239), (C42A) C272118f.A01(147544), new C42D(interfaceC17960lN, c0Js, ((AnonymousClass429) C272118f.A01(147543)).A00), new C42E((InterfaceC12540aG) C272118f.A01(16518)), scheduledExecutorService);
            case 87:
                return new AnonymousClass429(300000L);
            case 88:
                return new C42A(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
            case 89:
                return new C42G(C59512ms.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02), (C59522mu) C272118f.A01(65625), (C42F) C272118f.A01(147542), (AnonymousClass429) C272118f.A01(147543));
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new C53048Pzk();
            case 91:
                return new C53118Q2p();
            case 92:
                return new Q3U();
            case 93:
                return new Q1L();
            case 94:
                return new Q1M();
            case 95:
                return new Q2I();
            case 96:
                return new C53111Q2g();
            case 97:
                return new C53156Q4l();
            case 98:
                return new Q5J();
            case 99:
                return new QXE();
            case 100:
                return new C110495Fz();
            case 101:
                return new C53101Q1w();
            case 102:
                return new Q9F();
            case 103:
                return new C119025j1();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new QXY();
            case 105:
                return new C53677QWj();
            case 106:
                return AbstractC50941OhN.A00((FbUserSession) obj);
            case 107:
                return new C115155bM();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return new C115115bI();
            case 109:
                return new C115145bL();
            case 110:
                return new C103434sb();
            case 111:
                return new C115195bQ();
            case 112:
                return new C115185bP();
            case 113:
                return new C115165bN();
            case 114:
                return new Object() { // from class: X.5bO
                    public final C02S A00 = (C02S) C272118f.A01(131140);
                };
            case 115:
                return new C115215bS();
            case 116:
                return new C115205bR();
            case 117:
                return new C115135bK();
            case 118:
                return new C6JG();
            case 119:
                return new C117345fP();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new C51072OjZ();
            case 121:
                return new C51113OkJ();
            case 122:
                return new C51107OkD();
            case 123:
                return new C51110OkG();
            case 124:
                return C272118f.A01(147576);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return new C51106OkC();
            case 126:
                return new C51120OkQ();
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return new HWK();
            case 128:
                return new Q82();
            case 129:
                return new C53377QEn();
            case 130:
                return P0C.A00(obj);
            case 131:
                return P0F.A00(obj);
            case 132:
                return C58518TKo.A00();
            case 133:
                return P0D.A00(obj);
            case 134:
                return P0E.A00(obj);
            case 135:
                return new Kaleidoscope();
            case 136:
                return new Q62();
            case 137:
                return new C52915Pvd();
            case 138:
                return new C52914Pvc();
            default:
                return A03(i2, i, c45u, obj);
        }
    }
}
