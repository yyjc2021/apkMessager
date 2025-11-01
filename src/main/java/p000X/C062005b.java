package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.05b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062005b implements AnonymousClass101 {
    public int A00;

    @Override // p000X.AnonymousClass101
    public void DM7(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.A00);
    }

    public String toString() {
        return String.valueOf(this.A00);
    }

    @Override // p000X.AnonymousClass101
    public void Cko(ByteBuffer byteBuffer) {
        this.A00 = byteBuffer.getInt();
    }
}
