package com.google.repack.protobuf;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52065PUn;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class Api extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final Api DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    public int bitField0_;
    public InterfaceC56206RyA methods_;
    public InterfaceC56206RyA mixins_;
    public String name_ = "";
    public InterfaceC56206RyA options_;
    public SourceContext sourceContext_;
    public int syntax_;
    public String version_;

    static {
        Api api = new Api();
        DEFAULT_INSTANCE = api;
        AbstractC51181Om7.A08(api, Api.class);
    }

    public Api() {
        C51191OmJ c51191OmJ = C51191OmJ.A02;
        this.methods_ = c51191OmJ;
        this.options_ = c51191OmJ;
        this.version_ = "";
        this.mixins_ = c51191OmJ;
    }

    public static C52065PUn newBuilder() {
        return (C52065PUn) DEFAULT_INSTANCE.A0A();
    }

    public static Api parseFrom(ByteBuffer data) {
        return (Api) AbstractC51181Om7.A04(DEFAULT_INSTANCE, data);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU method, Object arg0, Object arg1) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (method) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001\u0208\u0002\u001b\u0003\u001b\u0004\u0208\u0005\u1009\u0000\u0006\u001b\u0007\f", new Object[]{"bitField0_", "name_", "methods_", Method.class, "options_", Option.class, "version_", "sourceContext_", "mixins_", Mixin.class, "syntax_"});
            case NEW_MUTABLE_INSTANCE:
                return new Api();
            case NEW_BUILDER:
                return new C52065PUn();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (Api.class) {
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
