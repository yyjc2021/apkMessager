package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagecustomcommand.data.ThreadSettingsAiPageCustomCommandLoader;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.pageinfoloader.MessengerThreadSettingsPageInfoData;
import com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData;
import com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData;
import com.facebook.messaging.communitymessaging.plugins.events.secondarydata.eventsdata.EventsData;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.communitydata.ChannelCommunityData;
import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata.ThreadSettingsMuteData;
import com.facebook.messaging.payments.plugins.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsdata.MarketplaceCallingThreadSettingData;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata.RestrictThreadSettingsData;
import com.facebook.messenger.neue.settings.avatar.plugins.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.thread.settings.ThreadSettingsNamojiDataLoader;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MWS {
    public C47702Mmm A00;

    /* JADX WARN: Removed duplicated region for block: B:358:0x031a A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0357 A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x03ac A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x041f A[Catch: all -> 0x0668, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0425 A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0474 A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x04c6 A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x04fd A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x054f A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x058a A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x05f3 A[Catch: all -> 0x0668, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x05f9 A[Catch: all -> 0x0668, TRY_LEAVE, TryCatch #1 {all -> 0x0668, blocks: (B:250:0x0015, B:252:0x001d, B:254:0x002c, B:480:0x0660, B:481:0x0663, B:255:0x002f, B:257:0x0035, B:259:0x0044, B:260:0x0047, B:262:0x004f, B:268:0x0071, B:269:0x0074, B:271:0x007a, B:302:0x0133, B:303:0x0136, B:305:0x013c, B:328:0x01e1, B:329:0x01e4, B:331:0x01ea, B:355:0x0311, B:356:0x0314, B:358:0x031a, B:370:0x034e, B:371:0x0351, B:373:0x0357, B:389:0x03a3, B:390:0x03a6, B:392:0x03ac, B:401:0x041c, B:402:0x041f, B:404:0x0425, B:420:0x046b, B:421:0x046e, B:423:0x0474, B:428:0x04bd, B:429:0x04c0, B:431:0x04c6, B:439:0x04f4, B:440:0x04f7, B:442:0x04fd, B:447:0x0546, B:448:0x0549, B:450:0x054f, B:454:0x0581, B:455:0x0584, B:457:0x058a, B:466:0x05f0, B:467:0x05f3, B:469:0x05f9, B:476:0x0659, B:253:0x0025, B:478:0x065e, B:258:0x003d, B:263:0x0057, B:265:0x0063, B:267:0x0067, B:272:0x0082, B:275:0x008a, B:277:0x0090, B:278:0x00b5, B:291:0x00e8, B:293:0x00eb, B:295:0x0119, B:294:0x00f4, B:474:0x064f, B:306:0x0144, B:308:0x014a, B:310:0x016b, B:312:0x0171, B:314:0x0175, B:322:0x01cf, B:326:0x01d9, B:325:0x01d7, B:321:0x01cd, B:327:0x01de, B:317:0x017c, B:319:0x0184, B:332:0x01f2, B:334:0x01f8, B:336:0x0205, B:351:0x02fb, B:348:0x028d, B:352:0x0300, B:354:0x030c, B:340:0x021a, B:342:0x0220, B:345:0x0233, B:353:0x0306, B:359:0x0322, B:361:0x0326, B:363:0x032a, B:365:0x0330, B:367:0x0339, B:369:0x0349, B:374:0x035f, B:376:0x0363, B:378:0x0367, B:380:0x0371, B:386:0x037e, B:388:0x0387, B:393:0x03b4, B:395:0x03b8, B:397:0x03be, B:399:0x040d, B:400:0x0414, B:405:0x042d, B:410:0x0444, B:412:0x044a, B:414:0x044e, B:416:0x0452, B:418:0x0456, B:419:0x045a, B:424:0x047c, B:427:0x048e, B:432:0x04ce, B:434:0x04d2, B:436:0x04d9, B:438:0x04ed, B:443:0x0505, B:446:0x0511, B:451:0x0557, B:453:0x055b, B:458:0x0592, B:460:0x0596, B:462:0x059c, B:464:0x05e2, B:465:0x05e8, B:470:0x0601, B:472:0x0646, B:475:0x0650), top: B:488:0x0015, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(ThreadSummary threadSummary, User user) {
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        GroupApprovalInfo groupApprovalInfo;
        ImmutableList immutableList;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        Executor executorA17;
        ListenableFuture listenableFuture;
        C4LW c30616EWi;
        String str;
        boolean zA1X;
        boolean z;
        LG9 lg9 = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = lg9.A0I;
        c1ye.A05("messaging.threadsettings.secondarydata.ThreadSettingsSecondaryDataInterfaceSpec", "onThreadUpdated");
        try {
            try {
                if (LG9.A0J(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.mutexapp.threadsettingsdata.ThreadSettingsMuteData", "onThreadUpdated");
                    try {
                        ThreadSettingsMuteData threadSettingsMuteData = lg9.A0G;
                        threadSettingsMuteData.A01 = threadSummary;
                        ThreadSettingsMuteData.A00(threadSettingsMuteData);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (LG9.A0L(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.presence.core.threadsettingssubtitledata.ThreadSettingsSubtitleData", "onThreadUpdated");
                    lg9.A0J.A03.A00(threadSummary);
                    C18P.A18(c1ye);
                }
                if (LG9.A0O(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadsettingsdata.RestrictThreadSettingsData", "onThreadUpdated");
                    RestrictThreadSettingsData restrictThreadSettingsData = lg9.A0N;
                    restrictThreadSettingsData.A05 = user;
                    C46083Lpk c46083LpkA00 = RestrictThreadSettingsData.A00(restrictThreadSettingsData);
                    if (restrictThreadSettingsData.A06 || !c46083LpkA00.A00) {
                        restrictThreadSettingsData.A06 = false;
                        restrictThreadSettingsData.A04.A00(c46083LpkA00, null);
                    }
                    C18P.A18(c1ye);
                }
                if (LG9.A08(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.leadgen.messenger.threadsettingsrow.pageinfoloader.MessengerThreadSettingsPageInfoData", "onThreadUpdated");
                    MessengerThreadSettingsPageInfoData messengerThreadSettingsPageInfoData = lg9.A05;
                    if (!messengerThreadSettingsPageInfoData.A07 && user != null && user.A0D()) {
                        messengerThreadSettingsPageInfoData.A06 = user.A17;
                        messengerThreadSettingsPageInfoData.A07 = true;
                        C33710FuK c33710FuK = new C33710FuK(messengerThreadSettingsPageInfoData);
                        GJ0 gj0 = (GJ0) C273418w.A0D(messengerThreadSettingsPageInfoData.A03);
                        FbUserSession fbUserSession = messengerThreadSettingsPageInfoData.A01;
                        String str2 = messengerThreadSettingsPageInfoData.A06;
                        Context context = messengerThreadSettingsPageInfoData.A00;
                        C183368jz c183368jz = null;
                        C0M4 c0m4 = gj0.A04;
                        synchronized (c0m4.get()) {
                            try {
                                zA1X = AbstractC165627oS.A1X(1, fbUserSession, str2);
                                C183348jx c183348jx = (C183348jx) C1C7.A02(null, fbUserSession, 99584);
                                synchronized (c183348jx) {
                                    C183368jz c183368jz2 = (C183368jz) c183348jx.A03.A01(str2, C273418w.A00(c183348jx.A00) - 180000);
                                    if (c183368jz2 == null) {
                                        z = false;
                                    } else {
                                        if (c183368jz2.equals(c183348jx.A02)) {
                                            c183368jz2 = null;
                                        }
                                        c183368jz = c183368jz2;
                                        z = true;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z) {
                            GJ0.A01(fbUserSession, c33710FuK, c183368jz, gj0, str2);
                            GJ0.A00(context, fbUserSession, c33710FuK, gj0, str2);
                        } else {
                            gj0.A06.A04(new C45192LWm(context, fbUserSession, c33710FuK, gj0, str2, zA1X ? 1 : 0), ((C8VC) c0m4.get()).A03(fbUserSession, str2), "thread_setting_experiment_settings");
                        }
                        C47750MnZ c47750MnZ = (C47750MnZ) C273418w.A0D(messengerThreadSettingsPageInfoData.A02);
                        C47751Mna c47751Mna = messengerThreadSettingsPageInfoData.A04;
                        C24750yX.A0G(c47751Mna, zA1X ? 1 : 0);
                        c47750MnZ.A00.add(c47751Mna);
                    }
                    C18P.A18(c1ye);
                }
                if (LG9.A0K(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.payments.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData", "onThreadUpdated");
                    ThreadSettingsPaymentInfoData threadSettingsPaymentInfoData = lg9.A0H;
                    if (!threadSettingsPaymentInfoData.A00) {
                        ((C48175MvK) C273418w.A0D(threadSettingsPaymentInfoData.A02)).A00 = new C48260MyC(threadSettingsPaymentInfoData);
                        C48175MvK c48175MvK = (C48175MvK) C273418w.A0D(threadSettingsPaymentInfoData.A02);
                        FbUserSession fbUserSession2 = threadSettingsPaymentInfoData.A01;
                        ThreadKey threadKey3 = threadSettingsPaymentInfoData.A03;
                        C18070lZ c18070lZ = c48175MvK.A04;
                        if ((c18070lZ.A01 && c48175MvK.A03.A01) || AbstractC85763z2.A02(c48175MvK.A01)) {
                            C48260MyC c48260MyC = c48175MvK.A00;
                            if (c48260MyC != null) {
                                C18070lZ c18070lZ2 = c48175MvK.A03;
                                c48260MyC.A00((String) (!c18070lZ2.A01 ? null : c18070lZ2.A00), (String) (!c18070lZ.A01 ? null : c18070lZ.A00));
                            }
                        } else {
                            C0M4 c0m42 = c48175MvK.A05;
                            NjN njN = (NjN) c0m42.get();
                            C2AH c2ahA00 = L7T.A00(njN.A07(fbUserSession2, null), njN, 45);
                            NjN njN2 = (NjN) c0m42.get();
                            ImmutableList immutableListM412of = ImmutableList.m412of((Object) c2ahA00, (Object) L7T.A00(njN2.A07(fbUserSession2, null), njN2, 47));
                            C2XC c2xcA00 = C1E6.A00(immutableListM412of);
                            c48175MvK.A01 = c2xcA00;
                            C1E6.A0C(c48175MvK.A06, new C45191LWl(1, immutableListM412of, c48175MvK, threadKey3, fbUserSession2, user), c2xcA00);
                        }
                        threadSettingsPaymentInfoData.A00 = true;
                    }
                    C18P.A18(c1ye);
                }
                if (LG9.A09(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.orderhistory.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData", "onThreadUpdated");
                    ThreadSettingsPlacedOrdersInfoData threadSettingsPlacedOrdersInfoData = lg9.A06;
                    if (!threadSettingsPlacedOrdersInfoData.A02) {
                        FbUserSession fbUserSession3 = threadSettingsPlacedOrdersInfoData.A04;
                        if (C1CL.A02(fbUserSession3).mIsPageContext) {
                            C46801MQo c46801MQo = (C46801MQo) AbstractC93744aC.A0c(threadSettingsPlacedOrdersInfoData.A03, 1, 131736);
                            threadSettingsPlacedOrdersInfoData.A01 = c46801MQo;
                            if (c46801MQo == null) {
                                str = "businessInboxPlacedOrdersGraphqlHandler";
                            } else {
                                ThreadKey threadKey4 = threadSettingsPlacedOrdersInfoData.A05;
                                String strValueOf = String.valueOf(threadKey4.A05);
                                String strA15 = AbstractC93734aB.A15(threadKey4);
                                C22557Anc c22557Anc = new C22557Anc(threadSettingsPlacedOrdersInfoData, 36);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A06("pageID", strValueOf);
                                graphQlQueryParamSetA0U.A06("userID", strA15);
                                graphQlQueryParamSetA0U.A05("first", 10);
                                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45628LhM.class, null, "BusinessInboxPlacedOrdersPlatformizationQuery", null, "fbandroid", null, -1052240996, 0, 4036463649L, 4036463649L, false, true));
                                c84793wtA0F.A0C(1800L);
                                c84793wtA0F.A0B(1800L);
                                c46801MQo.A01 = AbstractC93744aC.A0T(fbUserSession3, c84793wtA0F);
                                executorA17 = ECI.A17();
                                listenableFuture = c46801MQo.A01;
                                if (listenableFuture == null) {
                                    str = "fetchPlacedOrdersQueryFuture";
                                } else {
                                    c30616EWi = new ED5(c22557Anc, 10);
                                    C1E6.A0E(c30616EWi, listenableFuture, executorA17);
                                    threadSettingsPlacedOrdersInfoData.A02 = true;
                                }
                            }
                            C24750yX.A0O(str);
                        } else if (user != null && user.A0D()) {
                            C46795MQg c46795MQg = (C46795MQg) AbstractC93744aC.A0c(threadSettingsPlacedOrdersInfoData.A03, 1, 131735);
                            threadSettingsPlacedOrdersInfoData.A00 = c46795MQg;
                            if (c46795MQg == null) {
                                str = "consumerThreadSettingsOrderHistoryGraphqlHandler";
                            } else {
                                ThreadKey threadKey5 = threadSettingsPlacedOrdersInfoData.A05;
                                String strA152 = AbstractC93734aB.A15(threadKey5);
                                String strValueOf2 = String.valueOf(threadKey5.A05);
                                C22557Anc c22557Anc2 = new C22557Anc(threadSettingsPlacedOrdersInfoData, 37);
                                C273418w c273418wA00 = C273318u.A00(99594);
                                C34871Ggm c34871Ggm = new C34871Ggm();
                                C24750yX.A0G(strA152, 0);
                                GraphQlQueryParamSet graphQlQueryParamSet = c34871Ggm.A01;
                                graphQlQueryParamSet.A06("pageID", strA152);
                                C24750yX.A0G(strValueOf2, 0);
                                graphQlQueryParamSet.A06("userID", strValueOf2);
                                graphQlQueryParamSet.A05(ECE.A00(443), 4);
                                c46795MQg.A01 = AbstractC93744aC.A0T(fbUserSession3, (C84793wt) c34871Ggm.ACR());
                                executorA17 = ECI.A17();
                                listenableFuture = c46795MQg.A01;
                                if (listenableFuture == null) {
                                    str = "fetchOrdersQueryFuture";
                                } else {
                                    c30616EWi = new C30616EWi(c273418wA00, c22557Anc2, 3);
                                    C1E6.A0E(c30616EWi, listenableFuture, executorA17);
                                    threadSettingsPlacedOrdersInfoData.A02 = true;
                                }
                            }
                            C24750yX.A0O(str);
                        }
                        if (LG9.A0F(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadsettings.communitydata.ChannelCommunityData", "onThreadUpdated");
                            ChannelCommunityData channelCommunityData = lg9.A0C;
                            if (threadSummary != null && (threadKey2 = threadSummary.A0g) != null && threadKey2.A1K() && !channelCommunityData.A05.getAndSet(true)) {
                                LiveData liveDataA01 = ((C30392ELa) C273418w.A0D(channelCommunityData.A03)).A01(threadKey2);
                                channelCommunityData.A00 = liveDataA01;
                                if (liveDataA01 != null) {
                                    liveDataA01.observeForever(channelCommunityData.A01);
                                }
                            }
                            C18P.A18(c1ye);
                        }
                        if (LG9.A0E(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.events.secondarydata.eventsdata.EventsData", "onThreadUpdated");
                            EventsData eventsData = lg9.A0B;
                            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                                boolean zA0a = ThreadKey.A0a(threadKey);
                                if (threadSummary.A0c != EnumC28011By.A0E) {
                                    boolean z2 = C2TH.A08(threadSummary);
                                    if ((zA0a || z2) && !eventsData.A05.getAndSet(true)) {
                                        LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(((N3J) AbstractC29061Hl.A06(eventsData.A03, 131658)).A01(threadKey.A04));
                                        eventsData.A01 = liveDataDistinctUntilChanged;
                                        liveDataDistinctUntilChanged.observeForever(eventsData.A02);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                        }
                        if (LG9.A0B(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData", "onThreadUpdated");
                            P2BPrivacyDisclosureThreadSettingsData p2BPrivacyDisclosureThreadSettingsData = lg9.A08;
                            if (user != null && user.A0D()) {
                                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                ThreadKey threadKey6 = p2BPrivacyDisclosureThreadSettingsData.A03;
                                graphQlQueryParamSetA0U2.A06("page_id", AbstractC93734aB.A15(threadKey6));
                                graphQlQueryParamSetA0U2.A06("consumer_id", String.valueOf(threadKey6.A05));
                                p2BPrivacyDisclosureThreadSettingsData.A00 = AbstractC93744aC.A0T(p2BPrivacyDisclosureThreadSettingsData.A02, C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C45624LhD.class, null, "CTMEPDAffectedQuery", null, "fbandroid", null, 389774430, 0, 1188436282L, 1188436282L, false, true)));
                                Executor executorA172 = ECI.A17();
                                ListenableFuture listenableFuture2 = p2BPrivacyDisclosureThreadSettingsData.A00;
                                if (listenableFuture2 == null) {
                                    C24750yX.A0O("queryFuture");
                                } else {
                                    C1E6.A0E(LWn.A00(p2BPrivacyDisclosureThreadSettingsData, 6), listenableFuture2, executorA172);
                                }
                            }
                            C18P.A18(c1ye);
                            if (LG9.A0G(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation", "onThreadUpdated");
                                ShowMemberRequestsDataImplementation showMemberRequestsDataImplementation = lg9.A0D;
                                if (!((C54182bI) C273418w.A0D(showMemberRequestsDataImplementation.A02)).A00(showMemberRequestsDataImplementation.A04)) {
                                    int size = (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || (groupApprovalInfo = joinableInfo.A02) == null || (immutableList = groupApprovalInfo.A00) == null) ? 0 : immutableList.size();
                                    C34131G8i c34131G8i = showMemberRequestsDataImplementation.A05;
                                    C46072LpZ c46072LpZ = new C46072LpZ();
                                    c46072LpZ.A00 = size;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c34131G8i.A00(c46072LpZ, null);
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A06(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.aibot.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader", "onThreadUpdated");
                                ThreadSettingsAiBotProfileDataLoader threadSettingsAiBotProfileDataLoader = lg9.A03;
                                threadSettingsAiBotProfileDataLoader.A03.set(true);
                                ThreadKey threadKey7 = threadSettingsAiBotProfileDataLoader.A01;
                                if (threadKey7.A13() && user != null) {
                                    C32246F7x c32246F7x = (C32246F7x) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 66655);
                                    ExecutorService executorServiceA19 = ECI.A19();
                                    MailboxFutureImpl mailboxFutureImplA00 = c32246F7x.A00(ThreadKey.A00(threadKey7.A06), AbstractC22358AkJ.A0B(user));
                                    threadSettingsAiBotProfileDataLoader.A00 = mailboxFutureImplA00;
                                    mailboxFutureImplA00.addResultCallback(executorServiceA19, new C22388Ako(threadSettingsAiBotProfileDataLoader, 33));
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A07(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.aibot.core.threadsettings.aipagecustomcommand.data.ThreadSettingsAiPageCustomCommandLoader", "onThreadUpdated");
                                ThreadSettingsAiPageCustomCommandLoader threadSettingsAiPageCustomCommandLoader = lg9.A04;
                                if (user != null && user.A0D()) {
                                    C866941r c866941r = (C866941r) C273418w.A0D(threadSettingsAiPageCustomCommandLoader.A00);
                                    String str3 = user.A17;
                                    C24750yX.A0C(str3);
                                    List listA00 = C866941r.A00(c866941r, str3, false);
                                    if (listA00 != null) {
                                        threadSettingsAiPageCustomCommandLoader.A01.A00(listA00, "AiPageCustomCommands");
                                    }
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0Q(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messenger.neue.settings.namojieditflow.thread.settings.ThreadSettingsNamojiDataLoader", "onThreadUpdated");
                                ThreadSettingsNamojiDataLoader threadSettingsNamojiDataLoader = lg9.A0P;
                                if (threadSettingsNamojiDataLoader.A01.A1F() && user != null) {
                                    threadSettingsNamojiDataLoader.A03.set(true);
                                    F81 f81 = (F81) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 99119);
                                    ExecutorService executorService = (ExecutorService) C272118f.A01(16437);
                                    MailboxFutureImpl mailboxFutureImplA002 = f81.A00(null, AbstractC22358AkJ.A0B(user));
                                    threadSettingsNamojiDataLoader.A00 = mailboxFutureImplA002;
                                    mailboxFutureImplA002.addResultCallback(executorService, new L8H(threadSettingsNamojiDataLoader, 24));
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0P(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messenger.neue.settings.avatar.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader", "onThreadUpdated");
                                ThreadSettingsAvatarVersionKeyDataLoader threadSettingsAvatarVersionKeyDataLoader = lg9.A0O;
                                if (user != null) {
                                    threadSettingsAvatarVersionKeyDataLoader.A03.set(true);
                                    threadSettingsAvatarVersionKeyDataLoader.A00 = AbstractC42681u7.A02(null, null, new C22471AmB(user, (C26236CZt) AbstractC272018e.A05(82635), threadSettingsAvatarVersionKeyDataLoader, null, 18), AbstractC93754aD.A10(), 3);
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0A(lg9)) {
                                if (LG9.A0N(lg9)) {
                                }
                                return;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData", "onThreadUpdated");
                            B2PCallConsentThreadSettingsData b2PCallConsentThreadSettingsData = lg9.A07;
                            if (user != null && user.A0D()) {
                                GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U3.A06("pageID", AbstractC93734aB.A15(b2PCallConsentThreadSettingsData.A03));
                                b2PCallConsentThreadSettingsData.A00 = AbstractC93744aC.A0T(b2PCallConsentThreadSettingsData.A02, C18O.A0F(graphQlQueryParamSetA0U3, new C84783ws(C45623LhC.class, null, "B2PCallConsentEligibilityQuery", null, "fbandroid", null, -690234016, 0, 2400751059L, 2400751059L, false, true)));
                                Executor executorA173 = ECI.A17();
                                ListenableFuture listenableFuture3 = b2PCallConsentThreadSettingsData.A00;
                                if (listenableFuture3 == null) {
                                    C24750yX.A0O("queryFuture");
                                } else {
                                    C1E6.A0E(LWn.A00(b2PCallConsentThreadSettingsData, 5), listenableFuture3, executorA173);
                                }
                            }
                            if (LG9.A0N(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.rtc.marketplace.calling.threadsettingsdata.MarketplaceCallingThreadSettingData", "onThreadUpdated");
                                MarketplaceCallingThreadSettingData marketplaceCallingThreadSettingData = lg9.A0L;
                                GraphQlQueryParamSet graphQlQueryParamSetA0U4 = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U4.A06("message_thread_id", C18O.A0g(marketplaceCallingThreadSettingData.A03));
                                marketplaceCallingThreadSettingData.A00 = AbstractC93744aC.A0T(marketplaceCallingThreadSettingData.A02, C18O.A0F(graphQlQueryParamSetA0U4, new C84783ws(C194719Gl.class, null, AbstractC165597oP.A00(132), null, "fbandroid", null, -166361127, 0, 964481870L, 964481870L, false, true)));
                                Executor executorA174 = ECI.A17();
                                ListenableFuture listenableFuture4 = marketplaceCallingThreadSettingData.A00;
                                if (listenableFuture4 == null) {
                                    C24750yX.A0O("queryFuture");
                                } else {
                                    C1E6.A0E(LWn.A00(marketplaceCallingThreadSettingData, 11), listenableFuture4, executorA174);
                                    C18P.A18(c1ye);
                                }
                            }
                            return;
                        }
                        if (LG9.A0G(lg9)) {
                        }
                        if (LG9.A06(lg9)) {
                        }
                        if (LG9.A07(lg9)) {
                        }
                        if (LG9.A0Q(lg9)) {
                        }
                        if (LG9.A0P(lg9)) {
                        }
                        if (LG9.A0A(lg9)) {
                        }
                    }
                    C18P.A18(c1ye);
                    if (LG9.A0F(lg9)) {
                    }
                    if (LG9.A0E(lg9)) {
                    }
                    if (LG9.A0B(lg9)) {
                    }
                } else {
                    if (LG9.A0F(lg9)) {
                    }
                    if (LG9.A0E(lg9)) {
                    }
                    if (LG9.A0B(lg9)) {
                    }
                }
                throw C0RU.createAndThrow();
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
