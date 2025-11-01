package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TmO implements InterfaceC60129U9t {
    public int A00;
    public boolean A01;
    public final C30441Nv A02 = new C30441Nv();
    public final C30441Nv A03 = new C30441Nv();

    public void A00(InterfaceC60129U9t interfaceC60129U9t) {
        this.A02.A00(interfaceC60129U9t);
        this.A03.A00(null);
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC60129U9t) it.next()).ADs(tEd);
        }
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        ArrayList arrayList = this.A02.A00;
        if (arrayList.isEmpty()) {
            this.A01 = true;
            u8b.C2c(new C30441Nv());
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                ((InterfaceC60129U9t) arrayList.get(i)).Ct6(new C59333TmV(u8b, tEd, this, i), tEd, abstractC59288Tlc);
            }
        }
    }
}
