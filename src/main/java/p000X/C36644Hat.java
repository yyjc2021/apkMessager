package p000X;

import java.util.Set;

/* renamed from: X.Hat, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36644Hat implements InterfaceC44483KxP {
    public final Set A00;

    public C36644Hat(Set set) {
        this.A00 = set;
    }

    @Override // p000X.InterfaceC44483KxP
    public void A50(String str) {
        C24750yX.A0G(str, 0);
        this.A00.add(str);
    }

    @Override // p000X.InterfaceC44483KxP
    public void A5H(Iterable iterable) {
        C24750yX.A0G(iterable, 0);
        AbstractC11850Vz.A05(iterable, this.A00);
    }
}
