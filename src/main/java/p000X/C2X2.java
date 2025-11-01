package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2X2 */
/* loaded from: classes2.dex */
public final class C2X2 {
    public C94294b9 A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C2X3 A07;
    public final Set A08;
    public final AtomicBoolean A09;
    public final AtomicReference A0A;

    public C2X2(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = C273518x.A00(67028);
        this.A05 = C273518x.A00(99365);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A02 = C273518x.A00(16422);
        this.A03 = C273518x.A00(67356);
        this.A08 = new LinkedHashSet();
        this.A0A = new AtomicReference(C18170lm.A00);
        this.A09 = new AtomicBoolean(false);
        this.A07 = new C2X3();
    }

    public static final void A00(C2X2 c2x2, Future future) {
        if (c2x2.A01) {
            synchronized (c2x2) {
                if (c2x2.A01) {
                    c2x2.A08.add(future);
                    return;
                }
            }
        }
        future.cancel(true);
    }

    public final void A01() {
        int i;
        C02M.A05("GroupMCInitObserver.subscribeIfInitialized", -1395651136);
        try {
            if (this.A09.get()) {
                synchronized (this) {
                    if (this.A01) {
                        i = 1659391425;
                    } else {
                        this.A01 = true;
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        C1I7 c1i7 = (C1I7) AbstractC272018e.A08(contextA00, null, 67032);
                        C1IT c1it = (C1IT) this.A04.A00.get();
                        c1i7.A01 = new Runnable() { // from class: X.2X5
                            public static final String __redex_internal_original_name = "GroupMCInitObserver$subscribeIfInitialized$2";

                            public C2X5() {
                            }

                            /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
                            /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                final C52742Wq c52742Wq;
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm;
                                MailboxFutureImpl mailboxFutureImpl;
                                Future future;
                                C2X2 c2x2 = this.A00;
                                if (c2x2.A07.A01(14400000L)) {
                                    MailboxFeature mailboxFeature = (MailboxFeature) c2x2.A06.A00.get();
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                                    if (!interfaceExecutorC879147rARm2.CtE(new ECY(mailboxFeature, mailboxFutureImpl2, 3))) {
                                        mailboxFutureImpl2.cancel(false);
                                    }
                                    MailboxObservable mailboxObservableAddResultCallback = mailboxFutureImpl2.addResultCallback(new C22366AkS(c2x2, 13));
                                    Set set = c2x2.A08;
                                    if (mailboxObservableAddResultCallback != null) {
                                        set.add(mailboxObservableAddResultCallback);
                                        c52742Wq = (C52742Wq) c2x2.A06.A00.get();
                                        interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                                        mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                        if (!interfaceExecutorC879147rARm.CtE(new C22492AmW(3, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.4b9
                                            @Override // p000X.AbstractC89134Dp
                                            public C4AO A00() {
                                                C52742Wq c52742Wq2 = c52742Wq;
                                                L7B l7b = C52742Wq.A00;
                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                                                if (!interfaceExecutorC879147rARm3.CtE(new C22442Alh(0, c52742Wq2, this, mailboxFutureImplA04))) {
                                                    mailboxFutureImplA04.cancel(false);
                                                }
                                                return mailboxFutureImplA04;
                                            }
                                        }, mailboxFutureImpl, c52742Wq))) {
                                            mailboxFutureImpl.cancel(false);
                                        }
                                        future = (Future) mailboxFutureImpl.addResultCallback((Executor) c2x2.A02.A00.get(), new C64182vV(c2x2, 1));
                                        if (future != null) {
                                            C2X2.A00(c2x2, future);
                                            return;
                                        }
                                    }
                                } else {
                                    c52742Wq = (C52742Wq) c2x2.A06.A00.get();
                                    interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                                    mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                    if (!interfaceExecutorC879147rARm.CtE(new C22492AmW(3, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.4b9
                                        @Override // p000X.AbstractC89134Dp
                                        public C4AO A00() {
                                            C52742Wq c52742Wq2 = c52742Wq;
                                            L7B l7b = C52742Wq.A00;
                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                                            if (!interfaceExecutorC879147rARm3.CtE(new C22442Alh(0, c52742Wq2, this, mailboxFutureImplA04))) {
                                                mailboxFutureImplA04.cancel(false);
                                            }
                                            return mailboxFutureImplA04;
                                        }
                                    }, mailboxFutureImpl, c52742Wq))) {
                                    }
                                    future = (Future) mailboxFutureImpl.addResultCallback((Executor) c2x2.A02.A00.get(), new C64182vV(c2x2, 1));
                                    if (future != null) {
                                    }
                                }
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                        };
                        c1i7.A03("FetchGroupMCs");
                        c1i7.A02("Background");
                        A00(this, c1it.A03(c1i7.A01(), "ReplaceExisting"));
                        i = -2110197625;
                    }
                }
            } else {
                i = 911012008;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1680193452);
            throw th;
        }
    }

    public final void A02() {
        int i;
        C02M.A05("GroupMCInitObserver.unsubscribe", 693257854);
        try {
            synchronized (this) {
                if (this.A01) {
                    this.A01 = false;
                    C94294b9 c94294b9 = this.A00;
                    Set set = this.A08;
                    Set setA0x = AbstractC12100Xa.A0x(set);
                    this.A00 = null;
                    set.clear();
                    this.A07.A00(C0RG.A0C);
                    Iterator it = setA0x.iterator();
                    while (it.hasNext()) {
                        ((Future) it.next()).cancel(true);
                    }
                    if (c94294b9 != null) {
                        c94294b9.DGk();
                    }
                    i = -1244298791;
                } else {
                    i = 642308741;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1524488404);
            throw th;
        }
    }
}
