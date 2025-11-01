package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.events.handlers.interop.ThirdPartyChatsOptInStateEventHandler;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DZt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28408DZt implements C4EK, C4F9 {
    public static final Map A09 = C05A.A0D(AbstractC93754aD.A1b("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", AbstractC22357AkI.A0e(new C1OT(AbstractC16250gj.A1H(AbstractC22356AkH.A1Z(0)), 0), new C1OT(AbstractC16250gj.A1H(AbstractC22356AkH.A1Z(1)), 1))));
    public Context A00;
    public FbUserSession A01;
    public C3UE A02;
    public C3UE A03;
    public C159437dd A04;
    public C28399DZk A05;
    public C28400DZl A06;
    public InterfaceC30047E6k A07;
    public InterfaceC875945w A08;

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        C3UE c3ue;
        if (i == 0) {
            c3ue = this.A02;
        } else {
            if (i != 1) {
                throw C18N.A16();
            }
            c3ue = this.A03;
        }
        return c3ue.A00;
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 2;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A09.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        C40071ov c40071ov;
        C40071ov c40071ov2;
        if (i != 0) {
            if (i != 1) {
                throw C18N.A16();
            }
            if (this.A05.isEnabled()) {
                FbUserSession fbUserSession = this.A04.A01;
                C24750yX.A0G(fbUserSession, 1);
                Da0 da0 = new Da0();
                da0.A00 = fbUserSession;
                da0.A01 = C273518x.A00(99495);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40071ov = da0;
            } else {
                c40071ov = C40071ov.A00;
            }
            return c40071ov;
        }
        if (this.A06.isEnabled()) {
            C159437dd c159437dd = this.A04;
            Context context = c159437dd.A00;
            InterfaceC30047E6k interfaceC30047E6k = c159437dd.A02;
            FbUserSession fbUserSession2 = c159437dd.A01;
            AbstractC93764aE.A0j(1, context, interfaceC30047E6k, fbUserSession2);
            ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler = new ThirdPartyChatsOptInStateEventHandler();
            thirdPartyChatsOptInStateEventHandler.A00 = context;
            thirdPartyChatsOptInStateEventHandler.A03 = interfaceC30047E6k;
            thirdPartyChatsOptInStateEventHandler.A01 = fbUserSession2;
            thirdPartyChatsOptInStateEventHandler.A02 = AbstractC93734aB.A0W();
            thirdPartyChatsOptInStateEventHandler.A04 = AnonymousClass016.A00(C0RG.A0C, C22415AlF.A00(thirdPartyChatsOptInStateEventHandler, 23));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c40071ov2 = thirdPartyChatsOptInStateEventHandler;
        } else {
            c40071ov2 = C40071ov.A00;
        }
        return c40071ov2;
    }
}
