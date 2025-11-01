package p000X;

import com.google.common.base.Objects;
import java.util.List;

/* renamed from: X.58p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1086858p implements InterfaceC163557ke {
    public final List A00;

    public C1086858p(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C1086858p)) {
            return false;
        }
        List list = this.A00;
        int size = list.size();
        List list2 = ((C1086858p) interfaceC163557ke).A00;
        return size == list2.size() && Objects.equal(list, list2);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1086858p.class.hashCode() + 31;
    }
}
