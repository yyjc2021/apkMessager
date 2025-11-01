package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Re2 */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55252Re2 extends C0L1 implements Function1 {
    public final /* synthetic */ RZL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55252Re2(RZL rzl) {
        super(1, C08560Fw.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        this.this$0 = rzl;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Integer numB0e;
        Integer numBCU;
        Iterator it = this.this$0.A00.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!AbstractC22359AkK.A1Y(((C53419QGk) it.next()).A00.A00.get(obj))) {
                InterfaceC55981Rth interfaceC55981Rth = (InterfaceC55981Rth) obj;
                C24750yX.A0G(interfaceC55981Rth, 0);
                Integer numBKQ = interfaceC55981Rth.BKQ();
                if ((numBKQ != null && numBKQ.intValue() != 0) || (((numB0e = interfaceC55981Rth.B0e()) != null && numB0e.intValue() != 0) || ((numBCU = interfaceC55981Rth.BCU()) != null && numBCU.intValue() != 0))) {
                    z = false;
                    break;
                }
            } else {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
