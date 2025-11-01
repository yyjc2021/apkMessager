package p000X;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class SH7 extends C58363TBp implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        U86[] u86ArrA0A = TW3.A0A(SH9.class, byteBuffer, i, 0);
        if (u86ArrA0A != null) {
            this.A00 = AnonymousClass001.A0v(Arrays.asList(u86ArrA0A));
        }
        this.A01 = (Se1[]) TW3.A0A(SH8.class, byteBuffer, i, 1);
    }
}
