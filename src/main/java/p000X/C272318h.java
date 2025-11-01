package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.18h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C272318h {
    public final List A00 = new ArrayList();

    public InterfaceC76673fl A00() {
        List list = this.A00;
        if (list.isEmpty()) {
            return null;
        }
        return (InterfaceC76673fl) list.get(list.size() - 1);
    }

    public void A01() {
        List list = this.A00;
        boolean z = !list.isEmpty();
        if (z) {
            list.remove(list.size() - 1);
        } else {
            Preconditions.checkState(z);
            throw C0RU.createAndThrow();
        }
    }
}
