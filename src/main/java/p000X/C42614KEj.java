package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KEj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42614KEj implements InterfaceC44589Kz9 {
    public int A00;
    public int A01;
    public C118825ig A02;
    public Integer A03;
    public Object A04;
    public String A05;

    public static List A00(Object obj) {
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (C18N.A0p(list) instanceof L02)) {
                return list;
            }
        }
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC44589Kz9
    public L02 A8p(L02 l02) {
        C118825ig c118825ig = this.A02;
        AbstractC36939Hfp.A00(c118825ig);
        int i = this.A00;
        Object obj = this.A04;
        InterfaceC44369KvX interfaceC44369KvXACq = l02.ACq();
        Object objBLy = l02.BLy(i);
        interfaceC44369KvXACq.put(i, obj);
        Iterator it = A00(objBLy).iterator();
        while (it.hasNext()) {
            AbstractC41936Js2.A02(AbstractC36435HSq.A14(it), c118825ig);
        }
        if (!A00(obj).isEmpty() && !AbstractC41992JtN.A00(l02.BGX(), i)) {
            AbstractC41936Js2.A01(c118825ig, A00(obj));
        }
        return (C42731KJe) interfaceC44369KvXACq;
    }

    @Override // p000X.InterfaceC44589Kz9
    public int BHt() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44589Kz9
    public String BHv() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44589Kz9
    public Integer BI0() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void CxI(L02 l02) {
    }

    @Override // p000X.InterfaceC44589Kz9
    public void D2X(int i) {
    }
}
