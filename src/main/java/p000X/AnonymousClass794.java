package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceStart;
import com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingStart;
import com.google.common.collect.ImmutableSet;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.794 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass794 implements InterfaceC163977lN {
    public final CopyOnWriteArraySet A00 = new CopyOnWriteArraySet();

    public void A08(HOW how) {
        Object objA00;
        C112265Nr c112265Nr;
        if (this instanceof C5O2) {
            Object obj = ((C5O2) this).A02.get();
            if (obj == null) {
                return;
            } else {
                objA00 = new C61Z(obj);
            }
        } else {
            if (this instanceof C112235No) {
                C112235No c112235No = (C112235No) this;
                C02M.A05("MailboxThreadDataSource.onObserverAdded", -1913965768);
                try {
                    synchronized (c112235No) {
                        c112265Nr = c112235No.A03;
                    }
                    how.CHP(new C112255Nq(c112265Nr));
                    C112135Ne c112135Ne = c112235No.A08;
                    C112225Nn c112225Nn = c112235No.A09;
                    ((C112185Nj) c112135Ne.A04.A00.get()).A01(c112225Nn.A01, c112225Nn.A00, "on_observer_added");
                    C02M.A00(1651831371);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-668445231);
                    throw th;
                }
            }
            if (this instanceof C5O3) {
                C5O3 c5o3 = (C5O3) this;
                if (!(!((C40321pS) c5o3.A04.A00.get()).A0B(c5o3.A01, c5o3.A07))) {
                    return;
                }
                C171067yi c171067yi = c5o3.A06;
                c171067yi.A00 = c5o3.A05;
                objA00 = c171067yi.A00();
            } else {
                if (this instanceof C5O4) {
                    C5O4 c5o4 = (C5O4) this;
                    if (ThreadKey.A0q(c5o4.A02)) {
                        C5O4.A00(c5o4);
                        return;
                    }
                    return;
                }
                if (!(this instanceof C5O5) || (objA00 = ((C5O5) this).A02) == null) {
                    return;
                }
            }
        }
        how.CHP(objA00);
    }

    public final void A09(Object obj) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((HOW) it.next()).CHP(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x06eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A() {
        InterfaceC163977lN interfaceC163977lN;
        HOW how;
        C112265Nr c112265Nr;
        int i;
        boolean zA1L;
        C89X c89x;
        C89Y c89y;
        String strA00;
        if (this instanceof C112315Ny) {
            C112315Ny c112315Ny = (C112315Ny) this;
            interfaceC163977lN = c112315Ny.A04;
            how = c112315Ny.A03;
        } else {
            if (!(this instanceof C5Nu)) {
                if (this instanceof C5OB) {
                    C5OB c5ob = (C5OB) this;
                    synchronized (this) {
                        if (!c5ob.A03) {
                            c5ob.A03 = true;
                            ConnectionStatusAppJob connectionStatusAppJob = (ConnectionStatusAppJob) c5ob.A07.A00.get();
                            C170997ya c170997ya = c5ob.A0A;
                            synchronized (connectionStatusAppJob) {
                                C24750yX.A0G(c170997ya, 0);
                                connectionStatusAppJob.A00.add(c170997ya);
                            }
                            C0K4 c0k4 = c5ob.A0E;
                            c0k4.getValue();
                            FbUserSession fbUserSession = c5ob.A05;
                            if (C472325u.A00().booleanValue()) {
                                boolean zBooleanValue = ((C472325u) c0k4.getValue()).A01().booleanValue();
                                boolean zA15 = c5ob.A0D.A15();
                                if (!zBooleanValue) {
                                    c5ob.A0C.CmC(fbUserSession, c5ob.A0B, (!zA15 || C5OB.A07(c5ob)) ? EnumC472825z.A03 : EnumC472825z.A02);
                                    return;
                                }
                                strA00 = (!zA15 || C5OB.A07(c5ob)) ? "com.facebook.orca.OPEN_BANNER_CONNECTIVITY_CHANGED" : "com.facebook.orca.E2EE_BANNER_CONNECTIVITY_CHANGED";
                            } else {
                                c0k4.getValue();
                                strA00 = AbstractC472425v.A00() ? "com.facebook.orca.BANNER_CONNECTIVITY_CHANGED" : C18M.A00(167);
                            }
                            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c5ob.A08.A00.get()));
                            c1Dq.A05(new C187628sF(c5ob, 3), strA00);
                            C28301Dr c28301DrA02 = c1Dq.A02();
                            synchronized (this) {
                                c5ob.A00 = c28301DrA02;
                            }
                            c28301DrA02.Cm1();
                            return;
                        }
                    }
                } else {
                    if (this instanceof C5O3) {
                        C5O3 c5o3 = (C5O3) this;
                        synchronized (this) {
                            if (!c5o3.A00) {
                                c5o3.A00 = true;
                            }
                        }
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c5o3.A03.A00.get();
                        ImmutableSet immutableSetA03 = ImmutableSet.A03(c5o3.A0A, c5o3.A09);
                        C24750yX.A0C(immutableSetA03);
                        fbSharedPreferences.CmY(c5o3.A08, immutableSetA03);
                        return;
                    }
                    if (this instanceof C5OF) {
                        C5OF c5of = (C5OF) this;
                        c5of.A00 = AbstractC42681u7.A02(null, null, new C36563HYq(c5of, null, 27), c5of.A03, 3);
                        return;
                    }
                    if (this instanceof C5OI) {
                        C5OI c5oi = (C5OI) this;
                        synchronized (this) {
                            if (!c5oi.A00) {
                                c5oi.A00 = true;
                            }
                        }
                        Iterator<E> it = c5oi.A02.iterator();
                        while (it.hasNext()) {
                            C1281161p c1281161p = (C1281161p) it.next();
                            if (!c1281161p.A02.getAndSet(true)) {
                                c1281161p.A00.A6p(c1281161p);
                            }
                        }
                        return;
                    }
                    if (this instanceof C5OG) {
                        C5OG c5og = (C5OG) this;
                        interfaceC163977lN = (InterfaceC163977lN) c5og.A0A.getValue();
                        how = c5og.A05;
                    } else if (this instanceof C140376hY) {
                        C140376hY c140376hY = (C140376hY) this;
                        synchronized (this) {
                            if (!c140376hY.A0B && !c140376hY.A0A) {
                                C173998Ak c173998Ak = (C173998Ak) c140376hY.A07.getValue();
                                ThreadKey threadKey = c140376hY.A04;
                                c173998Ak.A02(threadKey, c140376hY.A08, 18);
                                C27489Cvy c27489Cvy = (C27489Cvy) C273418w.A0D(c140376hY.A01);
                                C26767CjE c26767CjE = c140376hY.A03;
                                boolean zA0V = C24750yX.A0V(threadKey, c26767CjE);
                                c27489Cvy.A01 = threadKey;
                                c27489Cvy.A00 = c26767CjE;
                                c140376hY.A0B = zA0V;
                            }
                        }
                    } else if (this instanceof C5OH) {
                        final C5OH c5oh = (C5OH) this;
                        synchronized (this) {
                            if (!c5oh.A09) {
                                c5oh.A06.execute(new Runnable() { // from class: X.8Ai
                                    public static final String __redex_internal_original_name = "GCUCountdownDataSource$start$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C5OH c5oh2 = c5oh;
                                        AnonymousClass289 anonymousClass289 = C5OH.A0A;
                                        c5oh2.A00.observeForever(c5oh2.A04);
                                    }
                                });
                                ((C173998Ak) c5oh.A07.getValue()).A02(c5oh.A03, c5oh.A08, 995);
                                c5oh.A09 = true;
                            }
                        }
                    } else {
                        if (this instanceof C5OC) {
                            C5OC c5oc = (C5OC) this;
                            synchronized (this) {
                                if (!c5oc.A0A) {
                                    c5oc.A0A = true;
                                }
                            }
                            C82Y c82y = (C82Y) C273418w.A0D(c5oc.A04);
                            ThreadKey threadKey2 = c5oc.A05;
                            C4GU c4gu = c5oc.A06;
                            if (threadKey2 != null) {
                                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c82y.A00);
                                C28051Cd c28051Cd = C1DM.A4D;
                                C28051Cd c28051CdA04 = C5S3.A04(threadKey2);
                                C24750yX.A0F(c4gu);
                                fbSharedPreferencesA0B.CmX(c4gu, c28051CdA04);
                                return;
                            }
                            return;
                        }
                        if (this instanceof C5OD) {
                            C5OD c5od = (C5OD) this;
                            synchronized (this) {
                                if (!c5od.A0G) {
                                    c5od.A0G = true;
                                    C118945is c118945is = (C118945is) C273418w.A0D(c5od.A08);
                                    String str = ((FbUserSessionImpl) c5od.A00).A00;
                                    String strA14 = AbstractC93734aB.A14(c5od.A0A);
                                    C4GU c4gu2 = c5od.A0D;
                                    C24750yX.A0G(c4gu2, 2);
                                    C273418w.A0B(c118945is.A01).CmX(c4gu2, AbstractC118955it.A00(str, strA14, 0));
                                }
                            }
                        } else {
                            if (this instanceof C5OE) {
                                C5OE c5oe = (C5OE) this;
                                C1737089f c1737089f = c5oe.A07;
                                ThreadKey threadKey3 = c5oe.A08;
                                AbstractC21115A8x abstractC21115A8x = (AbstractC21115A8x) c5oe.A0C.getValue();
                                C24750yX.A0G(abstractC21115A8x, 1);
                                String strA0z = threadKey3.A0z();
                                C24750yX.A0C(strA0z);
                                boolean zA19 = threadKey3.A19();
                                if (zA19) {
                                    C32127EzR c32127EzRA02 = ((JB5) C273418w.A0D(c1737089f.A01)).A02(c1737089f.A00, strA0z);
                                    c1737089f.A03 = c32127EzRA02;
                                    c89x = c32127EzRA02;
                                } else {
                                    C89X c89xA00 = ((C1737589k) C273418w.A0D(c1737089f.A02)).A00(strA0z);
                                    c1737089f.A05 = c89xA00;
                                    c89x = c89xA00;
                                }
                                c89x.A07(abstractC21115A8x);
                                C1737889n c1737889n = (C1737889n) c5oe.A0B.getValue();
                                C24750yX.A0G(c1737889n, 1);
                                String strA142 = AbstractC93734aB.A14(threadKey3);
                                if (zA19) {
                                    C32129EzT c32129EzTA03 = ((JB5) C273418w.A0D(c1737089f.A01)).A03(c1737089f.A00, strA142);
                                    c1737089f.A04 = c32129EzTA03;
                                    c89y = c32129EzTA03;
                                } else {
                                    C89Y c89yA01 = ((C1737589k) C273418w.A0D(c1737089f.A02)).A01(strA142);
                                    c1737089f.A06 = c89yA01;
                                    c89y = c89yA01;
                                }
                                c89y.A07(c1737889n);
                                Handler handler = c5oe.A00;
                                if (handler != null) {
                                    handler.removeCallbacks(c5oe.A09);
                                }
                                Handler handlerA09 = AnonymousClass001.A09();
                                c5oe.A00 = handlerA09;
                                handlerA09.postDelayed(c5oe.A09, 10000L);
                                return;
                            }
                            if (this instanceof C1282161z) {
                                C1282161z c1282161z = (C1282161z) this;
                                c1282161z.A00 = AbstractC42681u7.A02(null, null, new C8q5(c1282161z, null, 10), c1282161z.A03, 3);
                                return;
                            }
                            if (this instanceof C5O4) {
                                C5O4 c5o4 = (C5O4) this;
                                synchronized (this) {
                                    ThreadKey threadKey4 = c5o4.A02;
                                    if (!threadKey4.A15() && (!(zA1L = threadKey4.A1L()) || c5o4.A04)) {
                                        c5o4.A00 = new AbstractC89004Da(c5o4) { // from class: X.6Rf
                                            public final WeakReference A00;

                                            public C134066Rf(C5O4 c5o42) {
                                                this.A00 = new WeakReference(c5o42);
                                            }

                                            @Override // p000X.AbstractC89004Da
                                            public boolean A00(C56K c56k, UserKey userKey) {
                                                boolean zA0Q = C24750yX.A0Q(0, userKey, c56k);
                                                C5O4 c5o42 = (C5O4) this.A00.get();
                                                if (c5o42 == null) {
                                                    return false;
                                                }
                                                Map map = c5o42.A03;
                                                synchronized (map) {
                                                    map.remove(userKey);
                                                    map.put(userKey, c56k);
                                                }
                                                C5O4.A00(c5o42);
                                                return zA0Q;
                                            }
                                        };
                                        boolean zA0q = ThreadKey.A0q(threadKey4);
                                        if ((zA0q && !threadKey4.A1W()) || threadKey4.A13()) {
                                            UserKey userKeyA00 = UserKey.A00(Long.valueOf(threadKey4.A02));
                                            C0M4 c0m4 = c5o42.A01.A00;
                                            ((C46M) c0m4.get()).A6w(c5o42.A00, userKeyA00);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36602527342401814L) == 3) {
                                                String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                                                C24750yX.A0C(strBGD);
                                                if (strBGD.length() != 0) {
                                                    C46M c46m = (C46M) c0m4.get();
                                                    String strBGD2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                                                    C24750yX.A0C(strBGD2);
                                                    c46m.A6w(c5o42.A00, new UserKey(EnumC27841Bf.FACEBOOK, strBGD2));
                                                }
                                            }
                                            C56K c56kB6u = ((DefaultPresenceManager) ((C46M) c0m4.get())).B6u(userKeyA00, -1);
                                            Map map = c5o42.A03;
                                            synchronized (map) {
                                                map.put(userKeyA00, c56kB6u);
                                            }
                                            C46M c46m2 = (C46M) c0m4.get();
                                            C24750yX.A0F(userKeyA00);
                                            c46m2.A7S(userKeyA00);
                                            if (zA0q) {
                                                C5O4.A00(c5o42);
                                            }
                                        } else if (threadKey4.A14()) {
                                            ((C46M) c5o42.A01.A00.get()).A6v(ThreadKey.A0A(threadKey4.A04), c5o42.A00);
                                        } else if (zA1L || threadKey4.A1P() || threadKey4.A1H()) {
                                            ((C46M) c5o42.A01.A00.get()).A6v(threadKey4, c5o42.A00);
                                        }
                                    }
                                }
                            } else {
                                if (this instanceof C1281961x) {
                                    C1281961x c1281961x = (C1281961x) this;
                                    if (c1281961x.A06.getAndSet(true)) {
                                        return;
                                    }
                                    ((C173998Ak) c1281961x.A07.getValue()).A02(c1281961x.A02, new C22557Anc(c1281961x, 34), 988);
                                    return;
                                }
                                if (this instanceof C5OJ) {
                                    C5OJ c5oj = (C5OJ) this;
                                    c5oj.A08.A6p(c5oj.A06);
                                    interfaceC163977lN = c5oj.A07;
                                    how = c5oj.A05;
                                } else {
                                    if (this instanceof C6C9) {
                                        C6C9 c6c9 = (C6C9) this;
                                        C273418w c273418wA00 = AbstractC29061Hl.A00(c6c9.A01, c6c9.A02, 68530);
                                        InterfaceC880948m interfaceC880948m = c6c9.A00;
                                        if (interfaceC880948m != null) {
                                            interfaceC880948m.ADv(null);
                                        }
                                        Integer num = C0RG.A00;
                                        c6c9.A00 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C186478q6(c6c9, c273418wA00, null, 12), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
                                        return;
                                    }
                                    if (this instanceof C5OK) {
                                        C5OK c5ok = (C5OK) this;
                                        ThreadKey threadKey5 = c5ok.A02;
                                        if (threadKey5.A15() || threadKey5.A1R() || threadKey5.A1H()) {
                                            ((C4GJ) c5ok.A01.A00.get()).A09(new C22406Al6(c5ok, 14));
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317174012129383L)) {
                                                C5OK.A01(c5ok);
                                            }
                                            C5OK.A00(c5ok);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C5OL) {
                                        C5OL c5ol = (C5OL) this;
                                        AbstractC145686r6.A00();
                                        interfaceC163977lN = c5ol.A03;
                                        how = c5ol.A02;
                                    } else {
                                        if (this instanceof C112235No) {
                                            final C112235No c112235No = (C112235No) this;
                                            C02M.A05("MailboxThreadDataSource.start", 2027207524);
                                            try {
                                                if (c112235No.A0B.getAndSet(true)) {
                                                    i = -1622918329;
                                                } else {
                                                    final C112135Ne c112135Ne = c112235No.A08;
                                                    C112225Nn c112225Nn = c112235No.A09;
                                                    final int i2 = c112225Nn.A00;
                                                    final int i3 = c112225Nn.A01;
                                                    C112135Ne.A01(c112135Ne, "mailbox_request_data_start", i2, i3);
                                                    ThreadKey threadKey6 = c112135Ne.A05;
                                                    C25W.A01(null, new MailboxRequestDataStart(threadKey6, i2));
                                                    ((C4H1) c112135Ne.A00.A00.get()).A01(threadKey6, "MsysMailboxThreadSourceLogger onStart");
                                                    C1ON.A00().Cjl(new MailboxThreadSourceStart(String.valueOf("mailbox_thread_source"), "_start"));
                                                    final ExecutorService executorService = c112235No.A0A;
                                                    C5OO c5oo = new C5OO(c112235No, c112135Ne, executorService, i2, i3);
                                                    final boolean z = c112235No.A0C;
                                                    MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback = new MailboxOrca$ThreadViewDataObserverCallback(c112235No, c112135Ne, executorService, i2, i3, z) { // from class: X.5OP
                                                        public final int A00;
                                                        public final int A01;
                                                        public final C112135Ne A02;
                                                        public final WeakReference A03;
                                                        public final boolean A04 = true;
                                                        public final boolean A05;
                                                        public final ExecutorService A06;

                                                        {
                                                            this.A06 = executorService;
                                                            this.A02 = c112135Ne;
                                                            this.A00 = i2;
                                                            this.A01 = i3;
                                                            this.A05 = z;
                                                            this.A03 = new WeakReference(c112235No);
                                                        }

                                                        @Override // com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback
                                                        public void callback(C112335Oa c112335Oa, C112345Ob c112345Ob, C112355Oc c112355Oc, C112365Od c112365Od, C112375Oe c112375Oe, C112385Of c112385Of, long j, long j2, int i4, int i5, C5SJ c5sj, C5Xf c5Xf, C112395Og c112395Og, C180768er c180768er, Number number, Number number2, Number number3, String str2) {
                                                            C02M.A05("ThreadViewDataObserverCallback.callback", 973430470);
                                                            try {
                                                                C02M.A05("ThreadViewDataObserverCallback.callbackWithSnapshot", -591934263);
                                                                try {
                                                                    boolean z2 = this.A05;
                                                                    if (!z2) {
                                                                        this.A02.A04(c112385Of, this.A00, this.A01, c112345Ob.mResultSet.getCount());
                                                                    }
                                                                    C112135Ne c112135Ne2 = this.A02;
                                                                    int i6 = this.A00;
                                                                    int i7 = this.A01;
                                                                    C0M4 c0m42 = c112135Ne2.A04.A00;
                                                                    ((C112185Nj) c0m42.get()).A01(i7, i6, "tv_data_callback_result");
                                                                    if (c112385Of != null) {
                                                                        c112385Of.getCount();
                                                                    }
                                                                    c112335Oa.mResultSet.getCount();
                                                                    C1ON.A00().Cjl(new MailboxThreadSourceEnd(String.valueOf("mailbox_thread_source"), "_end"));
                                                                    C02M.A05("MailboxThreadSource#callback_Runnable#run", 1598438413);
                                                                    if (!z2) {
                                                                        c112135Ne2.A03(c112385Of);
                                                                    }
                                                                    ((C112185Nj) c0m42.get()).A01(i7, i6, "tv_data_processing_start");
                                                                    C25W.A01(null, new ThreadSourceDataProcessingStart(i6));
                                                                    ((C4H1) c112135Ne2.A00.A00.get()).A01(c112135Ne2.A05, "MsysMailboxThreadSourceLogger onThreadViewDataProcessingStart");
                                                                    try {
                                                                        C112235No c112235No2 = (C112235No) this.A03.get();
                                                                        if (c112235No2 != null) {
                                                                            C112235No.A01(c112235No2, new C112265Nr(new C5O7(c112375Oe, c112355Oc, c112345Ob, c112365Od, c112335Oa, c5sj, new C112415Ol(c112385Of, i4, i5, j, j2), number, number2, number3, str2, this.A04), null, 2));
                                                                        }
                                                                        C02M.A00(534054755);
                                                                        c112135Ne2.A02(i6, i7);
                                                                        C02M.A00(-131235746);
                                                                        C02M.A00(376511953);
                                                                    } catch (Throwable th) {
                                                                        C02M.A00(303350376);
                                                                        c112135Ne2.A02(i6, i7);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    C02M.A00(2068075259);
                                                                    throw th2;
                                                                }
                                                            } catch (Throwable th3) {
                                                                C02M.A00(1562278192);
                                                                throw th3;
                                                            }
                                                        }
                                                    };
                                                    synchronized (this) {
                                                        try {
                                                            c112265Nr = AbstractC112245Np.A00;
                                                            c112235No.A03 = c112265Nr;
                                                            c112235No.A00 = c5oo;
                                                            c112235No.A01 = mailboxOrca$ThreadViewDataObserverCallback;
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                    int i4 = c112225Nn.A03;
                                                    if (i4 == -1) {
                                                        C112235No.A01(c112235No, new C112265Nr(c112265Nr.A04, null, 2));
                                                        i = -1955679340;
                                                    } else {
                                                        C02M.A05("MailboxThreadSource#threadViewDataObserverCreate", -1050500430);
                                                        try {
                                                            FbUserSession fbUserSession2 = c112235No.A04;
                                                            boolean zBooleanValue2 = ((Boolean) ((C5OQ) AbstractC29061Hl.A06(fbUserSession2, 69018)).A01.getValue()).booleanValue();
                                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((C79553mp) AbstractC29061Hl.A06(fbUserSession2, 68591)).A00;
                                                            int iAxI = mobileConfigUnsafeContext.Ac4(72343239428417291L) ? (int) mobileConfigUnsafeContext.AxI(72624714404923079L) : 20;
                                                            C37771kB c37771kB = (C37771kB) c112235No.A05.A00.get();
                                                            int i5 = c112225Nn.A02;
                                                            C0M4 c0m42 = c112235No.A07.A00;
                                                            boolean zAc4 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m42.get())).Ac4(36322439638043522L);
                                                            boolean z2 = !z;
                                                            boolean z3 = c112225Nn.A0B;
                                                            String str2 = c112225Nn.A07;
                                                            long j = c112225Nn.A04;
                                                            Long l = c112225Nn.A06;
                                                            boolean z4 = !zBooleanValue2;
                                                            boolean z5 = c112225Nn.A0G;
                                                            boolean z6 = c112225Nn.A0D;
                                                            boolean z7 = !((Boolean) ((C5NZ) AbstractC29061Hl.A06(fbUserSession2, 69013)).A01.getValue()).booleanValue();
                                                            boolean z8 = c112225Nn.A0J;
                                                            if (!C5OR.A03(i4)) {
                                                                boolean z9 = i4 == 26;
                                                                boolean z10 = c112225Nn.A0H;
                                                                Integer num2 = c112225Nn.A05;
                                                                boolean z11 = c112225Nn.A0L;
                                                                c0m42.get();
                                                                c37771kB.A00(mailboxOrca$ThreadViewDataObserverCallback, l, num2, AbstractC84463wF.A01(), str2, null, String.valueOf(i2), i5, iAxI, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, j, false, zAc4, z2, z3, false, z4, z4, z5, z6, z7, true, false, z8, z9, z10, z11, c112225Nn.A08, ((C1OH) c0m42.get()).A01(), c112225Nn.A0C, true, c112225Nn.A0F).D4A(c5oo);
                                                                C02M.A00(2107247941);
                                                                i = -1439991659;
                                                            }
                                                        } catch (Throwable th2) {
                                                            C02M.A00(-321658755);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                                C02M.A00(i);
                                                return;
                                            } catch (Throwable th3) {
                                                C02M.A00(-940378191);
                                                throw th3;
                                            }
                                        }
                                        if (this instanceof C130036Ac) {
                                            C130036Ac c130036Ac = (C130036Ac) this;
                                            InterfaceC880948m interfaceC880948m2 = c130036Ac.A00;
                                            if (interfaceC880948m2 != null) {
                                                interfaceC880948m2.ADv(null);
                                            }
                                            Integer num3 = C0RG.A00;
                                            c130036Ac.A00 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num3), new C8q5(c130036Ac, null, 19), AbstractC43061un.A01(AbstractC43031uk.A02(num3)), 2);
                                            return;
                                        }
                                        if (this instanceof C1282061y) {
                                            C1282061y c1282061y = (C1282061y) this;
                                            InterfaceC880948m interfaceC880948m3 = c1282061y.A00;
                                            if (interfaceC880948m3 != null) {
                                                interfaceC880948m3.ADv(null);
                                            }
                                            Integer num4 = C0RG.A00;
                                            c1282061y.A00 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num4), new C8q5(c1282061y, null, 18), AbstractC43061un.A01(AbstractC43031uk.A02(num4)), 2);
                                            return;
                                        }
                                        if (this instanceof C5O5) {
                                            C5O5 c5o5 = (C5O5) this;
                                            ((LBZ) c5o5.A00.A00.get()).A02();
                                            interfaceC163977lN = c5o5.A04;
                                            how = c5o5.A03;
                                        } else {
                                            if (this instanceof AnonymousClass620) {
                                                AnonymousClass620 anonymousClass620 = (AnonymousClass620) this;
                                                C52749Psk c52749Psk = (C52749Psk) anonymousClass620.A00.A00.get();
                                                ThreadKey threadKey7 = anonymousClass620.A01;
                                                QF6 qf6 = anonymousClass620.A02;
                                                C24750yX.A0G(qf6, 1);
                                                c52749Psk.A01.put(Long.valueOf(threadKey7.A04), qf6);
                                                c52749Psk.A00(threadKey7, C0RG.A00);
                                                return;
                                            }
                                            if (this instanceof C5O6) {
                                                C5O6 c5o6 = (C5O6) this;
                                                synchronized (this) {
                                                    if (!c5o6.A08) {
                                                        C140226hG c140226hG = (C140226hG) C273418w.A0D(c5o6.A01);
                                                        ThreadKey threadKey8 = c5o6.A03;
                                                        long jA0x = threadKey8.A0x();
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140226hG.mMailboxApiHandleMetaProvider.ARm(0);
                                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                        if (!interfaceExecutorC879147rARm.CtE(new LA5(1, jA0x, c140226hG, mailboxFutureImplA04))) {
                                                            mailboxFutureImplA04.cancel(false);
                                                        }
                                                        ((C140226hG) C273418w.A0D(c5o6.A01)).A01(threadKey8.A0x());
                                                        ((C173998Ak) c5o6.A06.getValue()).A02(threadKey8, c5o6.A07, 0);
                                                        c5o6.A08 = true;
                                                    }
                                                }
                                            } else if (this instanceof AnonymousClass622) {
                                                AnonymousClass622 anonymousClass622 = (AnonymousClass622) this;
                                                synchronized (this) {
                                                    if (!anonymousClass622.A06) {
                                                        ((C173998Ak) anonymousClass622.A04.getValue()).A02(anonymousClass622.A01, anonymousClass622.A05, 14);
                                                        anonymousClass622.A06 = true;
                                                    }
                                                }
                                            } else {
                                                if (this instanceof AnonymousClass621) {
                                                    AnonymousClass621 anonymousClass621 = (AnonymousClass621) this;
                                                    C52750Psl c52750Psl = (C52750Psl) anonymousClass621.A00.A00.get();
                                                    ThreadKey threadKey9 = anonymousClass621.A01;
                                                    QF7 qf7 = anonymousClass621.A02;
                                                    C24750yX.A0G(qf7, 1);
                                                    c52750Psl.A01.put(Long.valueOf(threadKey9.A04), qf7);
                                                    c52750Psl.A00(threadKey9, null);
                                                    return;
                                                }
                                                if (this instanceof AnonymousClass623) {
                                                    AnonymousClass623 anonymousClass623 = (AnonymousClass623) this;
                                                    synchronized (anonymousClass623.A04) {
                                                        if (!anonymousClass623.A05) {
                                                            anonymousClass623.A05 = true;
                                                            C146376sT c146376sT = anonymousClass623.A02;
                                                            c146376sT.A01(anonymousClass623.A01);
                                                            AnonymousClass623.A00(C1BN.A02(), anonymousClass623, c146376sT.A02());
                                                        }
                                                    }
                                                    return;
                                                }
                                                if (!(this instanceof AnonymousClass624)) {
                                                    return;
                                                }
                                                AnonymousClass624 anonymousClass624 = (AnonymousClass624) this;
                                                AbstractC156327Us.A00();
                                                interfaceC163977lN = anonymousClass624.A04;
                                                how = anonymousClass624.A03;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }
            C5Nu c5Nu = (C5Nu) this;
            c5Nu.A02.A6p(c5Nu.A00);
            interfaceC163977lN = c5Nu.A03;
            how = c5Nu.A01;
        }
        interfaceC163977lN.A6p(how);
    }

    /* JADX WARN: Removed duplicated region for block: B:905:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B() {
        ThreadKey threadKey;
        HashMap map;
        InterfaceC880948m interfaceC880948m;
        C118805ie c118805ie;
        InterfaceC163977lN interfaceC163977lN;
        HOW how;
        C5OS c5os;
        boolean z;
        C4EB c4eb;
        if (this instanceof C112315Ny) {
            C112315Ny c112315Ny = (C112315Ny) this;
            interfaceC163977lN = c112315Ny.A04;
            how = c112315Ny.A03;
        } else {
            if (this instanceof C5O2) {
                ((C5O2) this).A02.set(null);
                return;
            }
            if (!(this instanceof C5Nu)) {
                if (!(this instanceof C5OI)) {
                    if (this instanceof C1282161z) {
                        interfaceC880948m = ((C1282161z) this).A00;
                    } else {
                        if (this instanceof C5OL) {
                            C5OL c5ol = (C5OL) this;
                            AbstractC145686r6.A00();
                            c5ol.A03.Cp8(c5ol.A02);
                            C5OL.A00(c5ol, C17700kr.A00);
                            return;
                        }
                        if (this instanceof C5O4) {
                            C5O4 c5o4 = (C5O4) this;
                            ThreadKey threadKey2 = c5o4.A02;
                            if (threadKey2.A1L() && !c5o4.A04) {
                                return;
                            }
                            Map map2 = c5o4.A03;
                            synchronized (map2) {
                                map2.clear();
                            }
                            synchronized (this) {
                                if (c5o4.A00 != null) {
                                    if (ThreadKey.A0q(threadKey2) || threadKey2.A13()) {
                                        UserKey userKeyA0P = AbstractC93744aC.A0P(threadKey2.A0w());
                                        C0M4 c0m4 = c5o4.A01.A00;
                                        ((C46M) c0m4.get()).CpB(c5o4.A00, userKeyA0P);
                                        if (C18N.A0A(C1DO.A0A, C1CO.A08(), 36602527342401814L) == 3 && C18O.A0k(C1CO.A08(), 36884002317927923L).length() != 0) {
                                            ((C46M) c0m4.get()).CpB(c5o4.A00, C18N.A0a(C18O.A0k(C1CO.A08(), 36884002317927923L)));
                                        }
                                    } else if (threadKey2.A14()) {
                                        ((C46M) C273418w.A0D(c5o4.A01)).CpA(ThreadKey.A0A(threadKey2.A04), c5o4.A00);
                                    } else {
                                        ((C46M) C273418w.A0D(c5o4.A01)).CpA(threadKey2, c5o4.A00);
                                    }
                                    c5o4.A00 = null;
                                }
                            }
                        } else {
                            if (this instanceof C5OB) {
                                C5OB c5ob = (C5OB) this;
                                ConnectionStatusAppJob connectionStatusAppJob = (ConnectionStatusAppJob) C273418w.A0D(c5ob.A07);
                                C170997ya c170997ya = c5ob.A0A;
                                synchronized (connectionStatusAppJob) {
                                    C24750yX.A0G(c170997ya, 0);
                                    connectionStatusAppJob.A00.remove(c170997ya);
                                }
                                C0K4 c0k4 = c5ob.A0E;
                                c0k4.getValue();
                                FbUserSession fbUserSession = c5ob.A05;
                                boolean zBooleanValue = C472325u.A00().booleanValue();
                                synchronized (this) {
                                    if (zBooleanValue) {
                                        if (c5ob.A03) {
                                            c5ob.A03 = false;
                                            c5ob.A01 = C0RG.A00;
                                            c4eb = c5ob.A00;
                                            c5ob.A00 = null;
                                            if (!((C472325u) c0k4.getValue()).A01().booleanValue()) {
                                                c5ob.A0C.DGr(c5ob.A0B, (!c5ob.A0D.A15() || C5OB.A07(c5ob)) ? EnumC472825z.A03 : EnumC472825z.A02);
                                            } else if (c4eb != null) {
                                                c4eb.DGl();
                                            }
                                        }
                                    } else if (c5ob.A03) {
                                        c5ob.A03 = false;
                                        c4eb = c5ob.A00;
                                        c5ob.A00 = null;
                                        c5ob.A01 = C0RG.A00;
                                        if (c4eb != null) {
                                        }
                                    }
                                }
                                ((C1W8) C273418w.A0D(c5ob.A06)).A04(fbUserSession, AbstractC93734aB.A14(c5ob.A0D), "STOP_DATA_SOURCE", C5OB.A01(c5ob).name(), C5OB.A00(c5ob).name(), "NA", "NA", -1);
                                return;
                            }
                            if (this instanceof C5O3) {
                                C5O3 c5o3 = (C5O3) this;
                                synchronized (this) {
                                    z = c5o3.A00;
                                }
                                if (z) {
                                    c5o3.A00 = false;
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c5o3.A03);
                                    ImmutableSet immutableSetA03 = ImmutableSet.A03(c5o3.A0A, c5o3.A09);
                                    C24750yX.A0C(immutableSetA03);
                                    fbSharedPreferencesA0B.DH2(c5o3.A08, immutableSetA03);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof C5OJ) {
                                C5OJ c5oj = (C5OJ) this;
                                c5oj.A08.Cp8(c5oj.A06);
                                interfaceC163977lN = c5oj.A07;
                                how = c5oj.A05;
                            } else {
                                if (this instanceof C6C9) {
                                    C6C9 c6c9 = (C6C9) this;
                                    InterfaceC880948m interfaceC880948m2 = c6c9.A00;
                                    if (interfaceC880948m2 != null) {
                                        interfaceC880948m2.ADv(null);
                                    }
                                    c6c9.A00 = null;
                                    return;
                                }
                                if (this instanceof C5OK) {
                                    C5OK c5ok = (C5OK) this;
                                    ((C4GJ) C273418w.A0D(c5ok.A01)).A09(new C22406Al6(c5ok, 15));
                                    return;
                                }
                                if (this instanceof C112235No) {
                                    C112235No c112235No = (C112235No) this;
                                    c112235No.A0B.set(false);
                                    synchronized (this) {
                                        c112235No.A00 = null;
                                        c112235No.A01 = null;
                                        c112235No.A03 = AbstractC112245Np.A00;
                                        c5os = c112235No.A02;
                                        c112235No.A02 = null;
                                    }
                                    if (c5os != null) {
                                        c5os.DGk();
                                    }
                                    C112135Ne c112135Ne = c112235No.A08;
                                    C112225Nn c112225Nn = c112235No.A09;
                                    ((C112185Nj) C273418w.A0D(c112135Ne.A04)).A01(c112225Nn.A01, c112225Nn.A00, "stop_data_source");
                                    ((C4H1) C273418w.A0D(c112135Ne.A00)).A01(c112135Ne.A05, "MsysMailboxThreadSourceLogger onStopDataSource");
                                    if (c5os != null) {
                                        ((C4CX) C273418w.A0D(c112235No.A06)).DFT(c5os, "ThreadViewDataObserver");
                                        return;
                                    }
                                    return;
                                }
                                if (this instanceof C61O) {
                                    Iterator itA0u = C18O.A0u(((C61O) this).A06);
                                    while (itA0u.hasNext()) {
                                        C7ZR c7zr = ((C6EW) itA0u.next()).A01;
                                        c7zr.A00();
                                        c7zr.A01 = null;
                                    }
                                    return;
                                }
                                if (this instanceof C130036Ac) {
                                    C130036Ac c130036Ac = (C130036Ac) this;
                                    InterfaceC880948m interfaceC880948m3 = c130036Ac.A00;
                                    if (interfaceC880948m3 != null) {
                                        interfaceC880948m3.ADv(null);
                                    }
                                    c130036Ac.A00 = null;
                                    return;
                                }
                                if (this instanceof C5OG) {
                                    C5OG c5og = (C5OG) this;
                                    interfaceC163977lN = (InterfaceC163977lN) c5og.A0A.getValue();
                                    how = c5og.A05;
                                } else if (this instanceof C140376hY) {
                                    C140376hY c140376hY = (C140376hY) this;
                                    synchronized (this) {
                                        if (c140376hY.A0B) {
                                            ((C173998Ak) c140376hY.A07.getValue()).A01(18);
                                            C27489Cvy c27489Cvy = (C27489Cvy) C273418w.A0D(c140376hY.A01);
                                            ThreadKey threadKey3 = c140376hY.A04;
                                            C24750yX.A0G(threadKey3, 0);
                                            C22445All c22445All = new C22445All(c27489Cvy, 42);
                                            if (C24750yX.areEqual(c27489Cvy.A01, threadKey3)) {
                                                c22445All.invoke();
                                            }
                                            c140376hY.A0B = false;
                                            c140376hY.A09 = false;
                                            c140376hY.A05 = null;
                                        }
                                    }
                                } else if (this instanceof C5OH) {
                                    final C5OH c5oh = (C5OH) this;
                                    synchronized (this) {
                                        if (c5oh.A09) {
                                            c5oh.A06.execute(new Runnable() { // from class: X.8y7
                                                public static final String __redex_internal_original_name = "GCUCountdownDataSource$stop$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C5OH c5oh2 = c5oh;
                                                    AnonymousClass289 anonymousClass289 = C5OH.A0A;
                                                    c5oh2.A00.removeObserver(c5oh2.A04);
                                                }
                                            });
                                            ((C173998Ak) c5oh.A07.getValue()).A01(995);
                                            c5oh.A09 = false;
                                        }
                                    }
                                } else {
                                    if (this instanceof C5OC) {
                                        C5OC c5oc = (C5OC) this;
                                        synchronized (this) {
                                            if (c5oc.A0A) {
                                                c5oc.A0A = false;
                                            }
                                        }
                                        C82Y c82y = (C82Y) C273418w.A0D(c5oc.A04);
                                        ThreadKey threadKey4 = c5oc.A05;
                                        C4GU c4gu = c5oc.A06;
                                        if (threadKey4 != null) {
                                            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c82y.A00);
                                            C28051Cd c28051Cd = C1DM.A4D;
                                            C28051Cd c28051CdA04 = C5S3.A04(threadKey4);
                                            C24750yX.A0F(c4gu);
                                            fbSharedPreferencesA0B2.DH1(c4gu, c28051CdA04);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C5OD) {
                                        C5OD c5od = (C5OD) this;
                                        synchronized (this) {
                                            if (c5od.A0G) {
                                                C118945is c118945is = (C118945is) C273418w.A0D(c5od.A08);
                                                String str = ((FbUserSessionImpl) c5od.A00).A00;
                                                String strA14 = AbstractC93734aB.A14(c5od.A0A);
                                                C4GU c4gu2 = c5od.A0D;
                                                C24750yX.A0G(c4gu2, 2);
                                                C273418w.A0B(c118945is.A01).DH1(c4gu2, AbstractC118955it.A00(str, strA14, 0));
                                            }
                                        }
                                        c5od.A0G = false;
                                        C5OD.A00(c5od);
                                        C141496jf c141496jf = c5od.A0C;
                                        if (c141496jf != null) {
                                            c141496jf.A01();
                                        }
                                        c5od.A0C = null;
                                        C141526ji c141526ji = c5od.A0B;
                                        if (c141526ji != null) {
                                            c141526ji.A05(c5od.A0H);
                                        }
                                        c5od.A0B = null;
                                        c5od.A0F = false;
                                        return;
                                    }
                                    if (this instanceof C5OE) {
                                        C5OE c5oe = (C5OE) this;
                                        Handler handler = c5oe.A00;
                                        if (handler != null) {
                                            handler.removeCallbacks(c5oe.A09);
                                        }
                                        C1737089f c1737089f = c5oe.A07;
                                        AbstractC21115A8x abstractC21115A8x = (AbstractC21115A8x) c5oe.A0C.getValue();
                                        C24750yX.A0G(abstractC21115A8x, 0);
                                        C89X c89x = c1737089f.A05;
                                        if (c89x != null) {
                                            c89x.A06(abstractC21115A8x);
                                        }
                                        c1737089f.A05 = null;
                                        C32127EzR c32127EzR = c1737089f.A03;
                                        if (c32127EzR != null) {
                                            c32127EzR.A06(abstractC21115A8x);
                                        }
                                        c1737089f.A03 = null;
                                        C1737889n c1737889n = (C1737889n) c5oe.A0B.getValue();
                                        C24750yX.A0G(c1737889n, 0);
                                        C89Y c89y = c1737089f.A06;
                                        if (c89y != null) {
                                            c89y.A06(c1737889n);
                                        }
                                        c1737089f.A06 = null;
                                        C32129EzT c32129EzT = c1737089f.A04;
                                        if (c32129EzT != null && (c118805ie = c32129EzT.A00) != null) {
                                            c118805ie.A00();
                                            c32129EzT.A00 = null;
                                        }
                                        c1737089f.A04 = null;
                                        Future future = c5oe.A03;
                                        if (future != null) {
                                            future.cancel(true);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C1282061y) {
                                        C1282061y c1282061y = (C1282061y) this;
                                        InterfaceC880948m interfaceC880948m4 = c1282061y.A00;
                                        if (interfaceC880948m4 != null) {
                                            interfaceC880948m4.ADv(null);
                                        }
                                        c1282061y.A00 = null;
                                        return;
                                    }
                                    if (this instanceof C5O5) {
                                        C5O5 c5o5 = (C5O5) this;
                                        ((LBZ) C273418w.A0D(c5o5.A00)).A03();
                                        ((LBZ) C273418w.A0D(c5o5.A00)).A04(c5o5.A01);
                                        c5o5.A04.Cp8(c5o5.A03);
                                        c5o5.A02 = null;
                                        return;
                                    }
                                    if (this instanceof C1281961x) {
                                        C1281961x c1281961x = (C1281961x) this;
                                        if (c1281961x.A06.getAndSet(false)) {
                                            c1281961x.A05.set(false);
                                            ((C173998Ak) c1281961x.A07.getValue()).A01(988);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof AnonymousClass622) {
                                        AnonymousClass622 anonymousClass622 = (AnonymousClass622) this;
                                        synchronized (this) {
                                            if (anonymousClass622.A06) {
                                                ((C173998Ak) anonymousClass622.A04.getValue()).A01(14);
                                                anonymousClass622.A06 = false;
                                            }
                                        }
                                    } else if (this instanceof C5OF) {
                                        interfaceC880948m = ((C5OF) this).A00;
                                    } else {
                                        if (!(this instanceof C5O6)) {
                                            if (this instanceof AnonymousClass621) {
                                                AnonymousClass621 anonymousClass621 = (AnonymousClass621) this;
                                                C52750Psl c52750Psl = (C52750Psl) C273418w.A0D(anonymousClass621.A00);
                                                threadKey = anonymousClass621.A01;
                                                map = c52750Psl.A01;
                                            } else {
                                                if (!(this instanceof AnonymousClass620)) {
                                                    if (!(this instanceof AnonymousClass623)) {
                                                        if (this instanceof AnonymousClass624) {
                                                            AnonymousClass624 anonymousClass624 = (AnonymousClass624) this;
                                                            AbstractC156327Us.A00();
                                                            anonymousClass624.A04.Cp8(anonymousClass624.A03);
                                                            AnonymousClass624.A00(anonymousClass624, C17700kr.A00);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    AnonymousClass623 anonymousClass623 = (AnonymousClass623) this;
                                                    synchronized (anonymousClass623.A04) {
                                                        if (anonymousClass623.A05) {
                                                            anonymousClass623.A05 = false;
                                                            C146376sT c146376sT = anonymousClass623.A02;
                                                            AO2 ao2 = anonymousClass623.A01;
                                                            C24750yX.A0G(ao2, 0);
                                                            c146376sT.A06.remove(ao2);
                                                            c146376sT.A02.DGl();
                                                        }
                                                    }
                                                    return;
                                                }
                                                AnonymousClass620 anonymousClass620 = (AnonymousClass620) this;
                                                C52749Psk c52749Psk = (C52749Psk) C273418w.A0D(anonymousClass620.A00);
                                                threadKey = anonymousClass620.A01;
                                                map = c52749Psk.A01;
                                            }
                                            map.remove(Long.valueOf(threadKey.A04));
                                            return;
                                        }
                                        C5O6 c5o6 = (C5O6) this;
                                        synchronized (this) {
                                            if (c5o6.A08) {
                                                ((C173998Ak) c5o6.A06.getValue()).A01(0);
                                                c5o6.A08 = false;
                                                c5o6.A05.set(false);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                        return;
                    }
                    return;
                }
                C5OI c5oi = (C5OI) this;
                synchronized (this) {
                    if (c5oi.A00) {
                        c5oi.A00 = false;
                        c5oi.A01 = false;
                        Iterator<E> it = c5oi.A02.iterator();
                        while (it.hasNext()) {
                            C1281161p c1281161p = (C1281161p) it.next();
                            if (c1281161p.A02.getAndSet(false)) {
                                c1281161p.A00.Cp8(c1281161p);
                            }
                        }
                        return;
                    }
                }
                return;
            }
            C5Nu c5Nu = (C5Nu) this;
            c5Nu.A02.Cp8(c5Nu.A00);
            interfaceC163977lN = c5Nu.A03;
            how = c5Nu.A01;
        }
        interfaceC163977lN.Cp8(how);
    }

    @Override // p000X.InterfaceC163977lN
    public void A6p(HOW how) {
        C24750yX.A0G(how, 0);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A00;
        boolean zIsEmpty = copyOnWriteArraySet.isEmpty();
        copyOnWriteArraySet.add(how);
        A08(how);
        if (zIsEmpty) {
            A0A();
        }
    }

    @Override // p000X.InterfaceC163977lN
    public void Cp8(HOW how) {
        C24750yX.A0G(how, 0);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A00;
        if (copyOnWriteArraySet.remove(how) && copyOnWriteArraySet.isEmpty()) {
            A0B();
        }
    }
}
