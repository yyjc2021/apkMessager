package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gyz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35700Gyz implements C4ZI {
    public final /* synthetic */ G47 A00;

    public C35700Gyz(G47 g47) {
        this.A00 = g47;
    }

    @Override // p000X.C4ZI
    public boolean BXC(AbstractC38141kx abstractC38141kx) {
        return (abstractC38141kx == null || abstractC38141kx.A0a() || !(abstractC38141kx instanceof C2L6)) ? false : true;
    }

    @Override // p000X.C4ZI
    public /* bridge */ /* synthetic */ Object CjH(AbstractC38141kx abstractC38141kx) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0Q = abstractC38141kx.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            String strA0j = AnonymousClass001.A0j(entryA13);
            int iA02 = C0FA.A02(((AbstractC38141kx) entryA13.getValue()).A0G("result_type"), -1);
            float fA01 = C0FA.A01(((AbstractC38141kx) entryA13.getValue()).A0G("score"), -1.0f);
            if (iA02 != -1 && fA01 != -1.0f) {
                FXw fXw = new FXw();
                fXw.A02 = strA0j;
                fXw.A00 = fA01;
                fXw.A01 = iA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(fXw);
            }
        }
        return arrayListA0t;
    }
}
