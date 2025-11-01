package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ABL implements InterfaceC22099Afh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C178118Zb A01;

    public ABL(FbUserSession fbUserSession, C178118Zb c178118Zb) {
        this.A01 = c178118Zb;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22099Afh
    public void Bpt(InterfaceC22234AiC interfaceC22234AiC, Integer num) {
        C178118Zb c178118Zb = this.A01;
        Set set = C178118Zb.A0A;
        C178138Zd c178138Zd = c178118Zb.A07;
        Message messageAz3 = interfaceC22234AiC.Az3();
        if (num == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(messageAz3, 1);
        C178138Zd.A00(c178138Zd, messageAz3, num, "tap_on_attribution_link");
    }

    @Override // p000X.InterfaceC22099Afh
    public void Bpu(InterfaceC22234AiC interfaceC22234AiC, Integer num) {
        C178118Zb c178118Zb = this.A01;
        Set set = C178118Zb.A0A;
        C178138Zd c178138Zd = c178118Zb.A07;
        Message messageAz3 = interfaceC22234AiC.Az3();
        if (num == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(messageAz3, 1);
        C178138Zd.A00(c178138Zd, messageAz3, num, "view_attribution_link");
    }
}
