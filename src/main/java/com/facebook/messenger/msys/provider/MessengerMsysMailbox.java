package com.facebook.messenger.msys.provider;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.analytics.ttrc.surface.msys.event.MsysBootstrap;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC19630oQ;
import p000X.AbstractC22375Akb;
import p000X.AbstractC272018e;
import p000X.AbstractC31411Sq;
import p000X.AbstractC63262tc;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C06V;
import p000X.C0RG;
import p000X.C187178rK;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19510oB;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1Dq;
import p000X.C1E5;
import p000X.C1ON;
import p000X.C1P0;
import p000X.C1RX;
import p000X.C1SM;
import p000X.C1SO;
import p000X.C1T0;
import p000X.C1T1;
import p000X.C1T5;
import p000X.C1Uu;
import p000X.C1W4;
import p000X.C1W6;
import p000X.C1W8;
import p000X.C1WA;
import p000X.C1WD;
import p000X.C1WL;
import p000X.C22392Aks;
import p000X.C22408Al8;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2vI;
import p000X.C30341Nf;
import p000X.C30761Pn;
import p000X.C31381Sn;
import p000X.C31431Ss;
import p000X.C31441St;
import p000X.C31451Su;
import p000X.C31461Sv;
import p000X.C31481Sx;
import p000X.C31501Sz;
import p000X.C31551Vi;
import p000X.C4EB;
import p000X.C54142bD;
import p000X.C61862rG;
import p000X.C62222rs;
import p000X.C62522sM;
import p000X.C62912sz;
import p000X.InterfaceC90164Io;

@Deprecated
/* loaded from: classes2.dex */
public final class MessengerMsysMailbox {
    public volatile MessengerPerUserMsysMailbox A00;
    public volatile MailboxCallback A01;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.messenger.msys.provider.MessengerMsysMailbox) */
    public static synchronized void A00(FbUserSession fbUserSession, MessengerMsysMailbox messengerMsysMailbox, Runnable runnable) {
        synchronized (messengerMsysMailbox) {
            messengerMsysMailbox.A00 = null;
            runnable.run();
            if (messengerMsysMailbox.A01 != null) {
                messengerMsysMailbox.A03(fbUserSession, messengerMsysMailbox.A01);
            }
        }
    }

    @NeverInline
    public static void A01(C1Dq c1Dq, AtomicReference atomicReference) {
        atomicReference.set(c1Dq.A02());
        C4EB c4eb = (C4EB) atomicReference.get();
        if (c4eb != null) {
            c4eb.Cm1();
        }
    }

    public void A02(FbUserSession fbUserSession) {
        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) C1C7.A04(fbUserSession, 16585);
        if (messengerPerUserMsysMailbox.A0C) {
            MessengerPerUserMsysMailbox.A01("enableAndExecuteMsysSync");
        } else {
            messengerPerUserMsysMailbox.A09(new C62522sM(messengerPerUserMsysMailbox, 6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0024 A[Catch: all -> 0x0400, TRY_LEAVE, TryCatch #1 {, blocks: (B:134:0x0001, B:136:0x000d, B:137:0x000f, B:139:0x0012, B:140:0x0014, B:147:0x001e, B:149:0x0024, B:230:0x03d6, B:241:0x03e4, B:242:0x03ea, B:243:0x03eb, B:146:0x001c, B:150:0x0040, B:152:0x0044, B:153:0x004e, B:154:0x0055, B:159:0x0077, B:161:0x009c, B:162:0x00a7, B:163:0x00af, B:228:0x0381, B:229:0x0382, B:239:0x03e2), top: B:251:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03eb A[Catch: all -> 0x0400, TRY_LEAVE, TryCatch #1 {, blocks: (B:134:0x0001, B:136:0x000d, B:137:0x000f, B:139:0x0012, B:140:0x0014, B:147:0x001e, B:149:0x0024, B:230:0x03d6, B:241:0x03e4, B:242:0x03ea, B:243:0x03eb, B:146:0x001c, B:150:0x0040, B:152:0x0044, B:153:0x004e, B:154:0x0055, B:159:0x0077, B:161:0x009c, B:162:0x00a7, B:163:0x00af, B:228:0x0381, B:229:0x0382, B:239:0x03e2), top: B:251:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A03(FbUserSession fbUserSession, MailboxCallback mailboxCallback) {
        C31381Sn c31381Sn;
        int i;
        boolean z;
        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) C1C7.A04(fbUserSession, 16585);
        if (this.A00 != null) {
            MessengerPerUserMsysMailbox messengerPerUserMsysMailbox2 = this.A00;
            synchronized (messengerPerUserMsysMailbox2) {
                try {
                    z = !messengerPerUserMsysMailbox2.A0F;
                } finally {
                }
            }
            if (z) {
                this.A00 = messengerPerUserMsysMailbox;
            }
            if (this.A00 != messengerPerUserMsysMailbox) {
                this.A01 = null;
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerMsysMailbox", "Start initialize mailbox for user: %s", this.A00.A09);
                MessengerPerUserMsysMailbox messengerPerUserMsysMailbox3 = this.A00;
                C02M.A05("MessengerPerUserMsysMailbox.initMailboxWithCallback", -1582753594);
                try {
                    if (messengerPerUserMsysMailbox3.A0C) {
                        MessengerPerUserMsysMailbox.A01("initMailboxWithCallback");
                        i = 1822848727;
                    } else {
                        C18960nH.A0F("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "initMailboxWithCallback");
                        synchronized (messengerPerUserMsysMailbox3) {
                            try {
                                Preconditions.checkArgument(AnonymousClass001.A1T(messengerPerUserMsysMailbox3.A0D), "LazyMailbox should be null");
                                c31381Sn = new C31381Sn(((C30761Pn) messengerPerUserMsysMailbox3.A06.get()).A02());
                                messengerPerUserMsysMailbox3.A0D = c31381Sn;
                                messengerPerUserMsysMailbox3.A0F = true;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        FbUserSession fbUserSession2 = messengerPerUserMsysMailbox3.A00;
                        AbstractC31411Sq.A00().Cyi(C18N.A1X(C1CO.A03(), 2378184822712508144L), ((FbUserSessionImpl) fbUserSession2).A01);
                        if (!AbstractC31411Sq.A00().ArA()) {
                            AbstractC31411Sq.A00().D74(C0RG.A0Y, C0RG.A00, null, null);
                        }
                        C31431Ss c31431Ss = (C31431Ss) messengerPerUserMsysMailbox3.A03.get();
                        synchronized (c31431Ss) {
                            try {
                                if (!c31431Ss.A00) {
                                    C31441St c31441St = (C31441St) C273418w.A0D(c31431Ss.A07);
                                    ((C31451Su) C273418w.A0D(c31441St.A02)).A00(c31441St.A03);
                                    C1SM.A00().A00(c31441St.A04);
                                    C06V.A00().A00(c31441St.A05);
                                }
                                C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(c31431Ss.A0A);
                                synchronized (c31461Sv) {
                                    try {
                                        AbstractC272018e.A05(68485);
                                        C273418w.A0G(c31461Sv.A0G);
                                        c31461Sv.A09 = true;
                                        c31461Sv.A07 = ((C30341Nf) C273418w.A0D(c31461Sv.A0H)).A0F(fbUserSession2);
                                        c31461Sv.A06 = !C31481Sx.A00();
                                        if (c31461Sv.A07) {
                                            c31461Sv.A04 = C18N.A1X(C1CO.A08(), 36319454635769156L);
                                        }
                                        C273418w.A0G(c31461Sv.A0D);
                                        C19510oB.A06(AbstractC19630oQ.A7h, c31461Sv.A06 ? "tlc" : "none");
                                        if (c31461Sv.A04) {
                                            ((C54142bD) C273418w.A0D(c31461Sv.A0E)).A00(c31461Sv.A0J);
                                            ((C31451Su) C273418w.A0D(c31461Sv.A0F)).A00(c31461Sv.A0I);
                                            if (c31461Sv.A02) {
                                                C31461Sv.A01(fbUserSession2, c31461Sv, "account_switch");
                                            } else {
                                                C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(c31461Sv.A0B));
                                                c31461Sv.A03 = FbNetworkManager.A07(c31461Sv.A0C.A00);
                                                c1DqA00.A05(new C2vI(c31461Sv, fbUserSession2, 3), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                                A01(c1DqA00, c31461Sv.A01);
                                                C31461Sv.A01(fbUserSession2, c31461Sv, "cold_start");
                                                c31461Sv.A02 = true;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                C31501Sz c31501Sz = (C31501Sz) C273418w.A0D(c31431Ss.A04);
                                if (c31501Sz.A04) {
                                    c31501Sz.A01 = true;
                                    c31501Sz.A00 = 0;
                                    C31501Sz.A00(c31501Sz).markerStart(729356554, false);
                                    C31501Sz.A00(c31501Sz).markerAnnotate(729356554, "is_background", BackgroundStartupDetector.Companion.A07());
                                    C31501Sz.A00(c31501Sz).markerPoint(729356554, "msys_bootstrap_start");
                                    C31501Sz.A00(c31501Sz).markerPoint(729356554, "slimsys_start");
                                    C1SM.A00().A00(c31501Sz);
                                }
                                C1T0 c1t0 = (C1T0) C273418w.A0D(c31431Ss.A05);
                                C61862rG c61862rG = new C61862rG(11, fbUserSession2, c1t0);
                                if (C18N.A1X(C1CO.A08(), 36313287062920144L)) {
                                    synchronized (c1t0) {
                                        try {
                                            c61862rG.invoke();
                                        } finally {
                                        }
                                    }
                                }
                                if (!c31431Ss.A00) {
                                    C1T1 c1t1 = (C1T1) C273418w.A0D(c31431Ss.A09);
                                    if (c1t1.A0J || c1t1.A0I) {
                                        C1SM.A00().A00(c1t1.A0F);
                                        C06V.A00().A00(c1t1.A0G);
                                        ((C54142bD) C273418w.A0D(c1t1.A08)).A00(c1t1.A0E);
                                        ((C31451Su) C273418w.A0D(c1t1.A09)).A00(c1t1.A0D);
                                    }
                                    C1T5 c1t5 = (C1T5) C273418w.A0D(c31431Ss.A08);
                                    boolean z2 = c1t5.A0F;
                                    if (z2 || C1T5.A00(c1t5).A0B) {
                                        C1SM.A00().A00(c1t5);
                                        C06V.A00().A00(c1t5);
                                        ((C1SO) C273418w.A0D(c1t5.A04)).A01(c1t5.A00, C1E5.A01);
                                        if (z2) {
                                            ((C54142bD) C273418w.A0D(c1t5.A06)).A00(c1t5.A0D);
                                        }
                                    }
                                    if (C1T5.A00(c1t5).A0B) {
                                        if (FbNetworkManager.A07(c1t5.A05.A00)) {
                                            C1T5.A06(fbUserSession2, c1t5);
                                        } else {
                                            c1t5.A0C(fbUserSession2);
                                        }
                                        C1Dq.A01(C1Dq.A00(C273418w.A0D(c1t5.A03)), new C2vI(c1t5, fbUserSession2, 1), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                    }
                                    MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) C273418w.A0D(c31431Ss.A06);
                                    if (messagingConnectionBlackoutLogger.A0K) {
                                        C1Dq c1DqA002 = C1Dq.A00(C273418w.A0D(messagingConnectionBlackoutLogger.A06));
                                        messagingConnectionBlackoutLogger.A03 = MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger).A0R();
                                        c1DqA002.A05(new C62222rs(messagingConnectionBlackoutLogger, 2), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                        A01(c1DqA002, messagingConnectionBlackoutLogger.A02);
                                        C1SM.A00().A00(messagingConnectionBlackoutLogger.A0B);
                                        C06V.A00().A00(messagingConnectionBlackoutLogger.A0E);
                                        if (messagingConnectionBlackoutLogger.A0L) {
                                            ((C1SO) C273418w.A0D(messagingConnectionBlackoutLogger.A07)).A01(messagingConnectionBlackoutLogger.A0D, C1E5.A01);
                                        }
                                        if (messagingConnectionBlackoutLogger.A0M) {
                                            C1Uu c1Uu = messagingConnectionBlackoutLogger.A04;
                                            C1W4 c1w4 = messagingConnectionBlackoutLogger.A0C;
                                            C24750yX.A0G(c1w4, 0);
                                            c1Uu.A02.add(c1w4);
                                            c1w4.CH6(c1Uu.A04);
                                        }
                                    }
                                    C1W6 c1w6 = (C1W6) C273418w.A0D(c31431Ss.A01);
                                    AbstractC63262tc.A02(c1w6, new C22392Aks(c1w6, 44));
                                    C1W8 c1w8 = (C1W8) C273418w.A0D(c31431Ss.A02);
                                    if (c1w8.A0E) {
                                        C1Dq c1DqA003 = C1Dq.A00(C273418w.A0D(c1w8.A05));
                                        c1w8.A02 = FbNetworkManager.A07(c1w8.A09.A00);
                                        c1DqA003.A05(new C2vI(c1w8, fbUserSession2, 2), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                        A01(c1DqA003, c1w8.A01);
                                    }
                                    C1WA c1wa = (C1WA) C273418w.A0D(c31431Ss.A03);
                                    C1SM.A00().A00(c1wa);
                                    C06V.A00().A00(c1wa);
                                    ((C1SO) C273418w.A0D(c1wa.A01)).A01(c1wa.A00, C1E5.A01);
                                }
                                C1WD c1wd = (C1WD) C273418w.A0D(c31431Ss.A0B);
                                AbstractC22375Akb.A00(c1wd, "msys_bootstrap_started", new C22408Al8(9, fbUserSession2, c1wd));
                                c31431Ss.A00 = true;
                            } finally {
                            }
                        }
                        C1WL c1wl = (C1WL) messengerPerUserMsysMailbox3.A02.get();
                        ((C1P0) C273418w.A0D(c1wl.A00)).A0I("msys_mailbox_init");
                        ((C1RX) C273418w.A0D(c1wl.A04)).A0I("msys_mailbox_init");
                        ((C31551Vi) C273418w.A0D(c1wl.A07)).A0I("msys_mailbox_init");
                        C1ON.A00().Cjl(new MsysBootstrap("msys_bootstrap", "_start"));
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        c31381Sn.A07(new C62912sz(messengerPerUserMsysMailbox3, interfaceC90164IoA08, 12));
                        C31381Sn.A00(c31381Sn, new C187178rK(1, mailboxCallback, interfaceC90164IoA08, messengerPerUserMsysMailbox3), 1);
                        i = -659926322;
                    }
                    C02M.A00(i);
                } catch (Throwable th3) {
                    C02M.A00(678743427);
                    throw th3;
                }
            } else {
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerMsysMailbox", "Delay initialize mailbox until cleanup complete. Current user: %s, Next user: %s", this.A00.A09, messengerPerUserMsysMailbox.A09);
                this.A01 = mailboxCallback;
            }
        } else {
            this.A00 = messengerPerUserMsysMailbox;
            if (this.A00 != messengerPerUserMsysMailbox) {
            }
        }
    }
}
