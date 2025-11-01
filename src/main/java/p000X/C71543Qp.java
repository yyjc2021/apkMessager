package p000X;

import java.util.List;

/* renamed from: X.3Qp */
/* loaded from: classes2.dex */
public final class C71543Qp implements InterfaceC878947p {
    public final InterfaceC76153ea A00;

    public C71543Qp(InterfaceC76153ea interfaceC76153ea) {
        this.A00 = interfaceC76153ea;
    }

    @Override // p000X.InterfaceC878947p
    public boolean AN7() {
        return true;
    }

    @Override // p000X.InterfaceC878947p
    public int B22(int i) {
        List listBBq = this.A00.BBq();
        if (listBBq == null || listBBq.isEmpty()) {
            return i + 1;
        }
        for (int i2 = 0; i2 < listBBq.size(); i2++) {
            if (AnonymousClass001.A01(listBBq.get(i2)) > i) {
                return AnonymousClass001.A01(listBBq.get(i2));
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000X.InterfaceC878947p
    public C54572by B8K(int i) {
        boolean zA1U = C18O.A1U(i, this.A00.AqP());
        C54572by c54572by = new C54572by();
        c54572by.A00 = i;
        c54572by.A02 = zA1U;
        c54572by.A01 = false;
        return c54572by;
    }

    public C71543Qp() {
        this.A00 = new C71553Qq();
    }
}
