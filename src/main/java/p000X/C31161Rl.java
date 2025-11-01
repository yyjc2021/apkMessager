package p000X;

import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.1Rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C31161Rl extends AbstractC882549g {
    public final InterfaceC12750aj A00;
    public volatile boolean A01;

    public C31161Rl(InterfaceC12750aj interfaceC12750aj) {
        this.A01 = false;
        this.A00 = interfaceC12750aj;
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() throws IllegalArgumentException {
        InterfaceC12750aj interfaceC12750aj;
        int iMyTid = Process.myTid();
        int threadPriority = Process.getThreadPriority(iMyTid);
        long elapsedCpuTime = Process.getElapsedCpuTime();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        String str = XplatRemoteAsset.UNKNOWN;
        if (!this.A01 && (interfaceC12750aj = this.A00) != null) {
            try {
                str = ((PowerManager) interfaceC12750aj.get()).isPowerSaveMode() ? "true" : "false";
            } catch (Exception unused) {
                this.A01 = true;
            }
        }
        return new C1Ty(str, iMyTid, threadPriority, elapsedCpuTime, jCurrentThreadTimeMillis);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C1Ty c1Ty = (C1Ty) obj;
        C1Ty c1Ty2 = (C1Ty) obj2;
        if (c1Ty != null && c1Ty2 != null && quickEventImpl.A0C == null) {
            quickEventImpl.B04().A02("start_pri", c1Ty.A00);
            quickEventImpl.B04().A02("stop_pri", c1Ty2.A00);
            quickEventImpl.B04().A07("ps_cpu_ms", String.valueOf(c1Ty2.A02 - c1Ty.A02));
            if (c1Ty.A01 == c1Ty2.A01) {
                quickEventImpl.B04().A03("th_cpu_ms", c1Ty2.A03 - c1Ty.A03);
            }
            quickEventImpl.B04().A07("low_power_state", c1Ty.A04);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "cpu_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 9;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C1Ty.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }

    public C31161Rl() {
        this(null);
    }
}
