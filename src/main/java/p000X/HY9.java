package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class HY9 implements InterfaceC44543KyP {
    public final int A00;
    public final HYF A01;
    public final C40137J2b A02;

    public HY9(C40137J2b c40137J2b, HYF hyf, int i) {
        this.A02 = c40137J2b;
        this.A00 = i;
        this.A01 = hyf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
    
        if (r3 == r4) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HY9 A00(InterfaceC44570Kyq interfaceC44570Kyq, List list) {
        HYF hyf;
        HYF hyf2 = this.A01;
        if (hyf2 == null) {
            if (list != null) {
                hyf = new HYF(null, list);
                return new HY9(this.A02, hyf, this.A00);
            }
            return this;
        }
        InterfaceC44570Kyq interfaceC44570KyqBi1 = hyf2.A00;
        if (interfaceC44570Kyq != null && interfaceC44570KyqBi1 != null) {
            interfaceC44570KyqBi1 = interfaceC44570KyqBi1.Bi1(interfaceC44570Kyq);
        }
        hyf = (list == hyf2.A01 && interfaceC44570KyqBi1 == interfaceC44570KyqBi1) ? hyf2 : new HYF(interfaceC44570KyqBi1, list);
    }

    public InterfaceC44543KyP A01() {
        C40137J2b c40137J2b = this.A02;
        HYF hyf = this.A01;
        C36685HbY c36685HbY = (C36685HbY) c40137J2b.A00.A00;
        if (hyf == null) {
            return c36685HbY;
        }
        return c36685HbY.AIa(hyf.A00, hyf.A01);
    }

    public void A02() {
        C40137J2b c40137J2b = this.A02;
        HYG hyg = c40137J2b.A00;
        Object obj = hyg.A00;
        if (Boolean.valueOf(obj != null).booleanValue()) {
            return;
        }
        if (obj == null) {
            hyg = new HYG(hyg.A02, new C36685HbY(null, null, C51273Op7.A01(hyg.A01), null), null);
        }
        c40137J2b.A00 = hyg;
    }

    @Override // p000X.InterfaceC44543KyP
    public InterfaceC44543KyP ABV(List list) {
        return A01().ABV(list);
    }

    @Override // p000X.InterfaceC44543KyP
    public /* bridge */ /* synthetic */ InterfaceC44543KyP AIa(InterfaceC44570Kyq interfaceC44570Kyq, List list) {
        return A00(interfaceC44570Kyq, null);
    }

    @Override // p000X.InterfaceC44543KyP
    public InterfaceC44570Kyq BEt() {
        HYF hyf = this.A01;
        if (hyf == null) {
            return null;
        }
        return hyf.A00;
    }

    public HY9(InterfaceC44570Kyq interfaceC44570Kyq, String str, List list, int i) {
        HYF hyf;
        C40137J2b c40137J2b = new C40137J2b();
        c40137J2b.A00 = new HYG(c40137J2b, null, str);
        if (list == null && interfaceC44570Kyq == null) {
            hyf = null;
        } else {
            hyf = new HYF(interfaceC44570Kyq, list);
        }
        this(c40137J2b, hyf, i);
    }
}
