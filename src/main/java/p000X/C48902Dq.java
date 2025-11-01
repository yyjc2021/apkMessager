package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.2Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48902Dq implements InterfaceC09790Ms {
    public static int A00 = 16384;
    public static final C48902Dq A01 = new C48902Dq();
    public static final ThreadLocal A02 = new ThreadLocal() { // from class: X.2Dr
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return ByteBuffer.allocate(C48902Dq.A00);
        }
    };

    @Override // p000X.InterfaceC09790Ms
    public /* bridge */ /* synthetic */ Object A3k() {
        return A02.get();
    }

    @Override // p000X.InterfaceC09790Ms
    public /* bridge */ /* synthetic */ boolean Cmm(Object obj) {
        return true;
    }
}
