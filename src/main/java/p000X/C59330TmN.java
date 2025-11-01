package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.TmN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59330TmN implements InterfaceC60129U9t {
    public boolean A00;
    public final C1O1 A01 = new C1O1();

    public void A00(InterfaceC60129U9t interfaceC60129U9t, int i) {
        AbstractC56224RyX.A1F(this.A01, Integer.valueOf(i), interfaceC60129U9t);
    }

    @Override // p000X.InterfaceC60129U9t
    public void ADs(TEd tEd) {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Iterator it = this.A01.A00().iterator();
        while (it.hasNext()) {
            ((InterfaceC60129U9t) it.next()).ADs(tEd);
        }
    }

    @Override // p000X.InterfaceC60129U9t
    public void Ct6(U8b u8b, TEd tEd, AbstractC59288Tlc abstractC59288Tlc) {
        if (abstractC59288Tlc != null) {
            throw AnonymousClass001.A0R("getNextEffectId");
        }
        C1O1 c1o1 = this.A01;
        C59351Tmn c59351Tmn = new C59351Tmn();
        HashMap map = c1o1.A00;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            c59351Tmn.A01(it.next());
        }
        Iterator it2 = c59351Tmn.iterator();
        while (it2.hasNext()) {
            Number number = (Number) it2.next();
            int iIntValue = number.intValue();
            InterfaceC60129U9t interfaceC60129U9t = (InterfaceC60129U9t) map.get(number);
            interfaceC60129U9t.Ct6(new C59332TmU(interfaceC60129U9t, u8b, tEd, this, iIntValue), tEd, abstractC59288Tlc);
        }
    }
}
