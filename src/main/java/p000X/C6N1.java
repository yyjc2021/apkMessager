package p000X;

import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.6N1 */
/* loaded from: classes4.dex */
public final class C6N1 {
    public final int A00;
    public final C132726Lz A01;
    public final CopyOnWriteArrayList A02;
    public final long A03;

    public C6N1(C132726Lz c132726Lz, CopyOnWriteArrayList copyOnWriteArrayList, int i, long j) {
        this.A02 = copyOnWriteArrayList;
        this.A00 = i;
        this.A01 = c132726Lz;
        this.A03 = j;
    }

    public static long A00(C6N1 c6n1, long j) {
        long jA0C = Util.A0C(j);
        if (jA0C != -9223372036854775807L) {
            return c6n1.A03 + jA0C;
        }
        return -9223372036854775807L;
    }

    public void A01(C132756Mc c132756Mc, C6O1 c6o1, IOException iOException, Object obj, int i, int i2, int i3, long j, long j2, boolean z) {
        A0A(c6o1, new C6O3(c132756Mc, obj, i, i2, i3, A00(this, j), A00(this, j2)), iOException, z);
    }

    public void A02(C132756Mc c132756Mc, final C6O1 c6o1, Object obj, int i, int i2, int i3, final int i4, long j, long j2) {
        final C6O3 c6o3 = new C6O3(c132756Mc, obj, i, i2, i3, A00(this, j), A00(this, j2));
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.6O4
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    InterfaceC164757mi interfaceC164757mi2 = interfaceC164757mi;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    int i5 = i4;
                    interfaceC164757mi2.CCf(c6o12, c6o32, c6n1.A01, c6n1.A00, i5);
                }
            });
        }
    }

    public void A03(C132756Mc c132756Mc, C6O1 c6o1, Object obj, int i, int i2, int i3, long j, long j2) {
        A07(c6o1, new C6O3(c132756Mc, obj, i, i2, i3, A00(this, j), A00(this, j2)));
    }

    public void A04(C132756Mc c132756Mc, C6O1 c6o1, Object obj, int i, int i2, int i3, long j, long j2) {
        A08(c6o1, new C6O3(c132756Mc, obj, i, i2, i3, A00(this, j), A00(this, j2)));
    }

    public void A05(C132756Mc c132756Mc, Object obj, int i, int i2, long j) {
        A0B(new C6O3(c132756Mc, obj, 1, i, i2, A00(this, j), -9223372036854775807L));
    }

    public void A06(final InterfaceC56100Rvq interfaceC56100Rvq) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.RPb
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda7";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC56100Rvq.accept(interfaceC164757mi);
                }
            });
        }
    }

    public void A07(final C6O1 c6o1, final C6O3 c6o3) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.6Ps
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    interfaceC164757mi.CC1(c6o1, c6o3, c6n1.A01, c6n1.A00);
                }
            });
        }
    }

    public void A08(final C6O1 c6o1, final C6O3 c6o3) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.6kk
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    interfaceC164757mi.CC7(c6o1, c6o3, c6n1.A01, c6n1.A00);
                }
            });
        }
    }

    public void A09(final C6O1 c6o1, final C6O3 c6o3) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.RUW
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    interfaceC164757mi.CCe(c6o1, c6o3, c6n1.A01, c6n1.A00);
                }
            });
        }
    }

    public void A0A(final C6O1 c6o1, final C6O3 c6o3, final IOException iOException, final boolean z) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.RVW
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    InterfaceC164757mi interfaceC164757mi2 = interfaceC164757mi;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    IOException iOException2 = iOException;
                    boolean z2 = z;
                    interfaceC164757mi2.CCD(c6o12, c6o32, c6n1.A01, iOException2, c6n1.A00, z2);
                }
            });
        }
    }

    public void A0B(final C6O3 c6o3) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.6P6
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    interfaceC164757mi.C1q(c6o3, c6n1.A01, c6n1.A00);
                }
            });
        }
    }

    public void A0C(final C6O3 c6o3) {
        final C132726Lz c132726Lz = this.A01;
        AbstractC116205dI.A01(c132726Lz);
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            final InterfaceC164757mi interfaceC164757mi = c6n7.A01;
            Util.A0O(c6n7.A00, new Runnable() { // from class: X.RUX
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda6";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N1 c6n1 = this;
                    interfaceC164757mi.Ccm(c6o3, c132726Lz, c6n1.A00);
                }
            });
        }
    }

    public C6N1() {
        this(null, new CopyOnWriteArrayList(), 0, 0L);
    }
}
