package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.KGy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42680KGy implements U8N {
    public final /* synthetic */ C104284ub A00;
    public final /* synthetic */ C1279360w A01;

    public C42680KGy(C104284ub c104284ub, C1279360w c1279360w) {
        this.A01 = c1279360w;
        this.A00 = c104284ub;
    }

    @Override // p000X.U8N
    public /* bridge */ /* synthetic */ Object DFj(Object obj) {
        Object obj2;
        ArrayList arrayListA1R;
        C58462jc c58462jcA0K;
        LF7 lf7;
        AbstractC36793HdN abstractC36793HdN;
        Throwable th;
        ENZ enz = (ENZ) obj;
        C104284ub c104284ub = this.A00;
        if (enz.A01() && (th = enz.A05) != null) {
            return new C37005Hgu(AbstractC36794HdO.A00(enz), th);
        }
        if (((C112265Nr) enz).A02 != 2 || (obj2 = ((C112265Nr) enz).A04) == null) {
            return C36976HgQ.A00;
        }
        AbstractC40851qU.A01("BloksDataFetchSpec.onParseScreenPayload");
        try {
            C58462jc c58462jc = (C58462jc) obj2;
            JT1 jt1A01 = AbstractC36921HfV.A01(c58462jc, c104284ub);
            if (jt1A01 == null) {
                AbstractC36971HgL.A02("BloksActionDataFetchSpec", "BloksActionParseResult is empty");
                abstractC36793HdN = C39372Int.A00;
            } else {
                LDG ldgA00 = AbstractC36794HdO.A00(enz);
                if (c58462jc == null || (c58462jcA0K = C18N.A0K(c58462jc, 1688779723, 1789380129)) == null || (lf7 = (LF7) c58462jcA0K.A0K(-2040325063, LF7.class, 523235254)) == null) {
                    arrayListA1R = null;
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(lf7, C37961I2f.class, -822903238, -1058340615);
                    arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add((L6H) AbstractC165607oQ.A0H((C37961I2f) it.next(), I8L.class, 747573145, 791027214));
                    }
                }
                Map mapA04 = AbstractC36921HfV.A04(arrayListA1R, C43811Klj.A00, C43812Klk.A00);
                C39371Ins c39371Ins = new C39371Ins(ldgA00);
                c39371Ins.A00 = jt1A01;
                c39371Ins.A02 = mapA04;
                c39371Ins.A01 = ldgA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC36793HdN = c39371Ins;
            }
            return abstractC36793HdN;
        } finally {
            AbstractC40851qU.A00();
        }
    }
}
