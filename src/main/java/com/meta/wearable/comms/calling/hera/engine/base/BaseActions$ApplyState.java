package com.meta.wearable.comms.calling.hera.engine.base;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52092PVo;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class BaseActions$ApplyState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ACTION_FIELD_NUMBER = 2;
    public static final BaseActions$ApplyState DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int STATE_FIELD_NUMBER = 1;
    public AbstractC51192OmL action_;
    public int bitField0_;
    public AbstractC51192OmL state_;

    static {
        BaseActions$ApplyState baseActions$ApplyState = new BaseActions$ApplyState();
        DEFAULT_INSTANCE = baseActions$ApplyState;
        AbstractC51181Om7.A08(baseActions$ApplyState, BaseActions$ApplyState.class);
    }

    public BaseActions$ApplyState() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.state_ = abstractC51192OmL;
        this.action_ = abstractC51192OmL;
    }

    public static C52092PVo newBuilder() {
        return (C52092PVo) DEFAULT_INSTANCE.A0A();
    }

    public static BaseActions$ApplyState parseFrom(ByteBuffer byteBuffer) {
        return (BaseActions$ApplyState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u100a\u0000", new Object[]{"bitField0_", "state_", "action_"});
            case NEW_MUTABLE_INSTANCE:
                return new BaseActions$ApplyState();
            case NEW_BUILDER:
                return new C52092PVo();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (BaseActions$ApplyState.class) {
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
