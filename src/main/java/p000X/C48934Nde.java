package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nde, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48934Nde implements InterfaceC50433OSm {
    public final /* synthetic */ C47945Mqw A00;

    public C48934Nde(C47945Mqw c47945Mqw) {
        this.A00 = c47945Mqw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.LxL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.LxJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object] */
    @Override // p000X.InterfaceC50433OSm
    public final void CMj(NEj nEj, List list) {
        ?? lxL;
        C24750yX.A0I(nEj, list);
        Nv2 nv2 = new Nv2(nEj);
        C47945Mqw c47945Mqw = this.A00;
        Function2 function2 = c47945Mqw.A01;
        List list2 = c47945Mqw.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C46987MZi c46987MZi = (C46987MZi) it.next();
            BTO bto = null;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ?? next = it2.next();
                    if (C24750yX.areEqual(((BTO) next).A02, c46987MZi.A01)) {
                        bto = next;
                        break;
                    }
                }
                bto = bto;
            }
            C24750yX.A0G(c46987MZi, 0);
            if (C24750yX.areEqual(c46987MZi.A02, "inapp")) {
                lxL = new LxJ();
                lxL.A00 = c46987MZi;
                lxL.A01 = bto;
            } else {
                lxL = new LxL();
                lxL.A00 = c46987MZi;
                lxL.A01 = bto;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(lxL);
        }
        function2.invoke(nv2, arrayListA1R);
    }
}
