package com.meta.wearable.constellation.assistant;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52099PVv;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class ConstellationAssistantTemplateRequest extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final ConstellationAssistantTemplateRequest DEFAULT_INSTANCE;
    public static final int INTERACTIONID_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int TEMPLATEREQUESTID_FIELD_NUMBER = 3;
    public static final int UI_FIELD_NUMBER = 2;
    public String interactionId_ = "";
    public AbstractC51192OmL ui_ = AbstractC51192OmL.A00;
    public String templateRequestId_ = "";

    static {
        ConstellationAssistantTemplateRequest constellationAssistantTemplateRequest = new ConstellationAssistantTemplateRequest();
        DEFAULT_INSTANCE = constellationAssistantTemplateRequest;
        AbstractC51181Om7.A08(constellationAssistantTemplateRequest, ConstellationAssistantTemplateRequest.class);
    }

    public static C52099PVv newBuilder() {
        return (C52099PVv) DEFAULT_INSTANCE.A0A();
    }

    public static ConstellationAssistantTemplateRequest parseFrom(ByteBuffer byteBuffer) {
        return (ConstellationAssistantTemplateRequest) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\n\u0003\u0208", new Object[]{"interactionId_", "ui_", "templateRequestId_"});
            case NEW_MUTABLE_INSTANCE:
                return new ConstellationAssistantTemplateRequest();
            case NEW_BUILDER:
                return new C52099PVv();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (ConstellationAssistantTemplateRequest.class) {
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
