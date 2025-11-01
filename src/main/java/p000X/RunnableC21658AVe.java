package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;

/* renamed from: X.AVe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21658AVe implements Runnable {
    public static final String __redex_internal_original_name = "FrameDataCapturer$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ EnumC174368Cd A05;
    public final /* synthetic */ C08060Dl A06;
    public final /* synthetic */ C200469eU A07;
    public final /* synthetic */ byte[] A08;

    public RunnableC21658AVe(EnumC174368Cd enumC174368Cd, C08060Dl c08060Dl, C200469eU c200469eU, byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        this.A07 = c200469eU;
        this.A02 = i;
        this.A08 = bArr;
        this.A04 = i2;
        this.A01 = i3;
        this.A05 = enumC174368Cd;
        this.A03 = i4;
        this.A00 = i5;
        this.A06 = c08060Dl;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2D2 c2d2 = null;
        try {
            C200469eU c200469eU = this.A07;
            C206729rF c206729rF = (C206729rF) c200469eU.A01.get();
            int i = this.A02;
            byte[] bArr = this.A08;
            int i2 = this.A04;
            int i3 = this.A01;
            EnumC174368Cd enumC174368Cd = this.A05;
            int i4 = this.A03;
            int i5 = this.A00 * 90;
            int i6 = i4 + i5;
            if (enumC174368Cd != EnumC174368Cd.FRONT) {
                i6 = (i4 - i5) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            }
            int i7 = i6 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            Long.parseLong((String) AbstractC272018e.A09(c200469eU.A02, 66270));
            C2D2 c2d2A01 = null;
            if (i == 17) {
                try {
                    C0M4 c0m4 = c206729rF.A01;
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(5505214, "frame_convert_start");
                    c2d2A01 = ((QYR) c206729rF.A00.get()).A01(bArr, i2, i3, i7);
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(5505214, "frame_convert_end");
                    C06D.A04(c2d2A01.A0A());
                    C2D2 c2d2A07 = c2d2A01.A07();
                    C21487AOp c21487AOp = new C21487AOp();
                    c21487AOp.A00 = c2d2A07;
                    C2D2 c2d2A03 = C2D2.A03(c21487AOp);
                    c2d2A01.close();
                    c2d2 = c2d2A03;
                } catch (Throwable th) {
                    C2D2.A04(c2d2A01);
                    throw th;
                }
            }
            Iterator<E> it = this.A06.iterator();
            while (it.hasNext()) {
                SettableFuture settableFuture = (SettableFuture) it.next();
                if (c2d2 != null) {
                    settableFuture.set(c2d2.A07());
                } else {
                    settableFuture.setException(new Throwable(AbstractC10760Rg.A0Z("Unsuported snapshot pixel format : ", String.valueOf(i))));
                }
            }
            C2D2.A04(c2d2);
            ((QuickPerformanceLogger) c200469eU.A00.get()).markerEnd(5505214, c2d2 == null ? (short) 3 : (short) 2);
        } catch (Throwable th2) {
            C2D2.A04(null);
            ((QuickPerformanceLogger) this.A07.A00.get()).markerEnd(5505214, 0 == 0 ? (short) 3 : (short) 2);
            throw th2;
        }
    }
}
