package p000X;

import android.os.Handler;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8E8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8E8 implements InterfaceC55935Rsm {
    public int A00;
    public InterfaceC22331Ajs A04;
    public final Handler A07;
    public final Handler A08;
    public final C8E3 A09;
    public final InterfaceC22229Ai7 A0A;
    public final C8E4 A0B;
    public final AtomicBoolean A0C;
    public final AtomicBoolean A0D;
    public long A02 = 0;
    public long A01 = 0;
    public long A03 = 0;
    public String A06 = "";
    public InterfaceC22010Ae8 A05 = null;

    public C8E8(C8E3 c8e3, InterfaceC22229Ai7 interfaceC22229Ai7, C8E4 c8e4) {
        this.A0B = c8e4;
        this.A0A = interfaceC22229Ai7;
        this.A09 = c8e3;
        C8E9 c8e9 = C8E9.A02;
        Handler handlerA00 = C8E9.A00(null, c8e9, "RecordingThread", -10);
        this.A08 = handlerA00;
        c8e4.A02 = handlerA00;
        this.A07 = C8E9.A00(new C8EB(handlerA00, interfaceC22229Ai7, this), c8e9, "RecordingControllerMessageThread", -10);
        this.A0D = new AtomicBoolean(false);
        this.A0C = new AtomicBoolean(false);
        this.A00 = 10;
    }

    public static String A00(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "Unknown message" : "MSG_RELEASE" : "MSG_STOP_RECORDING" : "MSG_PREPARE_AND_START_RECORDING" : "MSG_START_RECORDING" : "MSG_PREPARE";
    }

    public void A01(InterfaceC22248AiS interfaceC22248AiS) {
        this.A0B.A06.put(interfaceC22248AiS.BLP(), interfaceC22248AiS);
    }

    @Override // p000X.InterfaceC55935Rsm
    public Integer B93() {
        return this.A0B.A05;
    }

    @Override // p000X.InterfaceC55935Rsm
    public void Cyu(InterfaceC22010Ae8 interfaceC22010Ae8) {
        this.A05 = interfaceC22010Ae8;
    }

    @Override // p000X.InterfaceC55935Rsm
    public void DCc(C203519kw c203519kw, C52667PrK c52667PrK, InterfaceC22228Ai6 interfaceC22228Ai6, List list) {
        AtomicBoolean atomicBoolean = this.A0C;
        if (atomicBoolean.compareAndSet(false, true)) {
            this.A02 = 0L;
            this.A01 = SystemClock.elapsedRealtime();
            this.A03 = 0L;
            Object[] objArr = {list, c203519kw, c52667PrK, new C21271AFa(interfaceC22228Ai6, this, this.A0B.A04())};
            Handler handler = this.A07;
            handler.sendMessage(handler.obtainMessage(3, objArr));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Duplicated START request with mStartRequestedButNotFinished = ");
        sbA0k.append(atomicBoolean);
        sbA0k.append(" current msg = ");
        C9TU c9tu = new C9TU(20000, AnonymousClass001.A0e(this.A06, sbA0k));
        c9tu.A04("start_requested_ago_ms", Long.toString(SystemClock.elapsedRealtime() - this.A01));
        long j = this.A03;
        c9tu.A04("stop_requested_ago_ms", Long.toString(j > 0 ? SystemClock.elapsedRealtime() - j : -1L));
        long j2 = this.A02;
        c9tu.A04("started_ago_ms", Long.toString(j2 > 0 ? SystemClock.elapsedRealtime() - j2 : -1L));
        this.A01 = 0L;
        this.A03 = 0L;
        this.A0A.Bgo(c9tu, "recording_controller_error", "RecordingControllerImpl", "", "high", "startRecording", AbstractC165607oQ.A06(this));
        interfaceC22228Ai6.BtX(c9tu);
    }

    @Override // p000X.InterfaceC55935Rsm
    public void DDN(boolean z) {
        InterfaceC22331Ajs interfaceC22331Ajs;
        Handler handler = this.A07;
        if (!handler.hasMessages(5)) {
            handler.removeCallbacksAndMessages(null);
            this.A0D.set(true);
            InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0A;
            interfaceC22229Ai7.Bgm(null, "stop_recording_requested", "RecordingControllerImpl", "", null, null, AbstractC165607oQ.A06(this));
            if (this.A0B.A05 == C0RG.A0Y && !interfaceC22229Ai7.Any().B7f().equals("instagram_note") && (interfaceC22331Ajs = this.A04) != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A02;
                long jAoS = ((C90R) interfaceC22331Ajs).AoS(14);
                if (this.A02 > 0 && jElapsedRealtime > 0 && jElapsedRealtime < jAoS && interfaceC22331Ajs.BXU(115)) {
                    if (jAoS > 86400000) {
                        throw AnonymousClass001.A0T("VideoRecording_Min_Duration_Ms > 86400000");
                    }
                    try {
                        Thread.sleep(jAoS - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            this.A03 = SystemClock.elapsedRealtime();
            handler.sendMessage(handler.obtainMessage(4, C18N.A1Z()));
        }
        this.A02 = 0L;
    }

    @Override // p000X.InterfaceC55935Rsm
    public void release() {
        Object[] objArrA1Z = C18N.A1Z();
        Handler handler = this.A07;
        handler.sendMessage(handler.obtainMessage(5, objArrA1Z));
        this.A02 = 0L;
    }
}
