package p000X;

import java.util.List;

/* renamed from: X.60D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60D implements InterfaceC163437kS, InterfaceC55614Rlb {
    public AbstractC50930OhC A00;
    public AbstractC50930OhC A01;
    public AbstractC50930OhC A02;
    public Integer A03;
    public List A04;
    public boolean A05;

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        int i = 0;
        while (true) {
            List list = this.A04;
            if (i >= list.size()) {
                return;
            }
            ((InterfaceC55614Rlb) list.get(i)).CdE();
            i++;
        }
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        throw C0RU.createAndThrow();
    }
}
