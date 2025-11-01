package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.2Du */
/* loaded from: classes2.dex */
public abstract class AbstractC48942Du {
    public static final InterfaceC09790Ms A00(C4E1 c4e1, boolean z) {
        C24750yX.A0G(c4e1, 0);
        if (z) {
            C48902Dq c48902Dq = C48902Dq.A01;
            C24750yX.A0D(c48902Dq);
            return c48902Dq;
        }
        int i = c4e1.A01.A04.A00;
        AnonymousClass065 anonymousClass065 = new AnonymousClass065(i);
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C48902Dq.A00);
            C24750yX.A0C(byteBufferAllocate);
            anonymousClass065.Cmm(byteBufferAllocate);
        }
        return anonymousClass065;
    }
}
