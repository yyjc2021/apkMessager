package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.Arrays;

/* renamed from: X.1JC */
/* loaded from: classes2.dex */
public final class C1JC extends L78 {
    public boolean A00;
    public final ByteBuffer A01;
    public final MessageDigest A02;
    public final int A03;

    public C1JC(MessageDigest digest, int bytes) {
        this();
        this.A02 = digest;
        this.A03 = bytes;
    }

    @NeverInline
    private void A07(byte[] b, int off, int len) {
        boolean z = !this.A00;
        if (z) {
            this.A02.update(b, off, len);
        } else {
            Preconditions.checkState(z, "Cannot re-use a Hasher after calling hash() on it");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.L78
    public void A02(byte[] bytes) {
        if (bytes != null) {
            A07(bytes, 0, bytes.length);
        } else {
            Preconditions.checkNotNull(bytes);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.L78
    public AbstractC63062tG A03() {
        boolean z = !this.A00;
        if (!z) {
            Preconditions.checkState(z, "Cannot re-use a Hasher after calling hash() on it");
            throw C0RU.createAndThrow();
        }
        this.A00 = true;
        int i = this.A03;
        MessageDigest messageDigest = this.A02;
        int digestLength = messageDigest.getDigestLength();
        byte[] bArrDigest = messageDigest.digest();
        if (i != digestLength) {
            bArrDigest = Arrays.copyOf(bArrDigest, i);
        }
        return new C1JD(bArrDigest);
    }

    @Override // p000X.L78
    public /* bridge */ /* synthetic */ void A04(byte b) {
        boolean z = !this.A00;
        if (z) {
            this.A02.update(b);
        } else {
            Preconditions.checkState(z, "Cannot re-use a Hasher after calling hash() on it");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.L78
    public void A05(long l) {
        ByteBuffer byteBuffer = this.A01;
        byteBuffer.putLong(l);
        try {
            A07(byteBuffer.array(), 0, 8);
        } finally {
            byteBuffer.clear();
        }
    }

    @Override // p000X.L78
    public void A06(byte[] bytes, int off, int len) {
        Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        A07(bytes, off, len);
    }

    public C1JC() {
        this.A01 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }
}
