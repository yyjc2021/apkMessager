package com.facebook.messenger.app;

import com.facebook.appuserstatus.BaseAppUserStatusDelegate;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0LV;
import p000X.C0M4;
import p000X.C0Z3;
import p000X.C19200nf;
import p000X.C19p;
import p000X.C272118f;
import p000X.C2AO;
import p000X.C40321pS;
import p000X.C40331pT;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC90234Iy;
import p000X.L77;

/* loaded from: classes.dex */
public class MessengerLoggedInUserProvider extends C0Z3 {

    public final class Impl extends BaseAppUserStatusDelegate {
        public InterfaceC12750aj A00;
        public final C0M4 A01;
        public final C0M4 A02;
        public final C0M4 A03;
        public final C0M4 A04;

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate
        public boolean A0i() {
            InterfaceC12750aj interfaceC12750aj = this.A00;
            Preconditions.checkNotNull(interfaceC12750aj);
            return AnonymousClass001.A1U(interfaceC12750aj.get());
        }

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate
        public boolean A0j() {
            return ((C2AO) this.A02.get()).A09();
        }

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate
        public boolean A0l() {
            return ((C40321pS) this.A01.get()).A00().A02() && ((C40331pT) this.A04.get()).A03();
        }

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C0Z3 c0z32 = ((C0LV) this).A00;
            this.A01 = AbstractC272018e.A03(c0z32.getContext(), 16689);
            this.A03 = C272118f.A00(65777);
            this.A04 = AbstractC272018e.A03(c0z32.getContext(), 67053);
            this.A02 = C272118f.A00(66068);
        }

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate, com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            super.A0b();
            this.A00 = new C19200nf(this, 5);
        }

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate
        public String A0h() {
            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
            if (viewerContext != null) {
                return viewerContext.A01();
            }
            return null;
        }

        @Override // com.facebook.appuserstatus.BaseAppUserStatusDelegate
        public boolean A0k() {
            C0Z3 c0z3 = ((C0LV) this).A00;
            MsgrGrowthChatHeadsEnabledLogger msgrGrowthChatHeadsEnabledLogger = (MsgrGrowthChatHeadsEnabledLogger) AbstractC272018e.A07(c0z3.getContext(), 49194);
            C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(c0z3.getContext(), 65552));
            msgrGrowthChatHeadsEnabledLogger.A01();
            return AnonymousClass001.A1U(AbstractC272018e.A07(c0z3.getContext(), 98399)) && ((L77) this.A03.get()).A0B();
        }
    }

    @Override // p000X.C0Z3
    public C0LV A07() {
        return new Impl(this);
    }
}
