package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.meetups.speakeasy.plugins.broadcastflow.roomsconnectionsectionloader.RoomsSuggestedConnectionsSectionLoader;
import com.facebook.messaging.rtc.meetups.speakeasy.plugins.broadcastflow.roomsinvited.RoomsIncallInvitedConnectionsSectionLoader;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.morewaystoshare.hoisted.BroadcastFlowHoistedMoreWaysToShareSectionsLoader;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gee */
/* loaded from: classes7.dex */
public final class C34747Gee implements InterfaceC36331HOg {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C1YE A03;
    public RoomsSuggestedConnectionsSectionLoader A04;
    public RoomsIncallInvitedConnectionsSectionLoader A05;
    public EnumC32463FLf A06;
    public InterfaceC36313HNo A07;
    public InterfaceC36404HRe A08;
    public GC2 A09;
    public BroadcastFlowHoistedThreadsSectionLoader A0A;
    public BroadcastFlowHoistedMoreWaysToShareSectionsLoader A0B;
    public ImmutableList.Builder A0C;
    public ImmutableList.Builder A0D;
    public ListenableFuture A0E;
    public ListenableFuture A0F;
    public ListenableFuture A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public String A0L;
    public Set A0M;
    public boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:272:0x0091 A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x00a6 A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0136 A[Catch: all -> 0x04cf, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x013a A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x015c A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x01d5 A[Catch: all -> 0x04cf, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x027f A[Catch: Exception -> 0x0285, Exception -> 0x0291, all -> 0x0293, TRY_LEAVE, TryCatch #6 {Exception -> 0x0291, blocks: (B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244), top: B:459:0x01e1, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02a1 A[Catch: all -> 0x04cf, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x02a5 A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0321 A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #7 {all -> 0x04cf, blocks: (B:243:0x0010, B:245:0x0014, B:269:0x0088, B:266:0x007e, B:444:0x04c7, B:445:0x04ca, B:270:0x008b, B:272:0x0091, B:274:0x009e, B:311:0x014b, B:275:0x00a1, B:277:0x00a6, B:303:0x0133, B:300:0x0129, B:304:0x0136, B:306:0x013a, B:314:0x0155, B:315:0x0158, B:317:0x015c, B:335:0x01b6, B:346:0x01d2, B:343:0x01c8, B:347:0x01d5, B:349:0x01d9, B:371:0x029e, B:368:0x0294, B:372:0x02a1, B:374:0x02a5, B:390:0x02fb, B:401:0x031a, B:398:0x030d, B:402:0x031d, B:404:0x0321, B:437:0x04b5, B:441:0x04bc, B:318:0x0168, B:320:0x016c, B:322:0x0172, B:330:0x018c, B:332:0x0195, B:334:0x019f, B:337:0x01bc, B:338:0x01c0, B:323:0x0177, B:325:0x017d, B:327:0x0181, B:328:0x0186, B:340:0x01c4, B:341:0x01c6, B:278:0x00b2, B:280:0x00b6, B:282:0x00bc, B:292:0x00d9, B:294:0x00fd, B:295:0x0121, B:283:0x00c1, B:285:0x00c7, B:287:0x00cb, B:288:0x00d0, B:297:0x0125, B:298:0x0127, B:273:0x0099, B:309:0x0149, B:307:0x0142, B:375:0x02b1, B:377:0x02b5, B:379:0x02bb, B:387:0x02d5, B:389:0x02db, B:392:0x0301, B:393:0x0305, B:380:0x02c0, B:382:0x02c6, B:384:0x02ca, B:385:0x02cf, B:395:0x0309, B:396:0x030b, B:350:0x01e1, B:352:0x0211, B:354:0x024b, B:356:0x025c, B:358:0x0262, B:360:0x026d, B:361:0x0277, B:362:0x027f, B:364:0x0286, B:353:0x0244, B:366:0x0292, B:405:0x0329, B:407:0x0350, B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497, B:436:0x04ab, B:439:0x04ba, B:246:0x0020, B:248:0x0024, B:250:0x002a, B:260:0x0048, B:261:0x0074, B:259:0x0045, B:251:0x002f, B:253:0x0035, B:255:0x0039, B:256:0x003e, B:263:0x0078, B:264:0x007c), top: B:460:0x0010, inners: #1, #2, #4, #5, #8, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0497 A[Catch: Exception -> 0x04aa, Exception -> 0x04b9, all -> 0x04bb, TryCatch #0 {Exception -> 0x04aa, blocks: (B:409:0x0359, B:411:0x0370, B:414:0x0376, B:417:0x0384, B:419:0x046e, B:421:0x0474, B:425:0x0482, B:428:0x048a, B:431:0x0490, B:433:0x049d, B:434:0x04a2, B:432:0x0497), top: B:451:0x0359 }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC36331HOg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7W() {
        Object obj;
        Object obj2;
        long j;
        int i;
        ListenableFuture listenableFutureA0o;
        ImmutableList immutableList;
        String strA0t;
        GIZ giz;
        boolean zA0F;
        FVT fvt;
        C34031G0y c34031G0y;
        C34416GQh c34416GQh;
        boolean z;
        GIZ giz2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        boolean zA004;
        Boolean bool4;
        Object obj6;
        Boolean boolBZU4;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "addSectionModel");
        try {
            if (this.A0J == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = this.A03;
                c1ye2.A02("messaging.sharing.broadcastflow.mutation.loader.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader");
                try {
                    try {
                        C4H2 c4h2 = this.A02;
                        if (c4h2 == null || (boolBZU4 = c4h2.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            zA004 = (FsT.A00 != i2 || (bool4 = FsT.A01) == null) ? FsT.A00(c1ye2, atomicIntegerA15, i2) : bool4.booleanValue();
                        } else {
                            zA004 = boolBZU4.booleanValue();
                        }
                        if (zA004) {
                            this.A0A = AbstractC33363FoI.A00(this.A00, this.A01, this.A06, this.A07, this.A08, this.A09, this.A0D, this.A0L, this.A0M);
                            obj6 = C1Y5.A02;
                        } else {
                            obj6 = C1Y5.A03;
                        }
                        this.A0J = obj6;
                        C18P.A17(c1ye2);
                        obj = this.A0J;
                        obj2 = C1Y5.A03;
                        try {
                            if (obj != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader", "addSectionModel");
                                try {
                                    this.A0A.A01();
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (this.A0K != null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye3 = this.A03;
                                c1ye3.A02("messaging.sharing.broadcastflow.mutation.loader.sections.morewaystoshare.hoisted.BroadcastFlowHoistedMoreWaysToShareSectionsLoader");
                                try {
                                    try {
                                        C4H2 c4h22 = this.A02;
                                        if (c4h22 == null || (boolBZU3 = c4h22.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                                            int i3 = C1Y5.A00;
                                            zA003 = (FsT.A00 != i3 || (bool3 = FsT.A01) == null) ? FsT.A00(c1ye3, atomicIntegerA15, i3) : bool3.booleanValue();
                                        } else {
                                            zA003 = boolBZU3.booleanValue();
                                        }
                                        if (zA003) {
                                            FbUserSession fbUserSession = this.A01;
                                            boolean z2 = this.A0N;
                                            ListenableFuture listenableFuture = this.A0F;
                                            ListenableFuture listenableFuture2 = this.A0G;
                                            ListenableFuture listenableFuture3 = this.A0E;
                                            InterfaceC36404HRe interfaceC36404HRe = this.A08;
                                            GC2 gc2 = this.A09;
                                            EnumC32463FLf enumC32463FLf = this.A06;
                                            if (AbstractC33364FoJ.A00(enumC32463FLf, interfaceC36404HRe, gc2, listenableFuture, listenableFuture2, listenableFuture3, z2)) {
                                                ImmutableList.Builder builder = this.A0D;
                                                Context context = this.A00;
                                                C24750yX.A0G(fbUserSession, 1);
                                                AbstractC22363AkO.A1V(listenableFuture, listenableFuture2, builder, gc2, context);
                                                BroadcastFlowHoistedMoreWaysToShareSectionsLoader broadcastFlowHoistedMoreWaysToShareSectionsLoader = new BroadcastFlowHoistedMoreWaysToShareSectionsLoader();
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A01 = fbUserSession;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A05 = listenableFuture;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A06 = listenableFuture2;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A04 = builder;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A03 = gc2;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A00 = context;
                                                broadcastFlowHoistedMoreWaysToShareSectionsLoader.A02 = enumC32463FLf;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0B = broadcastFlowHoistedMoreWaysToShareSectionsLoader;
                                                obj5 = C1Y5.A02;
                                            } else {
                                                obj5 = obj2;
                                            }
                                            this.A0K = obj5;
                                            C18P.A17(c1ye3);
                                            if (this.A0K != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.morewaystoshare.hoisted.BroadcastFlowHoistedMoreWaysToShareSectionsLoader", "addSectionModel");
                                                this.A0B.A00();
                                                C18P.A18(c1ye);
                                            }
                                            if (this.A0I != null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye4 = this.A03;
                                                c1ye4.A02("messaging.rtc.meetups.speakeasy.broadcastflow.roomsinvited.RoomsIncallInvitedConnectionsSectionLoader");
                                                try {
                                                    try {
                                                        C4H2 c4h23 = this.A02;
                                                        if (c4h23 == null || (boolBZU2 = c4h23.BZU("com.facebook.messaging.rtc.meetups.speakeasy.plugins.broadcastflow.RtcMeetupsSpeakeasyBroadcastflowKillSwitch")) == null) {
                                                            int i4 = C1Y5.A00;
                                                            zA002 = (AbstractC33605FsN.A00 != i4 || (bool2 = AbstractC33605FsN.A01) == null) ? AbstractC33605FsN.A00(c1ye4, atomicIntegerA15, i4) : bool2.booleanValue();
                                                        } else {
                                                            zA002 = boolBZU2.booleanValue();
                                                        }
                                                        if (zA002) {
                                                            boolean z3 = this.A0N;
                                                            InterfaceC36404HRe interfaceC36404HRe2 = this.A08;
                                                            C24750yX.A0G(interfaceC36404HRe2, 1);
                                                            if (z3 || !interfaceC36404HRe2.B0k().A0G.A0C) {
                                                                obj4 = obj2;
                                                            } else {
                                                                FbUserSession fbUserSession2 = this.A01;
                                                                Context context2 = this.A00;
                                                                C24750yX.A0H(fbUserSession2, 1, context2);
                                                                RoomsIncallInvitedConnectionsSectionLoader roomsIncallInvitedConnectionsSectionLoader = new RoomsIncallInvitedConnectionsSectionLoader();
                                                                roomsIncallInvitedConnectionsSectionLoader.A00 = fbUserSession2;
                                                                roomsIncallInvitedConnectionsSectionLoader.A01 = C273318u.A01(context2, 99335);
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                this.A05 = roomsIncallInvitedConnectionsSectionLoader;
                                                                obj4 = C1Y5.A02;
                                                            }
                                                            this.A0I = obj4;
                                                            C18P.A17(c1ye4);
                                                            if (this.A0I != obj2) {
                                                                if (this.A0H == null) {
                                                                }
                                                                if (this.A0H != obj2) {
                                                                }
                                                                return;
                                                            }
                                                            try {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.rtc.meetups.speakeasy.broadcastflow.roomsinvited.RoomsIncallInvitedConnectionsSectionLoader", "addSectionModel");
                                                                try {
                                                                    RoomsIncallInvitedConnectionsSectionLoader roomsIncallInvitedConnectionsSectionLoader2 = this.A05;
                                                                    FbUserSession fbUserSession3 = this.A01;
                                                                    InterfaceC36404HRe interfaceC36404HRe3 = this.A08;
                                                                    Set set = this.A0M;
                                                                    ImmutableList.Builder builder2 = this.A0D;
                                                                    GC2 gc22 = this.A09;
                                                                    Context context3 = this.A00;
                                                                    C24750yX.A0G(fbUserSession3, 0);
                                                                    C18Q.A0J(1, interfaceC36404HRe3, set, builder2, gc22);
                                                                    C24750yX.A0G(context3, 5);
                                                                    Set setKeySet = interfaceC36404HRe3.B0k().A0G.A05.keySet();
                                                                    C24750yX.A0C(setKeySet);
                                                                    ImmutableSet immutableSet = (ImmutableSet) setKeySet;
                                                                    if (immutableSet.isEmpty()) {
                                                                        listenableFutureA0o = ECH.A0o();
                                                                        C24750yX.A0C(listenableFutureA0o);
                                                                    } else {
                                                                        C32807FcR c32807FcR = (C32807FcR) C273418w.A0D(roomsIncallInvitedConnectionsSectionLoader2.A01);
                                                                        String str = interfaceC36404HRe3.B0k().A0G.A07;
                                                                        C24750yX.A0C(str);
                                                                        listenableFutureA0o = ECG.A0k(ECH.A0p(c32807FcR.A03), new HGN(FOT.A0N, immutableSet, c32807FcR, fbUserSession3, str, 2));
                                                                    }
                                                                    try {
                                                                        immutableList = (ImmutableList) listenableFutureA0o.get();
                                                                        strA0t = C18N.A0t(context3, 2132024486);
                                                                    } catch (Exception e2) {
                                                                        C18960nH.A0J("RoomsIncallInvitedConnectionsSectionLoader", "BroadcastFlowSectionsLoader failure", e2);
                                                                        gc22.A01(e2);
                                                                    }
                                                                    if (immutableList != null && !immutableList.isEmpty()) {
                                                                        ImmutableList immutableListA00 = GHP.A00(immutableList, set, -1);
                                                                        if (!AbstractC165607oQ.A1a(immutableListA00)) {
                                                                            giz = new GIZ(new C35445GsN(strA0t, null, "invited_users"), immutableListA00, "invited_users");
                                                                        }
                                                                        gc22.A00(ECF.A14(builder2, giz));
                                                                        C18P.A18(c1ye);
                                                                        if (this.A0H == null) {
                                                                        }
                                                                        if (this.A0H != obj2) {
                                                                        }
                                                                        return;
                                                                    }
                                                                    giz = new GIZ("invited_users");
                                                                    gc22.A00(ECF.A14(builder2, giz));
                                                                    C18P.A18(c1ye);
                                                                    if (this.A0H == null) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        C1YE c1ye5 = this.A03;
                                                                        c1ye5.A02("messaging.rtc.meetups.speakeasy.broadcastflow.roomsconnectionsectionloader.RoomsSuggestedConnectionsSectionLoader");
                                                                        try {
                                                                            try {
                                                                                C4H2 c4h24 = this.A02;
                                                                                if (c4h24 == null || (boolBZU = c4h24.BZU("com.facebook.messaging.rtc.meetups.speakeasy.plugins.broadcastflow.RtcMeetupsSpeakeasyBroadcastflowKillSwitch")) == null) {
                                                                                    int i5 = C1Y5.A00;
                                                                                    zA00 = (AbstractC33605FsN.A00 != i5 || (bool = AbstractC33605FsN.A01) == null) ? AbstractC33605FsN.A00(c1ye5, atomicIntegerA15, i5) : bool.booleanValue();
                                                                                } else {
                                                                                    zA00 = boolBZU.booleanValue();
                                                                                }
                                                                                if (zA00 && (!this.A0N)) {
                                                                                    FbUserSession fbUserSession4 = this.A01;
                                                                                    Context context4 = this.A00;
                                                                                    C24750yX.A0H(fbUserSession4, 1, context4);
                                                                                    RoomsSuggestedConnectionsSectionLoader roomsSuggestedConnectionsSectionLoader = new RoomsSuggestedConnectionsSectionLoader();
                                                                                    roomsSuggestedConnectionsSectionLoader.A00 = fbUserSession4;
                                                                                    roomsSuggestedConnectionsSectionLoader.A02 = C273318u.A01(context4, 98756);
                                                                                    roomsSuggestedConnectionsSectionLoader.A01 = C273318u.A00(99341);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    this.A04 = roomsSuggestedConnectionsSectionLoader;
                                                                                    obj3 = C1Y5.A02;
                                                                                } else {
                                                                                    obj3 = obj2;
                                                                                }
                                                                                this.A0H = obj3;
                                                                                C18P.A17(c1ye5);
                                                                            } catch (Exception e3) {
                                                                                this.A0H = obj2;
                                                                                throw e3;
                                                                            }
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye5.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (this.A0H != obj2) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.rtc.meetups.speakeasy.broadcastflow.roomsconnectionsectionloader.RoomsSuggestedConnectionsSectionLoader", "addSectionModel");
                                                                        try {
                                                                            try {
                                                                                RoomsSuggestedConnectionsSectionLoader roomsSuggestedConnectionsSectionLoader2 = this.A04;
                                                                                InterfaceC36404HRe interfaceC36404HRe4 = this.A08;
                                                                                Set set2 = this.A0M;
                                                                                ImmutableList.Builder builder3 = this.A0D;
                                                                                GC2 gc23 = this.A09;
                                                                                Context context5 = this.A00;
                                                                                FbUserSession fbUserSession5 = this.A01;
                                                                                C24750yX.A0G(interfaceC36404HRe4, 0);
                                                                                C18Q.A0J(1, set2, builder3, gc23, context5);
                                                                                C24750yX.A0G(fbUserSession5, 5);
                                                                                G6C g6cB0k = interfaceC36404HRe4.B0k();
                                                                                String string = interfaceC36404HRe4.B0k().A0G.A0C ? context5.getString(2132033663) : null;
                                                                                try {
                                                                                    fvt = (FVT) C273418w.A0D(roomsSuggestedConnectionsSectionLoader2.A02);
                                                                                    c34031G0y = new C34031G0y(fbUserSession5, roomsSuggestedConnectionsSectionLoader2);
                                                                                    C24750yX.A0G(g6cB0k, 2);
                                                                                    c34416GQh = g6cB0k.A0G;
                                                                                    z = c34416GQh.A0E;
                                                                                } catch (Exception e4) {
                                                                                    C18960nH.A0J("RoomsSuggestedConnectionsSectionLoader", "BroadcastFlowSectionsLoader failure", e4);
                                                                                    gc23.A01(e4);
                                                                                }
                                                                                if (!z) {
                                                                                    boolean z4 = c34416GQh.A0C;
                                                                                    C32715Fa0 c32715Fa0 = (C32715Fa0) C273418w.A0D(fvt.A01);
                                                                                    int i6 = z4 ? 0 : 6;
                                                                                    ImmutableList immutableList2 = c34416GQh.A03;
                                                                                    ImmutableList immutableList3 = c34416GQh.A04;
                                                                                    ECF.A1Q(c32715Fa0.A00, 99329);
                                                                                    C34655Gd8 c34655Gd8 = new C34655Gd8();
                                                                                    c34655Gd8.A01 = context5;
                                                                                    c34655Gd8.A02 = fbUserSession5;
                                                                                    c34655Gd8.A0D = ECG.A0L();
                                                                                    c34655Gd8.A06 = C273518x.A00(99347);
                                                                                    c34655Gd8.A04 = C273518x.A00(99316);
                                                                                    c34655Gd8.A03 = ECF.A0Z();
                                                                                    c34655Gd8.A07 = C273318u.A01(context5, 99303);
                                                                                    c34655Gd8.A08 = C273318u.A01(context5, 66044);
                                                                                    c34655Gd8.A0E = C273318u.A01(context5, 99331);
                                                                                    c34655Gd8.A0B = C273318u.A01(context5, 99323);
                                                                                    c34655Gd8.A09 = C273318u.A01(context5, 16664);
                                                                                    c34655Gd8.A0C = C273318u.A01(context5, 99330);
                                                                                    c34655Gd8.A0A = C273318u.A01(context5, 99318);
                                                                                    c34655Gd8.A05 = C273318u.A01(context5, 99345);
                                                                                    c34655Gd8.A0F = C18N.A0f();
                                                                                    c34655Gd8.A00 = ((GLI) C273418w.A0D(c34655Gd8.A0A)).A00();
                                                                                    C273418w.A0G(c34655Gd8.A0D);
                                                                                    C1BN.A09();
                                                                                    c34655Gd8.A0H = C18N.A1X(C1CO.A08(), 36315932762778062L);
                                                                                    C273418w.A0G(c34655Gd8.A0D);
                                                                                    C1BN.A09();
                                                                                    c34655Gd8.A0G = C18N.A1X(C1CO.A08(), 36315932762909136L);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    ImmutableList immutableList4 = (ImmutableList) ECG.A0k(ECH.A0p(c32715Fa0.A01), new HGR(fbUserSession5, c34031G0y, g6cB0k, c32715Fa0, c34655Gd8, immutableList2, immutableList3, i6)).get();
                                                                                    if (immutableList4 == null || immutableList4.isEmpty()) {
                                                                                        giz2 = new GIZ("null_state_redesign_suggested");
                                                                                        gc23.A00(ECF.A14(builder3, giz2));
                                                                                        C18P.A18(c1ye);
                                                                                    } else {
                                                                                        ImmutableList immutableListA002 = GHP.A00(immutableList4, set2, -1);
                                                                                        if (!AbstractC165607oQ.A1a(immutableListA002)) {
                                                                                            C35445GsN c35445GsN = null;
                                                                                            str = null;
                                                                                            str = null;
                                                                                            String str2 = null;
                                                                                            if (string != null) {
                                                                                                if (set2.isEmpty() && !z && !c34416GQh.A0C) {
                                                                                                    str2 = "CREATE_GROUP";
                                                                                                }
                                                                                                c35445GsN = new C35445GsN(string, str2, "null_state_redesign_suggested");
                                                                                            }
                                                                                            giz2 = new GIZ(c35445GsN, immutableListA002, "null_state_redesign_suggested");
                                                                                        }
                                                                                        gc23.A00(ECF.A14(builder3, giz2));
                                                                                        C18P.A18(c1ye);
                                                                                    }
                                                                                }
                                                                            } finally {
                                                                                th = th;
                                                                                if (!zA0F) {
                                                                                }
                                                                                i = 820237276;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            throw e5;
                                                                        }
                                                                    }
                                                                    return;
                                                                } catch (Exception e6) {
                                                                    throw e6;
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
                                                    } catch (Exception e7) {
                                                        this.A0I = obj2;
                                                        throw e7;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = c1ye4.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } else if (this.A0I != obj2) {
                                            }
                                        }
                                    } catch (Exception e8) {
                                        this.A0K = obj2;
                                        throw e8;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } else {
                                if (this.A0K != obj2) {
                                }
                                if (this.A0I != null) {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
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
                } catch (Exception e9) {
                    this.A0J = C1Y5.A03;
                    throw e9;
                }
            } else {
                obj = this.A0J;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (this.A0K != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36331HOg
    public void DCO() {
        C18N.A19();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "startLoadMore");
        c1ye.A00();
    }
}
