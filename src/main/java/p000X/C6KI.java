package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6KI, reason: invalid class name */
/* loaded from: classes4.dex */
public class C6KI extends AbstractC50902Ogg {
    public static final C6KI $redex_init_class = null;
    public long A00;
    public ByteBuffer A01;
    public ByteBuffer A02;
    public boolean A03;
    public final int A04;
    public final C6KJ A05 = new C6KJ();

    static {
        C115885cg.A00("media3.decoder");
    }

    public C6KI(int i) {
        this.A04 = i;
    }

    public void A01() {
        super.A00 = 0;
        ByteBuffer byteBuffer = this.A01;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.A02;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.A03 = false;
    }

    public final void A02() {
        ByteBuffer byteBuffer = this.A01;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.A02;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public void A03(int i) {
        ByteBuffer byteBufferAllocateDirect;
        ByteBuffer byteBuffer = this.A01;
        if (byteBuffer == null) {
            int i2 = this.A04;
            if (i2 == 1) {
                byteBufferAllocateDirect = ByteBuffer.allocate(i);
            } else {
                if (i2 != 2) {
                    throw new C52325Pkg(0, i);
                }
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
            }
        } else {
            int iCapacity = byteBuffer.capacity();
            int iPosition = byteBuffer.position();
            int i3 = i + iPosition;
            if (iCapacity >= i3) {
                this.A01 = byteBuffer;
                return;
            }
            int i4 = this.A04;
            if (i4 == 1) {
                byteBufferAllocateDirect = ByteBuffer.allocate(i3);
            } else {
                if (i4 != 2) {
                    ByteBuffer byteBuffer2 = this.A01;
                    throw new C52325Pkg(byteBuffer2 == null ? 0 : byteBuffer2.capacity(), i3);
                }
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
            }
            byteBufferAllocateDirect.order(byteBuffer.order());
            if (iPosition > 0) {
                byteBuffer.flip();
                byteBufferAllocateDirect.put(byteBuffer);
            }
        }
        this.A01 = byteBufferAllocateDirect;
    }
}
