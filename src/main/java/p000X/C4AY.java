package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4AY, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4AY {
    public C2A3 A00;
    public final InterfaceC90694Lb A01;
    public final C4KU A02;
    public final boolean A03;
    public final boolean A04;

    public C4AY(C4KU c4ku, final boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(c4ku, 1);
        this.A02 = c4ku;
        this.A03 = z2;
        this.A04 = z3;
        this.A01 = new InterfaceC90694Lb() { // from class: X.2Dz
            @Override // p000X.InterfaceC90694Lb
            public AnonymousClass667 AWY(Rect rect, C110695Gz c110695Gz) {
                return new AnonymousClass667(rect, c110695Gz, new C54L(), z);
            }
        };
    }

    private final C2D2 A01(Bitmap.Config config, InterfaceC164937n0 interfaceC164937n0, int i) {
        C2D2 c2d2A04 = this.A02.A04(config, interfaceC164937n0.getWidth(), interfaceC164937n0.getHeight());
        ((Bitmap) c2d2A04.A09()).eraseColor(0);
        ((Bitmap) c2d2A04.A09()).setHasAlpha(true);
        new C66B(this.A01.AWY(null, new C110695Gz(interfaceC164937n0)), new InterfaceC162217iN() { // from class: X.66A
            @Override // p000X.InterfaceC162217iN
            public C2D2 Ad8(int i2) {
                return null;
            }
        }, this.A03).A03(i, (Bitmap) c2d2A04.A09());
        return c2d2A04;
    }

    public final C4FN A02(Bitmap.Config config, InterfaceC164937n0 interfaceC164937n0, C2C8 c2c8, String str) throws Throwable {
        final ArrayList arrayListA0u;
        ArrayList arrayListA0u2;
        C2D2 c2d2A01 = null;
        try {
            int frameCount = c2c8.A0B ? interfaceC164937n0.getFrameCount() - 1 : 0;
            if (c2c8.A09) {
                return AbstractC54852cS.A01(A01(config, interfaceC164937n0, frameCount), C54572by.A03, 0, 0);
            }
            if (c2c8.A07) {
                AnonymousClass667 anonymousClass667AWY = this.A01.AWY(null, new C110695Gz(interfaceC164937n0));
                InterfaceC164937n0 interfaceC164937n02 = anonymousClass667AWY.A06;
                arrayListA0u = AnonymousClass001.A0u(interfaceC164937n02.getFrameCount());
                C66B c66b = new C66B(anonymousClass667AWY, new InterfaceC162217iN() { // from class: X.4WV
                    @Override // p000X.InterfaceC162217iN
                    public C2D2 Ad8(int i) {
                        return C2D2.A02((C2D2) arrayListA0u.get(i));
                    }
                }, this.A03);
                int frameCount2 = interfaceC164937n02.getFrameCount();
                for (int i = 0; i < frameCount2; i++) {
                    C2D2 c2d2A04 = this.A02.A04(config, interfaceC164937n02.getWidth(), interfaceC164937n02.getHeight());
                    ((Bitmap) c2d2A04.A09()).eraseColor(0);
                    ((Bitmap) c2d2A04.A09()).setHasAlpha(true);
                    c66b.A03(i, (Bitmap) c2d2A04.A09());
                    arrayListA0u.add(c2d2A04);
                }
                try {
                    c2d2A01 = C2D2.A02((C2D2) arrayListA0u.get(frameCount));
                } catch (Throwable th) {
                    th = th;
                    C2D2.A04(c2d2A01);
                    C2D2.A05(arrayListA0u);
                    throw th;
                }
            } else {
                arrayListA0u = null;
            }
            if (c2c8.A08 && c2d2A01 == null) {
                c2d2A01 = A01(config, interfaceC164937n0, frameCount);
            }
            String strA0V = str == null ? AbstractC10760Rg.A0V("unknown_", System.identityHashCode(interfaceC164937n0)) : str;
            long jNanoTime = System.nanoTime();
            C2A3 c2a3 = this.A00;
            if (c2a3 != null) {
                C24750yX.A0G(strA0V, 0);
                if (((Boolean) c2a3.A00.get()).booleanValue()) {
                    int iHashCode = strA0V.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger = c2a3.A01;
                    if (quickPerformanceLogger != null) {
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        quickPerformanceLogger.markerStart(117389613, iHashCode, jNanoTime, timeUnit);
                        quickPerformanceLogger.markerAnnotate(117389613, iHashCode, "image_id", strA0V);
                        quickPerformanceLogger.markerPoint(117389613, iHashCode, "CloseableAnimatedImageCreation_start", jNanoTime, timeUnit);
                    }
                }
            }
            C2D2 c2d2A02 = C2D2.A02(c2d2A01);
            if (arrayListA0u == null) {
                arrayListA0u2 = null;
            } else {
                arrayListA0u2 = AnonymousClass001.A0u(arrayListA0u.size());
                Iterator it = arrayListA0u.iterator();
                while (it.hasNext()) {
                    arrayListA0u2.add(C2D2.A02((C2D2) it.next()));
                }
            }
            try {
                C110695Gz c110695Gz = new C110695Gz(c2d2A02, c2c8.A05, interfaceC164937n0, str, arrayListA0u2);
                C2D2.A04(c2d2A02);
                if (arrayListA0u2 != null) {
                    C2D2.A05(arrayListA0u2);
                }
                C5H0 c5h0 = new C5H0(c110695Gz, this.A04);
                long jNanoTime2 = System.nanoTime();
                C2A3 c2a32 = this.A00;
                if (c2a32 != null) {
                    C24750yX.A0G(strA0V, 0);
                    if (((Boolean) c2a32.A00.get()).booleanValue()) {
                        int iHashCode2 = strA0V.hashCode();
                        QuickPerformanceLogger quickPerformanceLogger2 = c2a32.A01;
                        if (quickPerformanceLogger2 != null && quickPerformanceLogger2.isMarkerOn(117389613, iHashCode2, true)) {
                            quickPerformanceLogger2.markerPoint(117389613, iHashCode2, "CloseableAnimatedImageCreation_end", jNanoTime2, TimeUnit.NANOSECONDS);
                            quickPerformanceLogger2.markerAnnotate(117389613, iHashCode2, "closeable_creation_success", true);
                        }
                    }
                }
                C2D2.A04(c2d2A01);
                if (arrayListA0u != null) {
                    C2D2.A05(arrayListA0u);
                }
                return c5h0;
            } catch (Throwable th2) {
                C2D2.A04(c2d2A02);
                C2D2.A05(arrayListA0u2);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            arrayListA0u = null;
        }
    }
}
