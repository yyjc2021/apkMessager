package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.2sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62662sa implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f186$t;

    public C62662sa(int i) {
        this.f186$t = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        if (r0 == 0) goto L26;
     */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue;
        Number number;
        Object obj3 = obj;
        switch (this.f186$t) {
            case 0:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 1:
                return ((InterfaceC09530Lf) obj).plus((InterfaceC09530Lf) obj2);
            case 2:
                obj3 = obj;
                if (obj2 instanceof InterfaceC42761uF) {
                    if ((obj instanceof Integer) && (number = (Number) obj) != null) {
                        iIntValue = number.intValue();
                        break;
                    } else {
                        iIntValue = 1;
                    }
                    return Integer.valueOf(iIntValue + 1);
                }
                return obj3;
            case 3:
                if (obj == null) {
                    if (obj2 instanceof InterfaceC42761uF) {
                        return obj2;
                    }
                    return null;
                }
                return obj3;
            case 4:
                C3IH c3ih = (C3IH) obj;
                C0LZ c0lz = (C0LZ) obj2;
                obj3 = c3ih;
                if (c0lz instanceof InterfaceC42761uF) {
                    InterfaceC42761uF interfaceC42761uF = (InterfaceC42761uF) c0lz;
                    C74363az c74363az = (C74363az) interfaceC42761uF;
                    ThreadLocal threadLocal = c74363az.A01;
                    Object obj4 = threadLocal.get();
                    threadLocal.set(c74363az.A00);
                    Object[] objArr = c3ih.A02;
                    int i = c3ih.A00;
                    objArr[i] = obj4;
                    InterfaceC42761uF[] interfaceC42761uFArr = c3ih.A03;
                    c3ih.A00 = i + 1;
                    interfaceC42761uFArr[i] = interfaceC42761uF;
                    return c3ih;
                }
                return obj3;
            default:
                return null;
        }
    }
}
