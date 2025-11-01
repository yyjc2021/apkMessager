package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.2y1 */
/* loaded from: classes2.dex */
public abstract class C2y1 {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2HB A00(C2HB c2hb, C2G5 c2g5, long j) {
        C2HB c2hbA00 = c2hb;
        C24750yX.A0G(c2g5, 0);
        if (c2g5.equals(c2hb != null ? c2hb.A0A : null)) {
            long j2 = c2hbA00.A09.A04;
            C49502Gb c49502Gb = C49502Gb.$redex_init_class;
            if (j != j2) {
                C20F c20f = c2g5.A02.A0D;
                if (c20f == null) {
                    throw AnonymousClass001.A0O();
                }
                int i = c20f.A00;
                c2hbA00 = AbstractC49572Gi.A00(c2hbA00 != null ? c2hbA00.A09.A07 : null, c2hbA00, c2g5, null, new C20H(c2g5.A07), -1, i, j);
            }
        }
        c2hbA00.A01();
        return c2hbA00;
    }

    public static final void A01(C2HB c2hb) {
        List list = c2hb.A03;
        c2hb.A03 = null;
        C20F c20f = c2hb.A0A.A02.A0D;
        C4BP c4bp = c20f != null ? c20f.A03 : null;
        if (c4bp == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c20f == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC89364Et interfaceC89364Et = c20f.A02;
        if (list != null) {
            c2hb.A0C.A0D(list);
        }
        C20H c20h = c2hb.A0C;
        c20h.A04.A05();
        c20h.A03.A05();
        Iterator itA0v = C18O.A0v(c2hb.A09.A0K);
        while (itA0v.hasNext()) {
            C57162hE c57162hE = (C57162hE) itA0v.next();
            c57162hE.A01 = c4bp;
            c57162hE.A00 = interfaceC89364Et;
        }
    }

    public static final void A02(C70193Js c70193Js, C20H c20h) {
        C4I8 c4i8 = c70193Js.A00;
        if (c4i8 instanceof InterfaceC76693fn) {
            Object obj = c70193Js.A01;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.state.StateId");
            c20h.A07((InterfaceC76693fn) c4i8, (C2JH) obj, c70193Js.A03);
            return;
        }
        if (c4i8 instanceof C52122Sr) {
            Object obj2 = c70193Js.A01;
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
            c20h.A09((C52122Sr) c4i8, (String) obj2, c70193Js.A04, c70193Js.A03);
        }
    }
}
