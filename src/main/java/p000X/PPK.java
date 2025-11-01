package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class PPK extends AbstractC54628REk {
    public static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    public static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    public static final int UNINITIALIZED_HASH_CODE = 0;
    public static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    public static Map defaultInstanceMap = AbstractC50863Ofy.A15();
    public int memoizedSerializedSize = -1;
    public C53934QjE unknownFields = C53934QjE.A05;

    public static C54630REm A00(PPK ppk) {
        return new C54630REm(ppk);
    }

    public static PPK A01(RKR defaultInstance, C53853QhN data, PPK extensionRegistry) throws Throwable {
        PPP ppp = (PPP) defaultInstance;
        PPR pprA0C = QSU.A0C(ppp.bytes, ppp.A05(), ppp.A02());
        PPK ppkA02 = A02(pprA0C, data, extensionRegistry);
        try {
            pprA0C.A0W();
            A07(ppkA02);
            return ppkA02;
        } catch (Pd2 e) {
            e.unfinishedMessage = ppkA02;
            throw e;
        }
    }

    public static PPK A02(QSU instance, C53853QhN input, PPK extensionRegistry) throws Throwable {
        Pd2 e;
        PPK ppk = (PPK) extensionRegistry.A0G(C0RG.A0N);
        try {
            InterfaceC55997Rtz interfaceC55997RtzA0h = AbstractC50864Ofz.A0h(ppk);
            C54019QmG c54019QmG = instance.A01;
            if (c54019QmG == null) {
                c54019QmG = new C54019QmG();
                c54019QmG.A01 = 0;
                Charset charset = AbstractC53353QDj.A04;
                c54019QmG.A03 = instance;
                instance.A01 = c54019QmG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC55997RtzA0h.Bk0(c54019QmG, input, ppk);
            interfaceC55997RtzA0h.Bi4(ppk);
            return ppk;
        } catch (Pd2 e2) {
            e = e2;
            if (e.wasThrownFromInputStream) {
                Pd2 pd2 = new Pd2(e.getMessage(), e);
                pd2.unfinishedMessage = null;
                e = pd2;
            }
            e.unfinishedMessage = ppk;
            throw e;
        } catch (C55174Rbn e3) {
            Pd2 pd2A01 = Pd2.A01(e3.getMessage());
            pd2A01.unfinishedMessage = ppk;
            throw pd2A01;
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd2) {
                throw e4.getCause();
            }
            e = new Pd2(e4.getMessage(), e4);
            e.unfinishedMessage = null;
            e.unfinishedMessage = ppk;
            throw e;
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof Pd2) {
                throw e5.getCause();
            }
            throw e5;
        }
    }

    public static PPK A03(C53853QhN c53853QhN, PPK ppk, InputStream inputStream) throws Throwable {
        QSU qsuA0C;
        if (inputStream == null) {
            qsuA0C = QSU.A0C(AbstractC53353QDj.A05, 0, 0);
        } else {
            PPS pps = new PPS();
            pps.A01 = Integer.MAX_VALUE;
            Charset charset = AbstractC53353QDj.A04;
            pps.A05 = inputStream;
            pps.A06 = new byte[4096];
            pps.A00 = 0;
            pps.A03 = 0;
            pps.A04 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qsuA0C = pps;
        }
        PPK ppkA02 = A02(qsuA0C, c53853QhN, ppk);
        A07(ppkA02);
        return ppkA02;
    }

    public static PPK A04(C53853QhN defaultInstance, PPK data, byte[] extensionRegistry) throws Throwable {
        Pd2 e;
        int length = extensionRegistry.length;
        PPK ppk = (PPK) data.A0G(C0RG.A0N);
        try {
            InterfaceC55997Rtz interfaceC55997RtzA0h = AbstractC50864Ofz.A0h(ppk);
            C53487QJq c53487QJq = new C53487QJq();
            if (defaultInstance == null) {
                throw new NullPointerException();
            }
            c53487QJq.A02 = defaultInstance;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55997RtzA0h.Bk1(c53487QJq, ppk, extensionRegistry, 0, length);
            interfaceC55997RtzA0h.Bi4(ppk);
            A07(ppk);
            return ppk;
        } catch (Pd2 e2) {
            e = e2;
            if (e.wasThrownFromInputStream) {
                Pd2 pd2 = new Pd2(e.getMessage(), e);
                pd2.unfinishedMessage = null;
                e = pd2;
            }
            e.unfinishedMessage = ppk;
            throw e;
        } catch (C55174Rbn e3) {
            e = Pd2.A01(e3.getMessage());
            e.unfinishedMessage = ppk;
            throw e;
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd2) {
                throw e4.getCause();
            }
            e = new Pd2(e4.getMessage(), e4);
            e.unfinishedMessage = null;
            e.unfinishedMessage = ppk;
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            e = Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            e.unfinishedMessage = ppk;
            throw e;
        }
    }

    public static C52613PqK A05(InterfaceC56191Rxp defaultInstance, String info, Object[] objects) {
        char cCharAt;
        C52613PqK c52613PqK = new C52613PqK();
        c52613PqK.A01 = defaultInstance;
        c52613PqK.A02 = info;
        c52613PqK.A03 = objects;
        int i = 1;
        int iCharAt = info.charAt(0);
        if (iCharAt >= 55296) {
            int iA06 = iCharAt & 8191;
            int i2 = 13;
            while (true) {
                int i3 = i + 1;
                cCharAt = info.charAt(i);
                if (cCharAt < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt, i2, iA06);
                i2 += 13;
                i = i3;
            }
            iCharAt = (cCharAt << i2) | iA06;
        }
        c52613PqK.A00 = iCharAt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52613PqK;
    }

    public static Object A06(Object method, Method object, Object... params) throws Throwable {
        try {
            return object.invoke(method, params);
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof RuntimeException) || (cause instanceof Error)) {
                throw cause;
            }
            throw C18N.A0r("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void A07(PPK message) throws Pd2 {
        byte bByteValue = ((Number) message.A0G(C0RG.A00)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zBYN = AbstractC50864Ofz.A0h(message).BYN(message);
                message.A0G(C0RG.A01);
                if (zBYN) {
                    return;
                }
            }
            C55174Rbn c55174Rbn = new C55174Rbn("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
            c55174Rbn.missingFields = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Pd2 pd2 = new Pd2(c55174Rbn.getMessage());
            pd2.unfinishedMessage = null;
            pd2.unfinishedMessage = message;
            throw pd2;
        }
    }

    public static void A08(PPK clazz, Class defaultInstance) {
        clazz.memoizedSerializedSize &= Integer.MAX_VALUE;
        defaultInstanceMap.put(defaultInstance, clazz);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:2278:0x0c30  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0G(Integer num) {
        InterfaceC55583Rkq interfaceC55583Rkq;
        InterfaceC55583Rkq interfaceC55583RkqA00;
        InterfaceC55583Rkq interfaceC55583RkqA002;
        InterfaceC55583Rkq interfaceC55583RkqA003;
        InterfaceC55583Rkq interfaceC55583RkqA004;
        InterfaceC55583Rkq interfaceC55583RkqA005;
        InterfaceC55583Rkq interfaceC55583RkqA006;
        InterfaceC55583Rkq interfaceC55583RkqA007;
        InterfaceC55583Rkq interfaceC55583RkqA008;
        InterfaceC55583Rkq interfaceC55583RkqA009;
        InterfaceC55583Rkq interfaceC55583RkqA0010;
        InterfaceC55583Rkq interfaceC55583RkqA0011;
        InterfaceC55583Rkq interfaceC55583RkqA0012;
        InterfaceC55583Rkq interfaceC55583RkqA0013;
        InterfaceC55583Rkq interfaceC55583RkqA0014;
        InterfaceC55583Rkq interfaceC55583RkqA0015;
        InterfaceC55583Rkq interfaceC55583RkqA0016;
        InterfaceC55583Rkq interfaceC55583RkqA0017;
        InterfaceC55583Rkq interfaceC55583RkqA0018;
        InterfaceC55583Rkq interfaceC55583RkqA0019;
        InterfaceC55583Rkq interfaceC55583RkqA0020;
        InterfaceC55583Rkq interfaceC55583RkqA0021;
        InterfaceC55583Rkq interfaceC55583RkqA0022;
        InterfaceC55583Rkq interfaceC55583RkqA0023;
        InterfaceC55583Rkq interfaceC55583RkqA0024;
        InterfaceC55583Rkq interfaceC55583RkqA0025;
        InterfaceC55583Rkq interfaceC55583RkqA0026;
        InterfaceC55583Rkq interfaceC55583RkqA0027;
        InterfaceC55583Rkq interfaceC55583RkqA0028;
        InterfaceC55583Rkq interfaceC55583RkqA0029;
        InterfaceC55583Rkq interfaceC55583RkqA0030;
        InterfaceC55583Rkq interfaceC55583RkqA0031;
        InterfaceC55583Rkq interfaceC55583RkqA0032;
        InterfaceC55583Rkq interfaceC55583RkqA0033;
        InterfaceC55583Rkq interfaceC55583RkqA0034;
        InterfaceC55583Rkq interfaceC55583RkqA0035;
        InterfaceC55583Rkq interfaceC55583RkqA0036;
        InterfaceC55583Rkq interfaceC55583RkqA0037;
        if (this instanceof PQH) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQH.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", C51969PQe.class});
                case 3:
                    return new PQH();
                case 4:
                    return new C51956PPr();
                case 5:
                    return PQH.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq2 = PQH.PARSER;
                    if (interfaceC55583Rkq2 != null) {
                        return interfaceC55583Rkq2;
                    }
                    synchronized (PQH.class) {
                        interfaceC55583RkqA0037 = PQH.PARSER;
                        if (interfaceC55583RkqA0037 == null) {
                            C53853QhN c53853QhN = C54630REm.A01;
                            interfaceC55583RkqA0037 = A00(PQH.DEFAULT_INSTANCE);
                            PQH.PARSER = interfaceC55583RkqA0037;
                        }
                    }
                    return interfaceC55583RkqA0037;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQI) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQI.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", PQZ.class});
                case 3:
                    return new PQI();
                case 4:
                    return new C51958PPt();
                case 5:
                    return PQI.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq3 = PQI.PARSER;
                    if (interfaceC55583Rkq3 != null) {
                        return interfaceC55583Rkq3;
                    }
                    synchronized (PQI.class) {
                        interfaceC55583RkqA0036 = PQI.PARSER;
                        if (interfaceC55583RkqA0036 == null) {
                            C53853QhN c53853QhN2 = C54630REm.A01;
                            interfaceC55583RkqA0036 = A00(PQI.DEFAULT_INSTANCE);
                            PQI.PARSER = interfaceC55583RkqA0036;
                        }
                    }
                    return interfaceC55583RkqA0036;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQZ) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQZ.DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 3:
                    return new PQZ();
                case 4:
                    return new C51959PPu();
                case 5:
                    return PQZ.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq4 = PQZ.PARSER;
                    if (interfaceC55583Rkq4 != null) {
                        return interfaceC55583Rkq4;
                    }
                    synchronized (PQZ.class) {
                        interfaceC55583RkqA0035 = PQZ.PARSER;
                        if (interfaceC55583RkqA0035 == null) {
                            C53853QhN c53853QhN3 = C54630REm.A01;
                            interfaceC55583RkqA0035 = A00(PQZ.DEFAULT_INSTANCE);
                            PQZ.PARSER = interfaceC55583RkqA0035;
                        }
                    }
                    return interfaceC55583RkqA0035;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof C51968PQd) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(C51968PQd.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
                case 3:
                    return new C51968PQd();
                case 4:
                    return new PQ3();
                case 5:
                    return C51968PQd.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq5 = C51968PQd.PARSER;
                    if (interfaceC55583Rkq5 != null) {
                        return interfaceC55583Rkq5;
                    }
                    synchronized (C51968PQd.class) {
                        interfaceC55583RkqA0034 = C51968PQd.PARSER;
                        if (interfaceC55583RkqA0034 == null) {
                            C53853QhN c53853QhN4 = C54630REm.A01;
                            interfaceC55583RkqA0034 = A00(C51968PQd.DEFAULT_INSTANCE);
                            C51968PQd.PARSER = interfaceC55583RkqA0034;
                        }
                    }
                    return interfaceC55583RkqA0034;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQE) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQE.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
                case 3:
                    return new PQE();
                case 4:
                    return new C51947PPi();
                case 5:
                    return PQE.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq6 = PQE.PARSER;
                    if (interfaceC55583Rkq6 != null) {
                        return interfaceC55583Rkq6;
                    }
                    synchronized (PQE.class) {
                        interfaceC55583RkqA0033 = PQE.PARSER;
                        if (interfaceC55583RkqA0033 == null) {
                            C53853QhN c53853QhN5 = C54630REm.A01;
                            interfaceC55583RkqA0033 = A00(PQE.DEFAULT_INSTANCE);
                            PQE.PARSER = interfaceC55583RkqA0033;
                        }
                    }
                    return interfaceC55583RkqA0033;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQA) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQA.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
                case 3:
                    return new PQA();
                case 4:
                    return new C51943PPe();
                case 5:
                    return PQA.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq7 = PQA.PARSER;
                    if (interfaceC55583Rkq7 != null) {
                        return interfaceC55583Rkq7;
                    }
                    synchronized (PQA.class) {
                        interfaceC55583RkqA0032 = PQA.PARSER;
                        if (interfaceC55583RkqA0032 == null) {
                            C53853QhN c53853QhN6 = C54630REm.A01;
                            interfaceC55583RkqA0032 = A00(PQA.DEFAULT_INSTANCE);
                            PQA.PARSER = interfaceC55583RkqA0032;
                        }
                    }
                    return interfaceC55583RkqA0032;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof C51969PQe) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(C51969PQe.DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u1009\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"bitField0_", "keyData_", "status_", "keyId_", "outputPrefixType_"});
                case 3:
                    return new C51969PQe();
                case 4:
                    return new C51957PPs();
                case 5:
                    return C51969PQe.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq8 = C51969PQe.PARSER;
                    if (interfaceC55583Rkq8 != null) {
                        return interfaceC55583Rkq8;
                    }
                    synchronized (C51969PQe.class) {
                        interfaceC55583RkqA0031 = C51969PQe.PARSER;
                        if (interfaceC55583RkqA0031 == null) {
                            C53853QhN c53853QhN7 = C54630REm.A01;
                            interfaceC55583RkqA0031 = A00(C51969PQe.DEFAULT_INSTANCE);
                            C51969PQe.PARSER = interfaceC55583RkqA0031;
                        }
                    }
                    return interfaceC55583RkqA0031;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof C51967PQc) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(C51967PQc.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
                case 3:
                    return new C51967PQc();
                case 4:
                    return new PQ2();
                case 5:
                    return C51967PQc.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq9 = C51967PQc.PARSER;
                    if (interfaceC55583Rkq9 != null) {
                        return interfaceC55583Rkq9;
                    }
                    synchronized (C51967PQc.class) {
                        interfaceC55583RkqA0030 = C51967PQc.PARSER;
                        if (interfaceC55583RkqA0030 == null) {
                            C53853QhN c53853QhN8 = C54630REm.A01;
                            interfaceC55583RkqA0030 = A00(C51967PQc.DEFAULT_INSTANCE);
                            C51967PQc.PARSER = interfaceC55583RkqA0030;
                        }
                    }
                    return interfaceC55583RkqA0030;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQP) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQP.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\u1009\u0000", new Object[]{"bitField0_", "encryptedKeyset_", "keysetInfo_"});
                case 3:
                    return new PQP();
                case 4:
                    return new C51951PPm();
                case 5:
                    return PQP.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq10 = PQP.PARSER;
                    if (interfaceC55583Rkq10 != null) {
                        return interfaceC55583Rkq10;
                    }
                    synchronized (PQP.class) {
                        interfaceC55583RkqA0029 = PQP.PARSER;
                        if (interfaceC55583RkqA0029 == null) {
                            C53853QhN c53853QhN9 = C54630REm.A01;
                            interfaceC55583RkqA0029 = A00(PQP.DEFAULT_INSTANCE);
                            PQP.PARSER = interfaceC55583RkqA0029;
                        }
                    }
                    return interfaceC55583RkqA0029;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQF) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQF.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"keySize_", "version_"});
                case 3:
                    return new PQF();
                case 4:
                    return new C51948PPj();
                case 5:
                    return PQF.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq11 = PQF.PARSER;
                    if (interfaceC55583Rkq11 != null) {
                        return interfaceC55583Rkq11;
                    }
                    synchronized (PQF.class) {
                        interfaceC55583RkqA0028 = PQF.PARSER;
                        if (interfaceC55583RkqA0028 == null) {
                            C53853QhN c53853QhN10 = C54630REm.A01;
                            interfaceC55583RkqA0028 = A00(PQF.DEFAULT_INSTANCE);
                            PQF.PARSER = interfaceC55583RkqA0028;
                        }
                    }
                    return interfaceC55583RkqA0028;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQB) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQB.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"keySize_", "version_"});
                case 3:
                    return new PQB();
                case 4:
                    return new C51944PPf();
                case 5:
                    return PQB.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq12 = PQB.PARSER;
                    if (interfaceC55583Rkq12 != null) {
                        return interfaceC55583Rkq12;
                    }
                    synchronized (PQB.class) {
                        interfaceC55583RkqA0027 = PQB.PARSER;
                        if (interfaceC55583RkqA0027 == null) {
                            C53853QhN c53853QhN11 = C54630REm.A01;
                            interfaceC55583RkqA0027 = A00(PQB.DEFAULT_INSTANCE);
                            PQB.PARSER = interfaceC55583RkqA0027;
                        }
                    }
                    return interfaceC55583RkqA0027;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQK) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQK.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
                case 3:
                    return new PQK();
                case 4:
                    return new PQ0();
                case 5:
                    return PQK.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq13 = PQK.PARSER;
                    if (interfaceC55583Rkq13 != null) {
                        return interfaceC55583Rkq13;
                    }
                    synchronized (PQK.class) {
                        interfaceC55583RkqA0026 = PQK.PARSER;
                        if (interfaceC55583RkqA0026 == null) {
                            C53853QhN c53853QhN12 = C54630REm.A01;
                            interfaceC55583RkqA0026 = A00(PQK.DEFAULT_INSTANCE);
                            PQK.PARSER = interfaceC55583RkqA0026;
                        }
                    }
                    return interfaceC55583RkqA0026;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQR) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQR.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000", new Object[]{"bitField0_", "version_", "params_"});
                case 3:
                    return new PQR();
                case 4:
                    return new C51962PPx();
                case 5:
                    return PQR.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq14 = PQR.PARSER;
                    if (interfaceC55583Rkq14 != null) {
                        return interfaceC55583Rkq14;
                    }
                    synchronized (PQR.class) {
                        interfaceC55583RkqA0025 = PQR.PARSER;
                        if (interfaceC55583RkqA0025 == null) {
                            C53853QhN c53853QhN13 = C54630REm.A01;
                            interfaceC55583RkqA0025 = A00(PQR.DEFAULT_INSTANCE);
                            PQR.PARSER = interfaceC55583RkqA0025;
                        }
                    }
                    return interfaceC55583RkqA0025;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQQ) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQQ.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000", new Object[]{"bitField0_", "version_", "params_"});
                case 3:
                    return new PQQ();
                case 4:
                    return new C51960PPv();
                case 5:
                    return PQQ.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq15 = PQQ.PARSER;
                    if (interfaceC55583Rkq15 != null) {
                        return interfaceC55583Rkq15;
                    }
                    synchronized (PQQ.class) {
                        interfaceC55583RkqA0024 = PQQ.PARSER;
                        if (interfaceC55583RkqA0024 == null) {
                            C53853QhN c53853QhN14 = C54630REm.A01;
                            interfaceC55583RkqA0024 = A00(PQQ.DEFAULT_INSTANCE);
                            PQQ.PARSER = interfaceC55583RkqA0024;
                        }
                    }
                    return interfaceC55583RkqA0024;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQX) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQX.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
                case 3:
                    return new PQX();
                case 4:
                    return new C51952PPn();
                case 5:
                    return PQX.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq16 = PQX.PARSER;
                    if (interfaceC55583Rkq16 != null) {
                        return interfaceC55583Rkq16;
                    }
                    synchronized (PQX.class) {
                        interfaceC55583RkqA0023 = PQX.PARSER;
                        if (interfaceC55583RkqA0023 == null) {
                            C53853QhN c53853QhN15 = C54630REm.A01;
                            interfaceC55583RkqA0023 = A00(PQX.DEFAULT_INSTANCE);
                            PQX.PARSER = interfaceC55583RkqA0023;
                        }
                    }
                    return interfaceC55583RkqA0023;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQG) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQG.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
                case 3:
                    return new PQG();
                case 4:
                    return new C51949PPk();
                case 5:
                    return PQG.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq17 = PQG.PARSER;
                    if (interfaceC55583Rkq17 != null) {
                        return interfaceC55583Rkq17;
                    }
                    synchronized (PQG.class) {
                        interfaceC55583RkqA0022 = PQG.PARSER;
                        if (interfaceC55583RkqA0022 == null) {
                            C53853QhN c53853QhN16 = C54630REm.A01;
                            interfaceC55583RkqA0022 = A00(PQG.DEFAULT_INSTANCE);
                            PQG.PARSER = interfaceC55583RkqA0022;
                        }
                    }
                    return interfaceC55583RkqA0022;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQC) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQC.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
                case 3:
                    return new PQC();
                case 4:
                    return new C51945PPg();
                case 5:
                    return PQC.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq18 = PQC.PARSER;
                    if (interfaceC55583Rkq18 != null) {
                        return interfaceC55583Rkq18;
                    }
                    synchronized (PQC.class) {
                        interfaceC55583RkqA0021 = PQC.PARSER;
                        if (interfaceC55583RkqA0021 == null) {
                            C53853QhN c53853QhN17 = C54630REm.A01;
                            interfaceC55583RkqA0021 = A00(PQC.DEFAULT_INSTANCE);
                            PQC.PARSER = interfaceC55583RkqA0021;
                        }
                    }
                    return interfaceC55583RkqA0021;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQW) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQW.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
                case 3:
                    return new PQW();
                case 4:
                    return new C51940PPb();
                case 5:
                    return PQW.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq19 = PQW.PARSER;
                    if (interfaceC55583Rkq19 != null) {
                        return interfaceC55583Rkq19;
                    }
                    synchronized (PQW.class) {
                        interfaceC55583RkqA0020 = PQW.PARSER;
                        if (interfaceC55583RkqA0020 == null) {
                            C53853QhN c53853QhN18 = C54630REm.A01;
                            interfaceC55583RkqA0020 = A00(PQW.DEFAULT_INSTANCE);
                            PQW.PARSER = interfaceC55583RkqA0020;
                        }
                    }
                    return interfaceC55583RkqA0020;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQU) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQU.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000\u0003\u1009\u0001", new Object[]{"bitField0_", "version_", "aesCtrKey_", "hmacKey_"});
                case 3:
                    return new PQU();
                case 4:
                    return new PPW();
                case 5:
                    return PQU.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq20 = PQU.PARSER;
                    if (interfaceC55583Rkq20 != null) {
                        return interfaceC55583Rkq20;
                    }
                    synchronized (PQU.class) {
                        interfaceC55583RkqA0019 = PQU.PARSER;
                        if (interfaceC55583RkqA0019 == null) {
                            C53853QhN c53853QhN19 = C54630REm.A01;
                            interfaceC55583RkqA0019 = A00(PQU.DEFAULT_INSTANCE);
                            PQU.PARSER = interfaceC55583RkqA0019;
                        }
                    }
                    return interfaceC55583RkqA0019;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQT) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQT.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\u1009\u0000", new Object[]{"bitField0_", "version_", "keyValue_", "params_"});
                case 3:
                    return new PQT();
                case 4:
                    return new PPT();
                case 5:
                    return PQT.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq21 = PQT.PARSER;
                    if (interfaceC55583Rkq21 != null) {
                        return interfaceC55583Rkq21;
                    }
                    synchronized (PQT.class) {
                        interfaceC55583RkqA0018 = PQT.PARSER;
                        if (interfaceC55583RkqA0018 == null) {
                            C53853QhN c53853QhN20 = C54630REm.A01;
                            interfaceC55583RkqA0018 = A00(PQT.DEFAULT_INSTANCE);
                            PQT.PARSER = interfaceC55583RkqA0018;
                        }
                    }
                    return interfaceC55583RkqA0018;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQ9) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQ9.DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
                case 3:
                    return new PQ9();
                case 4:
                    return new PQ1();
                case 5:
                    return PQ9.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq22 = PQ9.PARSER;
                    if (interfaceC55583Rkq22 != null) {
                        return interfaceC55583Rkq22;
                    }
                    synchronized (PQ9.class) {
                        interfaceC55583RkqA0017 = PQ9.PARSER;
                        if (interfaceC55583RkqA0017 == null) {
                            C53853QhN c53853QhN21 = C54630REm.A01;
                            interfaceC55583RkqA0017 = A00(PQ9.DEFAULT_INSTANCE);
                            PQ9.PARSER = interfaceC55583RkqA0017;
                        }
                    }
                    return interfaceC55583RkqA0017;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQJ) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQJ.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0208\u0002\u001b", new Object[]{"configName_", "entry_", C51965PQa.class});
                case 3:
                    return new PQJ();
                case 4:
                    return new C51964PPz();
                case 5:
                    return PQJ.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq23 = PQJ.PARSER;
                    if (interfaceC55583Rkq23 != null) {
                        return interfaceC55583Rkq23;
                    }
                    synchronized (PQJ.class) {
                        interfaceC55583RkqA0016 = PQJ.PARSER;
                        if (interfaceC55583RkqA0016 == null) {
                            C53853QhN c53853QhN22 = C54630REm.A01;
                            interfaceC55583RkqA0016 = A00(PQJ.DEFAULT_INSTANCE);
                            PQJ.PARSER = interfaceC55583RkqA0016;
                        }
                    }
                    return interfaceC55583RkqA0016;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQS) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQS.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u1009\u0000", new Object[]{"bitField0_", "kekUri_", "dekTemplate_"});
                case 3:
                    return new PQS();
                case 4:
                    return new C51963PPy();
                case 5:
                    return PQS.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq24 = PQS.PARSER;
                    if (interfaceC55583Rkq24 != null) {
                        return interfaceC55583Rkq24;
                    }
                    synchronized (PQS.class) {
                        interfaceC55583RkqA0015 = PQS.PARSER;
                        if (interfaceC55583RkqA0015 == null) {
                            C53853QhN c53853QhN23 = C54630REm.A01;
                            interfaceC55583RkqA0015 = A00(PQS.DEFAULT_INSTANCE);
                            PQS.PARSER = interfaceC55583RkqA0015;
                        }
                    }
                    return interfaceC55583RkqA0015;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQ8) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQ8.DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0208", new Object[]{"keyUri_"});
                case 3:
                    return new PQ8();
                case 4:
                    return new C51961PPw();
                case 5:
                    return PQ8.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq25 = PQ8.PARSER;
                    if (interfaceC55583Rkq25 != null) {
                        return interfaceC55583Rkq25;
                    }
                    synchronized (PQ8.class) {
                        interfaceC55583RkqA0014 = PQ8.PARSER;
                        if (interfaceC55583RkqA0014 == null) {
                            C53853QhN c53853QhN24 = C54630REm.A01;
                            interfaceC55583RkqA0014 = A00(PQ8.DEFAULT_INSTANCE);
                            PQ8.PARSER = interfaceC55583RkqA0014;
                        }
                    }
                    return interfaceC55583RkqA0014;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof C51965PQa) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(C51965PQa.DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u000b\u0004\u0007\u0005\u0208", new Object[]{"primitiveName_", "typeUrl_", "keyManagerVersion_", "newKeyAllowed_", "catalogueName_"});
                case 3:
                    return new C51965PQa();
                case 4:
                    return new C51955PPq();
                case 5:
                    return C51965PQa.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq26 = C51965PQa.PARSER;
                    if (interfaceC55583Rkq26 != null) {
                        return interfaceC55583Rkq26;
                    }
                    synchronized (C51965PQa.class) {
                        interfaceC55583RkqA0013 = C51965PQa.PARSER;
                        if (interfaceC55583RkqA0013 == null) {
                            C53853QhN c53853QhN25 = C54630REm.A01;
                            interfaceC55583RkqA0013 = A00(C51965PQa.DEFAULT_INSTANCE);
                            C51965PQa.PARSER = interfaceC55583RkqA0013;
                        }
                    }
                    return interfaceC55583RkqA0013;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof C51966PQb) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(C51966PQb.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
                case 3:
                    return new C51966PQb();
                case 4:
                    return new C51954PPp();
                case 5:
                    return C51966PQb.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq27 = C51966PQb.PARSER;
                    if (interfaceC55583Rkq27 != null) {
                        return interfaceC55583Rkq27;
                    }
                    synchronized (C51966PQb.class) {
                        interfaceC55583RkqA0012 = C51966PQb.PARSER;
                        if (interfaceC55583RkqA0012 == null) {
                            C53853QhN c53853QhN26 = C54630REm.A01;
                            interfaceC55583RkqA0012 = A00(C51966PQb.DEFAULT_INSTANCE);
                            C51966PQb.PARSER = interfaceC55583RkqA0012;
                        }
                    }
                    return interfaceC55583RkqA0012;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQY) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQY.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u000b\u0003\u000b", new Object[]{"bitField0_", "params_", "keySize_", "version_"});
                case 3:
                    return new PQY();
                case 4:
                    return new C51953PPo();
                case 5:
                    return PQY.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq28 = PQY.PARSER;
                    if (interfaceC55583Rkq28 != null) {
                        return interfaceC55583Rkq28;
                    }
                    synchronized (PQY.class) {
                        interfaceC55583RkqA0011 = PQY.PARSER;
                        if (interfaceC55583RkqA0011 == null) {
                            C53853QhN c53853QhN27 = C54630REm.A01;
                            interfaceC55583RkqA0011 = A00(PQY.DEFAULT_INSTANCE);
                            PQY.PARSER = interfaceC55583RkqA0011;
                        }
                    }
                    return interfaceC55583RkqA0011;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQ4) {
            switch (num.intValue()) {
                case 0:
                    return AbstractC50865Og0.A0g();
                case 1:
                    return null;
                case 2:
                    return A05(PQ4.DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 3:
                    return new PQ4();
                case 4:
                    return new C51950PPl();
                case 5:
                    return PQ4.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq29 = PQ4.PARSER;
                    if (interfaceC55583Rkq29 != null) {
                        return interfaceC55583Rkq29;
                    }
                    synchronized (PQ4.class) {
                        interfaceC55583RkqA0010 = PQ4.PARSER;
                        if (interfaceC55583RkqA0010 == null) {
                            C53853QhN c53853QhN28 = C54630REm.A01;
                            interfaceC55583RkqA0010 = A00(PQ4.DEFAULT_INSTANCE);
                            PQ4.PARSER = interfaceC55583RkqA0010;
                        }
                    }
                    return interfaceC55583RkqA0010;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQD) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQD.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"version_", "keySize_"});
                case 3:
                    return new PQD();
                case 4:
                    return new C51946PPh();
                case 5:
                    return PQD.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq30 = PQD.PARSER;
                    if (interfaceC55583Rkq30 != null) {
                        return interfaceC55583Rkq30;
                    }
                    synchronized (PQD.class) {
                        interfaceC55583RkqA009 = PQD.PARSER;
                        if (interfaceC55583RkqA009 == null) {
                            C53853QhN c53853QhN29 = C54630REm.A01;
                            interfaceC55583RkqA009 = A00(PQD.DEFAULT_INSTANCE);
                            PQD.PARSER = interfaceC55583RkqA009;
                        }
                    }
                    return interfaceC55583RkqA009;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQ7) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQ7.DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
                case 3:
                    return new PQ7();
                case 4:
                    return new C51942PPd();
                case 5:
                    return PQ7.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq31 = PQ7.PARSER;
                    if (interfaceC55583Rkq31 != null) {
                        return interfaceC55583Rkq31;
                    }
                    synchronized (PQ7.class) {
                        interfaceC55583RkqA008 = PQ7.PARSER;
                        if (interfaceC55583RkqA008 == null) {
                            C53853QhN c53853QhN30 = C54630REm.A01;
                            interfaceC55583RkqA008 = A00(PQ7.DEFAULT_INSTANCE);
                            PQ7.PARSER = interfaceC55583RkqA008;
                        }
                    }
                    return interfaceC55583RkqA008;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQO) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQO.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u000b", new Object[]{"bitField0_", "params_", "keySize_"});
                case 3:
                    return new PQO();
                case 4:
                    return new C51941PPc();
                case 5:
                    return PQO.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq32 = PQO.PARSER;
                    if (interfaceC55583Rkq32 != null) {
                        return interfaceC55583Rkq32;
                    }
                    synchronized (PQO.class) {
                        interfaceC55583RkqA007 = PQO.PARSER;
                        if (interfaceC55583RkqA007 == null) {
                            C53853QhN c53853QhN31 = C54630REm.A01;
                            interfaceC55583RkqA007 = A00(PQO.DEFAULT_INSTANCE);
                            PQO.PARSER = interfaceC55583RkqA007;
                        }
                    }
                    return interfaceC55583RkqA007;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQ6) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQ6.DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
                case 3:
                    return new PQ6();
                case 4:
                    return new C51939PPa();
                case 5:
                    return PQ6.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq33 = PQ6.PARSER;
                    if (interfaceC55583Rkq33 != null) {
                        return interfaceC55583Rkq33;
                    }
                    synchronized (PQ6.class) {
                        interfaceC55583RkqA006 = PQ6.PARSER;
                        if (interfaceC55583RkqA006 == null) {
                            C53853QhN c53853QhN32 = C54630REm.A01;
                            interfaceC55583RkqA006 = A00(PQ6.DEFAULT_INSTANCE);
                            PQ6.PARSER = interfaceC55583RkqA006;
                        }
                    }
                    return interfaceC55583RkqA006;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQN) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQN.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u000b", new Object[]{"bitField0_", "params_", "keySize_"});
                case 3:
                    return new PQN();
                case 4:
                    return new PPZ();
                case 5:
                    return PQN.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq34 = PQN.PARSER;
                    if (interfaceC55583Rkq34 != null) {
                        return interfaceC55583Rkq34;
                    }
                    synchronized (PQN.class) {
                        interfaceC55583RkqA005 = PQN.PARSER;
                        if (interfaceC55583RkqA005 == null) {
                            C53853QhN c53853QhN33 = C54630REm.A01;
                            interfaceC55583RkqA005 = A00(PQN.DEFAULT_INSTANCE);
                            PQN.PARSER = interfaceC55583RkqA005;
                        }
                    }
                    return interfaceC55583RkqA005;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQV) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQV.DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
                case 3:
                    return new PQV();
                case 4:
                    return new PPY();
                case 5:
                    return PQV.DEFAULT_INSTANCE;
                case 6:
                    InterfaceC55583Rkq interfaceC55583Rkq35 = PQV.PARSER;
                    if (interfaceC55583Rkq35 != null) {
                        return interfaceC55583Rkq35;
                    }
                    synchronized (PQV.class) {
                        interfaceC55583RkqA004 = PQV.PARSER;
                        if (interfaceC55583RkqA004 == null) {
                            C53853QhN c53853QhN34 = C54630REm.A01;
                            interfaceC55583RkqA004 = A00(PQV.DEFAULT_INSTANCE);
                            PQV.PARSER = interfaceC55583RkqA004;
                        }
                    }
                    return interfaceC55583RkqA004;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PQM) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A05(PQM.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "aesCtrKeyFormat_", "hmacKeyFormat_"});
                case 3:
                    return new PQM();
                case 4:
                    return new PPX();
                case 5:
                    return PQM.DEFAULT_INSTANCE;
                case 6:
                    interfaceC55583Rkq = PQM.PARSER;
                    if (interfaceC55583Rkq == null) {
                        synchronized (PQM.class) {
                            interfaceC55583RkqA003 = PQM.PARSER;
                            if (interfaceC55583RkqA003 == null) {
                                C53853QhN c53853QhN35 = C54630REm.A01;
                                interfaceC55583RkqA003 = A00(PQM.DEFAULT_INSTANCE);
                                PQM.PARSER = interfaceC55583RkqA003;
                            }
                        }
                        return interfaceC55583RkqA003;
                    }
                    break;
                default:
                    throw AnonymousClass001.A0p();
            }
        } else {
            boolean z = this instanceof PQ5;
            int iIntValue = num.intValue();
            interfaceC55583Rkq = null;
            if (z) {
                switch (iIntValue) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        break;
                    case 2:
                        return A05(PQ5.DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"tagSize_"});
                    case 3:
                        return new PQ5();
                    case 4:
                        return new PPV();
                    case 5:
                        return PQ5.DEFAULT_INSTANCE;
                    case 6:
                        InterfaceC55583Rkq interfaceC55583Rkq36 = PQ5.PARSER;
                        if (interfaceC55583Rkq36 != null) {
                            return interfaceC55583Rkq36;
                        }
                        synchronized (PQ5.class) {
                            interfaceC55583RkqA002 = PQ5.PARSER;
                            if (interfaceC55583RkqA002 == null) {
                                C53853QhN c53853QhN36 = C54630REm.A01;
                                interfaceC55583RkqA002 = A00(PQ5.DEFAULT_INSTANCE);
                                PQ5.PARSER = interfaceC55583RkqA002;
                            }
                        }
                        return interfaceC55583RkqA002;
                    default:
                        throw AnonymousClass001.A0p();
                }
            } else {
                switch (iIntValue) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        return A05(PQL.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000", new Object[]{"bitField0_", "keySize_", "params_"});
                    case 3:
                        return new PQL();
                    case 4:
                        return new PPU();
                    case 5:
                        return PQL.DEFAULT_INSTANCE;
                    case 6:
                        interfaceC55583Rkq = PQL.PARSER;
                        if (interfaceC55583Rkq == null) {
                            synchronized (PQL.class) {
                                interfaceC55583RkqA00 = PQL.PARSER;
                                if (interfaceC55583RkqA00 == null) {
                                    C53853QhN c53853QhN37 = C54630REm.A01;
                                    interfaceC55583RkqA00 = A00(PQL.DEFAULT_INSTANCE);
                                    PQL.PARSER = interfaceC55583RkqA00;
                                }
                            }
                            return interfaceC55583RkqA00;
                        }
                        break;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
        }
        return interfaceC55583Rkq;
    }

    public boolean equals(Object other) {
        Class<?> cls;
        if (this == other) {
            return true;
        }
        if (other == null || (cls = getClass()) != other.getClass()) {
            return false;
        }
        return QYU.A02.A00(cls).AS4(this, other);
    }

    public int hashCode() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            return AbstractC50864Ofz.A0h(this).BS4(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iBS4 = AbstractC50864Ofz.A0h(this).BS4(this);
        this.memoizedHashCode = iBS4;
        return iBS4;
    }

    public String toString() {
        String string = super.toString();
        char[] cArr = AbstractC53824Qgn.A00;
        StringBuilder sbA0q = AbstractC50866Og1.A0q(string);
        AbstractC53824Qgn.A00(this, sbA0q, 0);
        return sbA0q.toString();
    }
}
