package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.hybridlogsink.HybridLogSink;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.onecamera.components.logging.functionalcorrectness.cppimpl.QPLUserFlowImpl;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.8ES, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ES {
    public Context A00;
    public FbUserSession A01;
    public C174348Cb A02;
    public C209529xi A03;
    public C174938Ep A04;
    public C8ET A05;
    public C8EU A06;
    public InterfaceC22251AiW A07;
    public Executor A08;
    public final /* synthetic */ C8ER A09;

    public C8ES(C8ER c8er) {
        this.A09 = c8er;
        this.A00 = c8er.A01;
        this.A08 = (Executor) c8er.A03.get();
        this.A05 = new C8ET((C0NH) C272118f.A01(65727), c8er);
        this.A06 = new C8EU(c8er);
    }

    public C174978Eu A00() {
        if (this.A02 == null) {
            this.A02 = new C174348Cb((InterfaceC22331Ajs) this.A09.A02.A00.get(), false);
        }
        C8ER c8er = this.A09;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322989395693217L);
            if (!((FbUserSessionImpl) fbUserSession).A04) {
                AbstractC272018e.A09(c8er.A00, 66334);
            }
            QPLUserFlowImpl qPLUserFlowImpl = new QPLUserFlowImpl(zAc4);
            this.A07 = qPLUserFlowImpl;
            Executor executor = this.A08;
            if (executor != null) {
                Context context = this.A00;
                if (context != null) {
                    C174938Ep c174938Ep = this.A04;
                    if (c174938Ep != null) {
                        C8ET c8et = this.A05;
                        if (c8et != null) {
                            C8EU c8eu = this.A06;
                            if (c8eu != null) {
                                C174348Cb c174348Cb = this.A02;
                                if (c174348Cb != null) {
                                    return new C174978Eu(context, c174348Cb, this.A03, c174938Ep, c8et, c8eu, qPLUserFlowImpl, executor);
                                }
                                Preconditions.checkNotNull(c174348Cb);
                            } else {
                                Preconditions.checkNotNull(c8eu);
                            }
                        } else {
                            Preconditions.checkNotNull(c8et);
                        }
                    } else {
                        Preconditions.checkNotNull(c174938Ep);
                    }
                } else {
                    Preconditions.checkNotNull(context);
                }
            } else {
                Preconditions.checkNotNull(executor);
            }
        } else {
            Preconditions.checkNotNull(fbUserSession);
        }
        throw C0RU.createAndThrow();
    }

    public void A01(C174888Ek c174888Ek, C8EY c8ey) {
        C8ER c8er = this.A09;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        C174928Eo c174928Eo = (C174928Eo) C272118f.A01(66333);
        C174938Ep c174938Ep = new C174938Ep(c8er.A01, c174888Ek, c8ey, scheduledExecutorService, scheduledExecutorService);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322989396217507L)) {
            c174928Eo.getClass();
            c174938Ep.A06 = new C174948Eq(c174928Eo);
        } else {
            HybridLogSink hybridLogSink = c174928Eo.A00;
            if (hybridLogSink == null) {
                hybridLogSink = new HybridLogSink();
                c174928Eo.A00 = hybridLogSink;
            }
            c174938Ep.A05 = hybridLogSink;
        }
        this.A04 = c174938Ep;
    }

    public C8ES() {
    }
}
