package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AMY implements InterfaceC22071Af7 {
    @Override // p000X.InterfaceC22071Af7
    public /* bridge */ /* synthetic */ Object AJF(Object obj, List list, Function1 function1) {
        C149256xQ c149256xQ = (C149256xQ) obj;
        AbstractC93764aE.A13(c149256xQ, list, function1);
        AMV amv = new AMV();
        amv.A01 = new C7s0(c149256xQ, list, function1);
        amv.A02 = c149256xQ;
        amv.A00 = (List) function1.invoke(C17700kr.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return amv;
    }
}
