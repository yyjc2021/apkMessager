package p000X;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.PRh */
/* loaded from: classes10.dex */
public abstract class AbstractC51992PRh extends RFG {
    public static Map A02 = AbstractC50863Ofy.A15();
    public int A00 = -1;
    public C53935QjF A01 = C53935QjF.A05;

    public static C53852QhM A00(AbstractC51992PRh abstractC51992PRh) {
        return new C53852QhM(abstractC51992PRh);
    }

    public static AbstractC51992PRh A01(RKS defaultInstance, AbstractC51992PRh data) throws Throwable {
        Pd3 e;
        C53854QhO c53854QhOA00 = C53854QhO.A00();
        C51997PRm c51997PRm = (C51997PRm) defaultInstance;
        C54071Qni c54071QniA06 = C54071Qni.A06(c51997PRm.bytes, c51997PRm.A05(), c51997PRm.A02());
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) data.A0A(C0RG.A0N);
        try {
            InterfaceC55998Ru0 interfaceC55998Ru0A0b = AbstractC50866Og1.A0b(abstractC51992PRh);
            C54020QmH c54020QmH = c54071QniA06.A06;
            if (c54020QmH == null) {
                c54020QmH = new C54020QmH();
                c54020QmH.A01 = 0;
                Charset charset = AbstractC53354QDk.A04;
                c54020QmH.A03 = c54071QniA06;
                c54071QniA06.A06 = c54020QmH;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC55998Ru0A0b.Bk2(c54020QmH, c53854QhOA00, abstractC51992PRh);
            interfaceC55998Ru0A0b.Bi4(abstractC51992PRh);
        } catch (Pd3 e2) {
            e = e2;
            if (e.wasThrownFromInputStream) {
                Pd3 pd3 = new Pd3(e.getMessage(), e);
                pd3.unfinishedMessage = null;
                e = pd3;
            }
        } catch (C55175Rbo e3) {
            e = Pd3.A01(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd3) {
                throw e4.getCause();
            }
            e = new Pd3(e4.getMessage(), e4);
            e.unfinishedMessage = null;
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof Pd3) {
                throw e5.getCause();
            }
            throw e5;
        }
        try {
            if (c54071QniA06.A02 != 0) {
                throw Pd3.A01("Protocol message end-group tag did not match expected tag.");
            }
            A05(abstractC51992PRh);
            A05(abstractC51992PRh);
            return abstractC51992PRh;
        } catch (Pd3 e6) {
            e = e6;
            e.unfinishedMessage = abstractC51992PRh;
            throw e;
        }
    }

    public static AbstractC51992PRh A02(AbstractC51992PRh defaultInstance, byte[] data) throws Throwable {
        Pd3 e;
        int length = data.length;
        C53854QhO c53854QhOA00 = C53854QhO.A00();
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) defaultInstance.A0A(C0RG.A0N);
        try {
            InterfaceC55998Ru0 interfaceC55998Ru0A0b = AbstractC50866Og1.A0b(abstractC51992PRh);
            QK2 qk2 = new QK2();
            if (c53854QhOA00 == null) {
                throw new NullPointerException();
            }
            qk2.A03 = c53854QhOA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55998Ru0A0b.Bk3(qk2, abstractC51992PRh, data, 0, length);
            interfaceC55998Ru0A0b.Bi4(abstractC51992PRh);
            A05(abstractC51992PRh);
            return abstractC51992PRh;
        } catch (Pd3 e2) {
            e = e2;
            if (e.wasThrownFromInputStream) {
                Pd3 pd3 = new Pd3(e.getMessage(), e);
                pd3.unfinishedMessage = null;
                e = pd3;
            }
            e.unfinishedMessage = abstractC51992PRh;
            throw e;
        } catch (C55175Rbo e3) {
            e = Pd3.A01(e3.getMessage());
            e.unfinishedMessage = abstractC51992PRh;
            throw e;
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd3) {
                throw e4.getCause();
            }
            e = new Pd3(e4.getMessage(), e4);
            e.unfinishedMessage = null;
            e.unfinishedMessage = abstractC51992PRh;
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            e = Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            e.unfinishedMessage = abstractC51992PRh;
            throw e;
        }
    }

    public static C52614PqL A03(InterfaceC56192Rxq defaultInstance, String info, Object[] objects) {
        char cCharAt;
        C52614PqL c52614PqL = new C52614PqL();
        c52614PqL.A01 = defaultInstance;
        c52614PqL.A02 = info;
        c52614PqL.A03 = objects;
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
        c52614PqL.A00 = iCharAt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52614PqL;
    }

    public static Object A04(Object method, Method object, Object... params) throws Throwable {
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

    public static void A05(AbstractC51992PRh message) throws Pd3 {
        byte bByteValue = ((Number) message.A0A(C0RG.A00)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zBYN = AbstractC50866Og1.A0b(message).BYN(message);
                message.A0A(C0RG.A01);
                if (zBYN) {
                    return;
                }
            }
            C55175Rbo c55175Rbo = new C55175Rbo("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
            c55175Rbo.missingFields = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Pd3 pd3 = new Pd3(c55175Rbo.getMessage());
            pd3.unfinishedMessage = null;
            pd3.unfinishedMessage = message;
            throw pd3;
        }
    }

    public static void A06(AbstractC51992PRh clazz, Class defaultInstance) {
        clazz.A00 &= Integer.MAX_VALUE;
        A02.put(defaultInstance, clazz);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:2641:0x0ef5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0A(Integer num) {
        C53852QhM c53852QhM;
        C53852QhM c53852QhMA00;
        C53852QhM c53852QhMA002;
        C53852QhM c53852QhMA003;
        C53852QhM c53852QhMA004;
        C53852QhM c53852QhMA005;
        C53852QhM c53852QhMA006;
        C53852QhM c53852QhMA007;
        C53852QhM c53852QhMA008;
        C53852QhM c53852QhMA009;
        C53852QhM c53852QhMA0010;
        C53852QhM c53852QhMA0011;
        C53852QhM c53852QhMA0012;
        C53852QhM c53852QhMA0013;
        C53852QhM c53852QhMA0014;
        C53852QhM c53852QhMA0015;
        C53852QhM c53852QhMA0016;
        C53852QhM c53852QhMA0017;
        C53852QhM c53852QhMA0018;
        C53852QhM c53852QhMA0019;
        C53852QhM c53852QhMA0020;
        C53852QhM c53852QhMA0021;
        C53852QhM c53852QhMA0022;
        Object obj;
        C53852QhM c53852QhMA0023;
        C53852QhM c53852QhMA0024;
        C53852QhM c53852QhMA0025;
        C53852QhM c53852QhMA0026;
        C53852QhM c53852QhMA0027;
        C53852QhM c53852QhMA0028;
        C53852QhM c53852QhMA0029;
        C53852QhM c53852QhMA0030;
        C53852QhM c53852QhMA0031;
        C53852QhM c53852QhMA0032;
        C53852QhM c53852QhMA0033;
        C53852QhM c53852QhMA0034;
        C53852QhM c53852QhMA0035;
        C53852QhM c53852QhMA0036;
        C53852QhM c53852QhMA0037;
        C53852QhM c53852QhMA0038;
        C53852QhM c53852QhMA0039;
        C53852QhM c53852QhMA0040;
        C53852QhM c53852QhMA0041;
        C53852QhM c53852QhMA0042;
        C53852QhM c53852QhMA0043;
        if (this instanceof PTC) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PTC.A0F, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u100c\u0002\u0004\u100c\u0003\u0005\u1208\u0004\u0006\u1208\u0005\u0007\u1002\u0006\b\u1002\u0007\t\u1007\b\n\u1002\t\u000b\u1007\n\f\u100c\u000b\r\u100c\f\u000e\u100c\r", new Object[]{"bitField0_", "id_", "seqId_", "threadType_", "folder_", "name_", "threadImageUrl_", "lastActivityTimestampMs_", "lastReadWatermarkTimestampMs_", "isUnread_", "muteUntilTimeMs_", "hasReadReceiptsDisabled_", "approvalMode_", "joinRequestApprovalSetting_", "typingIndicatorSettingState_"});
                case 3:
                    return new PTC();
                case 4:
                    return new PSU();
                case 5:
                    return PTC.A0F;
                case 6:
                    C53852QhM c53852QhM2 = PTC.A0G;
                    if (c53852QhM2 != null) {
                        return c53852QhM2;
                    }
                    synchronized (PTC.class) {
                        c53852QhMA0043 = PTC.A0G;
                        if (c53852QhMA0043 == null) {
                            C53854QhO c53854QhO = C53852QhM.A01;
                            c53852QhMA0043 = A00(PTC.A0F);
                            PTC.A0G = c53852QhMA0043;
                        }
                    }
                    return c53852QhMA0043;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT9) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PT9.A01, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u1004\u0001", new Object[]{"bitField0_", "payload_", "version_"});
                case 3:
                    return new PT9();
                case 4:
                    return new PST();
                case 5:
                    return PT9.A01;
                case 6:
                    C53852QhM c53852QhM3 = PT9.A02;
                    if (c53852QhM3 != null) {
                        return c53852QhM3;
                    }
                    synchronized (PT9.class) {
                        c53852QhMA0042 = PT9.A02;
                        if (c53852QhMA0042 == null) {
                            C53854QhO c53854QhO2 = C53852QhM.A01;
                            c53852QhMA0042 = A00(PT9.A01);
                            PT9.A02 = c53852QhMA0042;
                        }
                    }
                    return c53852QhMA0042;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT4) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PT4.A00, "\u0001\u0005\u0001\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u103d\u0000\u0005\u103c\u0000\u0006\u103c\u0000\u0007\u103c\u0000", new Object[]{"payload_", "payloadCase_", "bitField0_", "metadata_", PT9.class, PT9.class, PT9.class});
                case 3:
                    return new PT4();
                case 4:
                    return new PSR();
                case 5:
                    return PT4.A00;
                case 6:
                    C53852QhM c53852QhM4 = PT4.A01;
                    if (c53852QhM4 != null) {
                        return c53852QhM4;
                    }
                    synchronized (PT4.class) {
                        c53852QhMA0041 = PT4.A01;
                        if (c53852QhMA0041 == null) {
                            C53854QhO c53854QhO3 = C53852QhM.A01;
                            c53852QhMA0041 = A00(PT4.A00);
                            PT4.A01 = c53852QhMA0041;
                        }
                    }
                    return c53852QhMA0041;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT3) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PT3.A00, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1002\u0002\u0004\u1009\u0003\u0005\u1004\u0004\u0006\u1004\u0005\u0007\u1004\u0006\b\u1002\u0007", new Object[]{"bitField0_", "senderId_", "messageId_", "timestampMs_", "frankingMetadata_", "payloadVersion_", "futureProofBehavior_", "threadTypeTag_", "clientTimestampMs_"});
                case 3:
                    return new PT3();
                case 4:
                    return new PSS();
                case 5:
                    return PT3.A00;
                case 6:
                    C53852QhM c53852QhM5 = PT3.A01;
                    if (c53852QhM5 != null) {
                        return c53852QhM5;
                    }
                    synchronized (PT3.class) {
                        c53852QhMA0040 = PT3.A01;
                        if (c53852QhMA0040 == null) {
                            C53854QhO c53854QhO4 = C53852QhM.A01;
                            c53852QhMA0040 = A00(PT3.A00);
                            PT3.A01 = c53852QhMA0040;
                        }
                    }
                    return c53852QhMA0040;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT2) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PT2.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "payload_", "metadata_"});
                case 3:
                    return new PT2();
                case 4:
                    return new PSI();
                case 5:
                    return PT2.A00;
                case 6:
                    C53852QhM c53852QhM6 = PT2.A01;
                    if (c53852QhM6 != null) {
                        return c53852QhM6;
                    }
                    synchronized (PT2.class) {
                        c53852QhMA0039 = PT2.A01;
                        if (c53852QhMA0039 == null) {
                            C53854QhO c53854QhO5 = C53852QhM.A01;
                            c53852QhMA0039 = A00(PT2.A00);
                            PT2.A01 = c53852QhMA0039;
                        }
                    }
                    return c53852QhMA0039;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT1) {
            switch (num.intValue()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return A03(PT1.A00, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u103c\u0000\u0003\u103c\u0000\u0004\u103c\u0000\u0005\u103c\u0000\u0006\u103c\u0000\u0007\u103c\u0000", new Object[]{"subProtocol_", "subProtocolCase_", "bitField0_", "futureProof_", RF7.A00, PT5.class, PT5.class, PT5.class, PT5.class, PT5.class, PT5.class});
                case 3:
                    return new PT1();
                case 4:
                    return new PSQ();
                case 5:
                    return PT1.A00;
                case 6:
                    C53852QhM c53852QhM7 = PT1.A01;
                    if (c53852QhM7 != null) {
                        return c53852QhM7;
                    }
                    synchronized (PT1.class) {
                        c53852QhMA0038 = PT1.A01;
                        if (c53852QhMA0038 == null) {
                            C53854QhO c53854QhO6 = C53852QhM.A01;
                            c53852QhMA0038 = A00(PT1.A00);
                            PT1.A01 = c53852QhMA0038;
                        }
                    }
                    return c53852QhMA0038;
                default:
                    throw AnonymousClass001.A0p();
            }
        }
        if (this instanceof PT0) {
            obj = null;
            switch (num.intValue()) {
                case 0:
                    return AbstractC50865Og0.A0g();
                case 1:
                    break;
                case 2:
                    return A03(PT0.A00, "\u0001\u0000", null);
                case 3:
                    return new PT0();
                case 4:
                    return new PSP();
                case 5:
                    return PT0.A00;
                case 6:
                    C53852QhM c53852QhM8 = PT0.A01;
                    if (c53852QhM8 != null) {
                        return c53852QhM8;
                    }
                    synchronized (PT0.class) {
                        c53852QhMA0037 = PT0.A01;
                        if (c53852QhMA0037 == null) {
                            C53854QhO c53854QhO7 = C53852QhM.A01;
                            c53852QhMA0037 = A00(PT0.A00);
                            PT0.A01 = c53852QhMA0037;
                        }
                    }
                    return c53852QhMA0037;
                default:
                    throw AnonymousClass001.A0p();
            }
        } else {
            if (this instanceof C52025PSz) {
                switch (num.intValue()) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        return null;
                    case 2:
                        return A03(C52025PSz.A00, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u103c\u0000\u0002\u103c\u0000\u0003\u103c\u0000\u0004\u103c\u0000", new Object[]{"content_", "contentCase_", "bitField0_", C52021PSv.class, PT0.class, C52020PSu.class, PT1.class});
                    case 3:
                        return new C52025PSz();
                    case 4:
                        return new PSO();
                    case 5:
                        return C52025PSz.A00;
                    case 6:
                        C53852QhM c53852QhM9 = C52025PSz.A01;
                        if (c53852QhM9 != null) {
                            return c53852QhM9;
                        }
                        synchronized (C52025PSz.class) {
                            c53852QhMA0036 = C52025PSz.A01;
                            if (c53852QhMA0036 == null) {
                                C53854QhO c53854QhO8 = C53852QhM.A01;
                                c53852QhMA0036 = A00(C52025PSz.A00);
                                C52025PSz.A01 = c53852QhMA0036;
                            }
                        }
                        return c53852QhMA0036;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
            if (this instanceof PT8) {
                switch (num.intValue()) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        return null;
                    case 2:
                        return A03(PT8.A01, "\u0001\u0011\u0001\u0001\u0001\u0012\u0011\u0000\u0000\u0000\u0001\u103c\u0000\u0002\u103c\u0000\u0003\u103d\u0000\u0005\u100b\u0003\u0006\u1007\u0004\u0007\u1009\u0005\b\u100a\u0006\t\u1004\u0007\n\u1009\b\u000b\u100c\t\f\u1008\n\r\u1008\u000b\u000e\u100b\f\u000f\u100b\r\u0010\u1008\u000e\u0011\u1008\u000f\u0012\u1008\u0010", new Object[]{"ephemeral_", "ephemeralCase_", "bitField0_", C52022PSw.class, C52023PSx.class, "forwardingScore_", "isForwarded_", "businessMetadata_", "frankingKey_", "frankingVersion_", "quotedMessage_", "threadType_", RFC.A00, "readonlyMetadataDataclass_", "groupId_", "groupSize_", "groupIndex_", "botResponseId_", "collapsibleId_", "secondaryOtid_"});
                    case 3:
                        return new PT8();
                    case 4:
                        return new PSL();
                    case 5:
                        return PT8.A01;
                    case 6:
                        C53852QhM c53852QhM10 = PT8.A02;
                        if (c53852QhM10 != null) {
                            return c53852QhM10;
                        }
                        synchronized (PT8.class) {
                            c53852QhMA0035 = PT8.A02;
                            if (c53852QhMA0035 == null) {
                                C53854QhO c53854QhO9 = C53852QhM.A01;
                                c53852QhMA0035 = A00(PT8.A01);
                                PT8.A02 = c53852QhMA0035;
                            }
                        }
                        return c53852QhMA0035;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
            if (this instanceof C52024PSy) {
                switch (num.intValue()) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        return null;
                    case 2:
                        return A03(C52024PSy.A00, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1008\u0002\u0004\u1009\u0003", new Object[]{"bitField0_", "stanzaId_", "remoteJid_", "participant_", "payload_"});
                    case 3:
                        return new C52024PSy();
                    case 4:
                        return new PSN();
                    case 5:
                        return C52024PSy.A00;
                    case 6:
                        C53852QhM c53852QhM11 = C52024PSy.A01;
                        if (c53852QhM11 != null) {
                            return c53852QhM11;
                        }
                        synchronized (C52024PSy.class) {
                            c53852QhMA0034 = C52024PSy.A01;
                            if (c53852QhMA0034 == null) {
                                C53854QhO c53854QhO10 = C53852QhM.A01;
                                c53852QhMA0034 = A00(C52024PSy.A00);
                                C52024PSy.A01 = c53852QhMA0034;
                            }
                        }
                        return c53852QhMA0034;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
            if (this instanceof C52023PSx) {
                switch (num.intValue()) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        return null;
                    case 2:
                        return A03(C52023PSx.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "chatJid_", "ephemeralSetting_"});
                    case 3:
                        return new C52023PSx();
                    case 4:
                        return new PSM();
                    case 5:
                        return C52023PSx.A00;
                    case 6:
                        C53852QhM c53852QhM12 = C52023PSx.A01;
                        if (c53852QhM12 != null) {
                            return c53852QhM12;
                        }
                        synchronized (C52023PSx.class) {
                            c53852QhMA0033 = C52023PSx.A01;
                            if (c53852QhMA0033 == null) {
                                C53854QhO c53854QhO11 = C53852QhM.A01;
                                c53852QhMA0033 = A00(C52023PSx.A00);
                                C52023PSx.A01 = c53852QhMA0033;
                            }
                        }
                        return c53852QhMA0033;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
            if (this instanceof C52022PSw) {
                switch (num.intValue()) {
                    case 0:
                        return (byte) 1;
                    case 1:
                        return null;
                    case 2:
                        return A03(C52022PSw.A00, "\u0001\u0004\u0000\u0001\u0002\u0005\u0004\u0000\u0000\u0000\u0002\u100b\u0000\u0003\u1002\u0001\u0004\u1007\u0003\u0005\u100c\u0002", new Object[]{"bitField0_", "ephemeralExpiration_", "ephemeralSettingTimestamp_", "isEphemeralSettingReset_", "ephemeralityType_", RFB.A00});
                    case 3:
                        return new C52022PSw();
                    case 4:
                        return new PSK();
                    case 5:
                        return C52022PSw.A00;
                    case 6:
                        C53852QhM c53852QhM13 = C52022PSw.A01;
                        if (c53852QhM13 != null) {
                            return c53852QhM13;
                        }
                        synchronized (C52022PSw.class) {
                            c53852QhMA0032 = C52022PSw.A01;
                            if (c53852QhMA0032 == null) {
                                C53854QhO c53854QhO12 = C53852QhM.A01;
                                c53852QhMA0032 = A00(C52022PSw.A00);
                                C52022PSw.A01 = c53852QhMA0032;
                            }
                        }
                        return c53852QhMA0032;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
            if (this instanceof C52021PSv) {
                obj = null;
                switch (num.intValue()) {
                    case 0:
                        return AbstractC50865Og0.A0g();
                    case 1:
                        break;
                    case 2:
                        return A03(C52021PSv.A00, "\u0001\u0000", null);
                    case 3:
                        return new C52021PSv();
                    case 4:
                        return new PSJ();
                    case 5:
                        return C52021PSv.A00;
                    case 6:
                        C53852QhM c53852QhM14 = C52021PSv.A01;
                        if (c53852QhM14 != null) {
                            return c53852QhM14;
                        }
                        synchronized (C52021PSv.class) {
                            c53852QhMA0031 = C52021PSv.A01;
                            if (c53852QhMA0031 == null) {
                                C53854QhO c53854QhO13 = C53852QhM.A01;
                                c53852QhMA0031 = A00(C52021PSv.A00);
                                C52021PSv.A01 = c53852QhMA0031;
                            }
                        }
                        return c53852QhMA0031;
                    default:
                        throw AnonymousClass001.A0p();
                }
            } else if (this instanceof C52020PSu) {
                obj = null;
                switch (num.intValue()) {
                    case 0:
                        return AbstractC50865Og0.A0g();
                    case 1:
                        break;
                    case 2:
                        return A03(C52020PSu.A00, "\u0001\u0000", null);
                    case 3:
                        return new C52020PSu();
                    case 4:
                        return new PSH();
                    case 5:
                        return C52020PSu.A00;
                    case 6:
                        C53852QhM c53852QhM15 = C52020PSu.A01;
                        if (c53852QhM15 != null) {
                            return c53852QhM15;
                        }
                        synchronized (C52020PSu.class) {
                            c53852QhMA0030 = C52020PSu.A01;
                            if (c53852QhMA0030 == null) {
                                C53854QhO c53854QhO14 = C53852QhM.A01;
                                c53852QhMA0030 = A00(C52020PSu.A00);
                                C52020PSu.A01 = c53852QhMA0030;
                            }
                        }
                        return c53852QhMA0030;
                    default:
                        throw AnonymousClass001.A0p();
                }
            } else {
                if (this instanceof C52019PSt) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52019PSt.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "payload_", "metadata_"});
                        case 3:
                            return new C52019PSt();
                        case 4:
                            return new PRu();
                        case 5:
                            return C52019PSt.A00;
                        case 6:
                            C53852QhM c53852QhM16 = C52019PSt.A01;
                            if (c53852QhM16 != null) {
                                return c53852QhM16;
                            }
                            synchronized (C52019PSt.class) {
                                c53852QhMA0029 = C52019PSt.A01;
                                if (c53852QhMA0029 == null) {
                                    C53854QhO c53854QhO15 = C53852QhM.A01;
                                    c53852QhMA0029 = A00(C52019PSt.A00);
                                    C52019PSt.A01 = c53852QhMA0029;
                                }
                            }
                            return c53852QhMA0029;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (this instanceof C52018PSs) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52018PSs.A00, "\u0001\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u103c\u0000\u0002\u103c\u0000", new Object[]{"viewOnceContent_", "viewOnceContentCase_", "bitField0_", C52005PSf.class, C52017PSr.class});
                        case 3:
                            return new C52018PSs();
                        case 4:
                            return new PSG();
                        case 5:
                            return C52018PSs.A00;
                        case 6:
                            C53852QhM c53852QhM17 = C52018PSs.A01;
                            if (c53852QhM17 != null) {
                                return c53852QhM17;
                            }
                            synchronized (C52018PSs.class) {
                                c53852QhMA0028 = C52018PSs.A01;
                                if (c53852QhMA0028 == null) {
                                    C53854QhO c53854QhO16 = C53852QhM.A01;
                                    c53852QhMA0028 = A00(C52018PSs.A00);
                                    C52018PSs.A01 = c53852QhMA0028;
                                }
                            }
                            return c53852QhMA0028;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (this instanceof C52017PSr) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52017PSr.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "video_", "caption_"});
                        case 3:
                            return new C52017PSr();
                        case 4:
                            return new PSF();
                        case 5:
                            return C52017PSr.A00;
                        case 6:
                            C53852QhM c53852QhM18 = C52017PSr.A01;
                            if (c53852QhM18 != null) {
                                return c53852QhM18;
                            }
                            synchronized (C52017PSr.class) {
                                c53852QhMA0027 = C52017PSr.A01;
                                if (c53852QhMA0027 == null) {
                                    C53854QhO c53854QhO17 = C53852QhM.A01;
                                    c53852QhMA0027 = A00(C52017PSr.A00);
                                    C52017PSr.A01 = c53852QhMA0027;
                                }
                            }
                            return c53852QhMA0027;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (this instanceof C52016PSq) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52016PSq.A00, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u100c\u0000", new Object[]{"bitField0_", "futureProof_", RF7.A00});
                        case 3:
                            return new C52016PSq();
                        case 4:
                            return new PSE();
                        case 5:
                            return C52016PSq.A00;
                        case 6:
                            C53852QhM c53852QhM19 = C52016PSq.A01;
                            if (c53852QhM19 != null) {
                                return c53852QhM19;
                            }
                            synchronized (C52016PSq.class) {
                                c53852QhMA0026 = C52016PSq.A01;
                                if (c53852QhMA0026 == null) {
                                    C53854QhO c53854QhO18 = C53852QhM.A01;
                                    c53852QhMA0026 = A00(C52016PSq.A00);
                                    C52016PSq.A01 = c53852QhMA0026;
                                }
                            }
                            return c53852QhMA0026;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (this instanceof C52015PSp) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52015PSp.A00, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1009\u0000", new Object[]{"bitField0_", "sticker_"});
                        case 3:
                            return new C52015PSp();
                        case 4:
                            return new PSD();
                        case 5:
                            return C52015PSp.A00;
                        case 6:
                            C53852QhM c53852QhM20 = C52015PSp.A01;
                            if (c53852QhM20 != null) {
                                return c53852QhM20;
                            }
                            synchronized (C52015PSp.class) {
                                c53852QhMA0025 = C52015PSp.A01;
                                if (c53852QhMA0025 == null) {
                                    C53854QhO c53854QhO19 = C53852QhM.A01;
                                    c53852QhMA0025 = A00(C52015PSp.A00);
                                    C52015PSp.A01 = c53852QhMA0025;
                                }
                            }
                            return c53852QhMA0025;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (this instanceof C52014PSo) {
                    switch (num.intValue()) {
                        case 0:
                            return (byte) 1;
                        case 1:
                            return null;
                        case 2:
                            return A03(C52014PSo.A00, "\u0001\u0004\u0000\u0001\u0001\b\u0004\u0000\u0000\u0000\u0001\u1009\u0000\u0006\u1006\u0001\u0007\u1006\u0002\b\u100c\u0003", new Object[]{"bitField0_", "text_", "textArgb_", "backgroundArgb_", "font_", RFA.A00});
                        case 3:
                            return new C52014PSo();
                        case 4:
                            return new PSC();
                        case 5:
                            return C52014PSo.A00;
                        case 6:
                            C53852QhM c53852QhM21 = C52014PSo.A01;
                            if (c53852QhM21 != null) {
                                return c53852QhM21;
                            }
                            synchronized (C52014PSo.class) {
                                c53852QhMA0024 = C52014PSo.A01;
                                if (c53852QhMA0024 == null) {
                                    C53854QhO c53854QhO20 = C53852QhM.A01;
                                    c53852QhMA0024 = A00(C52014PSo.A00);
                                    C52014PSo.A01 = c53852QhMA0024;
                                }
                            }
                            return c53852QhMA0024;
                        default:
                            throw AnonymousClass001.A0p();
                    }
                }
                if (!(this instanceof C52013PSn)) {
                    if (this instanceof C52012PSm) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52012PSm.A00, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1009\u0000", new Object[]{"bitField0_", "key_"});
                            case 3:
                                return new C52012PSm();
                            case 4:
                                return new PSA();
                            case 5:
                                return C52012PSm.A00;
                            case 6:
                                C53852QhM c53852QhM22 = C52012PSm.A01;
                                if (c53852QhM22 != null) {
                                    return c53852QhM22;
                                }
                                synchronized (C52012PSm.class) {
                                    c53852QhMA0022 = C52012PSm.A01;
                                    if (c53852QhMA0022 == null) {
                                        C53854QhO c53854QhO21 = C53852QhM.A01;
                                        c53852QhMA0022 = A00(C52012PSm.A00);
                                        C52012PSm.A01 = c53852QhMA0022;
                                    }
                                }
                                return c53852QhMA0022;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52011PSl) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52011PSl.A00, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1008\u0001\u0003\u1008\u0002\u0004\u1002\u0003\u0005\u1008\u0004\u0006\u1004\u0005", new Object[]{"bitField0_", "key_", "text_", "groupingKey_", "senderTimestampMs_", "reactionMetadataDataclassData_", "style_"});
                            case 3:
                                return new C52011PSl();
                            case 4:
                                return new PS9();
                            case 5:
                                return C52011PSl.A00;
                            case 6:
                                C53852QhM c53852QhM23 = C52011PSl.A01;
                                if (c53852QhM23 != null) {
                                    return c53852QhM23;
                                }
                                synchronized (C52011PSl.class) {
                                    c53852QhMA0021 = C52011PSl.A01;
                                    if (c53852QhMA0021 == null) {
                                        C53854QhO c53854QhO22 = C53852QhM.A01;
                                        c53852QhMA0021 = A00(C52011PSl.A00);
                                        C52011PSl.A01 = c53852QhMA0021;
                                    }
                                }
                                return c53852QhMA0021;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52010PSk) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52010PSk.A00, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1009\u0002", new Object[]{"bitField0_", "pollCreationMessageKey_", "vote_", "addOption_"});
                            case 3:
                                return new C52010PSk();
                            case 4:
                                return new PS8();
                            case 5:
                                return C52010PSk.A00;
                            case 6:
                                C53852QhM c53852QhM24 = C52010PSk.A01;
                                if (c53852QhM24 != null) {
                                    return c53852QhM24;
                                }
                                synchronized (C52010PSk.class) {
                                    c53852QhMA0020 = C52010PSk.A01;
                                    if (c53852QhMA0020 == null) {
                                        C53854QhO c53854QhO23 = C53852QhM.A01;
                                        c53852QhMA0020 = A00(C52010PSk.A00);
                                        C52010PSk.A01 = c53852QhMA0020;
                                    }
                                }
                                return c53852QhMA0020;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PTA) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PTA.A02, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u100a\u0000\u0002\u1008\u0001\u0003\u001b\u0004\u100b\u0002", new Object[]{"bitField0_", "encKey_", "name_", "options_", C52008PSi.class, "selectableOptionsCount_"});
                            case 3:
                                return new PTA();
                            case 4:
                                return new PS7();
                            case 5:
                                return PTA.A02;
                            case 6:
                                C53852QhM c53852QhM25 = PTA.A03;
                                if (c53852QhM25 != null) {
                                    return c53852QhM25;
                                }
                                synchronized (PTA.class) {
                                    c53852QhMA0019 = PTA.A03;
                                    if (c53852QhMA0019 == null) {
                                        C53854QhO c53854QhO24 = C53852QhM.A01;
                                        c53852QhMA0019 = A00(PTA.A02);
                                        PTA.A03 = c53852QhMA0019;
                                    }
                                }
                                return c53852QhMA0019;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52009PSj) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52009PSj.A00, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u103c\u0000\u0002\u103c\u0000\u0003\u103c\u0000\u0004\u103c\u0000", new Object[]{"payload_", "payloadCase_", "bitField0_", C52001PSb.class, PSY.class, C52013PSn.class, C52016PSq.class});
                            case 3:
                                return new C52009PSj();
                            case 4:
                                return new PS6();
                            case 5:
                                return C52009PSj.A00;
                            case 6:
                                C53852QhM c53852QhM26 = C52009PSj.A01;
                                if (c53852QhM26 != null) {
                                    return c53852QhM26;
                                }
                                synchronized (C52009PSj.class) {
                                    c53852QhMA0018 = C52009PSj.A01;
                                    if (c53852QhMA0018 == null) {
                                        C53854QhO c53854QhO25 = C53852QhM.A01;
                                        c53852QhMA0018 = A00(C52009PSj.A00);
                                        C52009PSj.A01 = c53852QhMA0018;
                                    }
                                }
                                return c53852QhMA0018;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52008PSi) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52008PSi.A00, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1008\u0000", new Object[]{"bitField0_", "optionName_"});
                            case 3:
                                return new C52008PSi();
                            case 4:
                                return new PS5();
                            case 5:
                                return C52008PSi.A00;
                            case 6:
                                C53852QhM c53852QhM27 = C52008PSi.A01;
                                if (c53852QhM27 != null) {
                                    return c53852QhM27;
                                }
                                synchronized (C52008PSi.class) {
                                    c53852QhMA0017 = C52008PSi.A01;
                                    if (c53852QhMA0017 == null) {
                                        C53854QhO c53854QhO26 = C53852QhM.A01;
                                        c53852QhMA0017 = A00(C52008PSi.A00);
                                        C52008PSi.A01 = c53852QhMA0017;
                                    }
                                }
                                return c53852QhMA0017;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52007PSh) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52007PSh.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1008\u0001", new Object[]{"bitField0_", "location_", "address_"});
                            case 3:
                                return new C52007PSh();
                            case 4:
                                return new PS4();
                            case 5:
                                return C52007PSh.A00;
                            case 6:
                                C53852QhM c53852QhM28 = C52007PSh.A01;
                                if (c53852QhM28 != null) {
                                    return c53852QhM28;
                                }
                                synchronized (C52007PSh.class) {
                                    c53852QhMA0016 = C52007PSh.A01;
                                    if (c53852QhMA0016 == null) {
                                        C53854QhO c53854QhO27 = C53852QhM.A01;
                                        c53852QhMA0016 = A00(C52007PSh.A00);
                                        C52007PSh.A01 = c53852QhMA0016;
                                    }
                                }
                                return c53852QhMA0016;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52006PSg) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52006PSg.A00, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u100b\u0001\u0003\u1001\u0002\u0004\u100b\u0003\u0005\u1009\u0004\u0006\u1002\u0005\u0007\u100b\u0006", new Object[]{"bitField0_", "location_", "accuracyInMeters_", "speedInMps_", "degreesClockwiseFromMagneticNorth_", "caption_", "sequenceNumber_", "timeOffset_"});
                            case 3:
                                return new C52006PSg();
                            case 4:
                                return new PS3();
                            case 5:
                                return C52006PSg.A00;
                            case 6:
                                C53852QhM c53852QhM29 = C52006PSg.A01;
                                if (c53852QhM29 != null) {
                                    return c53852QhM29;
                                }
                                synchronized (C52006PSg.class) {
                                    c53852QhMA0015 = C52006PSg.A01;
                                    if (c53852QhMA0015 == null) {
                                        C53854QhO c53854QhO28 = C53852QhM.A01;
                                        c53852QhMA0015 = A00(C52006PSg.A00);
                                        C52006PSg.A01 = c53852QhMA0015;
                                    }
                                }
                                return c53852QhMA0015;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52005PSf) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52005PSf.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001", new Object[]{"bitField0_", "image_", "caption_"});
                            case 3:
                                return new C52005PSf();
                            case 4:
                                return new PS2();
                            case 5:
                                return C52005PSf.A00;
                            case 6:
                                C53852QhM c53852QhM30 = C52005PSf.A01;
                                if (c53852QhM30 != null) {
                                    return c53852QhM30;
                                }
                                synchronized (C52005PSf.class) {
                                    c53852QhMA0014 = C52005PSf.A01;
                                    if (c53852QhMA0014 == null) {
                                        C53854QhO c53854QhO29 = C53852QhM.A01;
                                        c53852QhMA0014 = A00(C52005PSf.A00);
                                        C52005PSf.A01 = c53852QhMA0014;
                                    }
                                }
                                return c53852QhMA0014;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PT7) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PT7.A01, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1002\u0002\u0004\u1008\u0003\u0005\u100a\u0004\u0006\u1009\u0005", new Object[]{"bitField0_", "groupJid_", "inviteCode_", "inviteExpiration_", "groupName_", "jpegThumbnail_", "caption_"});
                            case 3:
                                return new PT7();
                            case 4:
                                return new PS1();
                            case 5:
                                return PT7.A01;
                            case 6:
                                C53852QhM c53852QhM31 = PT7.A02;
                                if (c53852QhM31 != null) {
                                    return c53852QhM31;
                                }
                                synchronized (PT7.class) {
                                    c53852QhMA0013 = PT7.A02;
                                    if (c53852QhMA0013 == null) {
                                        C53854QhO c53854QhO30 = C53852QhM.A01;
                                        c53852QhMA0013 = A00(PT7.A01);
                                        PT7.A02 = c53852QhMA0013;
                                    }
                                }
                                return c53852QhMA0013;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52004PSe) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52004PSe.A00, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1008\u0001\u0003\u1008\u0002\u0004\u1008\u0003\u0005\u1008\u0004\u0006\u1009\u0005\u0007\u100c\u0006", new Object[]{"bitField0_", "text_", "matchedText_", "canonicalUrl_", "description_", "title_", "thumbnail_", "previewType_", RF9.A00});
                            case 3:
                                return new C52004PSe();
                            case 4:
                                return new PS0();
                            case 5:
                                return C52004PSe.A00;
                            case 6:
                                C53852QhM c53852QhM32 = C52004PSe.A01;
                                if (c53852QhM32 != null) {
                                    return c53852QhM32;
                                }
                                synchronized (C52004PSe.class) {
                                    c53852QhMA0012 = C52004PSe.A01;
                                    if (c53852QhMA0012 == null) {
                                        C53854QhO c53854QhO31 = C53852QhM.A01;
                                        c53852QhMA0012 = A00(C52004PSe.A00);
                                        C52004PSe.A01 = c53852QhMA0012;
                                    }
                                }
                                return c53852QhMA0012;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52003PSd) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52003PSd.A00, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1002\u0002", new Object[]{"bitField0_", "key_", "message_", "timestampMs_"});
                            case 3:
                                return new C52003PSd();
                            case 4:
                                return new PRz();
                            case 5:
                                return C52003PSd.A00;
                            case 6:
                                C53852QhM c53852QhM33 = C52003PSd.A01;
                                if (c53852QhM33 != null) {
                                    return c53852QhM33;
                                }
                                synchronized (C52003PSd.class) {
                                    c53852QhMA0011 = C52003PSd.A01;
                                    if (c53852QhMA0011 == null) {
                                        C53854QhO c53854QhO32 = C53852QhM.A01;
                                        c53852QhMA0011 = A00(C52003PSd.A00);
                                        C52003PSd.A01 = c53852QhMA0011;
                                    }
                                }
                                return c53852QhMA0011;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52002PSc) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52002PSc.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1008\u0001", new Object[]{"bitField0_", "document_", "fileName_"});
                            case 3:
                                return new C52002PSc();
                            case 4:
                                return new PRy();
                            case 5:
                                return C52002PSc.A00;
                            case 6:
                                C53852QhM c53852QhM34 = C52002PSc.A01;
                                if (c53852QhM34 != null) {
                                    return c53852QhM34;
                                }
                                synchronized (C52002PSc.class) {
                                    c53852QhMA0010 = C52002PSc.A01;
                                    if (c53852QhMA0010 == null) {
                                        C53854QhO c53854QhO33 = C53852QhM.A01;
                                        c53852QhMA0010 = A00(C52002PSc.A00);
                                        C52002PSc.A01 = c53852QhMA0010;
                                    }
                                }
                                return c53852QhMA0010;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52001PSb) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52001PSb.A00, "\u0001\u0012\u0001\u0001\u0001\u0013\u0012\u0000\u0000\u0000\u0001\u103c\u0000\u0002\u103c\u0000\u0003\u103c\u0000\u0004\u103c\u0000\u0005\u103c\u0000\u0006\u103c\u0000\u0007\u103c\u0000\b\u103c\u0000\t\u103c\u0000\n\u103c\u0000\u000b\u103c\u0000\f\u103c\u0000\r\u103c\u0000\u000e\u103c\u0000\u0010\u103c\u0000\u0011\u103c\u0000\u0012\u103c\u0000\u0013\u103c\u0000", new Object[]{"content_", "contentCase_", "bitField0_", PTB.class, C52005PSf.class, C52000PSa.class, C52007PSh.class, C52004PSe.class, C52014PSo.class, C52002PSc.class, PSZ.class, C52017PSr.class, PT6.class, C52006PSg.class, C52015PSp.class, PT7.class, C52018PSs.class, C52011PSl.class, PTA.class, C52010PSk.class, C52003PSd.class});
                            case 3:
                                return new C52001PSb();
                            case 4:
                                return new PRx();
                            case 5:
                                return C52001PSb.A00;
                            case 6:
                                C53852QhM c53852QhM35 = C52001PSb.A01;
                                if (c53852QhM35 != null) {
                                    return c53852QhM35;
                                }
                                synchronized (C52001PSb.class) {
                                    c53852QhMA009 = C52001PSb.A01;
                                    if (c53852QhMA009 == null) {
                                        C53854QhO c53854QhO34 = C53852QhM.A01;
                                        c53852QhMA009 = A00(C52001PSb.A00);
                                        C52001PSb.A01 = c53852QhMA009;
                                    }
                                }
                                return c53852QhMA009;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PT6) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PT6.A01, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u1008\u0000\u0002\u001b", new Object[]{"bitField0_", "displayName_", "contacts_", C52000PSa.class});
                            case 3:
                                return new PT6();
                            case 4:
                                return new PRw();
                            case 5:
                                return PT6.A01;
                            case 6:
                                C53852QhM c53852QhM36 = PT6.A02;
                                if (c53852QhM36 != null) {
                                    return c53852QhM36;
                                }
                                synchronized (PT6.class) {
                                    c53852QhMA008 = PT6.A02;
                                    if (c53852QhMA008 == null) {
                                        C53854QhO c53854QhO35 = C53852QhM.A01;
                                        c53852QhMA008 = A00(PT6.A01);
                                        PT6.A02 = c53852QhMA008;
                                    }
                                }
                                return c53852QhMA008;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof C52000PSa) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(C52000PSa.A00, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1009\u0000", new Object[]{"bitField0_", "contact_"});
                            case 3:
                                return new C52000PSa();
                            case 4:
                                return new PRv();
                            case 5:
                                return C52000PSa.A00;
                            case 6:
                                C53852QhM c53852QhM37 = C52000PSa.A01;
                                if (c53852QhM37 != null) {
                                    return c53852QhM37;
                                }
                                synchronized (C52000PSa.class) {
                                    c53852QhMA007 = C52000PSa.A01;
                                    if (c53852QhMA007 == null) {
                                        C53854QhO c53854QhO36 = C53852QhM.A01;
                                        c53852QhMA007 = A00(C52000PSa.A00);
                                        C52000PSa.A01 = c53852QhMA007;
                                    }
                                }
                                return c53852QhMA007;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PSZ) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PSZ.A00, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1007\u0001", new Object[]{"bitField0_", "audio_", "ptt_"});
                            case 3:
                                return new PSZ();
                            case 4:
                                return new PRt();
                            case 5:
                                return PSZ.A00;
                            case 6:
                                C53852QhM c53852QhM38 = PSZ.A01;
                                if (c53852QhM38 != null) {
                                    return c53852QhM38;
                                }
                                synchronized (PSZ.class) {
                                    c53852QhMA006 = PSZ.A01;
                                    if (c53852QhMA006 == null) {
                                        C53854QhO c53854QhO37 = C53852QhM.A01;
                                        c53852QhMA006 = A00(PSZ.A00);
                                        PSZ.A01 = c53852QhMA006;
                                    }
                                }
                                return c53852QhMA006;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PSY) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PSY.A00, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u103c\u0000", new Object[]{"applicationContent_", "applicationContentCase_", "bitField0_", C52012PSm.class});
                            case 3:
                                return new PSY();
                            case 4:
                                return new PRs();
                            case 5:
                                return PSY.A00;
                            case 6:
                                C53852QhM c53852QhM39 = PSY.A01;
                                if (c53852QhM39 != null) {
                                    return c53852QhM39;
                                }
                                synchronized (PSY.class) {
                                    c53852QhMA005 = PSY.A01;
                                    if (c53852QhMA005 == null) {
                                        C53854QhO c53854QhO38 = C53852QhM.A01;
                                        c53852QhMA005 = A00(PSY.A00);
                                        PSY.A01 = c53852QhMA005;
                                    }
                                }
                                return c53852QhMA005;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PT5) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PT5.A01, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u1004\u0001", new Object[]{"bitField0_", "payload_", "version_"});
                            case 3:
                                return new PT5();
                            case 4:
                                return new PRr();
                            case 5:
                                return PT5.A01;
                            case 6:
                                C53852QhM c53852QhM40 = PT5.A02;
                                if (c53852QhM40 != null) {
                                    return c53852QhM40;
                                }
                                synchronized (PT5.class) {
                                    c53852QhMA004 = PT5.A02;
                                    if (c53852QhMA004 == null) {
                                        C53854QhO c53854QhO39 = C53852QhM.A01;
                                        c53852QhMA004 = A00(PT5.A01);
                                        PT5.A02 = c53852QhMA004;
                                    }
                                }
                                return c53852QhMA004;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    }
                    if (this instanceof PTB) {
                        switch (num.intValue()) {
                            case 0:
                                return (byte) 1;
                            case 1:
                                return null;
                            case 2:
                                return A03(PTB.A03, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u1008\u0000\u0002\u001a\u0003\u001b\u0004\u001b", new Object[]{"bitField0_", "text_", "mentionedJid_", "commands_", PSW.class, "mentions_", PSX.class});
                            case 3:
                                return new PTB();
                            case 4:
                                return new PRq();
                            case 5:
                                return PTB.A03;
                            case 6:
                                c53852QhM = PTB.A04;
                                if (c53852QhM == null) {
                                    synchronized (PTB.class) {
                                        c53852QhMA003 = PTB.A04;
                                        if (c53852QhMA003 == null) {
                                            C53854QhO c53854QhO40 = C53852QhM.A01;
                                            c53852QhMA003 = A00(PTB.A03);
                                            PTB.A04 = c53852QhMA003;
                                        }
                                    }
                                    return c53852QhMA003;
                                }
                                break;
                            default:
                                throw AnonymousClass001.A0p();
                        }
                    } else {
                        boolean z = this instanceof PSX;
                        int iIntValue = num.intValue();
                        c53852QhM = null;
                        if (z) {
                            switch (iIntValue) {
                                case 0:
                                    return (byte) 1;
                                case 1:
                                    break;
                                case 2:
                                    return A03(PSX.A00, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u1008\u0001\u0003\u100b\u0002\u0004\u100b\u0003", new Object[]{"bitField0_", "mentionType_", RF8.A00, "mentionedJid_", "offset_", "length_"});
                                case 3:
                                    return new PSX();
                                case 4:
                                    return new PRp();
                                case 5:
                                    return PSX.A00;
                                case 6:
                                    C53852QhM c53852QhM41 = PSX.A01;
                                    if (c53852QhM41 != null) {
                                        return c53852QhM41;
                                    }
                                    synchronized (PSX.class) {
                                        c53852QhMA002 = PSX.A01;
                                        if (c53852QhMA002 == null) {
                                            C53854QhO c53854QhO41 = C53852QhM.A01;
                                            c53852QhMA002 = A00(PSX.A00);
                                            PSX.A01 = c53852QhMA002;
                                        }
                                    }
                                    return c53852QhMA002;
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
                                    return A03(PSW.A00, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u100b\u0001\u0003\u100b\u0002\u0004\u1008\u0003", new Object[]{"bitField0_", "commandType_", RF6.A00, "offset_", "length_", "validationToken_"});
                                case 3:
                                    return new PSW();
                                case 4:
                                    return new C51999PRo();
                                case 5:
                                    return PSW.A00;
                                case 6:
                                    c53852QhM = PSW.A01;
                                    if (c53852QhM == null) {
                                        synchronized (PSW.class) {
                                            c53852QhMA00 = PSW.A01;
                                            if (c53852QhMA00 == null) {
                                                C53854QhO c53854QhO42 = C53852QhM.A01;
                                                c53852QhMA00 = A00(PSW.A00);
                                                PSW.A01 = c53852QhMA00;
                                            }
                                        }
                                        return c53852QhMA00;
                                    }
                                    break;
                                default:
                                    throw AnonymousClass001.A0p();
                            }
                        }
                    }
                    return c53852QhM;
                }
                obj = null;
                switch (num.intValue()) {
                    case 0:
                        return AbstractC50865Og0.A0g();
                    case 1:
                        break;
                    case 2:
                        return A03(C52013PSn.A00, "\u0001\u0000", null);
                    case 3:
                        return new C52013PSn();
                    case 4:
                        return new PSB();
                    case 5:
                        return C52013PSn.A00;
                    case 6:
                        C53852QhM c53852QhM42 = C52013PSn.A01;
                        if (c53852QhM42 != null) {
                            return c53852QhM42;
                        }
                        synchronized (C52013PSn.class) {
                            c53852QhMA0023 = C52013PSn.A01;
                            if (c53852QhMA0023 == null) {
                                C53854QhO c53854QhO43 = C53852QhM.A01;
                                c53852QhMA0023 = A00(C52013PSn.A00);
                                C52013PSn.A01 = c53852QhMA0023;
                            }
                        }
                        return c53852QhMA0023;
                    default:
                        throw AnonymousClass001.A0p();
                }
            }
        }
        return obj;
    }

    public boolean A0B() {
        return (this.A00 & Integer.MIN_VALUE) != 0;
    }

    public boolean equals(Object other) {
        Class<?> cls;
        if (this == other) {
            return true;
        }
        if (other == null || (cls = getClass()) != other.getClass()) {
            return false;
        }
        return QYV.A02.A00(cls).AS4(this, other);
    }

    public int hashCode() {
        if (A0B()) {
            return AbstractC50866Og1.A0b(this).BS4(this);
        }
        int i = super.A00;
        if (i != 0) {
            return i;
        }
        int iBS4 = AbstractC50866Og1.A0b(this).BS4(this);
        super.A00 = iBS4;
        return iBS4;
    }

    public String toString() {
        String string = super.toString();
        char[] cArr = AbstractC53827Qgq.A00;
        StringBuilder sbA0q = AbstractC50866Og1.A0q(string);
        AbstractC53827Qgq.A00(this, sbA0q, 0);
        return sbA0q.toString();
    }
}
