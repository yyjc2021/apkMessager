package p000X;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.7BO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BO implements InterfaceC44472KxE {
    public final WeakHashMap A01 = new WeakHashMap();
    public final Set A00 = new LinkedHashSet();

    public boolean A00(String str) {
        C24750yX.A0G(str, 0);
        C37111Hii c37111Hii = (C37111Hii) this.A01.get(str);
        if (c37111Hii != null) {
            return c37111Hii.A01();
        }
        this.A00.add(str);
        return false;
    }

    @Override // p000X.InterfaceC44472KxE
    public void ABj(C37111Hii c37111Hii, String str) {
        this.A01.put(str, c37111Hii);
        if (this.A00.remove(str)) {
            c37111Hii.A01();
        }
    }

    @Override // p000X.InterfaceC44472KxE
    public void DGN(C37111Hii c37111Hii, String str) {
        WeakHashMap weakHashMap = this.A01;
        if (C24750yX.areEqual(weakHashMap.get(str), c37111Hii)) {
            weakHashMap.remove(str);
        }
    }
}
