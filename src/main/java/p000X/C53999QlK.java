package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.QlK, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53999QlK {
    public C52655Pr3 A00;
    public C52607PqE A01;
    public Function1 A02;
    public Function1 A03;
    public Function1 A04;
    public Function2 A05;
    public final QJ6 A06;
    public final QPz A07;
    public final C52608PqF A08;
    public final Object A09;
    public final Runnable A0A;
    public final String A0B;
    public final ByteBuffer A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;
    public final AtomicBoolean A0F;

    public /* synthetic */ C53999QlK(C52608PqF c52608PqF, String str, int i, int i2) {
        i = (i2 & 2) != 0 ? Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED : i;
        this.A08 = c52608PqF;
        this.A0B = str != null ? AbstractC10760Rg.A0Z("IOLinkPipeline-", str) : "IOLinkPipeline";
        this.A0D = AbstractC36435HSq.A1K(false);
        this.A0E = AbstractC36435HSq.A1K(false);
        this.A0F = AbstractC36435HSq.A1K(false);
        this.A06 = new QJ6(this);
        this.A09 = AnonymousClass001.A0S();
        C24750yX.A0G(C0RG.A00, 1);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        byteBufferAllocateDirect.limit(0);
        this.A0C = byteBufferAllocateDirect;
        QPz qPz = new QPz();
        qPz.A00 = 10;
        qPz.A02 = new ConcurrentLinkedDeque();
        qPz.A05 = new AtomicInteger();
        qPz.A01 = AnonymousClass001.A0S();
        qPz.A03 = AbstractC36435HSq.A1K(false);
        qPz.A04 = AbstractC36435HSq.A1K(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (qPz.A00 < 2) {
            throw AnonymousClass001.A0L("buffer cache must be at least 2 buffers");
        }
        this.A07 = qPz;
        this.A0A = new RWN(this);
    }

    public static final C53919Qis A00(C53999QlK c53999QlK, ByteBuffer byteBuffer, boolean z) throws IOException {
        Function1 function1;
        ByteBuffer byteBufferDFc;
        C52607PqE c52607PqE = c53999QlK.A01;
        if (c52607PqE != null) {
            AtomicBoolean atomicBoolean = c53999QlK.A0E;
            if (atomicBoolean.get()) {
                while (byteBuffer.hasRemaining()) {
                    try {
                        InterfaceC55743Rnn interfaceC55743Rnn = c52607PqE.A00;
                        if (interfaceC55743Rnn != null) {
                            byteBufferDFc = interfaceC55743Rnn.DFc(byteBuffer);
                            if (byteBufferDFc == null) {
                                break;
                            }
                        } else {
                            byteBufferDFc = byteBuffer;
                        }
                        Function2 function2 = c53999QlK.A05;
                        if (function2 != null) {
                            function2.invoke(byteBufferDFc, Boolean.valueOf(z));
                        }
                        WritableByteChannel writableByteChannel = c52607PqE.A03;
                        C24750yX.A0G(writableByteChannel, 0);
                        while (byteBufferDFc.hasRemaining()) {
                            writableByteChannel.write(byteBufferDFc);
                        }
                    } catch (IOException e) {
                        String str = c53999QlK.A0B;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Write failed, type=");
                        C18960nH.A0H(str, AnonymousClass001.A0b(c52607PqE.A01, sbA0k), e);
                        try {
                            c52607PqE.A03.close();
                        } catch (IOException unused) {
                        }
                        if (atomicBoolean.compareAndSet(true, false) && (function1 = c53999QlK.A03) != null) {
                            function1.invoke(e);
                        }
                    }
                }
                if (z) {
                    c52607PqE.A02.flush();
                }
                return C53919Qis.A09;
            }
        }
        return C53919Qis.A08;
    }

    public static final void A01(C53999QlK c53999QlK) {
        C52608PqF c52608PqF = c53999QlK.A08;
        Runnable runnable = c53999QlK.A0A;
        C24750yX.A0G(runnable, 0);
        c52608PqF.A00.execute(runnable);
    }

    public static final void A02(C53999QlK c53999QlK, IOException iOException) {
        Function1 function1;
        if (!c53999QlK.A0D.compareAndSet(true, false) || (function1 = c53999QlK.A02) == null) {
            return;
        }
        function1.invoke(iOException);
    }

    public C52408Pmo A03() {
        C06E c06e;
        C06E c06e2;
        this.A0D.set(false);
        synchronized (this.A09) {
            C52655Pr3 c52655Pr3 = this.A00;
            if (c52655Pr3 == null) {
                return null;
            }
            this.A00 = null;
            C06E c06e3 = new C06E();
            QNN qnn = c52655Pr3.A00;
            if (qnn != null && (c06e2 = qnn.A00) != null) {
                c06e3.addAll(c06e2);
            }
            ByteBuffer byteBuffer = this.A0C;
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            C24750yX.A0C(byteBufferDuplicate);
            c06e3.add(byteBufferDuplicate);
            byteBuffer.limit(0);
            try {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c52655Pr3.A03.available());
                c52655Pr3.A04.read(byteBufferAllocateDirect);
                byteBufferAllocateDirect.flip();
                c06e3.add(byteBufferAllocateDirect);
            } catch (Throwable th) {
                C0AX.A00(th);
            }
            Iterator<E> it = c06e3.iterator();
            while (it.hasNext()) {
                it.next();
            }
            if (qnn == null || (c06e = qnn.A01) == null) {
                c06e = new C06E();
            }
            QNN qnn2 = new QNN();
            qnn2.A00 = c06e3;
            qnn2.A01 = c06e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52408Pmo c52408Pmo = new C52408Pmo();
            c52408Pmo.A00 = qnn2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c52408Pmo;
        }
    }

    public C52742Psc A04() {
        C52742Psc c52742Psc;
        this.A0E.set(false);
        synchronized (this.A09) {
            C52607PqE c52607PqE = this.A01;
            c52742Psc = null;
            if (c52607PqE != null) {
                this.A01 = null;
                OutputStream outputStream = c52607PqE.A02;
                C24750yX.A0G(outputStream, 1);
                c52742Psc = new C52742Psc();
                c52742Psc.A00 = outputStream;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        return c52742Psc;
    }

    public final C53919Qis A05(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws IOException {
        C52608PqF c52608PqF = this.A08;
        if (c52608PqF.A03.get() == Thread.currentThread().getId()) {
            C53919Qis c53919QisA00 = A00(this, byteBuffer, false);
            return C24750yX.areEqual(c53919QisA00, C53919Qis.A09) ? A00(this, byteBuffer2, !C18O.A1T(c52608PqF.A02.get())) : c53919QisA00;
        }
        if (!this.A0E.get()) {
            return C53919Qis.A08;
        }
        try {
            QPz qPz = this.A07;
            RUL rul = new RUL(this, qPz.A01(byteBuffer), qPz.A01(byteBuffer2));
            c52608PqF.A02.incrementAndGet();
            c52608PqF.A01.execute(new RSK(c52608PqF, rul));
            return C53919Qis.A09;
        } catch (C52140Pco e) {
            C18960nH.A0H(this.A0B, "[send] Failed to acquire buffer", e);
            return C53919Qis.A08;
        }
    }

    public void A06() {
        if (AbstractC44812L6r.A1Y(this.A0D)) {
            A01(this);
        }
    }

    public void A07(AbstractC52734PsS abstractC52734PsS) {
        synchronized (this.A09) {
            if (this.A01 != null) {
                throw AnonymousClass001.A0P("output already attached");
            }
            EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
            boolean z = abstractC52734PsS instanceof P70;
            InterfaceC55743Rnn interfaceC55743Rnn = z ? null : ((P71) abstractC52734PsS).A01;
            OutputStream outputStream = z ? ((P70) abstractC52734PsS).A02 : ((P71) abstractC52734PsS).A04;
            WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStream);
            C24750yX.A0C(writableByteChannelNewChannel);
            AbstractC22360AkL.A1N(outputStream, enumC39776IujA00);
            C52607PqE c52607PqE = new C52607PqE();
            c52607PqE.A02 = outputStream;
            c52607PqE.A03 = writableByteChannelNewChannel;
            c52607PqE.A00 = interfaceC55743Rnn;
            c52607PqE.A01 = enumC39776IujA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c52607PqE;
        }
    }

    public void A08(AbstractC52734PsS abstractC52734PsS, QNN qnn) {
        synchronized (this.A09) {
            if (this.A00 != null) {
                throw AnonymousClass001.A0P("input already attached");
            }
            EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
            boolean z = abstractC52734PsS instanceof P70;
            InterfaceC55743Rnn interfaceC55743Rnn = z ? null : ((P71) abstractC52734PsS).A00;
            QNN qnn2 = null;
            if (qnn != null) {
                C06E c06e = qnn.A00;
                ArrayList arrayListA1S = AnonymousClass177.A1S(c06e);
                Iterator<E> it = c06e.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(((ByteBuffer) it.next()).duplicate());
                }
                C06E c06e2 = new C06E(arrayListA1S);
                C06E c06e3 = qnn.A01;
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(c06e3);
                Iterator<E> it2 = c06e3.iterator();
                while (it2.hasNext()) {
                    arrayListA1S2.add(((ByteBuffer) it2.next()).duplicate());
                }
                C06E c06e4 = new C06E(arrayListA1S2);
                qnn2 = new QNN();
                qnn2.A00 = c06e2;
                qnn2.A01 = c06e4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            InputStream inputStream = z ? ((P70) abstractC52734PsS).A01 : ((P71) abstractC52734PsS).A03;
            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
            C24750yX.A0C(readableByteChannelNewChannel);
            C18O.A1N(inputStream, 2, enumC39776IujA00);
            C52655Pr3 c52655Pr3 = new C52655Pr3();
            c52655Pr3.A00 = qnn2;
            c52655Pr3.A03 = inputStream;
            c52655Pr3.A04 = readableByteChannelNewChannel;
            c52655Pr3.A01 = interfaceC55743Rnn;
            c52655Pr3.A02 = enumC39776IujA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c52655Pr3;
        }
        if (this.A0D.get()) {
            A01(this);
        }
    }

    public void A09(Function1 function1) {
        C52608PqF c52608PqF = this.A08;
        if (c52608PqF.A03.get() == Thread.currentThread().getId()) {
            function1.invoke(this);
            return;
        }
        RSJ rsj = new RSJ(this, function1);
        c52608PqF.A02.incrementAndGet();
        c52608PqF.A01.execute(new RSK(c52608PqF, rsj));
    }
}
