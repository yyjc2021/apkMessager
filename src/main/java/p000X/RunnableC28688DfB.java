package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.DfB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28688DfB implements Runnable {
    public static final String __redex_internal_original_name = "UploadServiceMethod$upload$uploadListener$1$onProgress$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ BSX A01;

    public RunnableC28688DfB(BSX bsx, float f) {
        this.A01 = bsx;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27321Csb c27321Csb = (C27321Csb) this.A01.A00;
        if (c27321Csb != null) {
            float f = this.A00;
            String str = c27321Csb.A02;
            Map map = c27321Csb.A03;
            Map map2 = c27321Csb.A04;
            map.put(str, Float.valueOf(AbstractC066207a.A01(f, 0.0f, 1.0f)));
            ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                arrayListA0u.add(Float.valueOf(C18N.A00(AnonymousClass001.A13(itA12).getValue()) * AbstractC93754aD.A0A(C18N.A0m(r1.getKey(), map2))));
            }
            Iterator it = arrayListA0u.iterator();
            float fA00 = 0.0f;
            while (it.hasNext()) {
                fA00 += C18N.A00(it.next());
            }
            float fA01 = AbstractC066207a.A01(fA00 / AbstractC12100Xa.A0G(map2.values()), 0.0f, 1.0f);
            C23950we c23950we = c27321Csb.A05;
            if (fA01 > c23950we.element) {
                c23950we.element = fA01;
                AbstractC36680HbT.A00(c27321Csb.A00, new C44871L9k(C24750yX.A07(Float.valueOf(fA01))), c27321Csb.A01);
            }
        }
    }
}
