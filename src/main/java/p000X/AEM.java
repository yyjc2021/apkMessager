package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AEM implements InterfaceC22005Ae2 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C177418Ux A03;
    public final /* synthetic */ C181488gO A04;

    @NeverInline
    public AEM(FbUserSession fbUserSession, C273418w c273418w, InterfaceC881248q interfaceC881248q, C177418Ux c177418Ux, C181488gO c181488gO) {
        this.A03 = c177418Ux;
        this.A02 = interfaceC881248q;
        this.A00 = fbUserSession;
        this.A04 = c181488gO;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC22005Ae2
    public void CU8() {
        InterfaceC881248q interfaceC881248q = this.A02;
        FbUserSession fbUserSession = this.A00;
        GDE gde = (GDE) C273418w.A0D(this.A01);
        C181488gO c181488gO = this.A04;
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        gde.A02(AbstractC480329m.A00(interfaceC881248q), AbstractC157347Zq.A00(fbUserSession, message, c181488gO.A05), NavigationTrigger.A00(C51R.A5s, "forward_gutter"), false);
    }
}
