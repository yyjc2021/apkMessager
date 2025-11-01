package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.1uE */
/* loaded from: classes2.dex */
public abstract class AbstractC42751uE {
    public static final C0AO A00 = new C0AO("NO_THREAD_ELEMENTS");
    public static final Function2 A01 = new C62662sa(2);
    public static final Function2 A02 = new C62662sa(3);
    public static final Function2 A03 = new C62662sa(4);

    public static final Object A00(Object obj, InterfaceC09530Lf interfaceC09530Lf) {
        if (obj == null) {
            obj = A01(interfaceC09530Lf);
        }
        if (obj == 0) {
            return A00;
        }
        if (obj instanceof Integer) {
            return interfaceC09530Lf.fold(new C3IH(interfaceC09530Lf, AnonymousClass001.A01(obj)), A03);
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        C74363az c74363az = (C74363az) ((InterfaceC42761uF) obj);
        ThreadLocal threadLocal = c74363az.A01;
        Object obj2 = threadLocal.get();
        threadLocal.set(c74363az.A00);
        return obj2;
    }

    public static final Object A01(InterfaceC09530Lf interfaceC09530Lf) {
        Object objFold = interfaceC09530Lf.fold(0, A01);
        if (objFold != null) {
            return objFold;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final void A02(Object obj, InterfaceC09530Lf interfaceC09530Lf) {
        if (obj == A00) {
            return;
        }
        if (!(obj instanceof C3IH)) {
            Object objFold = interfaceC09530Lf.fold(null, A02);
            C24750yX.A0K(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((C74363az) ((InterfaceC42761uF) objFold)).A01.set(obj);
            return;
        }
        C3IH c3ih = (C3IH) obj;
        InterfaceC42761uF[] interfaceC42761uFArr = c3ih.A03;
        int length = interfaceC42761uFArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            InterfaceC42761uF interfaceC42761uF = interfaceC42761uFArr[length];
            C24750yX.A0F(interfaceC42761uF);
            ((C74363az) interfaceC42761uF).A01.set(c3ih.A02[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
