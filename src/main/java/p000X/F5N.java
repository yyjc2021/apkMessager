package p000X;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class F5N extends AbstractC35722Gzq {
    public C32849FdJ A00;

    /* JADX WARN: Code restructure failed: missing block: B:42:0x001f, code lost:
    
        r4.A0p();
        r2 = new p000X.H0Z();
        r2.deltas = r1;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0059, code lost:
    
        if (r1 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0067, code lost:
    
        throw p000X.FEj.A01(r2, "Required field 'deltas' was not present! Struct: ");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H0Z A00(C32394FEw c32394FEw) {
        try {
            AbstractC30253EFc abstractC30253EFcA00 = AbstractC33482FqL.A00(new C58952lF(), ((C35801H2r) C32394FEw.A00(c32394FEw, 42)).payload);
            abstractC30253EFcA00.A0o();
            ArrayList arrayListA1F = null;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA00.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    break;
                }
                if (c58942lEA0h.A03 == 1 && b == 15) {
                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFcA00);
                    arrayListA1F = ECK.A1F(iA07);
                    if (iA07 < 0) {
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    for (int i = 0; i < iA07; i++) {
                        C32393FEv c32393FEv = new C32393FEv();
                        c32393FEv.A08(abstractC30253EFcA00);
                        arrayListA1F.add(c32393FEv);
                    }
                } else {
                    TIF.A00(abstractC30253EFcA00, b);
                }
            }
        } catch (C79233mE e) {
            C18960nH.A0I("DeltaClientPayloadHandler", "getPayload", e);
            throw new RuntimeException("Failed to deserialize delta client payload.", e);
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        H0Z h0zA00 = A00((C32394FEw) c34199GCc.A02);
        for (int i = 0; i < h0zA00.deltas.size(); i++) {
            C32393FEv c32393FEv = (C32393FEv) h0zA00.deltas.get(i);
            this.A00.A00(c32393FEv).BQA(bundle.getBundle(AbstractC10760Rg.A0V("client_only_delta_", i)), new C34199GCc(c34199GCc.A01, c32393FEv, c34199GCc.A00));
        }
    }
}
