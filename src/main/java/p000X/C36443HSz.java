package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.HSz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36443HSz {
    public final ArrayList A00 = new ArrayList();

    @NeverInline
    public static C44871L9k A00(C36443HSz c36443HSz) {
        return new C44871L9k(c36443HSz.A00);
    }

    public C44871L9k A01() {
        return A00(this);
    }

    public final void A02(Object obj) {
        A04(obj, 0);
    }

    public final void A03(Object obj) {
        A04(obj, 1);
    }

    public void A04(Object obj, int i) {
        ArrayList arrayList = this.A00;
        if (arrayList.size() > i) {
            throw AnonymousClass001.A0L("Arguments must be continuous");
        }
        arrayList.add(i, obj);
    }
}
