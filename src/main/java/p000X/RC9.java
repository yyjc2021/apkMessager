package p000X;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class RC9 implements InterfaceC55827RqN {
    public C53928Qj7 A00;
    public C53769Qah A01;
    public Integer A02;
    public AtomicReference A03;

    @Override // p000X.InterfaceC55827RqN
    public void Bwl(String str, int i, Map map) {
        C54066QnY c54066QnY = (C54066QnY) this.A03.get();
        if (c54066QnY != null) {
            int iIntValue = this.A02.intValue();
            if (iIntValue == 0) {
                C52402Pmi c52402Pmi = new C52402Pmi();
                c52402Pmi.A00 = str;
                C54066QnY.A05(c52402Pmi, c54066QnY);
            } else if (iIntValue == 2) {
                C52402Pmi c52402Pmi2 = new C52402Pmi();
                c52402Pmi2.A00 = str;
                C54066QnY.A04(c52402Pmi2, c54066QnY);
            } else if (iIntValue == 1) {
                QKM qkm = c54066QnY.A0A.A03;
                long jNow = qkm.A03.now() - qkm.A01;
                Q8G.A00(qkm.A03, null, C18M.A00(1543), qkm.A04, jNow);
                C53769Qah c53769Qah = this.A01;
                if (c53769Qah == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53928Qj7 c53928Qj7 = this.A00;
                if (c53928Qj7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C54066QnY.A03(c53928Qj7, c53769Qah, c54066QnY);
            }
            this.A03.set(null);
        }
    }

    @Override // p000X.InterfaceC55827RqN
    public void C4m(Exception exc, Map map, int i, boolean z) {
        C24750yX.A0G(map, 3);
        Object obj = this.A03.get();
        C54066QnY c54066QnY = (C54066QnY) obj;
        if (c54066QnY != null) {
            int iIntValue = this.A02.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 2) {
                    synchronized (obj) {
                        QKM qkm = c54066QnY.A0A.A03;
                        Q8G.A00(qkm.A03, exc, "media_post_failure", qkm.A04, qkm.A03.now() - qkm.A00);
                        C54066QnY.A07(c54066QnY, exc, map, i);
                    }
                    this.A03.set(null);
                }
                if (iIntValue == 1) {
                    QKM qkm2 = c54066QnY.A0A.A03;
                    Q8G.A00(qkm2.A03, exc, "media_upload_chunk_receive_request_failure", qkm2.A04, qkm2.A03.now() - qkm2.A01);
                    C53769Qah c53769Qah = this.A01;
                    if (c53769Qah == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C54066QnY.A06(c53769Qah, c54066QnY, exc, map, i);
                }
                this.A03.set(null);
            }
            synchronized (obj) {
                QKM qkm3 = c54066QnY.A0A.A03;
                Q8G.A00(qkm3.A03, exc, "media_upload_init_failure", qkm3.A04, qkm3.A03.now() - qkm3.A02);
                C54066QnY.A07(c54066QnY, exc, map, i);
            }
            this.A03.set(null);
        }
    }
}
