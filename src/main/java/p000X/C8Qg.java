package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.8Qg, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Qg {
    public final C8Qh A01;
    public final InterfaceC22176Ah4 A02;
    public final InterfaceC22341Ak2 A03;
    public final C125145uo A05;
    public final ExecutorService A04 = (ExecutorService) AbstractC272018e.A05(16441);
    public final C273418w A00 = C273518x.A00(16414);

    public C8Qg() {
        C125145uo c125145uo = (C125145uo) C272118f.A01(66729);
        this.A05 = c125145uo;
        this.A03 = c125145uo.A00();
        this.A01 = (C8Qh) AbstractC272018e.A05(66484);
        this.A02 = new InterfaceC22176Ah4() { // from class: X.8Qi
            @Override // p000X.InterfaceC22176Ah4
            public void C30(FbUserSession fbUserSession, boolean z) {
            }

            @Override // p000X.InterfaceC22176Ah4
            public void C31(Throwable th) {
            }

            @Override // p000X.InterfaceC22176Ah4
            public void C32(Integer num) {
            }
        };
    }

    public final synchronized void A00(FbUserSession fbUserSession, InterfaceC22176Ah4 interfaceC22176Ah4) {
        C24750yX.A0G(fbUserSession, 1);
        A01(fbUserSession, interfaceC22176Ah4, false);
    }

    public final synchronized void A01(FbUserSession fbUserSession, InterfaceC22176Ah4 interfaceC22176Ah4, boolean z) {
        InterfaceC22341Ak2 interfaceC22341Ak2 = this.A03;
        Integer numAmN = interfaceC22341Ak2.AmN();
        if (numAmN == null) {
            numAmN = C0RG.A00;
        }
        interfaceC22176Ah4.C32(numAmN);
        if (numAmN == C0RG.A0C || numAmN == C0RG.A01) {
            interfaceC22176Ah4.C30(fbUserSession, true);
        } else {
            C24750yX.A0C(FbInjector.A00());
            AbstractC78323kT.A00(EnumC78313kS.A0a, null, null, null, null);
            try {
                if (!C18P.A1P(66155)) {
                    throw AnonymousClass001.A0P("trying to init RTC engine while audio call is disabled");
                }
                C8Qh c8Qh = this.A01;
                ((C4GJ) C1C7.A02(null, fbUserSession, 16585)).A09(new MailboxCallback() { // from class: X.8Qk
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                        ((Mailbox) obj).isValid();
                    }
                });
                final C273418w c273418wA00 = C273318u.A00(68445);
                c8Qh.A00.execute(new Runnable() { // from class: X.8Ql
                    public static final String __redex_internal_original_name = "MessengerInitializerImpl$warmUpDeps$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AbstractC189838wu) c273418wA00.A00.get()).getValues();
                    }
                });
                C176998Qn c176998Qn = (C176998Qn) C1C7.A02(null, fbUserSession, 68193);
                if (!c176998Qn.A01) {
                    c176998Qn.A01 = true;
                    AbstractC165617oR.A0M(c176998Qn.A02).A03(c176998Qn.A04, C18170lm.A00);
                    AbstractC165617oR.A0V(c176998Qn.A03).A7U(c176998Qn.A06);
                }
                C94214b0 c94214b0 = (C94214b0) C1C7.A02(null, fbUserSession, 66080);
                synchronized (c94214b0) {
                    try {
                        if (!c94214b0.A03) {
                            AbstractC165617oR.A0M(c94214b0.A04).A03(c94214b0.A06, C18170lm.A00);
                            c94214b0.A03 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                C8Qp.A00 = qPLInstance;
                if (qPLInstance != null) {
                    qPLInstance.markerStart(805185511);
                }
                if (this.A05.A01) {
                    AbstractC165607oQ.A1T(C78343kV.A03, "RtcInitializer", "Using Async Engine init flow.");
                    C1E6.A0D(new C190818yd(7, interfaceC22176Ah4, this, fbUserSession), interfaceC22341Ak2.BTc(fbUserSession, (C177008Qq) C272118f.A01(67567), new C56264RzG(fbUserSession, 10), z));
                } else {
                    C177008Qq c177008Qq = (C177008Qq) C272118f.A01(67567);
                    Future futureSubmit = this.A04.submit(new CallableC187768sW(fbUserSession, 6));
                    C24750yX.A0C(futureSubmit);
                    Object obj = futureSubmit.get();
                    C24750yX.A0C(obj);
                    interfaceC22341Ak2.BTb(fbUserSession, (C8BY) obj, c177008Qq);
                    interfaceC22176Ah4.C30(fbUserSession, true);
                    AbstractC78323kT.A00(EnumC78313kS.A0Y, null, null, null, null);
                }
            } catch (AWN | IllegalStateException | InterruptedException | NullPointerException | ExecutionException e) {
                interfaceC22176Ah4.C31(e);
                AbstractC78323kT.A00(EnumC78313kS.A0Z, null, null, null, C18O.A0x("exception", e.toString()));
                C78343kV.A03.A04("RtcInitializer", "RTC init failed", e, new Object[0]);
            }
        }
    }

    public void A02(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        ((ExecutorService) C273418w.A0D(this.A00)).submit(new AUJ(fbUserSession, this, z));
    }
}
