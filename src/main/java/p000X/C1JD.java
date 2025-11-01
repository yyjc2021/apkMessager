package p000X;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* renamed from: X.1JD */
/* loaded from: classes2.dex */
public final class C1JD extends AbstractC63062tG implements Serializable {
    public static final long serialVersionUID = 0;
    public final byte[] bytes;

    public C1JD(byte[] bytes) {
        if (bytes != null) {
            this.bytes = bytes;
        } else {
            Preconditions.checkNotNull(bytes);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC63062tG
    public long A03() {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        boolean z = length >= 8;
        if (!z) {
            Preconditions.checkState(z, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", length);
            throw C0RU.createAndThrow();
        }
        long j = bArr[0] & 255;
        for (int i = 1; i < Math.min(length, 8); i++) {
            j |= (bArr[i] & 255) << (i * 8);
        }
        return j;
    }

    @Override // p000X.AbstractC63062tG
    public byte[] A05() {
        return this.bytes;
    }

    @Override // p000X.AbstractC63062tG
    public byte[] A06() {
        return (byte[]) this.bytes.clone();
    }
}
