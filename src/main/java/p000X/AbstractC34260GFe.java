package p000X;

/* renamed from: X.GFe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34260GFe {
    public static final void A00(InterfaceC36393HQs interfaceC36393HQs, String str) {
        HQE hqe;
        C24750yX.A0G(interfaceC36393HQs, 1);
        if (interfaceC36393HQs instanceof InterfaceC36275HMb) {
            ((InterfaceC36275HMb) interfaceC36393HQs).D4X(str);
            return;
        }
        if (interfaceC36393HQs instanceof C35319Gq1) {
            A00(((C35319Gq1) interfaceC36393HQs).A00, str);
        } else {
            if (!(interfaceC36393HQs instanceof C35314Gpw) || (hqe = ((C35314Gpw) interfaceC36393HQs).A01) == null) {
                return;
            }
            A01(hqe, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(HQE hqe, String str) {
        HQE hqe2;
        if (hqe instanceof InterfaceC36275HMb) {
            ((InterfaceC36275HMb) hqe).D4X(str);
            return;
        }
        if (hqe instanceof C35319Gq1) {
            A00(((C35319Gq1) hqe).A00, str);
        } else {
            if (!(hqe instanceof C35314Gpw) || (hqe2 = ((C35314Gpw) hqe).A01) == null) {
                return;
            }
            A01(hqe2, str);
        }
    }
}
