package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6gs */
/* loaded from: classes4.dex */
public final class C139996gs {
    public final C0M4 A04 = new C271818c(66252);
    public final C0M4 A03 = new C271818c(115505);
    public final C0M4 A02 = new C271818c(49375);
    public final C0M4 A01 = new C271818c(65725);
    public final C0M4 A05 = new C271818c(49376);
    public final AnonymousClass033 A00 = new AnonymousClass033();
    public final AnonymousClass033 A06 = new AnonymousClass033();

    public static int A00(C4N1 c4n1, String str) {
        Object objA02 = c4n1.A02("ttrc_marker_id");
        if (!(objA02 instanceof Integer)) {
            c4n1.A02("DYNAMIC_TTRC");
            return 196685;
        }
        int iA01 = AnonymousClass001.A01(objA02);
        if (iA01 == 22162351 && str.equalsIgnoreCase("cold")) {
            return 196685;
        }
        return iA01;
    }

    public synchronized InterfaceC140006gt A01(int i) {
        return (InterfaceC140006gt) this.A00.A06(i);
    }

    public synchronized InterfaceC140006gt A02(C4N1 c4n1) {
        return A01(A00(c4n1, "cold"));
    }

    public void A03(C4N1 c4n1, C152567Br c152567Br, String str) {
        InterfaceC140006gt interfaceC140006gtA02 = A02(c4n1);
        if (interfaceC140006gtA02 != null) {
            if (A00(c4n1, "cold") == 3080214) {
                this.A04.get();
                InterfaceC140006gt interfaceC140006gtA01 = C125205uu.A01(3080214);
                if (interfaceC140006gtA01 != null) {
                    interfaceC140006gtA01.markerPoint(c152567Br.A00());
                }
            }
            C84783ws c84783ws = c152567Br.A0C;
            String strA00 = c84783ws != null ? c84783ws.A08 : c152567Br.A00();
            if (strA00 != null) {
                interfaceC140006gtA02.A7Q(strA00, str, TimeUnit.SECONDS, c152567Br.A01);
            } else {
                Preconditions.checkNotNull(strA00);
                throw C0RU.createAndThrow();
            }
        }
    }
}
