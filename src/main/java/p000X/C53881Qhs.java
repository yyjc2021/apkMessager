package p000X;

/* renamed from: X.Qhs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53881Qhs {
    public static final C53881Qhs A00 = new C53881Qhs();

    public static void A00(C62112rg c62112rg, P13 p13) {
        C34415GQg c34415GQg = p13.A01;
        c62112rg.A7f(AbstractC93724aA.A00(193), p13.A02.A00());
        c62112rg.A7f(ECE.A00(94), c34415GQg.A04);
        c62112rg.A7f(ECE.A00(93), c34415GQg.A03);
        c62112rg.A7f(ECE.A00(217), c34415GQg.A00);
        c62112rg.A7f(ECE.A00(218), c34415GQg.A01);
        c62112rg.A7f(AbstractC44809L6o.A00(574), c34415GQg.A02);
    }

    public final void A01(InterfaceC12540aG interfaceC12540aG, P13 p13) {
        Pin pin;
        Pir pir;
        Piq piq;
        C24750yX.A0G(interfaceC12540aG, 0);
        if (p13.A04 == C0RG.A15) {
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(2018));
            if (c62112rgA0A.isSampled()) {
                switch (p13.A03.intValue()) {
                    case 0:
                    case 7:
                        piq = Piq.BOTTOMSHEET_INSTALL;
                        break;
                    case 1:
                    case 6:
                        piq = Piq.BOTTOMSHEET_INSTALL_FLOW_STARTED;
                        break;
                    case 2:
                        piq = Piq.BOTTOMSHEET_CANCEL_DIALOG;
                        break;
                    case 3:
                        piq = Piq.BOTTOMSHEET_ERROR_DIALOG;
                        break;
                    case 4:
                        piq = Piq.BOTTOMSHEET_PRODUCT_DETAILS;
                        break;
                    case 5:
                        return;
                    default:
                        throw C18N.A16();
                }
                A00(c62112rgA0A, p13);
                c62112rgA0A.A5q(piq, "action_source");
                c62112rgA0A.Beo();
                return;
            }
            return;
        }
        if (p13.A05 == C0RG.A00) {
            C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aG, C18M.A00(2019));
            if (c62112rgA0A2.isSampled()) {
                switch (p13.A04.intValue()) {
                    case 0:
                        pin = Pin.TAP_INSTALL;
                        break;
                    case 1:
                        pin = Pin.TAP_CANCEL;
                        break;
                    case 2:
                        pin = Pin.TAP_VIEW_MORE;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        return;
                    case 4:
                        pin = Pin.TAP_GO_BACK;
                        break;
                    default:
                        throw C18N.A16();
                }
                switch (p13.A03.intValue()) {
                    case 0:
                        pir = Pir.BOTTOMSHEET_INSTALL;
                        break;
                    case 1:
                    case 6:
                        pir = Pir.BOTTOMSHEET_INSTALL_FLOW_STARTED;
                        break;
                    case 2:
                        pir = Pir.BOTTOMSHEET_CANCEL_DIALOG;
                        break;
                    case 3:
                        pir = Pir.BOTTOMSHEET_ERROR_DIALOG;
                        break;
                    case 4:
                        pir = Pir.BOTTOMSHEET_PRODUCT_DETAILS;
                        break;
                    case 5:
                    case 7:
                        return;
                    default:
                        throw C18N.A16();
                }
                A00(c62112rgA0A2, p13);
                c62112rgA0A2.A5q(pin, "action");
                c62112rgA0A2.A5q(pir, "action_source");
                c62112rgA0A2.Beo();
            }
        }
    }
}
