package p000X;

import android.os.Looper;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4ub */
/* loaded from: classes4.dex */
public final class C104284ub implements L00 {
    public String A00;
    public WeakReference A01;
    public final C0M4 A04 = new C271818c(16494);
    public final C0M4 A03 = new C271818c(16518);
    public final Object A05 = new Object();
    public final AtomicInteger A06 = new AtomicInteger();
    public final Map A02 = Collections.synchronizedMap(new HashMap());

    public static int A00(int i) {
        if (i == 7) {
            return 36708819;
        }
        switch (i) {
            case 3:
                return 36700161;
            case 4:
                return 36715702;
            case 5:
                return 306326468;
            case 6:
                return 306323962;
            default:
                switch (i) {
                    case 100:
                        return 12845059;
                    case 101:
                        return 20316162;
                    case 102:
                        return 20316161;
                    case 103:
                        return 12845076;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                        return 12845081;
                    case 105:
                        return 12845107;
                    case 106:
                        return 12845109;
                    case 107:
                        return 12845110;
                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                        return 12845111;
                    case 109:
                        return 12845113;
                    case 110:
                        return 159255702;
                    default:
                        throw AbstractC10760Rg.A03("No QPL event to match id = ", i);
                }
        }
    }

    private void A01() {
        synchronized (this.A05) {
            WeakReference weakReference = this.A01;
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get();
            }
        }
    }

    private void A02(int i, int i2, int i3) {
        AtomicInteger atomicInteger;
        C0M4 c0m4 = this.A04;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
        Map map = this.A02;
        synchronized (map) {
            Integer numValueOf = Integer.valueOf(i);
            atomicInteger = (AtomicInteger) map.get(numValueOf);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
                map.put(numValueOf, atomicInteger);
            }
        }
        quickPerformanceLogger.markerAnnotate(i2, i3, "tree_instance", atomicInteger.getAndIncrement());
        if (this.A00 != null) {
            C18N.A0V(c0m4).markerAnnotate(i2, i3, "logging_id", this.A00);
        }
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i2, i3, "is_on_ui_thread", Looper.getMainLooper().getThread() == Thread.currentThread());
        QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) c0m4.get();
        AtomicBoolean atomicBoolean = C7BH.A00;
        quickPerformanceLogger2.markerAnnotate(i2, i3, "is_bloks_initialized", false);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i2, i3, "has_bloks_rendered_before", C7BH.A00.get());
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i2, i3, "layout_count", this.A06.get());
    }

    public void A03(C49602Gl c49602Gl) {
        WeakReference weakReferenceA1C;
        synchronized (this.A05) {
            if (c49602Gl != null) {
                WeakReference weakReference = this.A01;
                if (weakReference != null && c49602Gl != weakReference.get()) {
                    this.A06.incrementAndGet();
                }
                weakReferenceA1C = AbstractC93734aB.A1C(c49602Gl);
            } else {
                weakReferenceA1C = null;
            }
            this.A01 = weakReferenceA1C;
        }
    }

    @Override // p000X.L00
    public void ABK(String str) {
        AbstractC40851qU.A01(str);
    }

    @Override // p000X.L00
    public void ART() {
        AbstractC40851qU.A00();
    }

    @Override // p000X.L00
    public void ASH(int i, int i2, String str, int i3) {
        ((QuickPerformanceLogger) this.A04.get()).markerAnnotate(A00(i), i2, str, i3);
    }

    @Override // p000X.L00
    public void ASI(int i, int i2, String str, String str2) {
        ((QuickPerformanceLogger) this.A04.get()).markerAnnotate(A00(i), i2, str, str2);
    }

    @Override // p000X.L00
    public void ASJ(int i, boolean z) {
        C18N.A0V(this.A04).markerAnnotate(12845081, i, "ui_thread", z);
    }

    @Override // p000X.L00
    public void ASL(int i, int i2) {
        int iA00 = A00(i);
        A01();
        C18N.A0V(this.A04).markerEnd(iA00, i2, (short) 3);
    }

    @Override // p000X.L00
    public void ASM(int i, int i2) {
        int iA00 = A00(i);
        A01();
        ((QuickPerformanceLogger) this.A04.get()).markerEnd(iA00, i2, (short) 2);
    }

    @Override // p000X.L00
    public void ASN(int i, int i2, String str) {
        C18N.A0V(this.A04).markerPoint(A00(i), i2, str);
    }

    @Override // p000X.L00
    public void ASO(int i, int i2) {
        int iA00 = A00(i);
        ((QuickPerformanceLogger) this.A04.get()).markerStart(iA00, i2);
        A02(i, iA00, i2);
        A01();
    }

    @Override // p000X.L00
    public boolean ASP(int i, int i2) {
        int iA00 = A00(i);
        C0M4 c0m4 = this.A04;
        C18N.A0V(c0m4).markerStart(iA00, i2, false);
        A02(i, iA00, i2);
        A01();
        return C18N.A0V(c0m4).isMarkerOn(iA00, i2);
    }

    @Override // p000X.L00
    public void Bfm(String str, Object... objArr) {
        if (!str.equals("nt_open_url_sensitive")) {
            if (!str.equals("nt_variables_missing")) {
                throw AbstractC10760Rg.A04("No Falco event to match name = ", str);
            }
            throw AbstractC10760Rg.A04("Incorrect parameter list for ", str);
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), "nt_open_url_sensitive");
        if (c62112rgA0A.isSampled()) {
            Object obj = objArr[0];
            c62112rgA0A.A7f("logging_id", obj instanceof String ? (String) obj : "");
            Object obj2 = objArr[1];
            c62112rgA0A.A7f("identifier", obj2 instanceof String ? (String) obj2 : "");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.L00
    public long currentMonotonicTimestamp() {
        return ((QuickPerformanceLogger) this.A04.get()).currentMonotonicTimestamp();
    }
}
