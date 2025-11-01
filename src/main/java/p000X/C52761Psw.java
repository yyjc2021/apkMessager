package p000X;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Psw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52761Psw {
    public InterfaceC55770Rp5 A00;
    public AtomicBoolean A01;

    public InterfaceC55963RtL A00(Object... objArr) {
        Constructor constructorAg7;
        AtomicBoolean atomicBoolean = this.A01;
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                constructorAg7 = null;
            } else {
                try {
                    constructorAg7 = this.A00.Ag7();
                } catch (ClassNotFoundException unused) {
                    atomicBoolean.set(true);
                } catch (Exception e) {
                    throw C18N.A0r("Error instantiating extension", e);
                }
            }
        }
        if (constructorAg7 == null) {
            return null;
        }
        try {
            return (InterfaceC55963RtL) constructorAg7.newInstance(objArr);
        } catch (Exception e2) {
            throw AbstractC50863Ofy.A0h("Unexpected error creating extractor", e2);
        }
    }
}
