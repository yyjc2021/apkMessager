package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.instagram.common.notifications.push.intf.PushChannelType;

/* loaded from: classes9.dex */
public abstract class NHQ {
    public static void A00(AnonymousClass088 anonymousClass088, C62112rg c62112rg, PushChannelType pushChannelType, String str) {
        c62112rg.A5q(EnumC56825SXn.TOKEN_REGISTRATION, "request_type");
        c62112rg.A7f(TraceFieldType.RequestID, str);
        c62112rg.A5q(anonymousClass088, "universe");
        c62112rg.A5q((pushChannelType == PushChannelType.A05 || pushChannelType == PushChannelType.A04) ? MKX.FCM : pushChannelType == PushChannelType.A03 ? MKX.FBNS : pushChannelType == PushChannelType.A02 ? MKX.ADM : MKX.UNKNOWN, AbstractC93724aA.A00(460));
        c62112rg.A7f("request_source", "client_other");
        c62112rg.A5q(MKJ.INVALID, "service_sub_type");
    }

    public static final void A01(InterfaceC12540aG interfaceC12540aG, EnumC56826SXo enumC56826SXo, PushChannelType pushChannelType, String str) {
        C24750yX.A0G(interfaceC12540aG, 0);
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(1118));
        if (c62112rgA0A.isSampled()) {
            A00(enumC56826SXo, c62112rgA0A, pushChannelType, str);
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(InterfaceC12540aG interfaceC12540aG, EnumC56826SXo enumC56826SXo, PushChannelType pushChannelType, String str) {
        C24750yX.A0G(interfaceC12540aG, 0);
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(1119));
        if (c62112rgA0A.isSampled()) {
            A00(enumC56826SXo, c62112rgA0A, pushChannelType, str);
            c62112rgA0A.Beo();
        }
    }
}
