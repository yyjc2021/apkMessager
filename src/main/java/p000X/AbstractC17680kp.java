package p000X;

import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17680kp {
    public static final AtomicReference A00 = new AtomicReference();

    public static void A00(InterfaceC21510rm interfaceC21510rm) {
        AtomicReference atomicReference;
        InterfaceC21510rm[] interfaceC21510rmArr;
        InterfaceC21510rm[] interfaceC21510rmArr2;
        do {
            atomicReference = A00;
            interfaceC21510rmArr = (InterfaceC21510rm[]) atomicReference.get();
            if (interfaceC21510rmArr == null) {
                interfaceC21510rmArr2 = new InterfaceC21510rm[]{interfaceC21510rm};
            } else {
                int length = interfaceC21510rmArr.length;
                interfaceC21510rmArr2 = new InterfaceC21510rm[length + 1];
                System.arraycopy(interfaceC21510rmArr, 0, interfaceC21510rmArr2, 0, length);
                interfaceC21510rmArr2[length] = interfaceC21510rm;
            }
        } while (!AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, interfaceC21510rmArr, interfaceC21510rmArr2));
    }

    public static void A01(Throwable th) {
        InterfaceC21510rm[] interfaceC21510rmArrA1Y = AnonymousClass001.A1Y(A00);
        if (interfaceC21510rmArrA1Y != null) {
            for (InterfaceC21510rm interfaceC21510rm : interfaceC21510rmArrA1Y) {
                interfaceC21510rm.C7s(th);
            }
        }
    }
}
