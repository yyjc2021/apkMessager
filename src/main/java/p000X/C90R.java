package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.90R */
/* loaded from: classes5.dex */
public class C90R extends AbstractC54465R6y implements InterfaceC22331Ajs {
    @Deprecated
    public C90R() {
        this.A00 = new C174338Ca();
    }

    @Override // p000X.InterfaceC22331Ajs
    public boolean AgZ() {
        if (!(this instanceof C8CZ)) {
            return false;
        }
        C49082Ek c49082Ek = (C49082Ek) ((C8CZ) this).A00.get();
        return C49082Ek.A00(c49082Ek.A00.A00(36873883374256363L), null, c49082Ek).A03("useExposureBias", false);
    }

    @Override // p000X.InterfaceC22331Ajs
    public float Aga() {
        if (!(this instanceof C8CZ)) {
            return 1.0f;
        }
        C49082Ek c49082Ek = (C49082Ek) ((C8CZ) this).A00.get();
        return (float) C49082Ek.A00(c49082Ek.A00.A00(36873883374256363L), null, c49082Ek).A01("exposureBias", 1.0d);
    }

    public int Agb(int i) {
        switch (i) {
            case 1004:
            case 1013:
                return 10;
            case 1005:
            case 1010:
            case 1011:
            default:
                return 0;
            case 1006:
            case 1008:
                return 2000;
            case 1007:
                return ProcessErrorMonitorANRDetector.START_DELAY_MS;
            case 1009:
                return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            case 1012:
                return HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            case 1014:
                return 12;
        }
    }

    @Override // p000X.InterfaceC22331Ajs
    public String Agc() {
        if (!(this instanceof C8CZ)) {
            return AbstractC76793hO.A00(139);
        }
        C49082Ek c49082Ek = (C49082Ek) ((C8CZ) this).A00.get();
        C49182Eu c49182EuA00 = C49202Ew.A00(C49082Ek.A00(c49082Ek.A00.A00(36873883374190826L), null, c49082Ek), "encodingProfile");
        return c49182EuA00 != null ? c49182EuA00.toString() : "high";
    }

    public long AoS(int i) {
        switch (i) {
            case 4:
                return 10000L;
            case 5:
                return 200L;
            case 6:
            case 7:
            case 30:
                return -1L;
            case 29:
                return 2L;
            default:
                return 0L;
        }
    }

    @Override // p000X.InterfaceC22331Ajs
    public String AoU(int i) {
        if (!(this instanceof C8CZ)) {
            return "";
        }
        AbstractC93764aE.A0i();
        return i == 1 ? ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36879471126512594L) : "";
    }

    @Override // p000X.InterfaceC55689Rmq
    public Q6E Aut() {
        return InterfaceC22331Ajs.A00;
    }

    public boolean BXU(int i) {
        return i == 91 || i == 92;
    }

    @Override // p000X.InterfaceC22331Ajs
    public boolean BXW(int i) {
        if (!(this instanceof C8CZ)) {
            return false;
        }
        AbstractC93764aE.A0i();
        if (i != 65) {
            return false;
        }
        return C18N.A1V(C1DO.A0A, C1CO.A08(), 2342165285643045676L);
    }
}
