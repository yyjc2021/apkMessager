package p000X;

import android.content.Context;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;

/* loaded from: classes6.dex */
public final class DWY implements InterfaceC144396ol {
    public final /* synthetic */ B6C A00;

    public DWY(B6C b6c) {
        this.A00 = b6c;
    }

    @Override // p000X.InterfaceC144396ol
    public void AS0(String str, String str2) {
    }

    @Override // p000X.InterfaceC144396ol
    public C74E BJJ() {
        return AbstractC22355AkG.A0Q(this.A00).A0I.getValue() == COB.A03 ? C74E.A04 : C74E.A02;
    }

    @Override // p000X.InterfaceC144396ol
    public boolean Bcd() {
        return false;
    }

    @Override // p000X.InterfaceC144396ol
    public void Bpz() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFP() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFQ() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFW(boolean z) {
        C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q(this.A00);
        C23154Ay6 c23154Ay6 = c23156Ay8A0Q.A0B;
        boolean z2 = C23156Ay8.A01(c23156Ay8A0Q).A04.A0U;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23154Ay6.A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A05(z2);
        }
    }

    @Override // p000X.InterfaceC144396ol
    public void CcR(boolean z) {
    }

    @Override // p000X.InterfaceC144396ol
    public void Cvc(String str) {
        C24750yX.A0G(str, 0);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = AbstractC22355AkG.A0Q(this.A00).A0B.A02.Ahw();
        if (metaAiRsysSdkRealTimeSessionAhw != null) {
            AbstractC42681u7.A02(null, null, new C29053DmF(metaAiRsysSdkRealTimeSessionAhw, null, str, null, 44), metaAiRsysSdkRealTimeSessionAhw.A0K, 3);
        }
    }

    @Override // p000X.InterfaceC144396ol
    public void DET(C74E c74e) {
        C23156Ay8 c23156Ay8A0Q;
        COB cob;
        C24750yX.A0G(c74e, 0);
        C74E c74e2 = C74E.A04;
        B6C b6c = this.A00;
        if (c74e != c74e2) {
            c23156Ay8A0Q = AbstractC22355AkG.A0Q(b6c);
            cob = COB.A02;
        } else {
            if (b6c.getActivity() == null) {
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    Context contextRequireContext = b6c.requireContext();
                    ThreadKey threadKey = C23156Ay8.A00(b6c).A03;
                    c22367AkTA0G.A0K(contextRequireContext, (C2ON) b6c.entryPoint$delegate.getValue(), threadKey, ((AiThreadIdentifier) b6c.aiThreadIdentifier$delegate.getValue()).A01, b6c.threadViewSource$delegate.getValue().toString(), true);
                    return;
                }
                return;
            }
            c23156Ay8A0Q = AbstractC22355AkG.A0Q(b6c);
            cob = COB.A03;
        }
        COB cob2 = COB.A02;
        if (cob == cob2) {
            while (!AbstractC22355AkG.A1a(cob2, c23156Ay8A0Q.A0H)) {
            }
        } else if (AbstractC27679Czo.A01()) {
            c23156Ay8A0Q.A0C.DGA(DK9.A00);
        } else {
            C23156Ay8.A06(c23156Ay8A0Q);
        }
    }

    @Override // p000X.InterfaceC144396ol
    public boolean DEV() {
        return false;
    }
}
