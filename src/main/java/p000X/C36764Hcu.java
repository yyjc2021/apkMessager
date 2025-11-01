package p000X;

import java.util.List;

/* renamed from: X.Hcu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36764Hcu extends C4JS {

    /* renamed from: $t */
    public final int f2174$t;
    public final Object A00;
    public final Object A01;

    public C36764Hcu(Object obj, Object obj2, int i) {
        this.f2174$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        if (this.f2174$t != 0) {
            if (c4ag != null) {
                C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
                if (c2d2A0p != null) {
                    if (c2d2A0p.A09() instanceof C2D5) {
                        ((InterfaceC44449Kwr) this.A01).Bw2(c2d2A0p);
                        return;
                    }
                    c2d2A0p.close();
                }
                ((InterfaceC44449Kwr) this.A01).Bru();
                return;
            }
            return;
        }
        if (c4ag == null || c4ag.BAr() == null) {
            ((InterfaceC44450Kws) this.A01).Bru();
            return;
        }
        List list = (List) c4ag.BAr();
        if (list != null) {
            if (!list.isEmpty()) {
                ((InterfaceC44450Kws) this.A01).Bw3(list);
                return;
            }
        }
        ((InterfaceC44450Kws) this.A01).Bru();
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        if (this.f2174$t != 0) {
            ((InterfaceC44449Kwr) this.A01).Bru();
        } else {
            ((InterfaceC44450Kws) this.A01).Bru();
        }
    }
}
