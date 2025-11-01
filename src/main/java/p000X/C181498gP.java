package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8gP */
/* loaded from: classes5.dex */
public final class C181498gP {
    public final C273418w A00 = C273518x.A00(32873);

    public static final boolean A00(C181498gP c181498gP, InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!(interfaceC22329Ajq instanceof InterfaceC22328Ajp)) {
            return false;
        }
        InterfaceC22328Ajp interfaceC22328Ajp = (InterfaceC22328Ajp) interfaceC22329Ajq;
        if (interfaceC22328Ajp.Az3().A01() == EnumC113185Sp.NON_COLLAPSIBLE_ADMIN_MESSAGE) {
            return false;
        }
        Message messageAz3 = interfaceC22328Ajp.Az3();
        ImmutableList immutableList = C2A7.A06;
        return (messageAz3.A0D == null || !C2A7.A0V(messageAz3)) ? ((C82883ss) c181498gP.A00.A00.get()).A02(interfaceC22328Ajp.Az3()) : !((AEC) interfaceC22329Ajq).A02;
    }
}
