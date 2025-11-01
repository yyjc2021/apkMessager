package p000X;

import com.google.common.collect.Cut;
import com.google.common.collect.Range;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Qlx */
/* loaded from: classes10.dex */
public final class C54017Qlx {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public Range A08;
    public InterfaceC56073RvN A09;
    public C52415Pmw A0A;
    public QO5 A0B;
    public FileChannel A0C;
    public List A0D;
    public List A0E;
    public AtomicBoolean A0F;
    public boolean A0G;

    private void A00(long j) throws IOException {
        if (this.A0G) {
            return;
        }
        long j2 = this.A03;
        long j3 = j2 + j;
        long j4 = this.A04;
        if (j3 >= j4) {
            A02(Math.max(j4 + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, AnonymousClass001.A07(this.A08.upperBound.A01())), AbstractC54089QoR.A09(this.A0B, this.A0E, this.A01, false));
        }
    }

    private void A01(long j) throws IOException {
        FileChannel fileChannel = this.A0C;
        fileChannel.position(this.A05 + 8);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j);
        byteBufferAllocate.flip();
        fileChannel.write(byteBufferAllocate);
    }

    private void A02(long j, ByteBuffer byteBuffer) throws IOException {
        AbstractC116205dI.A06(C18O.A1S((j > AnonymousClass001.A07(this.A08.upperBound.A01()) ? 1 : (j == AnonymousClass001.A07(this.A08.upperBound.A01()) ? 0 : -1))));
        AbstractC116205dI.A06(j >= this.A04);
        FileChannel fileChannel = this.A0C;
        fileChannel.position(j);
        fileChannel.write(AbstractC53810Qbk.A00("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.A04 = j2;
        A01(j2 - this.A05);
        this.A08 = new Range(new Cut.BelowValue(Long.valueOf(j)), new Cut.AboveValue(Long.valueOf(j + byteBuffer.remaining())));
    }

    public static void A03(C54017Qlx c54017Qlx) {
        ByteBuffer byteBufferA09 = AbstractC54089QoR.A09(c54017Qlx.A0B, c54017Qlx.A0E, c54017Qlx.A01, false);
        int iRemaining = byteBufferA09.remaining();
        long jRemaining = byteBufferA09.remaining() + 8;
        long j = c54017Qlx.A06;
        long j2 = c54017Qlx.A07;
        if (jRemaining <= j - j2) {
            FileChannel fileChannel = c54017Qlx.A0C;
            fileChannel.position(j2);
            fileChannel.write(byteBufferA09);
            fileChannel.write(AbstractC53810Qbk.A00("free", ByteBuffer.allocate((int) ((c54017Qlx.A06 - fileChannel.position()) - 8))));
        } else {
            c54017Qlx.A0G = false;
            long j3 = c54017Qlx.A03;
            c54017Qlx.A04 = j3;
            FileChannel fileChannel2 = c54017Qlx.A0C;
            fileChannel2.position(j3);
            fileChannel2.write(byteBufferA09);
            long j4 = c54017Qlx.A04;
            Long lValueOf = Long.valueOf(j4);
            Long lValueOf2 = Long.valueOf(j4 + iRemaining);
            Range range = Range.A00;
            c54017Qlx.A08 = new Range(new Cut.BelowValue(lValueOf), new Cut.AboveValue(lValueOf2));
            fileChannel2.write(AbstractC53810Qbk.A00("free", ByteBuffer.allocate((int) ((c54017Qlx.A06 - c54017Qlx.A07) - 8))), c54017Qlx.A07);
        }
        c54017Qlx.A01(c54017Qlx.A03 - c54017Qlx.A05);
    }

    public static void A04(C54017Qlx c54017Qlx, QQC qqc) {
        Deque deque = qqc.A06;
        int size = deque.size();
        Deque deque2 = qqc.A05;
        AbstractC116205dI.A06(AnonymousClass001.A1P(size, deque2.size()));
        if (deque2.isEmpty()) {
            return;
        }
        if (!c54017Qlx.A0F.getAndSet(true)) {
            FileChannel fileChannel = c54017Qlx.A0C;
            fileChannel.position(0L);
            fileChannel.write(AbstractC54089QoR.A04());
            int i = c54017Qlx.A00;
            if (i > 0) {
                c54017Qlx.A07 = fileChannel.position();
                fileChannel.write(AbstractC53810Qbk.A00("free", ByteBuffer.allocate(i)));
                c54017Qlx.A06 = fileChannel.position();
            }
            c54017Qlx.A05 = fileChannel.position();
            ByteBuffer byteBufferA10 = AbstractC50865Og0.A10(16, 1);
            AbstractC50866Og1.A1R("mdat", byteBufferA10);
            byteBufferA10.putLong(16L);
            byteBufferA10.flip();
            fileChannel.write(byteBufferA10);
            long j = c54017Qlx.A05 + 16;
            c54017Qlx.A03 = j;
            if (c54017Qlx.A0G) {
                j = Long.MAX_VALUE;
            }
            c54017Qlx.A04 = j;
        }
        long jLimit = 0;
        while (deque.iterator().hasNext()) {
            jLimit += ((Buffer) r6.next()).limit();
        }
        c54017Qlx.A00(jLimit);
        AbstractC50863Ofy.A1E(c54017Qlx.A03, qqc.A07);
        C18N.A1S(qqc.A08, deque2.size());
        do {
            QJF qjf = (QJF) deque2.removeFirst();
            ByteBuffer byteBufferCj6 = (ByteBuffer) deque.removeFirst();
            if (AbstractC53809Qbj.A02(qqc.A04)) {
                byteBufferCj6 = c54017Qlx.A09.Cj6(c54017Qlx.A0A, byteBufferCj6);
                qjf = new QJF(qjf.A02, byteBufferCj6.remaining(), qjf.A00);
            }
            c54017Qlx.A00(byteBufferCj6.remaining());
            c54017Qlx.A03 = c54017Qlx.A03 + c54017Qlx.A0C.write(byteBufferCj6, r2);
            c54017Qlx.A0A.A00.clear();
            qqc.A09.add(qjf);
        } while (!deque2.isEmpty());
        AbstractC116205dI.A06(c54017Qlx.A03 <= c54017Qlx.A04);
    }

    public void A05() throws IOException {
        if (this.A0G) {
            A03(this);
            return;
        }
        ByteBuffer byteBufferA09 = AbstractC54089QoR.A09(this.A0B, this.A0E, this.A01, false);
        int iRemaining = byteBufferA09.remaining();
        long j = this.A04;
        long j2 = this.A03;
        long j3 = iRemaining + 8;
        if (j - j2 < j3) {
            A02(AnonymousClass001.A07(this.A08.upperBound.A01()) + j3, byteBufferA09);
            long j4 = this.A04;
            j2 = this.A03;
            AbstractC116205dI.A06(C18O.A1S(((j4 - j2) > j3 ? 1 : ((j4 - j2) == j3 ? 0 : -1))));
        }
        FileChannel fileChannel = this.A0C;
        fileChannel.position(j2);
        fileChannel.write(byteBufferA09);
        long j5 = iRemaining + j2;
        long jA07 = AnonymousClass001.A07(this.A08.upperBound.A01()) - j5;
        AbstractC116205dI.A06(jA07 < 2147483647L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt((int) jA07);
        AbstractC50866Og1.A1R("free", byteBufferAllocate);
        byteBufferAllocate.flip();
        fileChannel.write(byteBufferAllocate);
        this.A04 = j2;
        A01(j2 - this.A05);
        this.A08 = new Range(new Cut.BelowValue(Long.valueOf(j2)), new Cut.AboveValue(Long.valueOf(byteBufferA09.limit() + j2)));
        fileChannel.truncate(j5);
    }
}
