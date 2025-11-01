package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0AV */
/* loaded from: classes.dex */
public abstract class C0AV {
    @NeverInline
    public static final Object A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C24750yX.A0G(function2, 0);
        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        Object anonymousClass179 = context == C0AR.A00 ? new AnonymousClass179(interfaceC09350Kg) : new AnonymousClass175(interfaceC09350Kg, context);
        C07260Aa.A04(function2, 2);
        return function2.invoke(obj, anonymousClass179);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC09350Kg A01(final Object obj, final InterfaceC09350Kg interfaceC09350Kg, final Function2 function2) {
        C24750yX.A0G(function2, 0);
        if (function2 instanceof AbstractC09620Lt) {
            return ((AbstractC09620Lt) function2).create(obj, interfaceC09350Kg);
        }
        final InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        return context == C0AR.A00 ? new C0V5(interfaceC09350Kg) { // from class: X.17C
            public int label;

            @Override // p000X.AbstractC09620Lt
            public Object invokeSuspend(Object obj2) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0P("This coroutine had already completed");
                    }
                    this.label = 2;
                    C0AX.A01(obj2);
                    return obj2;
                }
                this.label = 1;
                C0AX.A01(obj2);
                C24750yX.A0K(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                Function2 function22 = function2;
                C07260Aa.A04(function22, 2);
                return function22.invoke(obj, this);
            }
        } : new C0M7(interfaceC09350Kg, context) { // from class: X.17A
            public int label;

            @Override // p000X.AbstractC09620Lt
            public Object invokeSuspend(Object obj2) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0P("This coroutine had already completed");
                    }
                    this.label = 2;
                    C0AX.A01(obj2);
                    return obj2;
                }
                this.label = 1;
                C0AX.A01(obj2);
                C24750yX.A0K(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                Function2 function22 = function2;
                C07260Aa.A04(function22, 2);
                return function22.invoke(obj, this);
            }
        };
    }

    public static final InterfaceC09350Kg A02(InterfaceC09350Kg interfaceC09350Kg) {
        C0M7 c0m7;
        C24750yX.A0G(interfaceC09350Kg, 0);
        return (!(interfaceC09350Kg instanceof C0M7) || (c0m7 = (C0M7) interfaceC09350Kg) == null) ? interfaceC09350Kg : c0m7.intercepted();
    }
}
