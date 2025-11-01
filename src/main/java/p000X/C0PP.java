package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import redex.C$StoreFenceHelper;

/* renamed from: X.0PP */
/* loaded from: classes.dex */
public final class C0PP implements InterfaceC09350Kg, C0Mb {
    public static final AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(C0PP.class, Object.class, "result");
    public InterfaceC09350Kg A00;
    public volatile Object result;

    public C0PP(InterfaceC09350Kg interfaceC09350Kg) {
        C0AY c0ay = C0AY.A04;
        this.A00 = interfaceC09350Kg;
        this.result = c0ay;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00() throws Throwable {
        Object obj = this.result;
        C0AY c0ay = C0AY.A04;
        if (obj == c0ay) {
            if (!AnonymousClass068.A00(this, c0ay, C0AY.A02, A01)) {
                obj = this.result;
                if (obj != C0AY.A03) {
                    if (obj instanceof C0AK) {
                        throw ((C0AK) obj).exception;
                    }
                    return obj;
                }
            }
        } else if (obj != C0AY.A03) {
        }
        return C0AY.A02;
    }

    @Override // p000X.C0Mb
    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A00.getContext();
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            C0AY c0ay = C0AY.A04;
            if (obj2 != c0ay) {
                C0AY c0ay2 = C0AY.A02;
                if (obj2 != c0ay2) {
                    throw AnonymousClass001.A0P("Already resumed");
                }
                if (AnonymousClass068.A00(this, c0ay2, C0AY.A03, A01)) {
                    this.A00.resumeWith(obj);
                    return;
                }
            } else if (AnonymousClass068.A00(this, c0ay, obj, A01)) {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SafeContinuation for ");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
