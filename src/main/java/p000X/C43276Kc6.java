package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Kc6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43276Kc6 extends RuntimeException implements InterfaceC44547KyT {
    public final AbstractC43273Kc2 mException;
    public final InterfaceC44570Kyq mSourceMapNode;

    /* JADX WARN: Illegal instructions before constructor call */
    @NeverInline
    public C43276Kc6(InterfaceC44570Kyq interfaceC44570Kyq, C43276Kc6 c43276Kc6) {
        AbstractC43273Kc2 abstractC43273Kc2 = c43276Kc6.mException;
        super(abstractC43273Kc2);
        this.mSourceMapNode = interfaceC44570Kyq;
        this.mException = abstractC43273Kc2;
    }

    @Override // p000X.InterfaceC44547KyT
    public List Aby() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(((C39383Io4) this.mException).lispyStackTrace);
        InterfaceC44570Kyq interfaceC44570Kyq = this.mSourceMapNode;
        if (interfaceC44570Kyq != null) {
            ArrayList arrayListA0q = null;
            while (true) {
                J95 j95Abx = interfaceC44570Kyq.Abx();
                if (j95Abx == null) {
                    if (arrayListA0q != null) {
                        break;
                    }
                } else {
                    arrayListA0q = C18O.A0q(arrayListA0q);
                    arrayListA0q.add(j95Abx.A01);
                    interfaceC44570Kyq = j95Abx.A00;
                    if (interfaceC44570Kyq == null) {
                        break;
                    }
                }
            }
            Iterator it = arrayListA0q.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(it.next());
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC44547KyT
    public String An7() {
        return this.mException.getMessage();
    }

    @Override // p000X.InterfaceC44547KyT
    public String AxA() {
        InterfaceC44570Kyq interfaceC44570Kyq = this.mSourceMapNode;
        if (interfaceC44570Kyq == null) {
            return null;
        }
        return interfaceC44570Kyq.AxA();
    }

    @Override // p000X.InterfaceC44547KyT
    public Throwable B1Y() {
        return this.mException.getCause();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.mException.getCause();
    }

    @NeverInline
    public C43276Kc6(AbstractC43273Kc2 abstractC43273Kc2) {
        super(abstractC43273Kc2);
        this.mSourceMapNode = null;
        this.mException = abstractC43273Kc2;
    }
}
