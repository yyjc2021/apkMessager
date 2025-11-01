package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.EFg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30255EFg implements InterfaceC22350AkB {
    public static final Set A06 = C18N.A13("xma_view_on_fb");
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final C138766ei A04;
    public final EnumC93794aH A05;

    public C30255EFg(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        AbstractC22363AkO.A1U(context, enumC93794aH, threadKey, fbUserSession);
        this.A01 = context;
        this.A05 = enumC93794aH;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(66261);
        AbstractC272018e.A05(68745);
        this.A04 = new C138766ei(fbUserSession, context);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (A06.contains(c130906Du.A06)) {
            C138766ei c138766ei = this.A04;
            if (C18P.A1Z(c138766ei.A02)) {
                C138826ep c138826ep = C138816eo.A05;
                FbUserSession fbUserSession = c138766ei.A01;
                Context context = c138766ei.A00;
                GvE gvE = new GvE();
                gvE.A00 = fbUserSession;
                gvE.A02 = C1CO.A03();
                gvE.A01 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c138826ep.A00(context, AbstractC22356AkH.A0C(context, 1), fbUserSession, gvE).A00(fbUserSession, new C34415GQg(MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, "appmanager", "view_on_fb_cta", "appmanager", "appmanager", AbstractC10760Rg.A0Z("m4a_", "view_on_fb_cta"), "", ""))) {
                    return true;
                }
            }
            Uri uri = c130906Du.A00;
            if (uri != null || (uri = c130906Du.A01) != null) {
                ((C187228rQ) C273418w.A0D(this.A00)).A03(this.A01, uri, this.A02, this.A03, this.A05, c113955Wf, null);
                return true;
            }
        }
        return false;
    }
}
