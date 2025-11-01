package p000X;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.5rW */
/* loaded from: classes4.dex */
public final class C123445rW {
    public C123465rY A00;
    public final C123415rT A03;
    public final C123455rX A04 = new C123455rX();
    public final ArrayList A05 = new ArrayList();
    public boolean A02 = false;
    public boolean A01 = false;

    public C123445rW(C123415rT c123415rT) {
        this.A03 = c123415rT;
    }

    public void A00() {
        if (!this.A02) {
            return;
        }
        this.A02 = false;
        this.A03.A01(this);
        C123455rX c123455rX = this.A04;
        int i = 0;
        while (true) {
            ArrayList arrayList = c123455rX.A00;
            if (i >= arrayList.size()) {
                return;
            }
            AbstractC64232va abstractC64232va = (AbstractC64232va) arrayList.get(i);
            AbstractC64232va abstractC64232va2 = (AbstractC64232va) c123455rX.A02.get(i);
            String str = (String) c123455rX.A01.get(i);
            Map map = abstractC64232va2.A03;
            if ((map == null ? null : map.get(str)) == abstractC64232va) {
                C123455rX.A00(abstractC64232va, abstractC64232va2, str);
            }
            i++;
        }
    }

    public void A01(AbstractC64232va abstractC64232va, AbstractC64232va abstractC64232va2, String str) {
        if (this.A01) {
            throw AnonymousClass001.A0T("Trying to add binding after DataFlowGraph has already been activated.");
        }
        C123455rX c123455rX = this.A04;
        c123455rX.A00.add(abstractC64232va);
        c123455rX.A02.add(abstractC64232va2);
        c123455rX.A01.add(str);
        ArrayList arrayList = this.A05;
        arrayList.add(abstractC64232va);
        arrayList.add(abstractC64232va2);
    }
}
