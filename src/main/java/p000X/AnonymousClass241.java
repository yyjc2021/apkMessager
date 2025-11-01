package p000X;

import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.241 */
/* loaded from: classes2.dex */
public final class AnonymousClass241 extends C3CU {
    public final AtomicBoolean A00;

    public AnonymousClass241() {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.A00 = atomicBoolean;
        C272118f.A01(131081);
        atomicBoolean.set(((C4BJ) C272118f.A01(66262)).BYw());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0014, code lost:
    
        if (r4.A00.get() != false) goto L20;
     */
    @Override // p000X.C3CU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(AnonymousClass258 anonymousClass258) {
        EnumSet enumSet = anonymousClass258.A01.A06;
        if (!enumSet.contains(AnonymousClass244.A0S)) {
            if (!enumSet.contains(AnonymousClass244.A0T) || !this.A00.get()) {
                return true;
            }
            anonymousClass258.A00.cancel(false);
            return false;
        }
    }
}
