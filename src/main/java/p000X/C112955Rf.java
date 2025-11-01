package p000X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.5Rf */
/* loaded from: classes4.dex */
public final class C112955Rf implements InterfaceC90214Iw {
    public C2YB A00;
    public final Map A01 = new LinkedHashMap();

    public final void A00(C2YB c2yb, Class cls, C2YB... c2ybArr) {
        Map map = this.A01;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(c2yb);
        C0MG.A00(c2ybArr, arrayList);
        map.put(cls, AbstractC16250gj.A1H(arrayList.toArray(new C2YB[arrayList.size()])));
    }

    @Override // p000X.InterfaceC90214Iw
    public /* bridge */ /* synthetic */ Object ACT() {
        return new C112975Rh(this);
    }
}
