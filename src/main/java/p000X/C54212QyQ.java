package p000X;

import android.os.Handler;
import java.nio.ByteBuffer;

/* renamed from: X.QyQ */
/* loaded from: classes10.dex */
public final class C54212QyQ implements C6KZ {
    public QP2 A00;
    public ByteBuffer A01;
    public boolean A02;

    public C54212QyQ() {
        ByteBuffer byteBuffer = C6KZ.A00;
        C24750yX.A0D(byteBuffer);
        this.A01 = byteBuffer;
    }

    @Override // p000X.C6KZ
    public C132246Kc AHR(C132246Kc c132246Kc) {
        C24750yX.A0G(c132246Kc, 0);
        return c132246Kc;
    }

    @Override // p000X.C6KZ
    public ByteBuffer B3i() {
        return this.A01;
    }

    @Override // p000X.C6KZ
    public boolean BV1() {
        return true;
    }

    @Override // p000X.C6KZ
    public boolean BX2() {
        return this.A02;
    }

    @Override // p000X.C6KZ
    public void CkR() {
        this.A02 = true;
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        this.A01 = byteBuffer;
        QP2 qp2 = this.A00;
        if (qp2 != null) {
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            C24750yX.A0C(byteBufferAsReadOnlyBuffer);
            C54003QlR c54003QlR = qp2.A00;
            if (c54003QlR.A03 == null || !byteBufferAsReadOnlyBuffer.hasRemaining()) {
                return;
            }
            C53376QEm c53376QEm = c54003QlR.A03;
            C24750yX.A0F(c53376QEm);
            boolean zIsDirect = byteBufferAsReadOnlyBuffer.isDirect();
            int iRemaining = byteBufferAsReadOnlyBuffer.remaining();
            ByteBuffer byteBufferAllocateDirect = zIsDirect ? ByteBuffer.allocateDirect(iRemaining) : ByteBuffer.allocate(iRemaining);
            byteBufferAllocateDirect.put(byteBufferAsReadOnlyBuffer);
            byteBufferAllocateDirect.flip();
            C52790PtQ c52790PtQ = c53376QEm.A00;
            Handler handler = c52790PtQ.A01;
            if (handler == null) {
                C24750yX.A0O("handler");
                throw C0RU.createAndThrow();
            }
            handler.post(new RunnableC54854RQf(c52790PtQ, byteBufferAllocateDirect));
        }
    }

    @Override // p000X.C6KZ
    public void flush() {
    }

    @Override // p000X.C6KZ
    public void reset() {
    }
}
