package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.state.gen.State;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4b0 */
/* loaded from: classes4.dex */
public final class C94214b0 implements C44G {
    public int A00;
    public int A01;
    public Future A02;
    public boolean A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C4BO A06;
    public final Context A07;
    public final C273418w A08;

    public C94214b0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A08 = C273518x.A00(16494);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A05 = C273518x.A00(16427);
        this.A07 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = new C4BO() { // from class: X.4b1
            @Override // p000X.C4BO
            public String BKa() {
                return "CallSessionPerfLogger";
            }

            @Override // p000X.C4BO
            public void CFc(AbstractC186988qx abstractC186988qx) {
                int i;
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s);
                InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                State state = (State) abstractC186988qx.A06(interfaceC881448s2);
                int i2 = state.callState;
                final C94214b0 c94214b0 = this.A00;
                if (i2 == c94214b0.A00 || i2 != 4) {
                    if (callModel != null) {
                        int i3 = callModel.inCallState;
                        int i4 = c94214b0.A01;
                        if (i3 != i4 && i4 == 0) {
                            if (C94214b0.A00(c94214b0).isMarkerOn(16266529)) {
                                C94214b0.A00(c94214b0).markerDrop(16266529);
                            }
                            C0M4 c0m4 = c94214b0.A04.A00;
                            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
                            InterfaceC881448s interfaceC881448s3 = CallModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s3);
                            Object objA05 = abstractC186988qxA01.A05(interfaceC881448s3);
                            if (objA05 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m4.get()).A01();
                            InterfaceC881448s interfaceC881448s4 = CryptoE2eeModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s4);
                            CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) abstractC186988qxA012.A05(interfaceC881448s4);
                            boolean z = false;
                            C94214b0.A00(c94214b0).markerStart(16266529, false);
                            MarkerEditor markerEditorWithMarker = C94214b0.A00(c94214b0).withMarker(16266529);
                            markerEditorWithMarker.annotate("is_video", ((CallModel) objA05).inviteRequestedVideo);
                            markerEditorWithMarker.annotate("is_background_start", !C19510oB.A09());
                            if (cryptoE2eeModel != null && cryptoE2eeModel.mode == 2) {
                                z = true;
                            }
                            markerEditorWithMarker.annotate("is_e2ee", z);
                            markerEditorWithMarker.markerEditingCompleted();
                            if (C94214b0.A00(c94214b0).isMarkerOn(16262483)) {
                                C94214b0.A00(c94214b0).markerDrop(16262483);
                            }
                            Future future = c94214b0.A02;
                            if (future != null) {
                                future.cancel(false);
                            }
                            C94214b0.A00(c94214b0).markerStart(16262483, false);
                            c94214b0.A02 = ((ScheduledExecutorService) c94214b0.A05.A00.get()).schedule(new Runnable() { // from class: X.8oH
                                public static final String __redex_internal_original_name = "CallSessionPerfLogger$scheduleEndSessionDurationTraceCollection$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C94214b0.A01(c94214b0);
                                }
                            }, 20L, TimeUnit.SECONDS);
                        }
                    }
                } else {
                    if (C94214b0.A00(c94214b0).isMarkerOn(16266529)) {
                        MarkerEditor markerEditorWithMarker2 = C94214b0.A00(c94214b0).withMarker(16266529);
                        markerEditorWithMarker2.annotate(AbstractC165597oP.A00(576), C8R2.A0L(callModel));
                        markerEditorWithMarker2.annotate("is_background_end", !C19510oB.A09());
                        markerEditorWithMarker2.markerEditingCompleted();
                        C94214b0.A00(c94214b0).markerEnd(16266529, (short) 2);
                    }
                    synchronized (c94214b0) {
                        Future future2 = c94214b0.A02;
                        if (future2 != null) {
                            future2.cancel(false);
                        }
                        C94214b0.A01(c94214b0);
                    }
                    i = callModel != null ? callModel.inCallState : 0;
                }
                c94214b0.A01 = i;
                c94214b0.A00 = state.callState;
            }
        };
    }

    public static final QuickPerformanceLogger A00(C94214b0 c94214b0) {
        return (QuickPerformanceLogger) c94214b0.A08.A00.get();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.4b0) */
    public static final synchronized void A01(C94214b0 c94214b0) {
        synchronized (c94214b0) {
            if (A00(c94214b0).isMarkerOn(16262483)) {
                A00(c94214b0).markerEnd(16262483, (short) 2);
            }
        }
    }

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
    }
}
