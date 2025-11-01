package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.tray.model.metadata.memories.TrayListItemMemoriesMetadata;
import com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotePromptsMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata;
import com.facebook.messaging.tray.model.metadata.unreadreels.TrayListItemUnreadReelsMetadata;
import com.facebook.messaging.tray.plugins.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.resources.impl.WaitingForStringsActivity;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.2t0 */
/* loaded from: classes2.dex */
public final class C62922t0 implements C4LW {

    /* renamed from: $t */
    public final int f212$t;
    public final Object A00;

    public C62922t0(Object obj, int i) {
        this.f212$t = i;
        this.A00 = obj;
    }

    public static final C78063jw A00(StaticUnitConfig staticUnitConfig, MemoriesTrayPogModel memoriesTrayPogModel) {
        C24750yX.A0G(staticUnitConfig, 0);
        C78063jw c78063jw = new C78063jw(null, staticUnitConfig);
        c78063jw.A00 = memoriesTrayPogModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c78063jw;
    }

    public static final C78073jx A01(StaticUnitConfig staticUnitConfig, UnreadReelsViewerModel unreadReelsViewerModel) {
        C24750yX.A0G(staticUnitConfig, 0);
        C78073jx c78073jx = new C78073jx(null, staticUnitConfig);
        c78073jx.A00 = unreadReelsViewerModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c78073jx;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        C62922t0 c62922t0 = (C62922t0) obj;
        List list = (List) obj2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        WaitingForStringsActivity waitingForStringsActivity = (WaitingForStringsActivity) c62922t0.A00;
        C28551Ff c28551Ff = (C28551Ff) C18N.A0p(list);
        if (c28551Ff != null) {
            z = true;
            if (!c28551Ff.A01) {
                z = false;
                if (c28551Ff != null) {
                    arrayListA0t.add(c28551Ff.A00);
                }
            }
        }
        if (z) {
            C62112rg.A0A(C273418w.A03(waitingForStringsActivity.A09.A00), "fbresources_waiting_complete");
        } else {
            Preconditions.checkNotNull(c28551Ff);
            Throwable th = c28551Ff.A00;
            if (th != null) {
                C18960nH.A0H(WaitingForStringsActivity.A0P, "Failed to fetch android native strings from server.", th);
                C1OC c1oc = waitingForStringsActivity.A09;
                Locale locale = waitingForStringsActivity.A08.A0G;
                C1Ct c1Ct = waitingForStringsActivity.A08;
                c1oc.A00(c1Ct.A0E != null ? c1Ct.A0E : C0RG.A0N, "downloaded", th, locale, true);
                C69673Gw c69673Gw = waitingForStringsActivity.A0A;
                AnonymousClass066.A00(waitingForStringsActivity.A06);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c69673Gw.A00)).markerAnnotate(4456452, "native_download_failed", th.toString());
            }
        }
        waitingForStringsActivity.A0O = !z;
        C28551Ff c28551Ff2 = (C28551Ff) list.get(1);
        if (c28551Ff2 != null) {
            z2 = true;
            if (!c28551Ff2.A01) {
                z2 = false;
                if (c28551Ff2 != null) {
                    arrayListA0t.add(c28551Ff2.A00);
                }
            }
        }
        if (z2) {
            C62112rg.A0A(C273418w.A03(waitingForStringsActivity.A09.A00), "fb_react_native_resources_waiting_complete");
        } else {
            String string = waitingForStringsActivity.A0C.toString();
            Preconditions.checkNotNull(c28551Ff2);
            Throwable th2 = c28551Ff2.A00;
            if (th2 != null) {
                C18960nH.A0H(WaitingForStringsActivity.A0P, "Failed to fetch ReactNative strings from server.", th2);
                C1OC c1oc2 = waitingForStringsActivity.A09;
                AnonymousClass066.A00(waitingForStringsActivity.A06);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c1oc2.A00), "fb_react_native_resources_loading_failure");
                if (c62112rgA0A.isSampled()) {
                    if (string != null) {
                        c62112rgA0A.A7f("locale", string);
                    }
                    c62112rgA0A.A0D("is_from_waiting_activity_screen");
                    c62112rgA0A.A7f("error", th2.toString());
                    c62112rgA0A.Beo();
                }
                ((LightweightQuickPerformanceLogger) C273418w.A0D(waitingForStringsActivity.A0A.A00)).markerAnnotate(4456452, "rn_download_failed", th2.toString());
            }
        }
        waitingForStringsActivity.A0N = !z2;
        if (waitingForStringsActivity.A0N || waitingForStringsActivity.A0O) {
            c62922t0.A03(arrayListA0t);
            return;
        }
        C1OC c1oc3 = waitingForStringsActivity.A09;
        waitingForStringsActivity.A2g();
        C62112rg.A0A(C273418w.A03(c1oc3.A00), "fb_all_string_resources_waiting_complete");
        ((LightweightQuickPerformanceLogger) C273418w.A0D(waitingForStringsActivity.A0A.A00)).markerEnd(4456452, (short) 2);
        WaitingForStringsActivity.A1A(waitingForStringsActivity);
    }

    private void A03(List list) {
        WaitingForStringsActivity waitingForStringsActivity = (WaitingForStringsActivity) this.A00;
        C69673Gw c69673Gw = waitingForStringsActivity.A0A;
        AnonymousClass066.A00(waitingForStringsActivity.A06);
        ((LightweightQuickPerformanceLogger) C273418w.A0D(c69673Gw.A00)).markerEnd(4456452, (short) 3);
        waitingForStringsActivity.A01.setVisibility(8);
        waitingForStringsActivity.A00.setVisibility(0);
        boolean z = waitingForStringsActivity.A0D;
        View view = waitingForStringsActivity.A04;
        if (z) {
            view.setVisibility(0);
            waitingForStringsActivity.A03.setVisibility(0);
            waitingForStringsActivity.A05.setVisibility(8);
            waitingForStringsActivity.A02.setVisibility(8);
        } else {
            view.setVisibility(8);
            waitingForStringsActivity.A03.setVisibility(8);
            waitingForStringsActivity.A05.setVisibility(0);
            waitingForStringsActivity.A02.setVisibility(0);
        }
        if (!list.isEmpty() && AbstractC272018e.A05(66263) == TriState.YES) {
            ((C133746Pz) C28231Dh.A01(waitingForStringsActivity, 49494)).A02(new C152387Av(AbstractC10760Rg.A0k("Internal build only: ", "Could not fetch strings from server: ", new Joiner(" - ").join(list))));
        }
        waitingForStringsActivity.A0K.get();
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        boolean z;
        switch (this.f212$t) {
            case 0:
                ((C1GS) this.A00).A03.countDown();
                return;
            case 1:
            case 5:
            default:
                return;
            case 2:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                C53972al c53972al = (C53972al) this.A00;
                synchronized (c53972al) {
                    z = false;
                    if (c53972al.A01 != null) {
                        z = true;
                        c53972al.A01 = null;
                    }
                }
                if (z) {
                    c53972al.A07(th);
                    return;
                }
                return;
            case 4:
                C2W7.A00((C2W7) this.A00, 2, false, false);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                DefaultPresenceManager.A0I((DefaultPresenceManager) this.A00);
                return;
            case 7:
                C18960nH.A0H("QuickPerformanceLoggerImpl", "Failed to notify metadata collection or to visit QPL event", th);
                return;
            case 8:
                C18960nH.A0Q("OptionalStringResourcesLoader", th, "Failed to load Optional string resources!");
                return;
            case 9:
                WaitingForStringsActivity waitingForStringsActivity = (WaitingForStringsActivity) this.A00;
                waitingForStringsActivity.A0O = true;
                waitingForStringsActivity.A0N = true;
                C18960nH.A0H(WaitingForStringsActivity.A0P, "Unexpected failure loading resources", th);
                A03(AbstractC29301Ir.A03(th));
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:450:0x01fd, code lost:
    
        r4 = r5.A0n;
        r13 = r0.A09.A00;
        r37 = ((p000X.C46M) r13.get()).BcN(r4);
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0233, code lost:
    
        if (((com.facebook.user.model.User) p000X.AbstractC272018e.A05(66265)).A0H >= ((int) ((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) p000X.C31991Xn.A01((p000X.C31991Xn) r0.A07.A00.get())).AxI(72621484596462228L))) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0235, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0236, code lost:
    
        r9 = (p000X.C46M) r13.get();
        r3 = (p000X.C36011h1) r0.A06.A00.get();
        r2 = r0.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0248, code lost:
    
        if (r14 == false) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x024a, code lost:
    
        if (r2 == null) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x024c, code lost:
    
        r11 = r3.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0250, code lost:
    
        r38 = r9.DLV(r4, r11);
        r14 = r0.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0256, code lost:
    
        if (r14 == null) goto L621;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0258, code lost:
    
        r29 = p000X.C36541hw.A0B;
        r13 = new com.facebook.messaging.inbox2.activenow.model.Entity(p000X.EnumC82923sw.USER, null, r5);
        r3 = r0.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0264, code lost:
    
        if (r3 != null) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0266, code lost:
    
        r24 = "messengerThreadTileViewDataFactory";
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x026a, code lost:
    
        if (r2 == null) goto L623;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x026c, code lost:
    
        r11 = (int) ((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) p000X.C1CO.A08()).AxI(36592189361488472L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x027d, code lost:
    
        if (r37 == false) goto L477;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x027f, code lost:
    
        r2 = p000X.EnumC51172Oe.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x0281, code lost:
    
        r35 = r3.A0S(r5, r2);
        r2 = (com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata) r6.A00(com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata.A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x028d, code lost:
    
        if (r2 == null) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x028f, code lost:
    
        r9 = r2.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0291, code lost:
    
        r2 = (com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata) r6.A00(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0297, code lost:
    
        if (r2 == null) goto L624;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0299, code lost:
    
        r5 = r2.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x029b, code lost:
    
        if (r5 == null) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x029d, code lost:
    
        r2 = r0.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x029f, code lost:
    
        if (r2 != null) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x02a1, code lost:
    
        r24 = "presenceLoggerItemFactory";
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x02a5, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x02a7, code lost:
    
        if (r38 == false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x02a9, code lost:
    
        r2 = p000X.EnumC51172Oe.A0a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x02ac, code lost:
    
        r2 = p000X.EnumC51172Oe.A0T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x02b1, code lost:
    
        if (r0.A01 == null) goto L627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x02b3, code lost:
    
        r3 = (com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata) r6.A00(com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata.A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x02bb, code lost:
    
        if (r3 == null) goto L489;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x02bd, code lost:
    
        r3 = r3.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x02bf, code lost:
    
        r2 = r2.A01;
        r46 = r2.AvK(r4);
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x02c6, code lost:
    
        if (r46 == null) goto L488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x02c8, code lost:
    
        r6 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x02ca, code lost:
    
        r45 = p000X.C36551hx.A01(r6);
        r44 = com.google.common.collect.RegularImmutableMap.A03;
        p000X.C24750yX.A0C(r44);
        r23.add((java.lang.Object) new p000X.C78453ki(r14, r5, r29, r13, r15, r32, r9, new com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem(r3, r44, r45, r46, null, r2.BcN(r4)), r35, r16, r37, r38));
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x02fc, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0549, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Removed duplicated region for block: B:409:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0370 A[PHI: r1
      0x0370: PHI (r1v25 X.1gd) = (r1v24 X.1gd), (r1v41 X.1gd), (r1v42 X.1gd) binds: [B:502:0x034e, B:506:0x0361, B:509:0x0367] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:661:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        C35751gX c35751gX;
        PlatformedTrayInboxUnitItemSupplierStrategyImpl platformedTrayInboxUnitItemSupplierStrategyImpl;
        UnreadReelsViewerModel unreadReelsViewerModel;
        MemoriesTrayPogModel memoriesTrayPogModel;
        Note note;
        int i;
        EnumC50882Mq enumC50882MqB0f;
        ThreadKey threadKey;
        ImmutableList immutableList;
        C78483kl c78483klA00;
        switch (this.f212$t) {
            case 0:
                ((C1GS) this.A00).A03.countDown();
                return;
            case 1:
                ((C24K) this.A00).A00 = null;
                return;
            case 2:
            case 7:
            case 8:
            default:
                return;
            case 3:
                C4AG c4ag = (C4AG) obj;
                C53972al c53972al = (C53972al) this.A00;
                synchronized (c53972al) {
                    z = false;
                    if (c53972al.A01 != null) {
                        z = true;
                        c53972al.A01 = null;
                        c53972al.A00 = c4ag;
                    }
                }
                if (c4ag == null) {
                    c53972al.A07(AnonymousClass001.A0P("DataSource creation failed"));
                    return;
                } else if (z) {
                    c4ag.DDv(new AnonymousClass495() { // from class: X.2ap
                        public C54012ap() {
                        }

                        @Override // p000X.AnonymousClass495
                        public void BtJ(C4AG c4ag2) {
                            C53972al c53972al2 = c53972al;
                            synchronized (c53972al2) {
                                if (c53972al2.A00 == c4ag2) {
                                    c53972al2.A00 = null;
                                }
                            }
                            c4ag2.AGF();
                        }

                        @Override // p000X.AnonymousClass495
                        public void C4U(C4AG c4ag2) {
                            Throwable th;
                            C53972al c53972al2 = c53972al;
                            synchronized (c53972al2) {
                                th = null;
                                if (c53972al2.A00 == c4ag2) {
                                    Throwable thAnr = c4ag2.Anr();
                                    c53972al2.A00 = null;
                                    th = thAnr;
                                }
                            }
                            c4ag2.AGF();
                            c53972al2.A07(th);
                        }

                        @Override // p000X.AnonymousClass495
                        public void CHJ(C4AG c4ag2) {
                            C2D2 c2d2;
                            boolean zBXc;
                            C53972al c53972al2 = c53972al;
                            synchronized (c53972al2) {
                                c2d2 = null;
                                if (c53972al2.A00 == c4ag2) {
                                    C2D2 c2d22 = (C2D2) c4ag2.BAr();
                                    zBXc = c4ag2.BXc();
                                    if (zBXc) {
                                        c53972al2.A00 = null;
                                    }
                                    c2d2 = c2d22;
                                } else {
                                    zBXc = false;
                                }
                            }
                            if (zBXc) {
                                c4ag2.AGF();
                            }
                            c53972al2.A08(c2d2, ((AbstractC29761Kr) c4ag2).A04, zBXc);
                        }

                        @Override // p000X.AnonymousClass495
                        public void CN0(C4AG c4ag2) {
                            c53972al.A05(c4ag2.B7m());
                        }
                    }, C1E5.A01);
                    return;
                } else {
                    c4ag.AGF();
                    return;
                }
            case 4:
                int iA01 = AnonymousClass001.A01(obj);
                C2W7 c2w7 = (C2W7) this.A00;
                if (iA01 != 1) {
                    C2W7.A00(c2w7, 2, false, false);
                    return;
                }
                if (C40351pV.A02(c2w7.A00, (C40351pV) C273418w.A0D(c2w7.A02))) {
                    z2 = C18N.A1X(C1CO.A08(), 36318243456431750L);
                }
                C2W7.A00(c2w7, 1, true, z2);
                return;
            case 5:
                C56482ff c56482ff = (C56482ff) obj;
                if (c56482ff != null) {
                    C36491hr c36491hr = (C36491hr) this.A00;
                    C0M4 c0m4 = c36491hr.A06.A00;
                    C36531hv c36531hv = (C36531hv) c0m4.get();
                    if (!C36531hv.A00(c36531hv) && c56482ff.A04 && c36531hv.A02.get() == 1 && c56482ff.A00 == 0) {
                        return;
                    }
                    AtomicInteger atomicInteger = ((C36531hv) c0m4.get()).A02;
                    if (atomicInteger.get() == 2 && !c56482ff.A02.isEmpty() && c56482ff.A00 == 1) {
                        atomicInteger.set(1);
                    }
                    ImmutableList immutableList2 = c56482ff.A02;
                    if (immutableList2 != null && !immutableList2.isEmpty()) {
                        c36491hr.A07.set(true);
                    }
                    C35851gj c35851gj = c36491hr.A00;
                    if (c35851gj != null) {
                        C35831gh c35831gh = c35851gj.A00;
                        C35861gk c35861gk = c35831gh.A00;
                        if (c35861gk == null) {
                            str2 = "callback";
                        } else {
                            C36541hw c36541hw = (C36541hw) c35831gh.A01.A00.get();
                            ImmutableList.Builder builder = ImmutableList.builder();
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            boolean zA07 = ((C31951Xi) c36541hw.A0A.A00.get()).A07();
                            boolean z3 = c56482ff.A03;
                            C36611i3 c36611i3 = c36541hw.A02;
                            str = "dataCache";
                            if (c36611i3 != null) {
                                str2 = "fbUserSession";
                                if (c36541hw.A01 != null) {
                                    List listA0B = c36611i3.A0B(C0RG.A00);
                                    C24750yX.A0C(immutableList2);
                                    Iterator<E> it = immutableList2.iterator();
                                    C35801gd c35801gd = null;
                                    C78063jw c78063jwA00 = null;
                                    C78073jx c78073jxA01 = null;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            HeterogeneousMap heterogeneousMap = HeterogeneousMap.A02;
                                            StaticUnitConfig staticUnitConfig = C35751gX.A09;
                                            StaticUnitConfig staticUnitConfig2 = C36541hw.A0B;
                                            ImmutableList immutableListBuild = builder.build();
                                            ImmutableList immutableListBuild2 = builder2.build();
                                            ImmutableList immutableListBuild3 = builder3.build();
                                            if (c35801gd == null) {
                                                c36541hw.A08.A00.get();
                                                FbUserSession fbUserSession = c36541hw.A01;
                                                c35801gd = null;
                                                if (fbUserSession != null) {
                                                    if (C35791gc.A04(fbUserSession)) {
                                                        FbUserSession fbUserSession2 = c36541hw.A01;
                                                        if (fbUserSession2 != null) {
                                                            C24750yX.A0G(staticUnitConfig2, 1);
                                                            c35801gd = new C35801gd(fbUserSession2, staticUnitConfig2, null, null);
                                                            c35751gX = new C35751gX(staticUnitConfig2, c78063jwA00, c35801gd, c78073jxA01, heterogeneousMap, immutableListBuild, immutableListBuild2, immutableListBuild3, false);
                                                            platformedTrayInboxUnitItemSupplierStrategyImpl = c35861gk.A02;
                                                            if (!C24750yX.areEqual(platformedTrayInboxUnitItemSupplierStrategyImpl.A00, c35751gX)) {
                                                            }
                                                            if (c35831gh.A06.compareAndSet(true, false)) {
                                                            }
                                                        }
                                                    } else {
                                                        c35751gX = new C35751gX(staticUnitConfig2, c78063jwA00, c35801gd, c78073jxA01, heterogeneousMap, immutableListBuild, immutableListBuild2, immutableListBuild3, false);
                                                        platformedTrayInboxUnitItemSupplierStrategyImpl = c35861gk.A02;
                                                        if (!C24750yX.areEqual(platformedTrayInboxUnitItemSupplierStrategyImpl.A00, c35751gX)) {
                                                            platformedTrayInboxUnitItemSupplierStrategyImpl.A00 = c35751gX;
                                                            c35861gk.A01.A00("FRIENDS_INBOX_UNIT", "tray data updated");
                                                            C51642Ql c51642Ql = (C51642Ql) platformedTrayInboxUnitItemSupplierStrategyImpl.A03.A00.get();
                                                            Context context = platformedTrayInboxUnitItemSupplierStrategyImpl.A01;
                                                            ImmutableList immutableList3 = c35751gX.A04;
                                                            ArrayList arrayList = new ArrayList();
                                                            Iterator<E> it2 = immutableList3.iterator();
                                                            while (it2.hasNext()) {
                                                                User userA04 = ((C78453ki) it2.next()).A04();
                                                                if (userA04 != null) {
                                                                    arrayList.add(userA04);
                                                                }
                                                            }
                                                            if (!arrayList.isEmpty()) {
                                                                C0K4 c0k4 = c51642Ql.A06;
                                                                if (((Number) c0k4.getValue()).intValue() > 0 && !c51642Ql.A04.getAndSet(true)) {
                                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                    Iterator it3 = arrayList.iterator();
                                                                    while (it3.hasNext()) {
                                                                        Object next = it3.next();
                                                                        if (!((User) next).A0B()) {
                                                                            arrayListA0t.add(next);
                                                                        }
                                                                    }
                                                                    List listA0p = AbstractC12100Xa.A0p(arrayListA0t, C18P.A0A(c0k4));
                                                                    FbUserSession fbUserSession3 = c51642Ql.A00;
                                                                    Executor executorA0E = C273418w.A0E(c51642Ql.A01);
                                                                    C29974E3p c29974E3p = new C29974E3p(36, c51642Ql, context);
                                                                    C18O.A1L(listA0p, 1, executorA0E);
                                                                    C112695Px c112695Px = (C112695Px) AbstractC272018e.A08(context, null, 82912);
                                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
                                                                    Iterator it4 = listA0p.iterator();
                                                                    while (it4.hasNext()) {
                                                                        User userA0Z = C18N.A0Z(it4);
                                                                        SettableFuture settableFutureA0f = C18N.A0f();
                                                                        C1E6.A0E(new C28533DcN(settableFutureA0f, arrayListA0t2, 23), c112695Px.A04(fbUserSession3, userA0Z, false), executorA0E);
                                                                        arrayListA1R.add(settableFutureA0f);
                                                                    }
                                                                    C1E6.A05(C1E6.A00(arrayListA1R)).A01(new CallableC56303Rzv(arrayListA0t2, c29974E3p, 0), executorA0E);
                                                                }
                                                            }
                                                            AnonymousClass214 anonymousClass214 = (AnonymousClass214) c35861gk.A00.A00.get();
                                                            ImmutableList immutableList4 = platformedTrayInboxUnitItemSupplierStrategyImpl.A00.A04;
                                                            Integer numValueOf = Integer.valueOf(immutableList4 != null ? immutableList4.size() : -1);
                                                            ImmutableList immutableList5 = platformedTrayInboxUnitItemSupplierStrategyImpl.A00.A05;
                                                            anonymousClass214.A02("PlatformedTrayInboxUnitItemSupplierStrategyImpl", "onNewResult: reason=%s, active now=%d, close connection=%d, notes=%d", "tray data updated", numValueOf, Integer.valueOf(immutableList5 != null ? immutableList5.size() : -1), -1);
                                                        }
                                                        if (c35831gh.A06.compareAndSet(true, false)) {
                                                            return;
                                                        }
                                                        C35911gp c35911gp = ((C35871gl) c35831gh.A02.A00.get()).A01;
                                                        if (c35911gp != null) {
                                                            C35901go c35901go = c35911gp.A00.A00;
                                                            AtomicInteger atomicInteger2 = C1Y5.A04;
                                                            atomicInteger2.getAndIncrement();
                                                            C1YE c1ye = c35901go.A0K;
                                                            c1ye.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "bypassOptionalLoading");
                                                            try {
                                                                if (C35901go.A01(c35901go)) {
                                                                    atomicInteger2.getAndIncrement();
                                                                    c1ye.A04("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl", "bypassOptionalLoading");
                                                                    long j = c1ye.A00;
                                                                    if (Systrace.A0F(j)) {
                                                                        C0CT.A00(j, 820237276);
                                                                    }
                                                                }
                                                                if (C35901go.A00(c35901go)) {
                                                                    atomicInteger2.getAndIncrement();
                                                                    c1ye.A04("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl", "bypassOptionalLoading");
                                                                    C18P.A18(c1ye);
                                                                }
                                                                return;
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }
                                                        str2 = "trayListItemLoaderInterface";
                                                    }
                                                }
                                            }
                                            throw C0RU.createAndThrow();
                                        }
                                        C56462fd c56462fd = (C56462fd) it.next();
                                        HeterogeneousMap heterogeneousMapA00 = c56462fd.A00();
                                        TrayListItemNotePromptsMetadata trayListItemNotePromptsMetadata = (TrayListItemNotePromptsMetadata) heterogeneousMapA00.A00(TrayListItemNotePromptsMetadata.A01);
                                        if (trayListItemNotePromptsMetadata != null && trayListItemNotePromptsMetadata.A00 != null && (c78483klA00 = C36541hw.A00(c36541hw, c56462fd)) != null) {
                                            builder3.add((Object) c78483klA00);
                                        }
                                        User user = c56462fd.A00;
                                        String str3 = user.A17;
                                        FbUserSession fbUserSession4 = c36541hw.A01;
                                        if (fbUserSession4 != null) {
                                            if (C24750yX.areEqual(str3, ((FbUserSessionImpl) fbUserSession4).A00)) {
                                                c36541hw.A08.A00.get();
                                                FbUserSession fbUserSession5 = c36541hw.A01;
                                                c35801gd = null;
                                                noteWithUserInfo = null;
                                                NoteWithUserInfo noteWithUserInfo = null;
                                                if (fbUserSession5 != null) {
                                                    if (C35791gc.A04(fbUserSession5)) {
                                                        FbUserSession fbUserSession6 = c36541hw.A01;
                                                        if (fbUserSession6 != null) {
                                                            StaticUnitConfig staticUnitConfig3 = C36541hw.A0B;
                                                            TrayListItemNotesMetadata trayListItemNotesMetadata = (TrayListItemNotesMetadata) heterogeneousMapA00.A00(TrayListItemNotesMetadata.A01);
                                                            if (trayListItemNotesMetadata != null && (note = trayListItemNotesMetadata.A00) != null) {
                                                                noteWithUserInfo = new NoteWithUserInfo(note, user);
                                                            }
                                                            TrayListItemMontageMetadata trayListItemMontageMetadata = (TrayListItemMontageMetadata) heterogeneousMapA00.A00(TrayListItemMontageMetadata.A01);
                                                            MontageBucketPreview montageBucketPreview = trayListItemMontageMetadata != null ? trayListItemMontageMetadata.A00 : null;
                                                            C24750yX.A0G(staticUnitConfig3, 1);
                                                            c35801gd = new C35801gd(fbUserSession6, staticUnitConfig3, montageBucketPreview, noteWithUserInfo);
                                                            TrayListItemMemoriesMetadata trayListItemMemoriesMetadata = (TrayListItemMemoriesMetadata) heterogeneousMapA00.A00(TrayListItemMemoriesMetadata.A01);
                                                            if (trayListItemMemoriesMetadata != null) {
                                                                TrayListItemUnreadReelsMetadata trayListItemUnreadReelsMetadata = (TrayListItemUnreadReelsMetadata) heterogeneousMapA00.A00(TrayListItemUnreadReelsMetadata.A01);
                                                                if (trayListItemUnreadReelsMetadata == null) {
                                                                }
                                                                c78073jxA01 = null;
                                                                if (unreadReelsViewerModel != null) {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        TrayListItemMemoriesMetadata trayListItemMemoriesMetadata2 = (TrayListItemMemoriesMetadata) heterogeneousMapA00.A00(TrayListItemMemoriesMetadata.A01);
                                                        c78063jwA00 = (trayListItemMemoriesMetadata2 != null || (memoriesTrayPogModel = trayListItemMemoriesMetadata2.A00) == null) ? null : A00(C36541hw.A0B, memoriesTrayPogModel);
                                                        TrayListItemUnreadReelsMetadata trayListItemUnreadReelsMetadata2 = (TrayListItemUnreadReelsMetadata) heterogeneousMapA00.A00(TrayListItemUnreadReelsMetadata.A01);
                                                        unreadReelsViewerModel = trayListItemUnreadReelsMetadata2 == null ? trayListItemUnreadReelsMetadata2.A00 : null;
                                                        c78073jxA01 = null;
                                                        if (unreadReelsViewerModel != null && unreadReelsViewerModel.A00.size() > 0) {
                                                            if (c36541hw.A05 == null) {
                                                                str2 = "unreadReelsGating";
                                                            } else if (C18N.A1X(C1CO.A03(), 72341792023912138L)) {
                                                                c78073jxA01 = A01(C36541hw.A0B, unreadReelsViewerModel);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (zA07 && !z3) {
                                                    AnonymousClass289 anonymousClass289 = TrayListItemRankLoggingMetadata.A01;
                                                    TrayListItemRankLoggingMetadata trayListItemRankLoggingMetadata = (TrayListItemRankLoggingMetadata) heterogeneousMapA00.A00(anonymousClass289);
                                                    if (trayListItemRankLoggingMetadata != null && trayListItemRankLoggingMetadata.A00 != null) {
                                                        Iterator it5 = listA0B.iterator();
                                                        while (true) {
                                                            if (!it5.hasNext()) {
                                                                i = 0;
                                                                enumC50882MqB0f = null;
                                                                threadKey = null;
                                                                break;
                                                            } else {
                                                                ThreadKey threadKey2 = (ThreadKey) it5.next();
                                                                C36611i3 c36611i32 = c36541hw.A02;
                                                                if (c36611i32 != null) {
                                                                    ThreadSummary threadSummaryA05 = c36611i32.A05(threadKey2);
                                                                    if (threadSummaryA05 != null && (immutableList = threadSummaryA05.A1B) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
                                                                        Iterator<E> it6 = immutableList.iterator();
                                                                        while (it6.hasNext()) {
                                                                            ThreadParticipant threadParticipant = (ThreadParticipant) it6.next();
                                                                            UserKey userKey = user.A0n;
                                                                            C24750yX.A0F(threadParticipant);
                                                                            if (C24750yX.areEqual(userKey, C2NN.A00(threadParticipant))) {
                                                                                i = (int) threadSummaryA05.A0O;
                                                                                enumC50882MqB0f = threadSummaryA05.B0f();
                                                                                threadKey = threadSummaryA05.A0i;
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                FbUserSession fbUserSession7 = c36541hw.A01;
                                                if (fbUserSession7 != null) {
                                                    StaticUnitConfig staticUnitConfig4 = C36541hw.A0B;
                                                    TrayListItemNotesMetadata trayListItemNotesMetadata2 = (TrayListItemNotesMetadata) heterogeneousMapA00.A00(TrayListItemNotesMetadata.A01);
                                                    Note note2 = trayListItemNotesMetadata2 != null ? trayListItemNotesMetadata2.A00 : null;
                                                    TrayListItemMontageMetadata trayListItemMontageMetadata2 = (TrayListItemMontageMetadata) heterogeneousMapA00.A00(TrayListItemMontageMetadata.A01);
                                                    MontageBucketPreview montageBucketPreview2 = trayListItemMontageMetadata2 != null ? trayListItemMontageMetadata2.A00 : null;
                                                    C24750yX.A0G(staticUnitConfig4, 1);
                                                    builder2.add((Object) new C56512ft(fbUserSession7, staticUnitConfig4, montageBucketPreview2, note2, user));
                                                }
                                            }
                                            throw C0RU.createAndThrow();
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    str = "callback";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 6:
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A00;
                DefaultPresenceManager.A01(defaultPresenceManager).A01();
                DefaultPresenceManager.A0N(defaultPresenceManager, true);
                DefaultPresenceManager.A0I(defaultPresenceManager);
                return;
            case 9:
                A02(this, obj);
                return;
        }
    }
}
