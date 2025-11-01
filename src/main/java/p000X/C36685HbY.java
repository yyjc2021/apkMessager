package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.HbY */
/* loaded from: classes8.dex */
public final class C36685HbY implements InterfaceC44543KyP {
    public final C44871L9k A00;
    public final HYF A01;
    public final Object A02;
    public final List A03;

    public C36685HbY(C44871L9k c44871L9k, HYF hyf, Object obj, List list) {
        this.A02 = obj;
        if (list != null && list.size() > 0) {
            this.A03 = list;
        }
        if (c44871L9k != null && c44871L9k.A00.size() > 0) {
            this.A00 = c44871L9k;
        }
        this.A01 = hyf;
    }

    @Override // p000X.InterfaceC44543KyP
    public /* bridge */ /* synthetic */ InterfaceC44543KyP ABV(List list) {
        return new C36685HbY(this.A00, this.A01, this.A02, list);
    }

    @Override // p000X.InterfaceC44543KyP
    public InterfaceC44543KyP AIa(InterfaceC44570Kyq interfaceC44570Kyq, List list) {
        HYF hyf;
        HYF hyf2 = this.A01;
        if (hyf2 == null) {
            if (list != null) {
                hyf = new HYF(interfaceC44570Kyq, list);
            }
            return this;
        }
        InterfaceC44570Kyq interfaceC44570KyqBi1 = hyf2.A00;
        if (interfaceC44570Kyq != null && interfaceC44570KyqBi1 != null) {
            interfaceC44570KyqBi1 = interfaceC44570KyqBi1.Bi1(interfaceC44570Kyq);
        }
        hyf = (list == hyf2.A01 && interfaceC44570KyqBi1 == interfaceC44570KyqBi1) ? hyf2 : new HYF(interfaceC44570KyqBi1, list);
        if (hyf != hyf2) {
            return new C36685HbY(this.A00, hyf, this.A02, this.A03);
        }
        return this;
    }

    @Override // p000X.InterfaceC44543KyP
    @NeverInline
    public InterfaceC44570Kyq BEt() {
        HYF hyf = this.A01;
        if (hyf == null) {
            return null;
        }
        return hyf.A00;
    }
}
