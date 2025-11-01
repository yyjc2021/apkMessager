package p000X;

import com.facebook.cameracore.util.Reference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.A9u, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21138A9u implements Reference {
    public final C21139A9v A00;
    public final AtomicBoolean A01 = AbstractC93744aC.A10();

    public C21138A9u(C21139A9v c21139A9v) {
        this.A00 = c21139A9v;
    }

    public void finalize() {
        int iA03 = C0DX.A03(465989821);
        if (!this.A01.getAndSet(true)) {
            this.A00.release();
        }
        C0DX.A09(-1517778531, iA03);
    }

    @Override // com.facebook.cameracore.util.Reference
    public Object get() {
        if (this.A01.get()) {
            throw AnonymousClass001.A0P("Accessing released reference.");
        }
        return this.A00.get();
    }

    @Override // com.facebook.cameracore.util.Reference
    public void release() {
        if (this.A01.getAndSet(true)) {
            throw AnonymousClass001.A0P("Reference was already released.");
        }
        this.A00.release();
    }
}
