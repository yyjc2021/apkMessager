package com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncStart;
import com.facebook.messaging.tray.plugins.loader.ainotes.TrayAiNotesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.closeconnections.TrayCloseConnectionsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.memories.TrayMemoriesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.montage.TrayMontageLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.noteprompts.TrayNotePromptsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.notes.TrayNotesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.presence.TrayPresenceLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.unreadreels.TrayUnreadReelsLoaderImpl;
import com.facebook.messaging.tray.plugins.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC12100Xa;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC35411fv;
import p000X.C02M;
import p000X.C0CT;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1E5;
import p000X.C1E6;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C1h0;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C31951Xi;
import p000X.C31991Xn;
import p000X.C35611gH;
import p000X.C35711gS;
import p000X.C35721gT;
import p000X.C35731gU;
import p000X.C35831gh;
import p000X.C35841gi;
import p000X.C35851gj;
import p000X.C35861gk;
import p000X.C35871gl;
import p000X.C35881gm;
import p000X.C35891gn;
import p000X.C35901go;
import p000X.C35911gp;
import p000X.C35961gv;
import p000X.C36011h1;
import p000X.C36021h2;
import p000X.C36051h5;
import p000X.C36141hF;
import p000X.C36201hL;
import p000X.C36211hM;
import p000X.C36441hm;
import p000X.C36461ho;
import p000X.C36471hp;
import p000X.C36481hq;
import p000X.C36491hr;
import p000X.C36501hs;
import p000X.C36521hu;
import p000X.C36531hv;
import p000X.C36541hw;
import p000X.C36551hx;
import p000X.C36571hz;
import p000X.C36611i3;
import p000X.C3HU;
import p000X.C3HV;
import p000X.C3JI;
import p000X.C4EB;
import p000X.C4G2;
import p000X.C4KW;
import p000X.C4LW;
import p000X.C57072h1;
import p000X.C61792r9;
import p000X.C62202rq;
import p000X.C78923lg;

/* loaded from: classes2.dex */
public final class FriendsInboxUnitItemSupplierImplementation {
    public final FbUserSession A00;
    public final C4EB A01;
    public final C35611gH A02;
    public final C35731gU A03;
    public final Context A04;

    public FriendsInboxUnitItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c35611gH, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A04 = context;
        this.A02 = c35611gH;
        this.A00 = fbUserSession;
        this.A01 = AbstractC35411fv.A00(context, new C61792r9(this, 16));
        C35731gU c35731gU = new C35731gU((C35711gS) C1Y5.A00("com_facebook_messaging_tray_plugins_interfaces_itemsupplierstrategy_TrayItemSupplierStrategyInterfaceSpec", "All", new Object[]{context, fbUserSession}));
        this.A03 = c35731gU;
        C35721gT c35721gT = c35731gU.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c35721gT.A02;
        c1ye.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", "init");
        try {
            if (C35721gT.A00(c35721gT)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", "init");
                try {
                    try {
                        PlatformedTrayInboxUnitItemSupplierStrategyImpl platformedTrayInboxUnitItemSupplierStrategyImpl = c35721gT.A00;
                        FbUserSession fbUserSession2 = platformedTrayInboxUnitItemSupplierStrategyImpl.A02;
                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 66117);
                        C35831gh c35831gh = (C35831gh) platformedTrayInboxUnitItemSupplierStrategyImpl.A04.A00.get();
                        Context context2 = platformedTrayInboxUnitItemSupplierStrategyImpl.A01;
                        C35861gk c35861gk = new C35861gk(c273418wA02, c35611gH, platformedTrayInboxUnitItemSupplierStrategyImpl);
                        C0M4 c0m4 = c35831gh.A02.A00;
                        C35871gl c35871gl = (C35871gl) c0m4.get();
                        C35841gi c35841gi = c35831gh.A04;
                        C24750yX.A0G(c35841gi, 2);
                        c35871gl.A00 = c35841gi;
                        C35911gp c35911gp = new C35911gp((C35891gn) C1Y5.A00("com_facebook_messaging_tray_plugins_interfaces_loader_TrayListItemLoaderInterfaceSpec", "All", new Object[]{context2, fbUserSession2}));
                        c35871gl.A01 = c35911gp;
                        C35881gm c35881gm = c35871gl.A03;
                        C35901go c35901go = c35911gp.A00.A00;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye2 = c35901go.A0K;
                        c1ye2.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "init");
                        try {
                            try {
                                if (C35901go.A01(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl", "init");
                                    try {
                                        TrayCloseConnectionsLoaderImpl trayCloseConnectionsLoaderImpl = c35901go.A02;
                                        C24750yX.A0G(c35881gm, 0);
                                        final C1h0 c1h0 = new C1h0(c35881gm, trayCloseConnectionsLoaderImpl);
                                        final C35961gv c35961gv = trayCloseConnectionsLoaderImpl.A04;
                                        c35961gv.A01 = c1h0;
                                        if (c35961gv.A02 == null) {
                                            C02M.A05("ANL:CC_INIT", -809882828);
                                            C36011h1 c36011h1 = (C36011h1) c35961gv.A05.A00.get();
                                            FbUserSession fbUserSession3 = c35961gv.A04;
                                            final int iA08 = C18N.A08(C1CO.A08(), ((C31951Xi) c36011h1.A01.A00.get()).A07() ? 36592189361947228L : 36592189362012765L) + C18N.A08(C31991Xn.A00(c36011h1.A00.A00), 72621484598952603L);
                                            try {
                                                C36021h2 c36021h2 = (C36021h2) C272118f.A01(99344);
                                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                                C24750yX.A0C(immutableListM410of);
                                                C36051h5 c36051h5A04 = c36021h2.A04(immutableListM410of, iA08);
                                                c35961gv.A00 = c36051h5A04;
                                                c36051h5A04.A01 = new C4G2() { // from class: X.1h8
                                                    @Override // p000X.C4G2
                                                    public /* synthetic */ void CCM(Object obj, Object obj2) {
                                                    }

                                                    @Override // p000X.C4G2
                                                    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
                                                        ImmutableList immutableList;
                                                        C36061h6 c36061h6 = (C36061h6) obj2;
                                                        if (c36061h6 == null || (immutableList = c36061h6.A07) == null) {
                                                            return;
                                                        }
                                                        C1h0 c1h02 = c1h0;
                                                        C35961gv c35961gv2 = c35961gv;
                                                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableList);
                                                        C24750yX.A0C(immutableListCopyOf);
                                                        c1h02.A00(C35961gv.A00(c35961gv2, C35961gv.A01(immutableListCopyOf)));
                                                    }

                                                    @Override // p000X.C4G2
                                                    public /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
                                                    }

                                                    @Override // p000X.C4G2
                                                    public /* synthetic */ void CHR(Object obj, Object obj2) {
                                                    }
                                                };
                                                final String strBGD = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c35961gv.A09.A00.get())).BGD(72902959573237953L);
                                                C24750yX.A0C(strBGD);
                                                Context context3 = c35961gv.A03;
                                                C273418w c273418wA00 = AbstractC29061Hl.A00(context3, fbUserSession3, 67950);
                                                c35961gv.A07.A00.get();
                                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340009620017027L) || ((C57072h1) c273418wA00.A00.get()).A02.isEmpty()) {
                                                    ListenableFuture listenableFutureA03 = c35961gv.A0E.A03(iA08);
                                                    C24750yX.A0C(listenableFutureA03);
                                                    C1E6.A0E(new C4LW() { // from class: X.1hB
                                                        @Override // p000X.C4LW
                                                        public void onFailure(Throwable th) {
                                                            C02M.A00(1395482881);
                                                        }

                                                        @Override // p000X.C4LW
                                                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                                            List list = (List) obj;
                                                            final C35961gv c35961gv2 = c35961gv;
                                                            c35961gv2.A02 = list;
                                                            String str = strBGD;
                                                            if (str.length() != 0) {
                                                                c35961gv2.A02 = list != null ? AbstractC12100Xa.A0f(str, list) : null;
                                                            }
                                                            final int i = iA08;
                                                            if (list == null || list.isEmpty()) {
                                                                AtomicBoolean atomicBoolean = c35961gv2.A0H;
                                                                if (!atomicBoolean.get()) {
                                                                    long jAxM = C273418w.A0B(c35961gv2.A08).AxM(C18O.A0K(((C29051Hk) C273418w.A0D(c35961gv2.A0C)).A06(AbstractC28041Cc.A0B, "conditionalWorker/", true), C106714zm.__redex_internal_original_name), 0L);
                                                                    ((C38321lF) C273418w.A0D(c35961gv2.A0A)).A00(0, jAxM <= 0 ? 0 : 1);
                                                                    if (jAxM <= 0) {
                                                                        C1ON.A00().Cjl(new CloseConnectionScoreSyncStart());
                                                                        atomicBoolean.set(true);
                                                                        C273418w.A0E(c35961gv2.A06).execute(new Runnable() { // from class: X.3YE
                                                                            public static final String __redex_internal_original_name = "CloseConnectionsLoader$runSync$1";

                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                C35961gv c35961gv3 = c35961gv2;
                                                                                boolean zA00 = c35961gv3.A0F.A00(c35961gv3.A04);
                                                                                C1ON.A00().Cjl(new CloseConnectionScoreSyncEnd());
                                                                                if (zA00) {
                                                                                    ListenableFuture listenableFutureA032 = c35961gv3.A0E.A03(i);
                                                                                    C24750yX.A0C(listenableFutureA032);
                                                                                    C1E6.A0D(new C191138zB(c35961gv3, 10), listenableFutureA032);
                                                                                }
                                                                            }
                                                                        });
                                                                    }
                                                                }
                                                            } else {
                                                                ((C38321lF) c35961gv2.A0A.A00.get()).A00(list.size(), 1);
                                                            }
                                                            C02M.A00(1369667946);
                                                        }
                                                    }, listenableFutureA03, C1E5.A01);
                                                } else {
                                                    List list = ((C57072h1) AbstractC29061Hl.A04(context3, fbUserSession3, 67950)).A02;
                                                    c35961gv.A02 = list;
                                                    if (strBGD.length() != 0) {
                                                        c35961gv.A02 = AbstractC12100Xa.A0f(strBGD, list);
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                C02M.A00(2072314786);
                                                throw th;
                                            }
                                        }
                                        long j = c1ye2.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (C35901go.A06(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.presence.TrayPresenceLoaderImpl", "init");
                                    TrayPresenceLoaderImpl trayPresenceLoaderImpl = c35901go.A07;
                                    C24750yX.A0G(c35881gm, 0);
                                    C36201hL c36201hL = new C36201hL(c35881gm, trayPresenceLoaderImpl);
                                    C36141hF c36141hF = trayPresenceLoaderImpl.A04;
                                    c36141hF.A05.A02 = new C36211hM(c36141hF, c36201hL);
                                    long j2 = c1ye2.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                if (C35901go.A05(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.notes.TrayNotesLoaderImpl", "init");
                                    TrayNotesLoaderImpl trayNotesLoaderImpl = c35901go.A06;
                                    C24750yX.A0G(c35881gm, 0);
                                    trayNotesLoaderImpl.A00 = new C3HV(c35881gm, trayNotesLoaderImpl);
                                    long j3 = c1ye2.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                }
                                if (C35901go.A04(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.noteprompts.TrayNotePromptsLoaderImpl", "init");
                                    TrayNotePromptsLoaderImpl trayNotePromptsLoaderImpl = c35901go.A05;
                                    C24750yX.A0G(c35881gm, 0);
                                    ((NotePromptsLoader) C273418w.A0D(trayNotePromptsLoaderImpl.A02)).A06 = new C3JI(c35881gm, trayNotePromptsLoaderImpl);
                                }
                                if (C35901go.A03(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.montage.TrayMontageLoaderImpl", "init");
                                    TrayMontageLoaderImpl trayMontageLoaderImpl = c35901go.A04;
                                    C24750yX.A0G(c35881gm, 0);
                                    ((C4KW) trayMontageLoaderImpl.A03.A00.get()).Cwp(new C62202rq(c35881gm, trayMontageLoaderImpl, 1));
                                    long j4 = c1ye2.A00;
                                    if (Systrace.A0F(j4)) {
                                        C0CT.A00(j4, 820237276);
                                    }
                                }
                                if (C35901go.A02(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.memories.TrayMemoriesLoaderImpl", "init");
                                    TrayMemoriesLoaderImpl trayMemoriesLoaderImpl = c35901go.A03;
                                    C24750yX.A0G(c35881gm, 0);
                                    trayMemoriesLoaderImpl.A04.A01 = new C36441hm(c35881gm, trayMemoriesLoaderImpl);
                                    trayMemoriesLoaderImpl.A03.A00 = new C36461ho(c35881gm, trayMemoriesLoaderImpl);
                                    trayMemoriesLoaderImpl.A02.A01 = new C36471hp(c35881gm, trayMemoriesLoaderImpl);
                                    long j5 = c1ye2.A00;
                                    if (Systrace.A0F(j5)) {
                                        C0CT.A00(j5, 820237276);
                                    }
                                }
                                if (C35901go.A07(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.unreadreels.TrayUnreadReelsLoaderImpl", "init");
                                    TrayUnreadReelsLoaderImpl trayUnreadReelsLoaderImpl = c35901go.A08;
                                    C24750yX.A0G(c35881gm, 0);
                                    trayUnreadReelsLoaderImpl.A02.A00 = new C78923lg(c35881gm, trayUnreadReelsLoaderImpl);
                                    long j6 = c1ye2.A00;
                                    if (Systrace.A0F(j6)) {
                                        C0CT.A00(j6, 820237276);
                                    }
                                }
                                if (C35901go.A00(c35901go)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl", "init");
                                    TrayAiNotesLoaderImpl trayAiNotesLoaderImpl = c35901go.A01;
                                    C24750yX.A0G(c35881gm, 0);
                                    C3HU c3hu = new C3HU(c35881gm, trayAiNotesLoaderImpl);
                                    AiNotesLoader aiNotesLoader = (AiNotesLoader) C273418w.A0D(trayAiNotesLoaderImpl.A02);
                                    aiNotesLoader.A01 = trayAiNotesLoaderImpl.A01;
                                    aiNotesLoader.A04 = c3hu;
                                    C18P.A18(c1ye2);
                                }
                                c1ye2.A00();
                                C35911gp c35911gp2 = ((C35871gl) c0m4.get()).A01;
                                if (c35911gp2 == null) {
                                    C24750yX.A0O("trayListItemLoaderInterface");
                                    throw C0RU.createAndThrow();
                                }
                                C35901go c35901go2 = c35911gp2.A00.A00;
                                atomicInteger.getAndIncrement();
                                c1ye2 = c35901go2.A0K;
                                c1ye2.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "skipOptionalLoading");
                                try {
                                    if (C35901go.A01(c35901go2)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye2.A04("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl", "skipOptionalLoading");
                                        long j7 = c1ye2.A00;
                                        if (Systrace.A0F(j7)) {
                                            C0CT.A00(j7, 820237276);
                                        }
                                    }
                                    if (C35901go.A00(c35901go2)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye2.A04("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl", "skipOptionalLoading");
                                    }
                                    c1ye2.A00();
                                    C36491hr c36491hr = (C36491hr) c35831gh.A03.A00.get();
                                    C35851gj c35851gj = c35831gh.A05;
                                    C24750yX.A0G(c35851gj, 2);
                                    c36491hr.A01 = new C36521hu((C36501hs) C1Y5.A00("com_facebook_messaging_tray_plugins_interfaces_processor_InboxTrayLoaderResultProcessorInterfaceSpec", "All", new Object[]{context2, fbUserSession2}));
                                    c36491hr.A00 = c35851gj;
                                    ((C36531hv) c36491hr.A06.A00.get()).A01(fbUserSession2);
                                    C36541hw c36541hw = (C36541hw) c35831gh.A01.A00.get();
                                    c36541hw.A01 = fbUserSession2;
                                    c36541hw.A00 = context2;
                                    c36541hw.A04 = (C36551hx) AbstractC272018e.A05(16669);
                                    c36541hw.A03 = (C36571hz) C1C7.A01(null, null, fbUserSession2, 16670);
                                    c36541hw.A05 = (C36481hq) C1C7.A01(null, null, fbUserSession2, 67461);
                                    c36541hw.A02 = (C36611i3) C1C7.A01(null, null, fbUserSession2, 16671);
                                    c35831gh.A00 = c35861gk;
                                    long j8 = c1ye.A00;
                                    if (Systrace.A0F(j8)) {
                                        C0CT.A00(j8, 820237276);
                                    }
                                } catch (Throwable th2) {
                                    c1ye2.A00();
                                }
                            } finally {
                                C18P.A18(c1ye2);
                            }
                        } catch (Throwable th3) {
                            c1ye2.A00();
                            throw th3;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Throwable th4) {
                    C18P.A18(c1ye);
                    throw th4;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
