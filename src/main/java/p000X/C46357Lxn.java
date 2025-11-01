package p000X;

import android.os.Bundle;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestParams;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxn */
/* loaded from: classes9.dex */
public final class C46357Lxn extends AbstractC35721Gzp {
    public C35291fi A00;
    public C0NH A01;
    public C5RA A02;
    public NG1 A03;
    public N2R A04;
    public AA6 A05;
    public N1Z A06;
    public C45248Lae A07;
    public C48401N2t A08;

    /* JADX WARN: Removed duplicated region for block: B:51:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    @Override // p000X.AbstractC35721Gzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle A00(C34199GCc c34199GCc) {
        boolean z;
        InterfaceC50614ObU interfaceC50614ObU;
        N2R n2r;
        C58462jc c58462jcA0K;
        C59232Tka c59232Tka = (C59232Tka) C56615SLq.A00((C56615SLq) c34199GCc.A02, 10);
        if (!c59232Tka.hasMemoMultimedia.booleanValue()) {
            z = c59232Tka.themeId != null;
        }
        if (z) {
            try {
                C5RA c5ra = this.A02;
                C45248Lae c45248Lae = this.A07;
                String strValueOf = String.valueOf(c59232Tka.requestFbId);
                FetchPaymentRequestParams fetchPaymentRequestParams = new FetchPaymentRequestParams();
                Preconditions.checkNotNull(strValueOf);
                fetchPaymentRequestParams.A00 = strValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50614ObU = (InterfaceC50614ObU) c5ra.A00(c45248Lae, null, fetchPaymentRequestParams);
            } catch (Exception unused) {
                C0NH c0nh = this.A01;
                String simpleName = C46357Lxn.class.getSimpleName();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to fetch payment request with id ");
                c0nh.DBR(simpleName, AnonymousClass001.A0b(c59232Tka.requestFbId, sbA0k));
                interfaceC50614ObU = null;
            }
        } else {
            AA6 aa6 = this.A05;
            C58462jc c58462jcA01 = aa6.A01(String.valueOf(c59232Tka.requesteeFbId));
            C58462jc c58462jcA012 = aa6.A01(String.valueOf(c59232Tka.requesterFbId));
            MJ7 mj7ValueOf = MJ7.valueOf(c59232Tka.initialStatus.name());
            C64Z c64zA00 = C45909LmF.A00();
            c64zA00.setString("currency", c59232Tka.currency);
            c64zA00.A07("amount_with_offset", c59232Tka.amount.intValue());
            c64zA00.A07("offset", c59232Tka.amountOffset.intValue());
            Tree result = c64zA00.getResult(C45909LmF.class, 57213880);
            C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerPaymentRequest", C64Z.class, -928754971);
            c64z.setString("id", String.valueOf(c59232Tka.requestFbId));
            c64z.A00(mj7ValueOf, "request_status");
            c64z.setTree("amount", result);
            c64z.A08("creation_time", AbstractC93734aB.A07(c59232Tka.timestampMs.longValue()));
            c64z.setString("group_thread_fbid", String.valueOf(c59232Tka.groupThreadFbId));
            c64z.setString("memo_text", c59232Tka.memoText);
            c64z.setTree("requestee", (Tree) C58462jc.A05(c58462jcA01));
            c64z.setTree("requester", (Tree) C58462jc.A05(c58462jcA012));
            interfaceC50614ObU = (C45918LmQ) c64z.getResult(C45918LmQ.class, -928754971);
        }
        C48401N2t c48401N2t = this.A08;
        if (!c48401N2t.A01(interfaceC50614ObU)) {
            InterfaceC12750aj interfaceC12750aj = c48401N2t.A01;
            boolean zEquals = false;
            if (interfaceC12750aj.get() != null && (c58462jcA0K = C18N.A0K((HT4) interfaceC50614ObU, 693933948, 684260477)) != null) {
                zEquals = AbstractC44811L6q.A0k(interfaceC12750aj).equals(c58462jcA0K.A0m());
            }
            if (zEquals) {
                n2r = this.A04;
            }
            C35291fi c35291fi = this.A00;
            if (LNL.A00 == null) {
                synchronized (LNL.class) {
                    if (LNL.A00 == null) {
                        LNL.A00 = new LNL(c35291fi);
                    }
                }
            }
            LNL lnl = LNL.A00;
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_sync_delta", "p2p_request");
            c45075LNsA05.A0E("delta_name", "DeltaNewPaymentRequest");
            c45075LNsA05.A0A(c59232Tka.irisSeqId, "iris_seq_id");
            lnl.A03(c45075LNsA05);
            Bundle bundleA0G = C18N.A0G();
            NQ3.A07(bundleA0G, interfaceC50614ObU, "payment_request");
            return bundleA0G;
        }
        n2r = this.A04;
        if (n2r.A02.A05(AbstractC33639Fsy.A01)) {
            N2R.A00(n2r, interfaceC50614ObU);
        }
        n2r.A01(interfaceC50614ObU);
        C35291fi c35291fi2 = this.A00;
        if (LNL.A00 == null) {
        }
        LNL lnl2 = LNL.A00;
        C45075LNs c45075LNsA052 = C45075LNs.A05("p2p_sync_delta", "p2p_request");
        c45075LNsA052.A0E("delta_name", "DeltaNewPaymentRequest");
        c45075LNsA052.A0A(c59232Tka.irisSeqId, "iris_seq_id");
        lnl2.A03(c45075LNsA052);
        Bundle bundleA0G2 = C18N.A0G();
        NQ3.A07(bundleA0G2, interfaceC50614ObU, "payment_request");
        return bundleA0G2;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) NQ3.A02(bundle, "payment_request");
        this.A03.A01(interfaceC50614ObU);
        this.A06.A01(AbstractC36435HSq.A1J(interfaceC50614ObU));
    }
}
