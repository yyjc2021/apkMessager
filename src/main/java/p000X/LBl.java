package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$drawable.C01892;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LBl {
    public ThreadKey A00;
    public C82c A01;
    public InterfaceC165037nE A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final InterfaceC76223ei A0A;
    public final HashMap A0B;
    public final ConcurrentHashMap A0C;
    public final ConcurrentHashMap A0D;
    public final ConcurrentHashMap A0E;
    public final AtomicBoolean A0F;
    public final AtomicReference A0G;
    public final C0K4 A0H;

    public LBl(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A09 = AbstractC36436HSr.A0f(context);
        this.A0H = AnonymousClass016.A00(C0RG.A0C, new C22387Akn(this, 35));
        this.A05 = C273518x.A00(16413);
        this.A0G = new AtomicReference(null);
        this.A08 = C273518x.A00(67424);
        this.A06 = C273318u.A00(66265);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A09);
        this.A04 = fbUserSessionA04;
        this.A07 = AbstractC29061Hl.A02(fbUserSessionA04, 65698);
        this.A0A = new LCY(this, 2);
        this.A0D = new ConcurrentHashMap();
        this.A0C = new ConcurrentHashMap();
        this.A0E = new ConcurrentHashMap();
        this.A0F = AbstractC93744aC.A10();
        this.A0B = ECI.A15(995, Integer.valueOf(C01892.messenger_qps_messenger_warning_qp_36_alpha));
    }

    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, LBl lBl, S1Z s1z, String str, String str2, long j) {
        if (((C30301Nb) C273418w.A0D(lBl.A08)).A00(fbUserSession).contains(str)) {
            ((C140226hG) lBl.A0H.getValue()).A00(C49652Nsm.A00, j);
        } else if (s1z != null) {
            s1z.A02(context, null, threadKey, (ThreadSummary) lBl.A0G.get(), Long.valueOf(j), str, str2);
        }
    }

    public static final void A01(FbUserSession fbUserSession, LBl lBl) {
        ThreadKey threadKey = lBl.A00;
        if (threadKey != null) {
            C23O c23o = (C23O) C273418w.A0D(lBl.A07);
            Long lValueOf = Long.valueOf(threadKey.A0x());
            long jA05 = AbstractC22362AkN.A05(lBl.A06);
            c23o.A01(new C49639Nrz(7, threadKey, fbUserSession, lBl), lValueOf, AbstractC16250gj.A1H(AbstractC36436HSr.A0m(), 8, 17, 18), null, jA05);
        }
    }

    public final void A02(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, Function1 function1, int i) {
        if (C24750yX.areEqual(this.A00, threadKey)) {
            this.A02 = interfaceC165037nE;
            Context context = this.A03;
            S1Z s1zA00 = S1Z.A00(context, fbUserSession, threadKey, interfaceC165037nE);
            this.A01 = new C82c((C82a) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_dismissbutton_ThreadViewBannerDismissButtonClickListenerInterfaceSpec", "All", new Object[]{context, fbUserSession}));
            Integer numValueOf = Integer.valueOf(i);
            this.A0D.put(numValueOf, s1zA00);
            this.A0C.put(numValueOf, function1);
            if (i == 0) {
                C0K4 c0k4 = this.A0H;
                C140226hG c140226hG = (C140226hG) c0k4.getValue();
                long jA0x = threadKey.A0x();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140226hG.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new LA5(1, jA0x, c140226hG, mailboxFutureImplA04))) {
                    mailboxFutureImplA04.cancel(false);
                }
                ((C140226hG) c0k4.getValue()).A01(threadKey.A0x());
            } else if (i == 15) {
                CB1 cb1 = new CB1((C4GJ) C1C7.A05(fbUserSession, 16585));
                long jA0x2 = threadKey.A0x();
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb1, 0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new LBQ(5, jA0x2, cb1, mailboxFutureImplA042), false);
                long jA0x3 = threadKey.A0x();
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(cb1, 0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P2, new LBQ(4, jA0x3, cb1, mailboxFutureImplA043), false);
            }
            if (this.A0F.compareAndSet(false, true)) {
                A01(fbUserSession, this);
                return;
            }
            C6YA c6ya = (C6YA) this.A0E.get(numValueOf);
            if (c6ya != null) {
                C273418w.A0E(this.A05).execute(new RunnableC50064OBc(c6ya, function1));
            }
        }
    }
}
