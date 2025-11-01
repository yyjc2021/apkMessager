package p000X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.2S1 */
/* loaded from: classes2.dex */
public abstract class C2S1 {
    public static final void A00(C479229a c479229a, AbstractC51872Rq abstractC51872Rq) {
        if (abstractC51872Rq != null) {
            C2GX c2gx = c479229a.A03;
            if (c2gx == null) {
                c2gx = new C2GX();
            }
            C2S2.A01(abstractC51872Rq, c479229a.A06.A0O());
            List arrayList = c2gx.A02;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c2gx.A02 = arrayList;
            }
            C2S2.A02(abstractC51872Rq, arrayList);
            c479229a.A03 = c2gx;
        }
    }

    public static final void A01(C479229a c479229a, Function1 function1, Object[] objArr) {
        C2GX c2gx = c479229a.A03;
        if (c2gx == null) {
            c2gx = new C2GX();
        }
        String strA0O = c479229a.A06.A0O();
        List list = c2gx.A01;
        C179598cJ c179598cJ = new C179598cJ(strA0O, list != null ? list.size() : 0);
        C3RF c3rf = new C3RF();
        c3rf.A00 = c179598cJ;
        c3rf.A02 = objArr;
        c3rf.A01 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C466623n c466623n = c479229a.A02;
        if (c466623n == null) {
            throw AnonymousClass001.A0P("ResolveContext not found in scope. Did you forget to call ComponentScope.withResolveContext?");
        }
        c2gx.A00((InterfaceC75353cu) c466623n.A00.A02.A01.get(c179598cJ), c3rf);
        c479229a.A03 = c2gx;
    }
}
