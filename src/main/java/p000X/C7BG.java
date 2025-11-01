package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.7BG */
/* loaded from: classes4.dex */
public abstract class C7BG implements InterfaceC164097lZ {
    public final List A00;

    public C7BG(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC164097lZ
    public List Av9() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164097lZ
    public boolean BbT() {
        List list = this.A00;
        return list.isEmpty() || (list.size() == 1 && ((C112065Mx) list.get(0)).A02());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        List list = this.A00;
        if (!list.isEmpty()) {
            sbA0k.append("values=");
            sbA0k.append(Arrays.toString(list.toArray()));
        }
        return sbA0k.toString();
    }
}
