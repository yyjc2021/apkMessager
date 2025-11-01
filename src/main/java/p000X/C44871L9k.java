package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.L9k */
/* loaded from: classes9.dex */
public final class C44871L9k {
    public static final C44871L9k A01 = AbstractC44812L6r.A0v();
    public final List A00;

    public C44871L9k(List list) {
        this.A00 = AnonymousClass001.A0v(list);
    }

    public final Object A00() {
        return A02(0);
    }

    public final Object A01() {
        return A02(1);
    }

    public Object A02(int i) {
        Object obj = this.A00.get(i);
        if (obj != null) {
            return obj;
        }
        LBR.A00(obj);
        throw C0RU.createAndThrow();
    }

    public C44871L9k(ArrayList arrayList) {
        this.A00 = arrayList;
    }
}
