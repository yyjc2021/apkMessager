package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K3O implements InterfaceC44569Kyp {
    public Context A00;
    public AbstractC36523HXa A01;
    public C118825ig A02;
    public HYD A03;
    public Integer A04;
    public List A05;
    public Map A06;

    public static HYK A00(K3O k3o, HYD hyd, List list, Map map, int i) {
        k3o.A03 = hyd;
        k3o.A06 = map;
        k3o.A04 = C0RG.A00;
        k3o.A05 = new ArrayList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(k3o);
        HYD hyd2 = k3o.A03;
        AbstractC36523HXa abstractC36523HXa = k3o.A01;
        return new HYK(null, C29X.A02, hyd2, abstractC36523HXa, new C42747KJu(k3o, i), k3o.A06);
    }

    @Override // p000X.InterfaceC44569Kyp
    public void A7V(InterfaceC50443OSw interfaceC50443OSw) {
        this.A05.add(interfaceC50443OSw);
    }

    @Override // p000X.InterfaceC44569Kyp
    public Context AZ5() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44569Kyp
    public C118825ig Abs() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44569Kyp
    public Integer AgB() {
        return null;
    }

    @Override // p000X.InterfaceC44569Kyp
    public String BC8() {
        return null;
    }
}
