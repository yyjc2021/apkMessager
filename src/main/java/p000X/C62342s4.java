package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnAppBackgrounded;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mci.AppStateHandler;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.MarkerEditor;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.2s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62342s4 implements InterfaceC19400o0 {

    /* renamed from: $t */
    public final int f154$t;
    public final Object A00;

    public C62342s4(Object obj, int i) {
        this.f154$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC19400o0
    public void Bw9(int i, boolean z) {
        AppStateHandler appStateHandlerA00;
        switch (this.f154$t) {
            case 1:
                C1Oq c1Oq = (C1Oq) this.A00;
                C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                if (c30651Ow != null) {
                    MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
                    markerEditorA07.annotate("bsd_cold_start_mode", i);
                    markerEditorA07.annotate("bsd_is_foreground", z);
                    markerEditorA07.markerEditingCompleted();
                    break;
                }
                break;
            case 3:
                if (z && (appStateHandlerA00 = MsysInfraNoSqliteObjectHolder.A00()) != null) {
                    appStateHandlerA00.notifyAppEnterForeground(C1VM.A00());
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC19400o0
    public void CA9(Boolean bool) {
        switch (this.f154$t) {
            case 0:
                if (C24750yX.areEqual(bool, AnonymousClass001.A0K())) {
                    FbUserSession fbUserSessionA03 = C1BN.A03();
                    C1R1 c1r1 = (C1R1) this.A00;
                    C24750yX.A0G(fbUserSessionA03, 0);
                    C1R1.A00(c1r1, C0RG.A0Y);
                    return;
                }
                return;
            case 1:
                if (!C24750yX.areEqual(bool, AnonymousClass001.A0K()) || BackgroundStartupDetector.backgroundedCount <= 0) {
                    return;
                }
                C1Oq c1Oq = (C1Oq) this.A00;
                OnAppBackgrounded onAppBackgrounded = new OnAppBackgrounded();
                C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                if (c30651Ow != null) {
                    c1Oq.A09(c30651Ow, onAppBackgrounded.A01, onAppBackgrounded.A00);
                    return;
                }
                return;
            case 2:
                if (C24750yX.areEqual(bool, AnonymousClass001.A0K())) {
                    C33761ch c33761ch = (C33761ch) this.A00;
                    c33761ch.A00 = null;
                    C1SK c1sk = (C1SK) C273418w.A0D(c33761ch.A01);
                    ReentrantLock reentrantLock = c1sk.A02;
                    reentrantLock.lock();
                    try {
                        c1sk.A00 = null;
                        reentrantLock.unlock();
                        BackgroundStartupDetector.listeners.remove(this);
                        return;
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                return;
            case 3:
                return;
            default:
                C1BN.A09();
                boolean zAreEqual = C24750yX.areEqual(bool, AnonymousClass001.A0K());
                C1HL c1hl = (C1HL) this.A00;
                if (!zAreEqual) {
                    C1HL.A00(c1hl);
                    return;
                }
                synchronized (c1hl) {
                    if (c1hl.A00) {
                        RunnableC73973aL.A00.run();
                        c1hl.A00 = false;
                    }
                }
                return;
        }
    }
}
