package p000X;

import java.util.Iterator;

/* renamed from: X.IaT */
/* loaded from: classes8.dex */
public final class C38814IaT extends AbstractC190198xY {

    /* renamed from: $t */
    public final int f2260$t;
    public final Object A00;

    public C38814IaT(Object obj, int i) {
        this.f2260$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC190198xY
    public void A00() {
        switch (this.f2260$t) {
            case 0:
                C38816IaV.A00((C38816IaV) this.A00);
                break;
            case 1:
                JYG.A00((JYG) this.A00);
                break;
            case 2:
                C8Kt.A00((C8Kt) this.A00);
                break;
        }
    }

    @Override // p000X.AbstractC190198xY
    public void A01() {
        switch (this.f2260$t) {
            case 0:
                C38816IaV.A00((C38816IaV) this.A00);
                break;
            case 2:
                C8Kt.A00((C8Kt) this.A00);
                break;
            case 3:
                C41994JtP c41994JtP = (C41994JtP) this.A00;
                c41994JtP.A0B.clear();
                c41994JtP.A0A.clear();
                C41994JtP.A01(c41994JtP);
                Iterator it = c41994JtP.A0C.iterator();
                while (it.hasNext()) {
                    ((InterfaceC44306KuR) it.next()).CP1();
                }
                break;
        }
    }
}
