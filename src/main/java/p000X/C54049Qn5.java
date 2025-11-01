package p000X;

import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.Service;
import com.facebook.wearable.datax.TypedBuffer;
import com.google.repack.protobuf.MessageLite;
import com.oculus.atc.EndWifiSession;
import com.oculus.atc.SwitchLink;
import com.oculus.atc.SwitchTransportLink;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qn5 */
/* loaded from: classes10.dex */
public final class C54049Qn5 {
    public C52408Pmo A00;
    public LocalChannel A01;
    public Function1 A02;
    public Function1 A03;
    public final C53999QlK A04;
    public final C52876Puw A05;
    public final Connection A06;
    public final ConcurrentHashMap A07;
    public final ConcurrentHashMap A08;
    public final Service A09;

    public C54049Qn5(AbstractC52734PsS abstractC52734PsS, C53999QlK c53999QlK, Connection connection) {
        C18Q.A0W(abstractC52734PsS, connection, c53999QlK);
        this.A06 = connection;
        this.A04 = c53999QlK;
        UUID uuidA00 = A00(abstractC52734PsS);
        UUID uuidA01 = A01(abstractC52734PsS);
        EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C24750yX.A0G(enumC39776IujA00, 4);
        C52876Puw c52876Puw = new C52876Puw();
        c52876Puw.A00 = abstractC52734PsS;
        c52876Puw.A05 = uuidA01;
        c52876Puw.A04 = uuidA00;
        c52876Puw.A03 = enumC39776IujA00;
        c52876Puw.A02 = enumC39776IujA00;
        c52876Puw.A09 = atomicBoolean;
        c52876Puw.A01 = null;
        c52876Puw.A07 = null;
        c52876Puw.A06 = null;
        c52876Puw.A08 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c52876Puw;
        this.A07 = AbstractC50863Ofy.A15();
        this.A08 = AbstractC50863Ofy.A15();
        Service service = new Service(10);
        service.onReceived = new Function2() { // from class: X.RYv
            /* JADX WARN: Removed duplicated region for block: B:38:0x010c  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj, Object obj2) throws IOException {
                Object c0ak;
                Throwable thA00;
                ByteBuffer byteBuffer;
                MessageLite messageLite;
                AbstractC51192OmL abstractC51192OmL;
                C54049Qn5 c54049Qn5 = this.A00;
                TypedBuffer typedBuffer = (TypedBuffer) obj2;
                C24750yX.A0G(typedBuffer, 2);
                try {
                    byteBuffer = typedBuffer.bytes;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0H("buffer is disposed");
                }
                Pd7 pd7 = new Pd7();
                pd7.A00 = byteBuffer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i = typedBuffer.type;
                if (i == AbstractC53277QAe.A00(C0RG.A0B)) {
                    messageLite = (SwitchLink) AbstractC51181Om7.A03(SwitchLink.DEFAULT_INSTANCE, pd7);
                } else if (i == AbstractC53277QAe.A00(C0RG.A0D)) {
                    messageLite = (EndWifiSession) AbstractC51181Om7.A03(EndWifiSession.DEFAULT_INSTANCE, pd7);
                } else {
                    if (i != AbstractC53277QAe.A00(C0RG.A0O)) {
                        throw AnonymousClass001.A0H("Unsupported message type");
                    }
                    messageLite = (SwitchTransportLink) AbstractC51181Om7.A03(SwitchTransportLink.DEFAULT_INSTANCE, pd7);
                }
                C24750yX.A0C(messageLite);
                MessageLite messageLite2 = messageLite;
                if (messageLite2 instanceof SwitchLink) {
                    SwitchLink switchLink = (SwitchLink) messageLite2;
                    C24750yX.A0G(switchLink, 0);
                    abstractC51192OmL = switchLink.target_;
                } else {
                    if (!(messageLite2 instanceof SwitchTransportLink)) {
                        if (messageLite2 instanceof EndWifiSession) {
                            Arrays.copyOf(new Object[0], 0);
                            Function1 function1 = c54049Qn5.A03;
                            if (function1 != null) {
                                function1.invoke(new P72("Received remote shut down message, tearing down wifi.", null));
                            }
                        } else {
                            String strA0Z = AnonymousClass001.A0Z(messageLite2, "Unsupported message: ", AnonymousClass001.A0k());
                            C24750yX.A0G(strA0Z, 1);
                            C18960nH.A0O("LinkManagerImpl", strA0Z, Arrays.copyOf(new Object[0], 0));
                        }
                        c0ak = C0Es.A00;
                        thA00 = C0AW.A00(c0ak);
                        if (thA00 != null) {
                            C18960nH.A0K("LinkManagerImpl", "Error occurred", thA00, Arrays.copyOf(new Object[0], 0));
                        }
                        return C0Es.A00;
                    }
                    SwitchTransportLink switchTransportLink = (SwitchTransportLink) messageLite2;
                    C24750yX.A0G(switchTransportLink, 0);
                    abstractC51192OmL = switchTransportLink.target_;
                }
                byte[] bArrA05 = abstractC51192OmL.A05();
                C24750yX.A0C(bArrA05);
                UUID uuidA0n = AbstractC50867Og2.A0n(bArrA05);
                C24750yX.A0G(AnonymousClass001.A0Z(uuidA0n, "Received link switch message to: ", AnonymousClass001.A0k()), 1);
                Arrays.copyOf(new Object[0], 0);
                AbstractC52734PsS abstractC52734PsS2 = (AbstractC52734PsS) c54049Qn5.A07.get(uuidA0n);
                if (abstractC52734PsS2 == null) {
                    C24750yX.A0G(AnonymousClass001.A0Z(uuidA0n, "Received input link message before link was set to READY: ", AnonymousClass001.A0k()), 1);
                    Arrays.copyOf(new Object[0], 0);
                    c54049Qn5.A05.A09.set(true);
                    c54049Qn5.A00 = c54049Qn5.A04.A03();
                } else {
                    C54049Qn5.A05(c54049Qn5, new C55044RYh(abstractC52734PsS2, c54049Qn5, 3));
                }
                c0ak = C0Es.A00;
                thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                }
                return C0Es.A00;
            }
        };
        service.onConnected = new C51134Oki(18);
        service.onDisconnected = new C51134Oki(19);
        connection.register(service);
        this.A09 = service;
    }

    public static final UUID A00(AbstractC52734PsS abstractC52734PsS) {
        UUID uuid;
        if ((abstractC52734PsS instanceof P70) || (uuid = ((P71) abstractC52734PsS).A07) == null) {
            throw AnonymousClass001.A0L("Link must have ids");
        }
        return uuid;
    }

    public static final UUID A01(AbstractC52734PsS abstractC52734PsS) {
        UUID uuid;
        if ((abstractC52734PsS instanceof P70) || (uuid = ((P71) abstractC52734PsS).A08) == null) {
            throw AnonymousClass001.A0L("Link must have ids");
        }
        return uuid;
    }

    public static final void A02(AbstractC52734PsS abstractC52734PsS, C52408Pmo c52408Pmo, QNN qnn, C54049Qn5 c54049Qn5) {
        QNN qnn2;
        C06E c06e;
        C06E c06e2;
        QNN qnn3;
        C06E c06e3;
        C06E c06e4;
        C53999QlK c53999QlK = c54049Qn5.A04;
        C06E c06e5 = new C06E();
        if (qnn != null && (c06e4 = qnn.A00) != null) {
            c06e5.addAll(c06e4);
        }
        if (c52408Pmo != null && (qnn3 = c52408Pmo.A00) != null && (c06e3 = qnn3.A00) != null) {
            c06e5.addAll(c06e3);
        }
        C06E c06e6 = new C06E();
        if (qnn != null && (c06e2 = qnn.A01) != null) {
            c06e6.addAll(c06e2);
        }
        if (c52408Pmo != null && (qnn2 = c52408Pmo.A00) != null && (c06e = qnn2.A01) != null) {
            c06e6.addAll(c06e);
        }
        QNN qnn4 = new QNN();
        qnn4.A00 = c06e5;
        qnn4.A01 = c06e6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53999QlK.A08(abstractC52734PsS, qnn4);
        c53999QlK.A06();
        Function1 function1 = c54049Qn5.A02;
        if (function1 != null) {
            P74 p74 = new P74();
            p74.A00 = abstractC52734PsS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(p74);
        }
    }

    public static final void A03(AbstractC52734PsS abstractC52734PsS, C54049Qn5 c54049Qn5) {
        C53999QlK c53999QlK = c54049Qn5.A04;
        C52742Psc c52742PscA04 = c53999QlK.A04();
        if (c52742PscA04 != null) {
            c52742PscA04.A00();
        }
        c53999QlK.A07(abstractC52734PsS);
        c53999QlK.A0E.compareAndSet(false, true);
        Function1 function1 = c54049Qn5.A02;
        if (function1 != null) {
            P75 p75 = new P75();
            p75.A00 = abstractC52734PsS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(p75);
        }
    }

    public static final void A04(final C54049Qn5 c54049Qn5, final UUID uuid, final Function1 function1, final int i, final int i2, final boolean z) {
        final Function1 function12 = new Function1() { // from class: X.RYs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C54049Qn5.A04(this.A01, uuid, function1, AnonymousClass001.A01(obj), i2, z);
                return C0Es.A00;
            }
        };
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Attempting Switching Tx: ");
        sbA0k.append(uuid);
        sbA0k.append(", attempt: ");
        C24750yX.A0G(AbstractC93734aB.A1A(sbA0k, i), 1);
        Arrays.copyOf(new Object[0], 0);
        C24750yX.A0G(uuid, 0);
        C52118PWo c52118PWoNewBuilder = SwitchLink.newBuilder();
        ((SwitchLink) c52118PWoNewBuilder.A00).target_ = AbstractC51238Oo2.A02(c52118PWoNewBuilder, QTK.A01(uuid), 16);
        AbstractC51181Om7 abstractC51181Om7A01 = c52118PWoNewBuilder.A01();
        int iA00 = AbstractC53277QAe.A00(z ? C0RG.A0O : C0RG.A0B);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(abstractC51181Om7A01.getSerializedSize());
        C24750yX.A0F(byteBufferAllocateDirect);
        abstractC51181Om7A01.writeTo(new PdI(byteBufferAllocateDirect));
        byteBufferAllocateDirect.flip();
        final TypedBuffer typedBuffer = new TypedBuffer(iA00, byteBufferAllocateDirect);
        final LocalChannel localChannel = c54049Qn5.A01;
        if (localChannel == null) {
            localChannel = new LocalChannel(c54049Qn5.A06, 10);
            localChannel.onError = new C51134Oki(17);
            localChannel.onClosed = new C51055OjH(3);
            c54049Qn5.A01 = localChannel;
        }
        c54049Qn5.A04.A09(new Function1() { // from class: X.RYu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object c0ak;
                C53919Qis c53919Qis;
                C54049Qn5 c54049Qn52 = this.A02;
                Function1 function13 = function1;
                int i3 = i;
                int i4 = i2;
                Function1 function14 = function12;
                LocalChannel localChannel2 = localChannel;
                TypedBuffer typedBuffer2 = typedBuffer;
                C53999QlK c53999QlK = c54049Qn52.A04;
                c53999QlK.A05 = new C55047RYk(2);
                try {
                    localChannel2.send(typedBuffer2);
                    c0ak = C0Es.A00;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 == null) {
                    Arrays.copyOf(new Object[0], 0);
                    c53999QlK.A05 = null;
                    c53919Qis = C53919Qis.A09;
                } else {
                    C18960nH.A0K("LinkManagerImpl", "Error occurred while sending setLink message", thA00, Arrays.copyOf(new Object[0], 0));
                    LocalChannel localChannel3 = c54049Qn52.A01;
                    if (localChannel3 != null) {
                        try {
                            localChannel3.close();
                        } catch (Throwable unused) {
                        }
                    }
                    c54049Qn52.A01 = null;
                    c53999QlK.A05 = null;
                    c53919Qis = thA00 instanceof C79433mZ ? ((C79433mZ) thA00).error : C53919Qis.A08;
                }
                if (C24750yX.areEqual(c53919Qis, C53919Qis.A09)) {
                    function13.invoke(AbstractC42006Jte.A02(C0Es.A00));
                    return c53919Qis;
                }
                if (!C24750yX.areEqual(c53919Qis, C53919Qis.A0D) && !C24750yX.areEqual(c53919Qis, C53919Qis.A0E)) {
                    C18960nH.A0N("LinkManagerImpl", "Received fatal error, failing immediately", Arrays.copyOf(new Object[0], 0));
                    function13.invoke(AbstractC42006Jte.A01(new C79433mZ(c53919Qis)));
                    return c53919Qis;
                }
                if (i3 >= i4) {
                    Arrays.copyOf(new Object[0], 0);
                    function13.invoke(AbstractC42006Jte.A01(new C79433mZ(c53919Qis)));
                    return c53919Qis;
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Retrying linkSwitch: ");
                int i5 = i3 + 1;
                sbA0k2.append(i5);
                sbA0k2.append('/');
                C24750yX.A0G(AbstractC93734aB.A1A(sbA0k2, i4), 1);
                Arrays.copyOf(new Object[0], 0);
                function14.invoke(Integer.valueOf(i5));
                return c53919Qis;
            }
        });
    }

    public static final void A05(C54049Qn5 c54049Qn5, Function1 function1) {
        C52876Puw c52876Puw = c54049Qn5.A05;
        synchronized (c52876Puw) {
            function1.invoke(c52876Puw);
            if (C24750yX.areEqual(c52876Puw.A07, c52876Puw.A05) && C24750yX.areEqual(c52876Puw.A06, c52876Puw.A04)) {
                c52876Puw.A07 = null;
                c52876Puw.A06 = null;
                ConcurrentHashMap concurrentHashMap = c54049Qn5.A08;
                AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) concurrentHashMap.get(c52876Puw.A05);
                if (abstractC52734PsS == null) {
                    throw AnonymousClass001.A0H("Link to switch to not available");
                }
                AbstractC52734PsS abstractC52734PsS2 = c52876Puw.A00;
                c52876Puw.A00 = abstractC52734PsS;
                concurrentHashMap.put(A01(abstractC52734PsS2), abstractC52734PsS2);
                boolean z = abstractC52734PsS instanceof P70;
                C07260Aa.A02(concurrentHashMap).remove(z ? null : ((P71) abstractC52734PsS).A08);
                ConcurrentHashMap concurrentHashMap2 = c54049Qn5.A07;
                concurrentHashMap2.put(A00(abstractC52734PsS2), abstractC52734PsS2);
                C07260Aa.A02(concurrentHashMap2).remove(z ? null : ((P71) abstractC52734PsS).A07);
                Function1 function12 = c54049Qn5.A02;
                if (function12 != null) {
                    P73 p73 = new P73();
                    p73.A00 = abstractC52734PsS;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12.invoke(p73);
                }
                CompletableFuture completableFuture = c52876Puw.A08;
                if (completableFuture != null) {
                    AbstractC52734PsS abstractC52734PsS3 = c52876Puw.A00;
                    C24750yX.A0G(abstractC52734PsS3, 0);
                    EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS3.A00();
                    boolean z2 = abstractC52734PsS3 instanceof P70;
                    String str = z2 ? ((P70) abstractC52734PsS3).A04 : ((P71) abstractC52734PsS3).A06;
                    completableFuture.complete(new C23955BSs(enumC39776IujA00, z2 ? ((P70) abstractC52734PsS3).A03 : ((P71) abstractC52734PsS3).A05, str, z2 ? null : ((P71) abstractC52734PsS3).A07, z2 ? null : ((P71) abstractC52734PsS3).A08));
                }
            }
        }
    }

    public CompletableFuture A06(AbstractC52734PsS abstractC52734PsS, QNN qnn, EnumC52261PjT enumC52261PjT, Integer num) throws IOException {
        C18O.A1M(abstractC52734PsS, 0, num);
        CompletableFuture completableFuture = new CompletableFuture();
        Function1 function1 = this.A02;
        if (function1 != null) {
            EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
            C24750yX.A0G(enumC39776IujA00, 1);
            P76 p76 = new P76();
            p76.A00 = enumC39776IujA00;
            p76.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(p76);
        }
        EnumC39776Iuj enumC39776IujA002 = abstractC52734PsS.A00();
        C52876Puw c52876Puw = this.A05;
        if (c52876Puw.A03 != enumC39776IujA002 || c52876Puw.A02 != enumC39776IujA002) {
            if (enumC52261PjT != EnumC52261PjT.MAIN) {
                ConcurrentHashMap concurrentHashMap = this.A08;
                concurrentHashMap.put(A01(abstractC52734PsS), abstractC52734PsS);
                this.A07.put(A00(abstractC52734PsS), abstractC52734PsS);
                A05(this, new C55045RYi(5, qnn, completableFuture, abstractC52734PsS));
                UUID uuidA01 = A01(abstractC52734PsS);
                Object obj = concurrentHashMap.get(uuidA01);
                if (obj == null) {
                    throw AbstractC50865Og0.A0e(uuidA01, "Attempting to switch to link not in ready state: ", AnonymousClass001.A0k());
                }
                A04(this, uuidA01, new C55045RYi(4, this, obj, uuidA01), 0, 0, false);
                return completableFuture;
            }
            AbstractC52734PsS abstractC52734PsS2 = c52876Puw.A00;
            c52876Puw.A00 = abstractC52734PsS;
            this.A08.put(A01(abstractC52734PsS2), abstractC52734PsS2);
            this.A07.put(A00(abstractC52734PsS2), abstractC52734PsS2);
            c52876Puw.A05 = A01(abstractC52734PsS);
            c52876Puw.A04 = A00(abstractC52734PsS);
            C24750yX.A0G(enumC39776IujA002, 0);
            c52876Puw.A03 = enumC39776IujA002;
            c52876Puw.A02 = enumC39776IujA002;
            A03(abstractC52734PsS, this);
            A02(abstractC52734PsS, this.A04.A03(), qnn, this);
        }
        boolean z = abstractC52734PsS instanceof P70;
        String str = z ? ((P70) abstractC52734PsS).A04 : ((P71) abstractC52734PsS).A06;
        completableFuture.complete(new C23955BSs(enumC39776IujA002, z ? ((P70) abstractC52734PsS).A03 : ((P71) abstractC52734PsS).A05, str, z ? null : ((P71) abstractC52734PsS).A07, z ? null : ((P71) abstractC52734PsS).A08));
        return completableFuture;
    }

    public void A07() {
        synchronized (this.A05) {
            this.A08.clear();
            this.A07.clear();
        }
        this.A09.unregister();
        LocalChannel localChannel = this.A01;
        if (localChannel != null) {
            try {
                localChannel.close();
            } catch (Throwable unused) {
            }
        }
        this.A01 = null;
        this.A00 = null;
    }
}
