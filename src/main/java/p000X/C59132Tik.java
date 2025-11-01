package p000X;

import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.Tik */
/* loaded from: classes11.dex */
public final class C59132Tik implements U8L {
    public final /* synthetic */ C56313S0h A00;
    public final /* synthetic */ C42Y A01;

    public C59132Tik(C56313S0h c56313S0h, C42Y c42y) {
        this.A01 = c42y;
        this.A00 = c56313S0h;
    }

    @Override // p000X.U8L
    public void CXx(C57190SiM c57190SiM) throws C56843SYg {
        C42Y c42y = this.A01;
        System.currentTimeMillis();
        AbstractC56250Ryz abstractC56250Ryz = c42y.A02;
        synchronized (abstractC56250Ryz) {
            try {
                HashMap mapA00 = AbstractC56250Ryz.A00(abstractC56250Ryz);
                mapA00.put(c57190SiM.A05, c57190SiM);
                AbstractC56250Ryz.A02(abstractC56250Ryz, mapA00);
            } catch (JSONException unused) {
                abstractC56250Ryz.A05();
            }
        }
        this.A00.A00(c57190SiM);
    }
}
