package p000X;

import android.os.Bundle;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.payments.p2p.model.PaymentTransaction;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Lxk */
/* loaded from: classes9.dex */
public final class C46354Lxk extends AbstractC35721Gzp {
    public NG1 A00;
    public MYI A01;
    public MYD A02;
    public N2R A03;
    public N1Z A04;
    public C48401N2t A05;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) {
        C58462jc c58462jcA0K;
        N2R n2r;
        PaymentTransaction paymentTransactionA00;
        C59231TkZ c59231TkZ = (C59231TkZ) C56615SLq.A00((C56615SLq) c34199GCc.A02, 11);
        C45918LmQ c45918LmQA00 = this.A01.A00(c59231TkZ.requestFbId.longValue());
        MJ7 mj7ValueOf = MJ7.valueOf(c59231TkZ.newStatus.name());
        Object obj = HTY.A01;
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerPaymentRequest", C64Z.class, -928754971);
        c64z.setString("id", c45918LmQA00.A0m());
        c64z.A00(mj7ValueOf, "request_status");
        c64z.setTree("amount", (Tree) C45909LmF.A01(c45918LmQA00.AYn()));
        c64z.A08("creation_time", c45918LmQA00.getTimeValue(1932333101));
        c64z.setString("group_thread_fbid", c45918LmQA00.A0t(-1088468436));
        c64z.setString("memo_text", c45918LmQA00.A0t(1708924178));
        c64z.setTree("request_theme", (Tree) C45908LmE.A00(c45918LmQA00.BAQ()));
        c64z.setTree("requestee", (Tree) C58462jc.A05(C18N.A0K(c45918LmQA00, 693933935, 684260477)));
        c64z.setTree("requester", (Tree) C58462jc.A05(C18N.A0K(c45918LmQA00, 693933948, 684260477)));
        Long l = c59231TkZ.transferFbId;
        if (l != null && (paymentTransactionA00 = this.A02.A00(l.longValue())) != null) {
            c64z.setTree("generic_money_transfer", (Tree) paymentTransactionA00.A02());
        }
        Long l2 = c59231TkZ.timestampMs;
        if (l2 != null) {
            c64z.A08("updated_time", TimeUnit.MILLISECONDS.toSeconds(l2.longValue()));
        }
        C45918LmQ c45918LmQ = (C45918LmQ) c64z.getResult(C45918LmQ.class, -928754971);
        C48401N2t c48401N2t = this.A05;
        if (!c48401N2t.A01(c45918LmQ)) {
            InterfaceC12750aj interfaceC12750aj = c48401N2t.A01;
            if (interfaceC12750aj.get() != null && (c58462jcA0K = C18N.A0K(c45918LmQ, 693933948, 684260477)) != null && AbstractC44811L6q.A0k(interfaceC12750aj).equals(c58462jcA0K.A0m())) {
                n2r = this.A03;
            }
            Bundle bundleA0G = C18N.A0G();
            NQ3.A07(bundleA0G, c45918LmQ, "payment_request");
            return bundleA0G;
        }
        n2r = this.A03;
        if (n2r.A02.A05(AbstractC33639Fsy.A01)) {
            N2R.A00(n2r, c45918LmQ);
        }
        n2r.A01(c45918LmQ);
        Bundle bundleA0G2 = C18N.A0G();
        NQ3.A07(bundleA0G2, c45918LmQ, "payment_request");
        return bundleA0G2;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) NQ3.A02(bundle, "payment_request");
        if (interfaceC50614ObU != null) {
            this.A00.A01(interfaceC50614ObU);
            this.A04.A01(AbstractC36435HSq.A1J(interfaceC50614ObU));
        }
    }
}
