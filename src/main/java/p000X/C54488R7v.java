package p000X;

import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.R7v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C54488R7v implements InterfaceC56101Rvr {
    public static final Map A01 = Collections.emptyMap();
    public final SparseArray A00 = AbstractC36435HSq.A0f();

    public C54488R7v(PfD pfD, PfD pfD2, InterfaceC55699Rn0 interfaceC55699Rn0, InterfaceC55913RsF interfaceC55913RsF, boolean z, boolean z2, boolean z3) {
        A00(InterfaceC56101Rvr.A0V, pfD);
        A00(InterfaceC56101Rvr.A0c, pfD2);
        A00(InterfaceC56101Rvr.A0Y, interfaceC55913RsF);
        A00(InterfaceC56101Rvr.A0H, interfaceC55699Rn0);
        A00(InterfaceC56101Rvr.A0L, (Object) false);
        A00(InterfaceC56101Rvr.A0W, Boolean.valueOf(z));
        A00(InterfaceC56101Rvr.A0O, Boolean.valueOf(z2));
        A00(InterfaceC56101Rvr.A05, Boolean.valueOf(z3));
    }

    public void A00(QHj qHj, Object obj) {
        this.A00.put(qHj.A00, obj);
    }

    @Override // p000X.InterfaceC56101Rvr
    public Object AWK(QHj qHj) {
        Object obj = this.A00.get(qHj.A00);
        return obj == null ? qHj.A01 : obj;
    }

    public C54488R7v() {
    }
}
