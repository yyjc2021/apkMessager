package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Hz */
/* loaded from: classes.dex */
public final class C09030Hz extends C0M7 implements InterfaceC17470kT, C0Mb {
    public final InterfaceC09530Lf collectContext;
    public final int collectContextSize;
    public final InterfaceC17470kT collector;
    public InterfaceC09350Kg completion_;
    public InterfaceC09530Lf lastEmissionContext;

    @NeverInline
    public C09030Hz(InterfaceC09530Lf interfaceC09530Lf, InterfaceC17470kT interfaceC17470kT) {
        super(C0I0.A00, C0AR.A00);
        this.collector = interfaceC17470kT;
        this.collectContext = interfaceC09530Lf;
        this.collectContextSize = ((Number) interfaceC09530Lf.fold(0, new Function2() { // from class: X.0F4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(((Number) obj).intValue() + 1);
            }
        })).intValue();
    }

    @Override // p000X.AbstractC09620Lt, p000X.C0Mb
    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.completion_;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    @Override // p000X.C0M7, p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        InterfaceC09530Lf interfaceC09530Lf = this.lastEmissionContext;
        return interfaceC09530Lf == null ? C0AR.A00 : interfaceC09530Lf;
    }

    @Override // p000X.AbstractC09620Lt
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    private final Object A00(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        AbstractC42861uR.A00(context);
        InterfaceC09530Lf interfaceC09530Lf = this.lastEmissionContext;
        if (interfaceC09530Lf != context) {
            if (interfaceC09530Lf instanceof C0I1) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception ");
                sbA0k.append(((C0I1) interfaceC09530Lf).A00);
                sbA0k.append(", but then emission attempt of value '");
                sbA0k.append(obj);
                throw AnonymousClass001.A0P(AbstractC18280lx.A0m(AnonymousClass001.A0e("' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ", sbA0k)));
            }
            if (((Number) context.fold(0, new Function2() { // from class: X.0F5
                public static final InterfaceC880948m A01(InterfaceC880948m interfaceC880948m, InterfaceC880948m interfaceC880948m2) {
                    while (interfaceC880948m != null) {
                        if (interfaceC880948m == interfaceC880948m2 || !(interfaceC880948m instanceof C42841uO)) {
                            return interfaceC880948m;
                        }
                        interfaceC880948m = ((AbstractC879847y) interfaceC880948m).A0J();
                    }
                    return null;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(A00((C0LZ) obj3, this.A00, ((Number) obj2).intValue()));
                }

                public static final int A00(C0LZ c0lz, C09030Hz c09030Hz, int i) {
                    C0LO key = c0lz.getKey();
                    C0LZ c0lz2 = c09030Hz.collectContext.get(key);
                    if (key == InterfaceC880948m.A00) {
                        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c0lz2;
                        InterfaceC880948m interfaceC880948mA01 = A01((InterfaceC880948m) c0lz, interfaceC880948m);
                        if (interfaceC880948mA01 != interfaceC880948m) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ");
                            sbA0k2.append(interfaceC880948mA01);
                            sbA0k2.append(", expected child of ");
                            sbA0k2.append(interfaceC880948m);
                            throw AnonymousClass001.A0Q(".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'", sbA0k2);
                        }
                        if (interfaceC880948m == null) {
                            return i;
                        }
                    } else if (c0lz != c0lz2) {
                        return Integer.MIN_VALUE;
                    }
                    return i + 1;
                }
            })).intValue() != this.collectContextSize) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Flow invariant is violated:\n\t\tFlow was collected in ");
                sbA0k2.append(this.collectContext);
                sbA0k2.append(",\n\t\tbut emission happened in ");
                sbA0k2.append(context);
                throw AnonymousClass001.A0Q(".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead", sbA0k2);
            }
            this.lastEmissionContext = context;
        }
        this.completion_ = interfaceC09350Kg;
        Function3 function3 = C0I2.A00;
        InterfaceC17470kT interfaceC17470kT = this.collector;
        if (interfaceC17470kT == null) {
            C24750yX.A0K(interfaceC17470kT, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
            throw C0RU.createAndThrow();
        }
        Object objInvoke = function3.invoke(interfaceC17470kT, obj, this);
        if (!C24750yX.areEqual(objInvoke, C0AY.A02)) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    @Override // p000X.InterfaceC17470kT
    public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        try {
            Object objA00 = A00(obj, interfaceC09350Kg);
            return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
        } catch (Throwable th) {
            this.lastEmissionContext = new C0I1(interfaceC09350Kg.getContext(), th);
            throw th;
        }
    }

    @Override // p000X.AbstractC09620Lt
    public Object invokeSuspend(Object obj) {
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            InterfaceC09530Lf interfaceC09530Lf = this.lastEmissionContext;
            if (interfaceC09530Lf == null) {
                interfaceC09530Lf = C0AR.A00;
            }
            C0I1 c0i1 = new C0I1();
            c0i1.A01 = interfaceC09530Lf;
            c0i1.A00 = thA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.lastEmissionContext = c0i1;
        }
        InterfaceC09350Kg interfaceC09350Kg = this.completion_;
        if (interfaceC09350Kg != null) {
            interfaceC09350Kg.resumeWith(obj);
        }
        return C0AY.A02;
    }
}
