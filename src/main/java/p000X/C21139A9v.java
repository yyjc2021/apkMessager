package p000X;

import com.facebook.cameracore.util.Reference;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.A9v */
/* loaded from: classes5.dex */
public final class C21139A9v implements Reference {
    public InterfaceC21933Acs A00;
    public Object A01;
    public final AtomicInteger A02 = new AtomicInteger(1);

    public C21139A9v(Reference reference) {
        this.A01 = reference.get();
        this.A00 = new C21141A9x(reference, this);
    }

    public C21138A9u A00() {
        int i = 0;
        do {
            AtomicInteger atomicInteger = this.A02;
            int i2 = atomicInteger.get();
            if (i2 == 0) {
                throw AnonymousClass001.A0P("Trying to lock already released reference.");
            }
            if (atomicInteger.compareAndSet(i2, i2 + 1)) {
                return new C21138A9u(this);
            }
            i++;
        } while (i < 10);
        throw AnonymousClass001.A0T("WTF: Could not lock the reference after multiple tries.");
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1290544555);
        if (this.A02.getAndSet(0) > 0) {
            this.A00.COk(this, this.A01);
        }
        C0DX.A09(-2045950564, iA03);
    }

    @Override // com.facebook.cameracore.util.Reference
    public Object get() {
        if (this.A02.get() > 0) {
            return this.A01;
        }
        throw AnonymousClass001.A0P("Accessing released reference.");
    }

    @Override // com.facebook.cameracore.util.Reference
    public void release() {
        int i = 0;
        do {
            AtomicInteger atomicInteger = this.A02;
            int i2 = atomicInteger.get();
            if (i2 == 0) {
                throw AnonymousClass001.A0P("Too many calls to CountedReference#release");
            }
            if (atomicInteger.compareAndSet(i2, i2 - 1)) {
                if (i2 == 1) {
                    this.A00.COk(this, this.A01);
                    return;
                }
                return;
            }
            i++;
        } while (i < 10);
        throw AnonymousClass001.A0T("WTF: Could not release the reference after multiple tries.");
    }

    public C21139A9v(InterfaceC21933Acs interfaceC21933Acs, Object obj) {
        this.A01 = obj;
        this.A00 = interfaceC21933Acs;
    }
}
