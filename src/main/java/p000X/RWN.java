package p000X;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RWN implements Runnable {
    public static final String __redex_internal_original_name = "IOLinkPipeline$receiveHandler$1";
    public final /* synthetic */ C53999QlK A00;

    public RWN(C53999QlK c53999QlK) {
        this.A00 = c53999QlK;
    }

    public static final void A00(ByteBuffer byteBuffer) throws C52290Pjx {
        ByteBuffer byteBufferDuplicate;
        if (byteBuffer.position() == byteBuffer.limit()) {
            byteBuffer.limit(0);
        }
        if (byteBuffer.limit() == byteBuffer.capacity()) {
            if (byteBuffer.remaining() > byteBuffer.capacity() / 2) {
                byteBufferDuplicate = ByteBuffer.allocateDirect(byteBuffer.remaining());
                try {
                    byteBufferDuplicate.put(byteBuffer);
                    byteBufferDuplicate.flip();
                } catch (IllegalArgumentException e) {
                    throw new C52290Pjx(e);
                }
            } else {
                byteBufferDuplicate = byteBuffer.duplicate();
            }
            byteBuffer.clear();
            try {
                byteBuffer.put(byteBufferDuplicate);
                byteBuffer.flip();
            } catch (IllegalArgumentException e2) {
                throw new C52290Pjx(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0075 A[Catch: all -> 0x0196, TRY_LEAVE, TryCatch #7 {all -> 0x0196, blocks: (B:161:0x001c, B:163:0x0032, B:165:0x0036, B:167:0x003e, B:169:0x0044, B:170:0x0048, B:172:0x0050, B:174:0x0056, B:175:0x0075), top: B:283:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0088 A[Catch: Pjx -> 0x01ae, InvalidMarkException -> 0x01b0, BufferOverflowException -> 0x01c1, IOException -> 0x023d, all -> 0x0261, TRY_ENTER, TRY_LEAVE, TryCatch #5 {InvalidMarkException -> 0x01b0, blocks: (B:160:0x001a, B:176:0x007b, B:178:0x0088, B:179:0x009e, B:180:0x00a1, B:182:0x00b2, B:183:0x00b7, B:185:0x00bb, B:187:0x00c4, B:189:0x00c8, B:191:0x00d0, B:193:0x00d6, B:194:0x00da, B:195:0x00e0, B:197:0x00e6, B:203:0x00f2, B:205:0x00f8, B:207:0x00fe, B:209:0x0102, B:219:0x0125, B:220:0x0128, B:228:0x0164, B:234:0x0181, B:235:0x018b, B:210:0x010c, B:212:0x0110, B:216:0x0118, B:218:0x011c, B:230:0x0171, B:236:0x018c, B:240:0x0197, B:241:0x01a1, B:243:0x01a3, B:244:0x01ad), top: B:278:0x0018, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00b7 A[Catch: Pjx -> 0x01ae, InvalidMarkException -> 0x01b0, BufferOverflowException -> 0x01c1, IOException -> 0x023d, all -> 0x0261, TryCatch #5 {InvalidMarkException -> 0x01b0, blocks: (B:160:0x001a, B:176:0x007b, B:178:0x0088, B:179:0x009e, B:180:0x00a1, B:182:0x00b2, B:183:0x00b7, B:185:0x00bb, B:187:0x00c4, B:189:0x00c8, B:191:0x00d0, B:193:0x00d6, B:194:0x00da, B:195:0x00e0, B:197:0x00e6, B:203:0x00f2, B:205:0x00f8, B:207:0x00fe, B:209:0x0102, B:219:0x0125, B:220:0x0128, B:228:0x0164, B:234:0x0181, B:235:0x018b, B:210:0x010c, B:212:0x0110, B:216:0x0118, B:218:0x011c, B:230:0x0171, B:236:0x018c, B:240:0x0197, B:241:0x01a1, B:243:0x01a3, B:244:0x01ad), top: B:278:0x0018, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x011c A[Catch: Pjx -> 0x01ae, InvalidMarkException -> 0x01b0, BufferOverflowException -> 0x01c1, IOException -> 0x023d, all -> 0x0261, TryCatch #5 {InvalidMarkException -> 0x01b0, blocks: (B:160:0x001a, B:176:0x007b, B:178:0x0088, B:179:0x009e, B:180:0x00a1, B:182:0x00b2, B:183:0x00b7, B:185:0x00bb, B:187:0x00c4, B:189:0x00c8, B:191:0x00d0, B:193:0x00d6, B:194:0x00da, B:195:0x00e0, B:197:0x00e6, B:203:0x00f2, B:205:0x00f8, B:207:0x00fe, B:209:0x0102, B:219:0x0125, B:220:0x0128, B:228:0x0164, B:234:0x0181, B:235:0x018b, B:210:0x010c, B:212:0x0110, B:216:0x0118, B:218:0x011c, B:230:0x0171, B:236:0x018c, B:240:0x0197, B:241:0x01a1, B:243:0x01a3, B:244:0x01ad), top: B:278:0x0018, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x00e0 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IOException {
        Object obj;
        Object obj2;
        IOException iOException;
        ByteBuffer byteBuffer;
        int iMin;
        InterfaceC55743Rnn interfaceC55743Rnn;
        ByteBuffer byteBufferDFc;
        Function1 function1;
        QJ6 qj6;
        C06E<ByteBuffer> c06e;
        C06E c06e2;
        C06E c06e3;
        C53999QlK c53999QlK = this.A00;
        C52655Pr3 c52655Pr3 = c53999QlK.A00;
        if (c52655Pr3 != null) {
            AtomicBoolean atomicBoolean = c53999QlK.A0D;
            if (atomicBoolean.get()) {
                AtomicBoolean atomicBoolean2 = c53999QlK.A0F;
                try {
                    try {
                        try {
                            try {
                            } catch (C52290Pjx e) {
                                C18960nH.A0F(c53999QlK.A0B, "Error during repartition! Likely caused by detaching input during repartition");
                                iOException = AnonymousClass001.A0H(e.getMessage());
                                C53999QlK.A02(c53999QlK, iOException);
                            } catch (BufferOverflowException e2) {
                                String str = c53999QlK.A0B;
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("buffer overflow");
                                sbA0k.append('\n');
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("input buffer: ");
                                sbA0k2.append(c53999QlK.A0C);
                                AnonymousClass001.A1H(sbA0k, sbA0k2);
                                sbA0k.append('\n');
                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                sbA0k3.append("rollover queued: ");
                                QNN qnn = c52655Pr3.A00;
                                if (qnn == null || (obj = qnn.A00) == null) {
                                    obj = 0;
                                }
                                sbA0k3.append(obj);
                                AnonymousClass001.A1H(sbA0k, sbA0k3);
                                sbA0k.append('\n');
                                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                sbA0k4.append("rollover received: ");
                                if (qnn == null || (obj2 = qnn.A01) == null) {
                                    obj2 = 0;
                                }
                                sbA0k4.append(obj2);
                                AnonymousClass001.A1H(sbA0k, sbA0k4);
                                C18960nH.A0G(str, AnonymousClass001.A0g(sbA0k, '\n'));
                                iOException = new IOException(e2);
                                C53999QlK.A02(c53999QlK, iOException);
                            }
                        } catch (IOException e3) {
                            String str2 = c53999QlK.A0B;
                            StringBuilder sbA0k5 = AnonymousClass001.A0k();
                            sbA0k5.append("Received error, type=");
                            C18960nH.A0H(str2, AnonymousClass001.A0b(c52655Pr3.A02, sbA0k5), e3);
                            try {
                                c52655Pr3.A04.close();
                            } catch (IOException unused) {
                            }
                            C53999QlK.A02(c53999QlK, e3);
                        }
                    } catch (InvalidMarkException e4) {
                        C18960nH.A0F(c53999QlK.A0B, "Mark invalidated! Likely caused by detaching during read");
                        iOException = AnonymousClass001.A0H(e4.getMessage());
                        C53999QlK.A02(c53999QlK, iOException);
                    }
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            byteBuffer = c53999QlK.A0C;
                        } catch (InterruptedIOException unused2) {
                        } catch (SocketException e5) {
                            C18960nH.A0H(c53999QlK.A0B, "Socket closed when reading from IO", e5);
                            throw new IOException("Socket closed when reading from IO", e5);
                        }
                        try {
                            byteBuffer.mark();
                            byteBuffer.position(byteBuffer.limit());
                            byteBuffer.limit(byteBuffer.capacity());
                            QNN qnn2 = c52655Pr3.A00;
                            ByteBuffer byteBuffer2 = null;
                            if (qnn2 == null || (c06e3 = qnn2.A00) == null) {
                                iMin = c52655Pr3.A04.read(byteBuffer);
                                byteBuffer.limit(byteBuffer.position());
                                byteBuffer.reset();
                                if (iMin == -1) {
                                    if (c53999QlK.A04 == null) {
                                        C18960nH.A0E(c53999QlK.A0B, "received buffer is discarded! Missing receive handler");
                                    }
                                    if (qnn2 != null && (c06e2 = qnn2.A01) != null) {
                                        while (true) {
                                            ByteBuffer byteBuffer3 = (ByteBuffer) c06e2.A0Q();
                                            if (byteBuffer3 == null || byteBuffer3.hasRemaining()) {
                                                break;
                                            } else {
                                                c06e2.removeFirst();
                                            }
                                        }
                                        byteBuffer2 = (ByteBuffer) c06e2.A0Q();
                                    }
                                    while (atomicBoolean.get()) {
                                        if (byteBuffer.hasRemaining()) {
                                            if (byteBuffer2 != null) {
                                            }
                                            interfaceC55743Rnn = c52655Pr3.A01;
                                            if (interfaceC55743Rnn == null) {
                                                try {
                                                    byteBufferDFc = interfaceC55743Rnn.DFc(byteBuffer);
                                                    if (byteBufferDFc == null) {
                                                        break;
                                                    }
                                                } catch (IllegalArgumentException e6) {
                                                    throw new IOException("input disconnected during read", e6);
                                                }
                                            } else {
                                                byteBufferDFc = byteBuffer;
                                            }
                                            function1 = c53999QlK.A04;
                                            if (function1 != null) {
                                                qj6 = c53999QlK.A06;
                                                qj6.A01.clear();
                                                qj6.A00 = byteBufferDFc;
                                                function1.invoke(qj6);
                                            }
                                            A00(byteBuffer);
                                            c06e = c53999QlK.A06.A01;
                                            if (c06e.isEmpty()) {
                                                try {
                                                    byteBuffer.mark();
                                                    byteBuffer.position(byteBuffer.limit());
                                                    byteBuffer.limit(byteBuffer.capacity());
                                                    for (ByteBuffer byteBuffer4 : c06e) {
                                                        if (byteBuffer.remaining() < byteBuffer4.remaining()) {
                                                            throw AnonymousClass001.A0H("enqueued data is too large");
                                                        }
                                                        byteBuffer.put(byteBuffer4);
                                                    }
                                                    byteBuffer.limit(byteBuffer.position());
                                                    byteBuffer.reset();
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        } else if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                                            break;
                                        }
                                        if (byteBuffer2.hasRemaining()) {
                                            function1 = c53999QlK.A04;
                                            if (function1 != null) {
                                                qj6 = c53999QlK.A06;
                                                qj6.A01.clear();
                                                qj6.A00 = byteBuffer2;
                                                function1.invoke(qj6);
                                            }
                                        } else {
                                            interfaceC55743Rnn = c52655Pr3.A01;
                                            if (interfaceC55743Rnn == null) {
                                            }
                                            function1 = c53999QlK.A04;
                                            if (function1 != null) {
                                            }
                                        }
                                        A00(byteBuffer);
                                        c06e = c53999QlK.A06.A01;
                                        if (c06e.isEmpty()) {
                                        }
                                    }
                                    A00(byteBuffer);
                                    return;
                                }
                                String str3 = c53999QlK.A0B;
                                StringBuilder sbA0k6 = AnonymousClass001.A0k();
                                sbA0k6.append("closed remotely. type=");
                                EnumC39776Iuj enumC39776Iuj = c52655Pr3.A02;
                                C18960nH.A0F(str3, AnonymousClass001.A0b(enumC39776Iuj, sbA0k6));
                                try {
                                    c52655Pr3.A04.close();
                                } catch (IOException unused3) {
                                }
                                C52146Pcx c52146Pcx = new C52146Pcx(AbstractC36438HSt.A0y(enumC39776Iuj, "closed remotely. type=").toString());
                                c52146Pcx.type = enumC39776Iuj;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C53999QlK.A02(c53999QlK, c52146Pcx);
                            } else {
                                while (true) {
                                    ByteBuffer byteBuffer5 = (ByteBuffer) c06e3.A0Q();
                                    if (byteBuffer5 == null || byteBuffer5.hasRemaining()) {
                                        break;
                                    } else {
                                        c06e3.removeFirst();
                                    }
                                }
                                ByteBuffer byteBuffer6 = (ByteBuffer) c06e3.A0Q();
                                if (byteBuffer6 != null && byteBuffer6.hasRemaining()) {
                                    iMin = Math.min(byteBuffer6.remaining(), byteBuffer.remaining());
                                    int iLimit = byteBuffer6.limit();
                                    byteBuffer6.limit(byteBuffer6.position() + iMin);
                                    byteBuffer.put(byteBuffer6);
                                    byteBuffer6.limit(iLimit);
                                }
                                byteBuffer.limit(byteBuffer.position());
                                byteBuffer.reset();
                                if (iMin == -1) {
                                }
                            }
                        } finally {
                            byteBuffer.limit(byteBuffer.position());
                            byteBuffer.reset();
                        }
                    }
                } finally {
                    atomicBoolean2.set(false);
                    C53999QlK.A01(c53999QlK);
                }
            }
        }
    }
}
