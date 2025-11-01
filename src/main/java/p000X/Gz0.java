package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz0 implements C4ZI {
    public final /* synthetic */ ImmutableList A00;
    public final /* synthetic */ String A01;

    public Gz0(ImmutableList immutableList, String str) {
        this.A01 = str;
        this.A00 = immutableList;
    }

    @Override // p000X.C4ZI
    public boolean BXC(AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(abstractC38141kx, 0);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("id");
        return !abstractC38141kx.A0a() && (abstractC38141kx instanceof C2L6) && abstractC38141kxA0G != null && C24750yX.areEqual(this.A01, abstractC38141kxA0G.A0K());
    }

    @Override // p000X.C4ZI
    public /* bridge */ /* synthetic */ Object CjH(AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(abstractC38141kx, 0);
        ImmutableList immutableList = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("candidates_and_scores");
        if (abstractC38141kxA0G == null) {
            return G2v.A03;
        }
        Iterator itA0Q = abstractC38141kxA0G.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            String str = (String) key;
            float fA01 = C0FA.A01((AbstractC38141kx) entryA13.getValue(), 0.0f);
            C24750yX.A0G(str, 1);
            FVI fvi = new FVI();
            fvi.A01 = str;
            fvi.A00 = fA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(fvi);
        }
        C0VB.A02(arrayListA0t, HG2.A00);
        G2v g2v = G2v.A03;
        ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
        G2v g2v2 = new G2v();
        g2v2.A02 = immutableList;
        g2v2.A01 = immutableListA0d;
        g2v2.A00 = H7Y.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g2v2;
    }
}
