package p000X;

import java.util.List;

/* renamed from: X.5N4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5N4 implements InterfaceC164097lZ {
    public final List A00;

    public C5N4(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC164097lZ
    public AbstractC50930OhC AJX() {
        List list = this.A00;
        return ((C112065Mx) list.get(0)).A02() ? new C127685zv(list) : new C51569Ovb(list);
    }

    @Override // p000X.InterfaceC164097lZ
    public List Av9() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164097lZ
    public boolean BbT() {
        List list = this.A00;
        return list.size() == 1 && ((C112065Mx) list.get(0)).A02();
    }
}
