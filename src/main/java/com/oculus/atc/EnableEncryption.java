package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PWL;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class EnableEncryption extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int BASE_FIELD_NUMBER = 4;
    public static final EnableEncryption DEFAULT_INSTANCE;
    public static final int IV_FIELD_NUMBER = 3;
    public static final int PARAMETERS_FIELD_NUMBER = 5;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PHASEDLINKSETUPSUPPORTED_FIELD_NUMBER = 7;
    public static final int PUBLICKEY_FIELD_NUMBER = 1;
    public static final int QUIRKS_FIELD_NUMBER = 6;
    public static final int SEED_FIELD_NUMBER = 2;
    public static final int SUPPORTEDLINKSETUPSERVICES_FIELD_NUMBER = 8;
    public int base_;
    public AbstractC51192OmL iv_;
    public int parameters_;
    public boolean phasedLinkSetupSupported_;
    public AbstractC51192OmL publicKey_;
    public int quirks_;
    public AbstractC51192OmL seed_;
    public long supportedLinkSetupServices_;

    static {
        EnableEncryption enableEncryption = new EnableEncryption();
        DEFAULT_INSTANCE = enableEncryption;
        AbstractC51181Om7.A08(enableEncryption, EnableEncryption.class);
    }

    public EnableEncryption() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.publicKey_ = abstractC51192OmL;
        this.seed_ = abstractC51192OmL;
        this.iv_ = abstractC51192OmL;
    }

    public static PWL newBuilder() {
        return (PWL) DEFAULT_INSTANCE.A0A();
    }

    public static EnableEncryption parseFrom(ByteBuffer byteBuffer) {
        return (EnableEncryption) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU pdU, Object obj, Object obj2) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (pdU) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004\u000b\u0005\u000b\u0006\f\u0007\u0007\b\u0003", new Object[]{"publicKey_", "seed_", "iv_", "base_", "parameters_", "quirks_", "phasedLinkSetupSupported_", "supportedLinkSetupServices_"});
            case NEW_MUTABLE_INSTANCE:
                return new EnableEncryption();
            case NEW_BUILDER:
                return new PWL();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (EnableEncryption.class) {
                    interfaceC55763Ro7A00 = PARSER;
                    if (interfaceC55763Ro7A00 == null) {
                        C51185OmD c51185OmD = C51249OoU.A01;
                        interfaceC55763Ro7A00 = AbstractC51180Om6.A00(DEFAULT_INSTANCE);
                        PARSER = interfaceC55763Ro7A00;
                    }
                }
                return interfaceC55763Ro7A00;
            default:
                throw AnonymousClass001.A0p();
        }
    }
}
