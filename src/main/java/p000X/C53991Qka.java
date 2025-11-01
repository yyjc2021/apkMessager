package p000X;

import android.media.MediaCodec;
import android.util.SparseArray;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qka */
/* loaded from: classes10.dex */
public final class C53991Qka {
    public C54715RJw A00;
    public RJy A01;

    public static ByteBuffer A00(C52493PoK c52493PoK) {
        ByteBuffer byteBuffer = c52493PoK.A01;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + 9);
        byteBufferAllocate.put((byte) ((c52493PoK.A00 << 3) | 2));
        int iRemaining = byteBuffer.remaining();
        AbstractC116205dI.A05(C18O.A1T(iRemaining));
        int i = iRemaining;
        int i2 = 0;
        do {
            i2++;
            i >>= 7;
        } while (i != 0);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
        AbstractC116205dI.A06(i2 < 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (byte) (iRemaining & StringTreeSet.OFFSET_BASE_ENCODING);
            iRemaining >>= 7;
            if (iRemaining != 0) {
                i4 |= 128;
            }
            byteBufferAllocate2.put((byte) i4);
        }
        byteBufferAllocate2.flip();
        byteBufferAllocate.put(byteBufferAllocate2);
        byteBufferAllocate.put(byteBuffer.duplicate());
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static void A01(QQC qqc, ByteBuffer byteBuffer) {
        C132756Mc c132756Mc = qqc.A04;
        if (AbstractC57752iI.A00(c132756Mc.A0b, "video/av01") && c132756Mc.A0c.isEmpty() && qqc.A02 == null) {
            qqc.A02 = A03(byteBuffer.duplicate());
        }
    }

    public static boolean A02(InterfaceC164057lV interfaceC164057lV) {
        if ((interfaceC164057lV instanceof Qy8) || (interfaceC164057lV instanceof C54197QyB)) {
            return true;
        }
        if (interfaceC164057lV instanceof C54202QyG) {
            C54202QyG c54202QyG = (C54202QyG) interfaceC164057lV;
            if (c54202QyG.A00 <= KeyPairVersion.UINT32MAX && c54202QyG.A01 <= KeyPairVersion.UINT32MAX) {
                return true;
            }
        }
        if (!(interfaceC164057lV instanceof C54208QyM)) {
            return false;
        }
        int i = ((C54208QyM) interfaceC164057lV).A01;
        return i == 1 || i == 23;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    public static byte[] A03(ByteBuffer byteBuffer) {
        boolean z;
        boolean zA0C;
        int iA03;
        boolean zA0C2;
        int iA032;
        byte bA03;
        byte bA032;
        byte bA033;
        int iRemaining;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            byte b = byteBufferAsReadOnlyBuffer.get();
            int i = (b >> 3) & 15;
            if (((b >> 2) & 1) != 0) {
                byteBufferAsReadOnlyBuffer.get();
            }
            if (((b >> 1) & 1) != 0) {
                int i2 = 0;
                iRemaining = 0;
                do {
                    byte b2 = byteBufferAsReadOnlyBuffer.get();
                    iRemaining |= (b2 & 127) << (i2 * 7);
                    if ((b2 & 128) != 0) {
                        i2++;
                    }
                } while (i2 < 8);
            } else {
                iRemaining = byteBufferAsReadOnlyBuffer.remaining();
            }
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            C52493PoK c52493PoK = new C52493PoK();
            c52493PoK.A00 = i;
            c52493PoK.A01 = byteBufferDuplicate;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t2.add(c52493PoK);
            AbstractC50864Ofz.A1U(byteBufferAsReadOnlyBuffer, iRemaining);
        }
        Iterator it = arrayListA0t2.iterator();
        ByteBuffer byteBufferA00 = null;
        ByteBuffer byteBufferAllocate = null;
        while (it.hasNext()) {
            C52493PoK c52493PoK2 = (C52493PoK) it.next();
            int i3 = c52493PoK2.A00;
            if (i3 == 5) {
                arrayListA0t.add(A00(c52493PoK2));
            } else if (i3 == 1 && byteBufferA00 == null) {
                byteBufferA00 = A00(c52493PoK2);
                byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.put((byte) -127);
                int iA033 = 0;
                boolean zA1Z = false;
                int i4 = 0;
                boolean zA0C3 = false;
                int i5 = 0;
                int iA034 = 0;
                ?? r25 = 0;
                boolean zA0C4 = false;
                boolean zA0C5 = false;
                boolean zA0C6 = false;
                try {
                    AbstractC116205dI.A05(AnonymousClass001.A1P(c52493PoK2.A00, 1));
                    ByteBuffer byteBuffer2 = c52493PoK2.A01;
                    byte[] bArr = new byte[byteBuffer2.remaining()];
                    byteBuffer2.asReadOnlyBuffer().get(bArr);
                    C133336Oj c133336Oj = new C133336Oj(bArr);
                    iA034 = c133336Oj.A03(3);
                    c133336Oj.A05();
                    boolean zA0C7 = c133336Oj.A0C();
                    if (zA0C7) {
                        iA03 = c133336Oj.A03(5);
                        zA0C2 = false;
                        iA032 = 0;
                    } else {
                        if (c133336Oj.A0C()) {
                            if (AbstractC50865Og0.A1Z(c133336Oj, 64)) {
                                int i6 = 0;
                                while (!c133336Oj.A0C()) {
                                    i6++;
                                }
                                if (i6 < 32) {
                                    c133336Oj.A07(i6);
                                }
                            }
                            zA0C = c133336Oj.A0C();
                            if (zA0C) {
                                c133336Oj.A07(47);
                            }
                        } else {
                            zA0C = false;
                        }
                        zA0C3 = c133336Oj.A0C();
                        int iA035 = c133336Oj.A03(5);
                        iA03 = 0;
                        zA0C2 = false;
                        iA032 = 0;
                        for (int i7 = 0; i7 <= iA035; i7++) {
                            c133336Oj.A07(12);
                            if (i7 == 0) {
                                iA03 = c133336Oj.A03(5);
                                if (iA03 > 7) {
                                    zA0C2 = c133336Oj.A0C();
                                }
                            } else if (c133336Oj.A03(5) > 7) {
                                c133336Oj.A05();
                            }
                            if (zA0C) {
                                c133336Oj.A05();
                            }
                            if (zA0C3 && c133336Oj.A0C()) {
                                if (i7 == 0) {
                                    iA032 = c133336Oj.A03(4);
                                } else {
                                    c133336Oj.A07(4);
                                }
                            }
                        }
                    }
                    AbstractC50867Og2.A0r(c133336Oj);
                    if (!zA0C7 ? c133336Oj.A0C() : false) {
                        c133336Oj.A07(4);
                        c133336Oj.A07(3);
                    }
                    c133336Oj.A07(3);
                    if (!zA0C7) {
                        boolean zA1Z2 = AbstractC50865Og0.A1Z(c133336Oj, 4);
                        if (zA1Z2) {
                            c133336Oj.A07(2);
                        }
                        if ((c133336Oj.A0C() ? true : c133336Oj.A0C()) && !c133336Oj.A0C()) {
                            c133336Oj.A05();
                        }
                        if (zA1Z2) {
                            c133336Oj.A03(3);
                        }
                    }
                    i5 = iA03;
                    r25 = zA0C2;
                    i4 = iA032;
                    zA1Z = AbstractC50865Og0.A1Z(c133336Oj, 3);
                    if (iA034 == 2 && zA1Z) {
                        zA0C6 = c133336Oj.A0C();
                    }
                    zA0C = iA034 != 1 ? c133336Oj.A0C() : false;
                    if (c133336Oj.A0C()) {
                        bA03 = (byte) c133336Oj.A03(8);
                        bA032 = (byte) c133336Oj.A03(8);
                        bA033 = (byte) c133336Oj.A03(8);
                    } else {
                        bA03 = 0;
                        bA032 = 0;
                        bA033 = 0;
                    }
                    if (zA0C) {
                        c133336Oj.A05();
                    } else if (bA03 != 1 || bA032 != 13 || bA033 != 0) {
                        c133336Oj.A05();
                        if (iA034 == 0) {
                            zA0C4 = true;
                            zA0C5 = true;
                        } else if (iA034 != 1) {
                            if (zA0C6) {
                                zA0C4 = c133336Oj.A0C();
                                if (zA0C4) {
                                    zA0C5 = c133336Oj.A0C();
                                }
                            } else {
                                zA0C4 = true;
                            }
                        }
                        if (zA0C4 && zA0C5) {
                            iA033 = c133336Oj.A03(2);
                        }
                    }
                    c133336Oj.A05();
                    z = true;
                } catch (AbstractC52291Pjy unused) {
                    z = false;
                }
                if (!z) {
                    throw AnonymousClass001.A0R(String.valueOf("No sequence header available."));
                }
                byteBufferAllocate.put((byte) ((iA034 << 5) | i5));
                byteBufferAllocate.put((byte) ((zA0C5 ? 4 : 0) | (r25 > 0 ? 128 : 0) | (zA1Z ? 64 : 0) | (zA0C6 ? 32 : 0) | (zA0C ? 16 : 0) | (zA0C4 ? 8 : 0) | iA033));
                byteBufferAllocate.put((byte) ((zA0C3 ? 16 : 0) | (zA0C3 ? i4 & 15 : 0)));
                byteBufferAllocate.flip();
            }
        }
        AbstractC116205dI.A03(byteBufferA00, "No sequence header available.");
        ByteBuffer byteBufferA02 = AbstractC53810Qbk.A02(byteBufferA00, AbstractC53810Qbk.A02((ByteBuffer[]) arrayListA0t.toArray(new ByteBuffer[0])));
        AbstractC116205dI.A03(byteBufferAllocate, "csdHeader is null.");
        return AbstractC53810Qbk.A02(byteBufferAllocate, byteBufferA02).array();
    }

    public Integer A04(C132756Mc c132756Mc) {
        int i;
        RJy rJy = this.A01;
        if (rJy != null) {
            ImmutableList immutableList = RJy.A09;
            C54017Qlx c54017Qlx = rJy.A03;
            int i2 = rJy.A00;
            rJy.A00 = i2 + 1;
            QQC qqc = new QQC(c132756Mc, i2, false);
            List list = c54017Qlx.A0E;
            list.add(qqc);
            Collections.sort(list, new C50913Ogt(23));
            rJy.A07.add(qqc);
            i = qqc.A03;
        } else {
            C54715RJw c54715RJw = this.A00;
            if (c54715RJw == null) {
                return null;
            }
            C53513QKy c53513QKy = c54715RJw.A01;
            int i3 = c53513QKy.A01;
            c53513QKy.A01 = i3 + 1;
            QQC qqc2 = new QQC(c132756Mc, i3, c53513QKy.A0D);
            c53513QKy.A0B.add(qqc2);
            if (AbstractC116985ea.A09(c132756Mc.A0b)) {
                c53513QKy.A09 = qqc2;
            }
            SparseArray sparseArray = c54715RJw.A00;
            i = qqc2.A03;
            sparseArray.append(i, qqc2);
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A05(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws C52302PkG, IOException, NumberFormatException {
        long j;
        C24750yX.A0G(bufferInfo, 2);
        int i2 = bufferInfo.flags;
        boolean zA1V = AbstractC165627oS.A1V(i2 & 1);
        int i3 = zA1V;
        if ((i2 & 4) == 4) {
            i3 = (zA1V ? 1 : 0) | 4;
        }
        QJF qjf = new QJF(bufferInfo.presentationTimeUs, bufferInfo.size, i3);
        RJy rJy = this.A01;
        if (rJy != null) {
            QQC qqc = (QQC) rJy.A07.get(i);
            try {
                if (rJy.A06.contains(qqc)) {
                    AbstractC116205dI.A01(null);
                    throw C0RU.createAndThrow();
                }
                C54017Qlx c54017Qlx = rJy.A03;
                A01(qqc, byteBuffer);
                qqc.A01(qjf, byteBuffer);
                C54017Qlx.A04(c54017Qlx, qqc);
                boolean zContains = c54017Qlx.A0E.contains(qqc);
                long j2 = qjf.A02;
                if (zContains && c54017Qlx.A0G && j2 - c54017Qlx.A02 >= 1000000) {
                    C54017Qlx.A03(c54017Qlx);
                    c54017Qlx.A02 = j2;
                }
            } catch (IOException e) {
                C52302PkG c52302PkG = C52302PkG.$redex_init_class;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to write sample for presentationTimeUs=");
                sbA0k.append(qjf.A02);
                sbA0k.append(", size=");
                throw new C52302PkG(AbstractC93734aB.A1A(sbA0k, qjf.A01), e);
            }
        }
        C54715RJw c54715RJw = this.A00;
        if (c54715RJw != null) {
            try {
                C53513QKy c53513QKy = c54715RJw.A01;
                QQC qqc2 = (QQC) c54715RJw.A00.get(i);
                A01(qqc2, byteBuffer);
                if (!c53513QKy.A0C) {
                    WritableByteChannel writableByteChannel = c53513QKy.A0A;
                    writableByteChannel.write(AbstractC54089QoR.A04());
                    writableByteChannel.write(AbstractC54089QoR.A09(c53513QKy.A08, c53513QKy.A0B, 1, true));
                    c53513QKy.A0C = true;
                }
                QQC qqc3 = c53513QKy.A09;
                if (qqc3 != null) {
                    if (qqc2.equals(qqc3) && qqc2.A01 && (qjf.A00 & 1) > 0) {
                        Deque deque = qqc2.A05;
                        Object objPeekFirst = deque.peekFirst();
                        AbstractC116205dI.A01(objPeekFirst);
                        Object objPeekLast = deque.peekLast();
                        AbstractC116205dI.A01(objPeekLast);
                        j = ((QJF) objPeekLast).A02 - ((QJF) objPeekFirst).A02;
                    }
                    qqc2.A01(qjf, byteBuffer);
                    Deque deque2 = qqc2.A05;
                    Object objPeekFirst2 = deque2.peekFirst();
                    AbstractC116205dI.A01(objPeekFirst2);
                    Object objPeekLast2 = deque2.peekLast();
                    AbstractC116205dI.A01(objPeekLast2);
                    long j3 = c53513QKy.A04;
                    long j4 = ((QJF) objPeekFirst2).A02;
                    c53513QKy.A04 = Math.min(j3, j4);
                    c53513QKy.A03 = Math.max(c53513QKy.A03, ((QJF) objPeekLast2).A02 - j4);
                }
                j = c53513QKy.A03;
                if (j >= c53513QKy.A02) {
                    C53513QKy.A00(c53513QKy);
                }
                qqc2.A01(qjf, byteBuffer);
                Deque deque22 = qqc2.A05;
                Object objPeekFirst22 = deque22.peekFirst();
                AbstractC116205dI.A01(objPeekFirst22);
                Object objPeekLast22 = deque22.peekLast();
                AbstractC116205dI.A01(objPeekLast22);
                long j32 = c53513QKy.A04;
                long j42 = ((QJF) objPeekFirst22).A02;
                c53513QKy.A04 = Math.min(j32, j42);
                c53513QKy.A03 = Math.max(c53513QKy.A03, ((QJF) objPeekLast22).A02 - j42);
            } catch (IOException e2) {
                C52302PkG c52302PkG2 = C52302PkG.$redex_init_class;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Failed to write sample for presentationTimeUs=");
                sbA0k2.append(qjf.A02);
                sbA0k2.append(", size=");
                throw new C52302PkG(AbstractC93734aB.A1A(sbA0k2, qjf.A01), e2);
            }
        }
    }

    public void A06(InterfaceC164057lV interfaceC164057lV) {
        RJy rJy = this.A01;
        if (rJy != null) {
            AbstractC116205dI.A07(A02(interfaceC164057lV), "Unsupported metadata");
            rJy.A02.A00(interfaceC164057lV);
        }
        C54715RJw c54715RJw = this.A00;
        if (c54715RJw != null) {
            AbstractC116205dI.A07(A02(interfaceC164057lV), "Unsupported metadata");
            c54715RJw.A02.A00(interfaceC164057lV);
        }
    }
}
