package p000X;

import java.util.ArrayList;

/* renamed from: X.TmK */
/* loaded from: classes11.dex */
public final class C59327TmK implements InterfaceC60129U9t {
    public int A00;
    public C30441Nv A01;
    public C30441Nv A02;
    public C30441Nv A03;
    public boolean A04;

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
        this.A04 = true;
        int i = 0;
        while (true) {
            C30441Nv c30441Nv = this.A02;
            if (i >= c30441Nv.A00.size()) {
                return;
            }
            if (c30441Nv.A00.get(i) == null) {
                ((InterfaceC60129U9t) this.A01.A00.get(i)).ADs(tEd);
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        C30441Nv c30441Nv = this.A01;
        if (c30441Nv.A00.isEmpty()) {
            u8b.C2c(new C30441Nv());
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = c30441Nv.A00;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC60129U9t) arrayList.get(i)).Ct6(new C59333TmV(u8b, tEd, this, i), tEd, abstractC59288Tlc);
            i++;
        }
    }
}
