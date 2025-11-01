package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.4YO, reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4YO extends C0L1 implements Function3 {
    public static final C4YO A00 = new C4YO();

    public C4YO() {
        super(3, AbstractC879847y.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        AbstractC879847y abstractC879847y = (AbstractC879847y) obj;
        C1vB c1vB = (C1vB) obj2;
        while (true) {
            Object objA00 = AbstractC879847y.A01.get(abstractC879847y);
            if (!(objA00 instanceof C4ZK)) {
                if (!(objA00 instanceof C42821uL)) {
                    objA00 = AbstractC42461tk.A00(objA00);
                }
                c1vB.A01 = objA00;
            } else if (AbstractC879847y.A00(objA00, abstractC879847y) >= 0) {
                c1vB.A00 = AbstractC42901uW.A01(abstractC879847y, new C4YU(abstractC879847y, c1vB), true);
                break;
            }
        }
        return C0Es.A00;
    }
}
