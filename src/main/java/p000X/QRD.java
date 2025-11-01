package p000X;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QRD {
    public ViewOnTouchListenerC54172Qxe A00;
    public InterfaceC56150Rwp A01;
    public P30 A02;
    public TGW A04;
    public C174978Eu A05;
    public InterfaceC56151Rwq A08;
    public InterfaceC55821RqH A09;
    public InterfaceC55984Rtl A06 = null;
    public InterfaceC55641Rm4 A03 = new C21133A9p(this);
    public InterfaceC55933Rsk A07 = new C54453R6m(this, 0);

    public QRD() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A00() {
        InterfaceC56150Rwp interfaceC56150Rwp = this.A01;
        InterfaceC56151Rwq interfaceC56151Rwq = this.A08;
        if (interfaceC56151Rwq == null || !interfaceC56151Rwq.BRk() || interfaceC56150Rwp == null) {
            return;
        }
        View viewB7A = interfaceC56151Rwq.B7A();
        C24750yX.A0C(viewB7A);
        interfaceC56150Rwp.DIp(viewB7A);
        ViewOnTouchListenerC54172Qxe viewOnTouchListenerC54172Qxe = this.A00;
        if (viewOnTouchListenerC54172Qxe == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        View viewB7A2 = interfaceC56151Rwq.B7A();
        C24750yX.A0C(viewB7A2);
        TGW tgw = viewOnTouchListenerC54172Qxe.A00;
        if (tgw == null) {
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(viewB7A2);
            TGW tgw2 = new TGW();
            tgw2.A00 = weakReferenceA1C;
            viewOnTouchListenerC54172Qxe.A00 = tgw2;
        } else {
            tgw.A02(AbstractC93734aB.A1C(viewB7A2));
        }
        TGW tgw3 = viewOnTouchListenerC54172Qxe.A00;
        C24750yX.A0F(tgw3);
        P30 p30 = this.A02;
        if (p30 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        p30.CjM(new AHK(tgw3));
        this.A04 = tgw3;
    }

    public final void A01(C53456QIc c53456QIc, C53627QTx c53627QTx, P30 p30) {
        this.A02 = p30;
        p30.A09 = c53456QIc;
        p30.A0A = c53627QTx;
        InterfaceC55984Rtl interfaceC55984Rtl = this.A06;
        if (interfaceC55984Rtl != null) {
            p30.A0U = ((C54448R6h) interfaceC55984Rtl.AyT()).A03.A00;
            p30.A0E = true;
            interfaceC55984Rtl.D1E(p30);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.RqH] */
    public final void A02(List list) {
        C174978Eu c174978Eu;
        C174978Eu c174978Eu2;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                c174978Eu2 = null;
                break;
            }
            InterfaceC22245AiP interfaceC22245AiP = (InterfaceC22245AiP) it.next();
            if (interfaceC22245AiP instanceof C174978Eu) {
                C174978Eu c174978Eu3 = (C174978Eu) interfaceC22245AiP;
                c174978Eu2 = interfaceC22245AiP instanceof InterfaceC55821RqH ? (InterfaceC55821RqH) interfaceC22245AiP : null;
                c174978Eu = c174978Eu3;
            }
        }
        this.A05 = c174978Eu;
        this.A09 = c174978Eu2;
        P30 p30 = this.A02;
        if (p30 == null) {
            throw AnonymousClass001.A0O();
        }
        p30.A07(list);
    }
}
