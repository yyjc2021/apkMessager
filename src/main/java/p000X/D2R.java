package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D2R {
    public static final C28952DjS A01 = new C28952DjS();
    public static final AbstractC63382tr A00 = AbstractC42501to.A01;

    public static final C28929Dj5 A00(InterfaceC09530Lf interfaceC09530Lf, Function2 function2, boolean z) {
        C122715q4 c122715q4A01 = AbstractC42681u7.A01(z ? C0RG.A0N : C0RG.A00, interfaceC09530Lf, function2, A01);
        final C28929Dj5 c28929Dj5 = new C28929Dj5();
        c28929Dj5.A01 = c122715q4A01;
        c28929Dj5.A00 = new C0I5();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        final C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c122715q4A01, 0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
        final AbstractC63382tr abstractC63382tr = A00;
        InterfaceC09350Kg interfaceC09350KgA02 = C0AV.A02(new C0M7(c28929Dj5, abstractC63382tr) { // from class: X.17D
            public int label;

            @Override // p000X.AbstractC09620Lt
            public Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0P("This coroutine had already completed");
                    }
                    this.label = 2;
                    C0AX.A01(obj);
                    return obj;
                }
                this.label = 1;
                C0AX.A01(obj);
                C24750yX.A0K(c22433AlXA0v, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                Function1 function1 = c22433AlXA0v;
                C07260Aa.A04(function1, 1);
                return function1.invoke(this);
            }
        });
        C0AY c0ay = C0AY.A02;
        C0PP c0pp = new C0PP();
        c0pp.A00 = interfaceC09350KgA02;
        c0pp.result = c0ay;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0pp.resumeWith(C0Es.A00);
        return c28929Dj5;
    }
}
