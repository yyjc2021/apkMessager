package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.KcA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43280KcA extends Throwable implements InterfaceC44547KyT {
    public final InterfaceC44570Kyq mSourceMapNode;

    public C43280KcA(InterfaceC44570Kyq interfaceC44570Kyq, Throwable th) {
        super(th);
        this.mSourceMapNode = interfaceC44570Kyq;
    }

    @Override // p000X.InterfaceC44547KyT
    public List Aby() {
        InterfaceC44570Kyq interfaceC44570Kyq = this.mSourceMapNode;
        ArrayList arrayListA0q = null;
        while (interfaceC44570Kyq != null) {
            J95 j95Abx = interfaceC44570Kyq.Abx();
            if (j95Abx == null) {
                break;
            }
            arrayListA0q = C18O.A0q(arrayListA0q);
            arrayListA0q.add(j95Abx.A01);
            interfaceC44570Kyq = j95Abx.A00;
        }
        return arrayListA0q;
    }

    @Override // p000X.InterfaceC44547KyT
    public String An7() {
        Throwable cause = getCause();
        if (cause == null) {
            return null;
        }
        return cause.getMessage();
    }

    @Override // p000X.InterfaceC44547KyT
    public String AxA() {
        InterfaceC44570Kyq interfaceC44570Kyq = this.mSourceMapNode;
        if (interfaceC44570Kyq != null) {
            return interfaceC44570Kyq.AxA();
        }
        return null;
    }

    @Override // p000X.InterfaceC44547KyT
    public Throwable B1Y() {
        return getCause();
    }
}
