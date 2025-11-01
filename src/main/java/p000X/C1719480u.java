package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.80u */
/* loaded from: classes5.dex */
public final /* synthetic */ class C1719480u extends C0L1 implements Function3 {
    public static final C1719480u A00 = new C1719480u();

    public C1719480u() {
        super(3, C1719380t.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        final C1719380t c1719380t = (C1719380t) obj;
        final C1vB c1vB = (C1vB) obj2;
        long j = c1719380t.A00;
        if (j <= 0) {
            c1vB.A01 = C0Es.A00;
        } else {
            Runnable runnable = new Runnable() { // from class: X.80v
                public static final String __redex_internal_original_name = "OnTimeout$register$$inlined$Runnable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1vB.A00(c1719380t, C0Es.A00, c1vB);
                }
            };
            if (c1vB == null) {
                C24750yX.A0K(c1vB, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
                throw C0RU.createAndThrow();
            }
            InterfaceC09530Lf interfaceC09530Lf = c1vB.A04;
            c1vB.A00 = AbstractC43451vZ.A04(interfaceC09530Lf).BUw(runnable, interfaceC09530Lf, j);
        }
        return C0Es.A00;
    }
}
