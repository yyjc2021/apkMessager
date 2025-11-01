package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.GJa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34343GJa {
    public static final C34343GJa A00 = new C34343GJa();

    public final boolean A00(EAJ eaj, InterfaceC22329Ajq interfaceC22329Ajq) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC22329Ajq, eaj);
        if (interfaceC22329Ajq instanceof C181488gO) {
            C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
            if ((c181488gO.A00() == C2A9.A0N || c181488gO.A00() == C2A9.A0M) && !c181488gO.A0l) {
                String str = eaj.BJM().AiP().A02;
                Message message = c181488gO.A03;
                if (str != null ? str.equals(AbstractC93734aB.A13(message)) : C5x9.A03(message.A1w)) {
                    return zA0Q;
                }
            }
        }
        return false;
    }
}
