package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HaG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36605HaG implements InterfaceC44485KxR {
    public final C36616HaR A00;

    public C36605HaG(C36616HaR c36616HaR) {
        C24750yX.A0G(c36616HaR, 1);
        this.A00 = c36616HaR;
    }

    @Override // p000X.InterfaceC44485KxR
    public C36619HaU BEX(HYP hyp) {
        C24750yX.A0G(hyp, 1);
        C36616HaR c36616HaR = this.A00;
        JSI jsiA00 = C36616HaR.A00(hyp, c36616HaR);
        return new C36619HaU(new RunnableC36618HaT(jsiA00), new C36617HaS(c36616HaR.A00, c36616HaR.A01));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[LOOP:0: B:7:0x001f->B:9:0x0025, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    @Override // p000X.InterfaceC44485KxR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C36691Hbe D73(C36624HaZ c36624HaZ, Object obj, Map map) {
        ?? A1R;
        ArrayList arrayListA1R;
        C36617HaS c36617HaS = (C36617HaS) obj;
        C24750yX.A0I(c36624HaZ, map);
        String strA0m = C18O.A0m("path", map);
        List list = c36624HaZ.A0D;
        if (c36617HaS == null) {
            A1R = this.A00.A01(strA0m);
            if (A1R != 0) {
                arrayListA1R = AnonymousClass177.A1R(A1R);
                for (J98 j98 : A1R) {
                    HYD hyd = j98.A00;
                    C08540Fu c08540FuA0E = C05A.A0E();
                    String str = j98.A01;
                    C24750yX.A0F(list);
                    arrayListA1R.add(new C39346InT(hyd, str, list, c08540FuA0E));
                }
            } else {
                arrayListA1R = null;
            }
        } else {
            C24750yX.A0G(strA0m, 0);
            List list2 = (List) c36617HaS.A00.get(strA0m);
            if (list2 != null) {
                A1R = AnonymousClass177.A1R(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    Object obj2 = c36617HaS.A01.get(strA0h);
                    if (obj2 == null) {
                        throw C18O.A0S("Template ", strA0h, " missing, failed to resolve stream.");
                    }
                    A1R.add(obj2);
                }
                arrayListA1R = AnonymousClass177.A1R(A1R);
                while (r6.hasNext()) {
                }
            }
            arrayListA1R = null;
        }
        C24750yX.A0F(list);
        C36616HaR c36616HaR = this.A00;
        C24750yX.A0J(strA0m, list);
        KK0 kk0 = new KK0();
        kk0.A01 = arrayListA1R;
        kk0.A02 = strA0m;
        kk0.A03 = list;
        kk0.A00 = c36616HaR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C36691Hbe(kk0, c36617HaS);
    }
}
