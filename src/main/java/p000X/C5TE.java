package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.plugins.threadcapabilities.threadtypecapability.PublicBroadcastThreadTypeCapability;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5TE */
/* loaded from: classes4.dex */
public final class C5TE {
    public static final Capabilities A06 = Capabilities.A01.A02(49);
    public final C273418w A00 = C273318u.A00(68495);
    public final C273418w A04 = C273518x.A00(65727);
    public final C273418w A03 = C273318u.A00(69335);
    public final C273418w A05 = C273318u.A00(67366);
    public final C273418w A01 = C273518x.A00(67425);
    public final C273418w A02 = C273318u.A00(68088);

    /* JADX WARN: Code restructure failed: missing block: B:94:0x00b6, code lost:
    
        if (((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) p000X.C1CO.A08()).Ac4(2342155677801321873L) != false) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Capabilities A00(FbUserSession fbUserSession, C1CR c1cr, ThreadKey threadKey, UserKey userKey, String str) {
        if (ThreadKey.A0k(threadKey)) {
            return AbstractC84663wf.A03;
        }
        if (ThreadKey.A0v(threadKey)) {
            return AbstractC84663wf.A0A;
        }
        if (ThreadKey.A0Y(threadKey)) {
            return AbstractC84663wf.A00;
        }
        if (ThreadKey.A0f(threadKey)) {
            return AbstractC84663wf.A05;
        }
        if (threadKey.A16()) {
            return AbstractC84663wf.A01;
        }
        C1CR c1cr2 = C1CR.A0D;
        if (c1cr == c1cr2) {
            User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKey);
            if (userA00 == null || (c1cr = userA00.A0X) == null) {
                c1cr = c1cr2;
            }
            boolean z = c1cr != c1cr2;
            StringBuilder sb = new StringBuilder();
            sb.append("Messaging actor type from participant info is null or unset, source: ");
            sb.append(str);
            sb.append(", usercache recovery success: ");
            sb.append(z);
            String string = sb.toString();
            C0NH c0nh = (C0NH) this.A04.A00.get();
            C0M4 c0m4 = this.A00.A00;
            c0m4.get();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            c0nh.DBJ("ThreadCapabilityFactory", string, (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594143564400655L));
            if (!z) {
                c0m4.get();
            }
        }
        switch (c1cr.ordinal()) {
            case 0:
            case 3:
            case 4:
                return AbstractC84663wf.A02;
            case 1:
                return AbstractC84663wf.A04;
            case 2:
                return AbstractC84663wf.A07;
            case 5:
                return AbstractC84663wf.A08;
            case 6:
            default:
                return A06;
            case 7:
            case 8:
                return AbstractC84663wf.A09;
            case 9:
                return AbstractC84663wf.A06;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Capabilities A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, C33901cz c33901cz) {
        String str;
        C33901cz c33901cz2 = c33901cz;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        if (threadKey != null) {
            if (threadSummary != null) {
                return A02(context, fbUserSession, threadSummary, user, c33901cz2);
            }
            if (user != null) {
                C1CR c1cr = user.A0X;
                C24750yX.A0C(c1cr);
                UserKey userKey = user.A0n;
                C24750yX.A0C(userKey);
                Capabilities capabilitiesA00 = A00(fbUserSession, c1cr, threadKey, userKey, "otherUser");
                AnonymousClass402 anonymousClass402 = (AnonymousClass402) C273418w.A0D(((C5TF) C273418w.A0D(this.A05)).A00);
                C1CS c1cs = user.A0s;
                if (c1cs == null) {
                    c1cs = C1CS.A05;
                }
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) capabilitiesA00, (Object) C5TF.A00(AnonymousClass402.A00(anonymousClass402, c1cs)));
                Parcelable.Creator creator = Capabilities.CREATOR;
                C24750yX.A0F(immutableListM412of);
                C34441dx c34441dxA00 = C1DG.A00(immutableListM412of);
                if (!ThreadKey.A0q(threadKey)) {
                    str = "OPTIMISTIC_CANONICAL";
                } else if (!user.A1h) {
                    C273418w.A0G(this.A03);
                    C1BN.A0A();
                    if (!C18N.A1X(C1CO.A08(), 36316748806499853L)) {
                        C273418w.A0G(this.A03);
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A08(), 36316748806499853L)) {
                        }
                    }
                    str = "OPTIMISTIC_CANONICAL_HIDE_CALL_BUTTONS";
                }
                C2MQ c2mq = new C2MQ();
                c2mq.A0i = threadKey;
                c2mq.A0c = EnumC28011By.A0S;
                c2mq.A1p = "UNSET_LAST_MESSAGE_ID";
                ThreadSummary threadSummary2 = new ThreadSummary(c2mq);
                if (c33901cz == null) {
                    c33901cz2 = C33901cz.A01;
                }
                ((T9w) C1Y5.A00("com_facebook_messaging_capability_thread_plugins_interfaces_threadcapabilitycomputation_ThreadCapabilityComputationSpec", str, new Object[]{context, threadSummary2, c34441dxA00, fbUserSession, user, c33901cz2})).A00.AHI();
                return new Capabilities(c34441dxA00.A00);
            }
        }
        return A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x00f0 A[Catch: Exception -> 0x00f5, all -> 0x00fb, TRY_LEAVE, TryCatch #6 {Exception -> 0x00f5, blocks: (B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8), top: B:448:0x00bc, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x011a A[Catch: all -> 0x03dd, TRY_LEAVE, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0127 A[Catch: all -> 0x03dd, TRY_ENTER, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0185 A[Catch: Exception -> 0x018f, all -> 0x0193, TRY_LEAVE, TryCatch #1 {Exception -> 0x018f, blocks: (B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e), top: B:443:0x0137, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01b0 A[Catch: all -> 0x03dd, TRY_LEAVE, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x01c5 A[Catch: all -> 0x03dd, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0207 A[Catch: Exception -> 0x020a, all -> 0x020e, TRY_LEAVE, TryCatch #3 {Exception -> 0x020a, blocks: (B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef), top: B:445:0x01d5, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x022b A[Catch: all -> 0x03dd, TRY_LEAVE, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0240 A[Catch: all -> 0x03dd, TryCatch #14 {all -> 0x03dd, blocks: (B:242:0x00ac, B:244:0x00b0, B:266:0x0106, B:268:0x010e, B:263:0x00fc, B:411:0x031c, B:412:0x031f, B:269:0x0114, B:271:0x011a, B:402:0x02ff, B:404:0x0307, B:408:0x0311, B:273:0x0127, B:275:0x012b, B:308:0x019e, B:310:0x01a6, B:305:0x0194, B:311:0x01ac, B:313:0x01b0, B:315:0x01bb, B:318:0x01c5, B:320:0x01c9, B:340:0x0219, B:342:0x0221, B:337:0x020f, B:343:0x0227, B:345:0x022b, B:347:0x0236, B:350:0x0240, B:352:0x0244, B:385:0x02c0, B:387:0x02c8, B:382:0x02b4, B:388:0x02ce, B:390:0x02d2, B:399:0x02f6, B:321:0x01d5, B:323:0x01dd, B:329:0x01f5, B:331:0x0202, B:332:0x0207, B:324:0x01e2, B:326:0x01ea, B:327:0x01ef, B:334:0x020b, B:335:0x020d, B:272:0x0123, B:406:0x030f, B:314:0x01b9, B:346:0x0234, B:391:0x02db, B:393:0x02e5, B:395:0x02e9, B:397:0x02f1, B:398:0x02f4, B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae, B:379:0x02b0, B:380:0x02b2, B:276:0x0137, B:278:0x013f, B:292:0x0175, B:294:0x0180, B:295:0x0185, B:279:0x0144, B:281:0x014a, B:283:0x014e, B:284:0x0153, B:290:0x016d, B:287:0x0159, B:289:0x016a, B:299:0x018b, B:300:0x018e, B:302:0x0190, B:303:0x0192, B:245:0x00bc, B:247:0x00c4, B:255:0x00de, B:257:0x00eb, B:258:0x00f0, B:248:0x00c9, B:250:0x00cf, B:252:0x00d3, B:253:0x00d8, B:260:0x00f6, B:261:0x00fa), top: B:455:0x00ac, inners: #7, #8, #9, #10, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02a5 A[Catch: Exception -> 0x02af, all -> 0x02b3, TRY_LEAVE, TryCatch #0 {Exception -> 0x02af, blocks: (B:353:0x0250, B:355:0x0258, B:369:0x028e, B:371:0x0299, B:372:0x02a5, B:356:0x025d, B:358:0x0263, B:360:0x0267, B:361:0x026c, B:367:0x0286, B:364:0x0272, B:366:0x0283, B:376:0x02ab, B:377:0x02ae), top: B:442:0x0250, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x03b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Capabilities A02(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C33901cz c33901cz) {
        long j;
        boolean zA00;
        Boolean bool;
        int i;
        Object obj;
        Object obj2;
        boolean zBooleanValue;
        Boolean bool2;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        Boolean bool3;
        Capabilities capabilities;
        long j2;
        boolean zA0F;
        boolean z;
        C34441dx c34441dxA00;
        C33901cz c33901cz2 = c33901cz;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadSummary, 2);
        Capabilities capabilities2 = threadSummary.A13;
        ArrayList arrayList = new ArrayList();
        C4GG it = threadSummary.A1B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ParticipantInfo participantInfo = ((ThreadParticipant) it.next()).A05;
            C1CR c1cr = participantInfo.A08;
            C24750yX.A0B(c1cr);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            UserKey userKey = participantInfo.A0G;
            C24750yX.A0B(userKey);
            arrayList.add(A00(fbUserSession, c1cr, threadKey, userKey, "participantInfo"));
        }
        ThreadKey threadKey2 = threadSummary.A0i;
        if (threadKey2.A1H()) {
            this.A02.A00.get();
        } else {
            arrayList.add(C5TF.A00(((AnonymousClass402) ((C5TF) this.A05.A00.get()).A00.A00.get()).A01(threadSummary)));
        }
        C5TH c5th = ((C5TG) C1Y5.A00("com_facebook_messaging_capability_thread_plugins_interfaces_threadtypecapability_ThreadTypeCapabilitySpec", "ALL", new Object[]{threadSummary})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c5th.A07;
        c1ye.A05("messaging.capability.thread.threadtypecapability.ThreadTypeCapabilitySpec", "getCapabilitiesForThreadType");
        try {
            if (c5th.A01 != null) {
                obj = c5th.A01;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                arrayList.add(capabilities);
                ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayList);
                if (((C54182bI) this.A01.A00.get()).A00(threadKey2)) {
                    if (ThreadKey.A0i(threadKey2)) {
                    }
                    List listSingletonList = Collections.singletonList(C1DG.A01(C5TF.A00(((AnonymousClass402) ((C5TF) this.A05.A00.get()).A00.A00.get()).A01(threadSummary)), Capabilities.A01.A02(z ? new int[]{36} : new int[0])));
                    C24750yX.A0C(listSingletonList);
                    c34441dxA00 = C1DG.A00(listSingletonList);
                    c34441dxA00.A02(capabilities2);
                } else {
                    if (ThreadKey.A0i(threadKey2)) {
                    }
                    List listSingletonList2 = Collections.singletonList(C1DG.A01(C5TF.A00(((AnonymousClass402) ((C5TF) this.A05.A00.get()).A00.A00.get()).A01(threadSummary)), Capabilities.A01.A02(z ? new int[]{36} : new int[0])));
                    C24750yX.A0C(listSingletonList2);
                    c34441dxA00 = C1DG.A00(listSingletonList2);
                    c34441dxA00.A02(capabilities2);
                }
                return new Capabilities(c34441dxA00.A00);
            }
            try {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.communitymessaging.threadcapabilities.implementation.CommunityThreadTypeCapability");
                try {
                    Boolean boolBZU = c5th.A05.BZU("com.facebook.messaging.communitymessaging.plugins.threadcapabilities.CommunitymessagingThreadcapabilitiesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        zA00 = (C5TI.A00 != i2 || (bool = C5TI.A01) == null) ? C5TI.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary2 = c5th.A06;
                        C24750yX.A0G(threadSummary2, 0);
                        if (ThreadKey.A0a(threadSummary2.A0i)) {
                            c5th.A01 = C1Y5.A02;
                        } else {
                            c5th.A01 = C1Y5.A03;
                        }
                        long j3 = c1ye.A00;
                        if (Systrace.A0F(j3)) {
                            C0CT.A00(j3, -1763805368);
                        }
                        obj = c5th.A01;
                        obj2 = C1Y5.A03;
                        try {
                            try {
                                if (obj == obj2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.threadcapabilities.implementation.CommunityThreadTypeCapability", "getCapabilitiesForThreadType");
                                    capabilities = C5TL.A03;
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (c5th.A04 == null) {
                                    try {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A02("messaging.publicchats.threadcapabilities.implementation.DiscoverablePublicThreadTypeCapability");
                                        try {
                                            Boolean boolBZU2 = c5th.A05.BZU("com.facebook.messaging.publicchats.plugins.threadcapabilities.PublicchatsThreadcapabilitiesKillSwitch");
                                            if (boolBZU2 != null) {
                                                zBooleanValue = boolBZU2.booleanValue();
                                            } else {
                                                int i3 = C1Y5.A00;
                                                int i4 = C5TJ.A00;
                                                if (i4 != i3 || (bool2 = C5TJ.A01) == null) {
                                                    if (C5TJ.A01 == null || i4 != i3) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A03("messaging.publicchats.threadcapabilities.PublicchatsThreadcapabilitiesKillSwitch");
                                                        try {
                                                            try {
                                                                C5TJ.A01 = true;
                                                                C5TJ.A00 = i3;
                                                            } catch (Exception e) {
                                                                throw e;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue = C5TJ.A01.booleanValue();
                                                } else {
                                                    zBooleanValue = bool2.booleanValue();
                                                }
                                            }
                                            if (zBooleanValue) {
                                                ThreadSummary threadSummary3 = c5th.A06;
                                                C24750yX.A0G(threadSummary3, 0);
                                                if (C2TH.A08(threadSummary3)) {
                                                    c5th.A04 = C1Y5.A02;
                                                } else {
                                                    c5th.A04 = obj2;
                                                }
                                                long j4 = c1ye.A00;
                                                if (Systrace.A0F(j4)) {
                                                    C0CT.A00(j4, -1763805368);
                                                }
                                                if (c5th.A04 == obj2) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.publicchats.threadcapabilities.implementation.DiscoverablePublicThreadTypeCapability", "getCapabilitiesForThreadType");
                                                    capabilities = C5TL.A06;
                                                    if (zA0F) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else if (c5th.A02 == null) {
                                                    try {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A02("messaging.msys.advancedcrypto.threadcapabilities.AdvancedCryptoThreadTypeCapability");
                                                        try {
                                                            Boolean boolBZU3 = c5th.A05.BZU("com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch");
                                                            if (boolBZU3 != null) {
                                                                zBooleanValue2 = boolBZU3.booleanValue();
                                                            } else {
                                                                int i5 = C1Y5.A00;
                                                                Boolean boolA00 = C5TK.A00(i5);
                                                                zBooleanValue2 = boolA00 != null ? boolA00.booleanValue() : C5TK.A01(c1ye, atomicInteger, i5);
                                                            }
                                                            if (zBooleanValue2) {
                                                                ThreadSummary threadSummary4 = c5th.A06;
                                                                C24750yX.A0G(threadSummary4, 0);
                                                                if (ThreadKey.A0Y(threadSummary4.A0i)) {
                                                                    c5th.A02 = C1Y5.A02;
                                                                } else {
                                                                    c5th.A02 = obj2;
                                                                }
                                                                long j5 = c1ye.A00;
                                                                if (Systrace.A0F(j5)) {
                                                                    C0CT.A00(j5, -1763805368);
                                                                }
                                                                if (c5th.A02 == obj2) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.msys.advancedcrypto.threadcapabilities.AdvancedCryptoThreadTypeCapability", "getCapabilitiesForThreadType");
                                                                    capabilities = C5TL.A00;
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    if (c5th.A03 == null) {
                                                                        try {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.publicchats.broadcastchats.threadcapabilities.threadtypecapability.PublicBroadcastThreadTypeCapability");
                                                                            try {
                                                                                Boolean boolBZU4 = c5th.A05.BZU("com.facebook.messaging.publicchats.broadcastchats.plugins.threadcapabilities.PublicchatsBroadcastchatsThreadcapabilitiesKillSwitch");
                                                                                if (boolBZU4 != null) {
                                                                                    zBooleanValue3 = boolBZU4.booleanValue();
                                                                                } else {
                                                                                    int i6 = C1Y5.A00;
                                                                                    int i7 = AbstractC1282262a.A00;
                                                                                    if (i7 != i6 || (bool3 = AbstractC1282262a.A01) == null) {
                                                                                        if (AbstractC1282262a.A01 == null || i7 != i6) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A03("messaging.publicchats.broadcastchats.threadcapabilities.PublicchatsBroadcastchatsThreadcapabilitiesKillSwitch");
                                                                                            try {
                                                                                                try {
                                                                                                    AbstractC1282262a.A01 = true;
                                                                                                    AbstractC1282262a.A00 = i6;
                                                                                                } catch (Exception e2) {
                                                                                                    throw e2;
                                                                                                }
                                                                                            } finally {
                                                                                            }
                                                                                        }
                                                                                        zBooleanValue3 = AbstractC1282262a.A01.booleanValue();
                                                                                    } else {
                                                                                        zBooleanValue3 = bool3.booleanValue();
                                                                                    }
                                                                                }
                                                                                if (zBooleanValue3) {
                                                                                    ThreadSummary threadSummary5 = c5th.A06;
                                                                                    C24750yX.A0G(threadSummary5, 0);
                                                                                    if (C2TH.A07(threadSummary5)) {
                                                                                        c5th.A00 = new PublicBroadcastThreadTypeCapability(threadSummary5);
                                                                                        c5th.A03 = C1Y5.A02;
                                                                                    } else {
                                                                                        c5th.A03 = obj2;
                                                                                    }
                                                                                    long j6 = c1ye.A00;
                                                                                    if (Systrace.A0F(j6)) {
                                                                                        C0CT.A00(j6, -1763805368);
                                                                                    }
                                                                                }
                                                                            } catch (Exception e3) {
                                                                                c5th.A03 = obj2;
                                                                                throw e3;
                                                                            }
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (c5th.A03 != obj2) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.publicchats.broadcastchats.threadcapabilities.threadtypecapability.PublicBroadcastThreadTypeCapability", "getCapabilitiesForThreadType");
                                                                        ThreadSummary threadSummary6 = c5th.A00.A00;
                                                                        capabilities = (C2TH.A07(threadSummary6) && threadSummary6.A29 && threadSummary6.Adv() != C2MO.A03) ? C5TL.A05 : C5TL.A04;
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else {
                                                                        c1ye.A00();
                                                                        capabilities = C5TL.A01;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Exception e4) {
                                                            c5th.A02 = obj2;
                                                            throw e4;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } else if (c5th.A02 == obj2) {
                                                }
                                            }
                                        } catch (Exception e5) {
                                            c5th.A04 = obj2;
                                            throw e5;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else if (c5th.A04 == obj2) {
                                }
                                arrayList.add(capabilities);
                                ImmutableList immutableListA002 = AbstractC07670Bu.A00(arrayList);
                                if ((((C54182bI) this.A01.A00.get()).A00(threadKey2) || ((ThreadKey.A0Y(threadKey2) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315885528426858L)) || ThreadKey.A0l(threadKey2))) && capabilities2 != null) {
                                    if (ThreadKey.A0i(threadKey2)) {
                                        this.A02.A00.get();
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    List listSingletonList22 = Collections.singletonList(C1DG.A01(C5TF.A00(((AnonymousClass402) ((C5TF) this.A05.A00.get()).A00.A00.get()).A01(threadSummary)), Capabilities.A01.A02(z ? new int[]{36} : new int[0])));
                                    C24750yX.A0C(listSingletonList22);
                                    c34441dxA00 = C1DG.A00(listSingletonList22);
                                    c34441dxA00.A02(capabilities2);
                                } else {
                                    Parcelable.Creator creator = Capabilities.CREATOR;
                                    c34441dxA00 = C1DG.A00(immutableListA002);
                                    if (c33901cz == null) {
                                        c33901cz2 = C33901cz.A01;
                                    }
                                    ((T9w) C1Y5.A00("com_facebook_messaging_capability_thread_plugins_interfaces_threadcapabilitycomputation_ThreadCapabilityComputationSpec", "ALL", new Object[]{context, threadSummary, c34441dxA00, fbUserSession, user, c33901cz2})).A00.AHI();
                                }
                                return new Capabilities(c34441dxA00.A00);
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e6) {
                            throw e6;
                        }
                    }
                } catch (Exception e7) {
                    c5th.A01 = C1Y5.A03;
                    throw e7;
                }
            } catch (Throwable th4) {
                th = th4;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
