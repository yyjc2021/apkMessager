package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2tJ */
/* loaded from: classes2.dex */
public abstract class AbstractC63092tJ {
    public long A00;
    public Integer A01;
    public Integer A02;
    public final C273418w A03 = C273518x.A00(65750);
    public final C273418w A04 = C273518x.A00(16494);

    public static final QuickPerformanceLogger A04(AbstractC63092tJ abstractC63092tJ) {
        return (QuickPerformanceLogger) abstractC63092tJ.A04.A00.get();
    }

    public static final void A05(AbstractC63092tJ abstractC63092tJ, String str, String str2) {
        if (abstractC63092tJ.A0b()) {
            Integer num = abstractC63092tJ.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = abstractC63092tJ.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLSyncMonitor.syncMonitorStartSingleQueryTTRC(iIntValue, num2.intValue(), 16, str, str2, false);
        }
    }

    public final void A06() {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.addStoredProcedureName(iIntValue, num2.intValue(), "thread_list", 1, "thread_list");
        }
    }

    public final void A07() {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.interactionDropped(iIntValue, num2.intValue());
        }
    }

    public final void A08() {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.removeQuery(iIntValue, num2.intValue(), "chats_you_should_join_list");
        }
    }

    public final void A09(int i) {
        this.A02 = Integer.valueOf(i);
        this.A01 = 0;
        AbstractC055801y.A01(i);
    }

    public final void A0A(int i) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.removeQuerySyncGroup(iIntValue, num2.intValue(), "thread_view", i, C273418w.A01(this.A03));
        }
    }

    public final void A0B(int i) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.trackSyncGroup(iIntValue, num2.intValue(), i);
        }
    }

    public final void A0C(long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.endInteraction(iIntValue, num2.intValue(), (short) 160, j);
        }
    }

    public final void A0D(long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.startInteraction(iIntValue, num2.intValue(), j);
            this.A00 = 0L;
        }
    }

    public final void A0E(AbstractC63212tX abstractC63212tX, long j) {
        C24750yX.A0G(abstractC63212tX, 1);
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.startInteraction(iIntValue, num2.intValue(), j, abstractC63212tX);
            this.A00 = 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0F(String str) {
        C1WN c1wn;
        if (this instanceof C1P0) {
            C1P0 c1p0 = (C1P0) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q = AbstractC18130li.A0Q(c1p0.A00);
            c1wn = c1p0;
            if (zA0Q) {
                c1p0.A00 = str;
                c1wn = c1p0;
            }
        } else if (this instanceof C1RX) {
            C1RX c1rx = (C1RX) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q2 = AbstractC18130li.A0Q(c1rx.A03);
            c1wn = c1rx;
            if (zA0Q2) {
                c1rx.A03 = str;
                c1wn = c1rx;
            }
        } else if (this instanceof C1WR) {
            C1WR c1wr = (C1WR) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q3 = AbstractC18130li.A0Q(c1wr.A00);
            c1wn = c1wr;
            if (zA0Q3) {
                c1wr.A00 = str;
                c1wn = c1wr;
            }
        } else if (this instanceof C1WP) {
            C1WP c1wp = (C1WP) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q4 = AbstractC18130li.A0Q(c1wp.A00);
            c1wn = c1wp;
            if (zA0Q4) {
                c1wp.A00 = str;
                c1wn = c1wp;
            }
        } else if (this instanceof C1WM) {
            C1WM c1wm = (C1WM) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q5 = AbstractC18130li.A0Q(c1wm.A01);
            c1wn = c1wm;
            if (zA0Q5) {
                c1wm.A01 = str;
                c1wn = c1wm;
            }
        } else {
            if (!(this instanceof C1WN)) {
                C24750yX.A0G(str, 0);
                if (A0b()) {
                    QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
                    Integer num = this.A02;
                    if (num == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iIntValue = num.intValue();
                    Integer num2 = this.A01;
                    if (num2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    quickPerformanceLoggerA04.markerDrop(iIntValue, num2.intValue());
                    return;
                }
                return;
            }
            C1WN c1wn2 = (C1WN) this;
            C24750yX.A0G(str, 0);
            boolean zA0Q6 = AbstractC18130li.A0Q(c1wn2.A01);
            c1wn = c1wn2;
            if (zA0Q6) {
                c1wn2.A01 = str;
                c1wn = c1wn2;
            }
        }
        c1wn.A07();
    }

    public final void A0G(String str) {
        if (A0b()) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702358495808L) && AbstractC07660Bt.A03) {
                A0X("ignore_cancel_on_splash_activity_recreate", true);
                return;
            }
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.interactionCancel(iIntValue, num2.intValue(), ((C0Js) this.A03.A00.get()).now(), str);
        }
    }

    public final void A0H(String str) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.interactionFailed(iIntValue, num2.intValue(), C273418w.A01(this.A03), str);
        }
    }

    public final void A0I(String str) {
        C24750yX.A0G(str, 0);
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerPoint(iIntValue, num2.intValue(), str);
        }
    }

    public final void A0J(String str) {
        if (A0b()) {
            MPLTracker.queryCompleted(str, C273418w.A01(this.A03));
        }
    }

    public final void A0K(String str) {
        A0T(str, ((C0Js) this.A03.A00.get()).now());
    }

    public final void A0L(String str) {
        A0U(str, ((C0Js) this.A03.A00.get()).now());
    }

    public final void A0M(String str) {
        if (A0b()) {
            MPLTracker.queryStarted(str, C273418w.A01(this.A03));
        }
    }

    public final void A0N(String str) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.recordPoint(iIntValue, num2.intValue(), str, C273418w.A01(this.A03));
        }
    }

    public final void A0O(String str) {
        if (A0b()) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702358495808L) && AbstractC07660Bt.A03) {
                A0X("ignore_cancel_on_splash_activity_recreate", true);
                return;
            }
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.surfaceLeft(iIntValue, num2.intValue(), ((C0Js) this.A03.A00.get()).now(), str);
        }
    }

    public final void A0P(String str, int i) {
        C24750yX.A0G(str, 0);
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerAnnotate(iIntValue, num2.intValue(), str, i);
        }
    }

    public final void A0Q(String str, int i, long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.expectQuery(iIntValue, num2.intValue(), str, i, j, 0L);
        }
    }

    public final void A0R(String str, long j) {
        if (A0b()) {
            if (C18N.A1X(C1CO.A08(), 36323702358495808L) && AbstractC07660Bt.A03) {
                A0X("ignore_cancel_on_splash_activity_recreate", true);
                return;
            }
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.interactionCancel(iIntValue, num2.intValue(), j, str);
        }
    }

    public final void A0S(String str, long j) {
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerAnnotate(iIntValue, num2.intValue(), str, j);
        }
    }

    public final void A0T(String str, long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.queryContentDisplayed(iIntValue, num2.intValue(), str, j, "");
        }
    }

    public final void A0U(String str, long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.queryContentUnchanged(iIntValue, num2.intValue(), str, j);
        }
    }

    public final void A0V(String str, String str2) {
        C24750yX.A0I(str, str2);
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerAnnotate(iIntValue, num2.intValue(), str, str2);
        }
    }

    public final void A0W(String str, TimeUnit timeUnit, long j) {
        C24750yX.A0G(str, 0);
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerPoint(iIntValue, num2.intValue(), str, j, timeUnit);
        }
    }

    public final void A0X(String str, boolean z) {
        C24750yX.A0G(str, 0);
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA04.markerAnnotate(iIntValue, num2.intValue(), str, z);
        }
    }

    @NeverInline
    public final void A0Y(short s, long j) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.endInteraction(iIntValue, num2.intValue(), s, j);
        }
    }

    @NeverInline
    public final void A0Z(boolean z) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLSyncMonitor.syncMonitorStartForegroundTTRC(iIntValue, num2.intValue(), "thread_list", "thread_list", z);
        }
    }

    public final void A0a(boolean z, String str) {
        if (A0b()) {
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = this.A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.expectPoint(iIntValue, num2.intValue(), str, z);
        }
    }

    public final boolean A0b() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return (!A0c(C1BN.A06(interfaceC90234Iy)) || this.A02 == null || this.A01 == null) ? false : true;
    }

    public boolean A0c(FbUserSession fbUserSession) {
        return true;
    }
}
