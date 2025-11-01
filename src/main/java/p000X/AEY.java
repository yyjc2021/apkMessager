package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.implementation.ThreadSettingsButtonImplementation;

/* loaded from: classes5.dex */
public final class AEY implements S2B {

    /* renamed from: $t */
    public final int f783$t;
    public final Object A00;
    public final Object A01;

    public AEY(Object obj, Object obj2, int i) {
        this.f783$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        EA0 ea0;
        String strA0n;
        int i;
        EA0 ea02;
        switch (this.f783$t) {
            case 0:
                C24750yX.A0G(view, 0);
                ea0 = (EA0) this.A00;
                strA0n = AbstractC93744aC.A0n((ThreadKey) this.A01);
                i = 39;
                break;
            case 1:
                C24750yX.A0G(view, 0);
                ea0 = (EA0) this.A00;
                strA0n = AbstractC93744aC.A0n((ThreadKey) this.A01);
                i = 37;
                break;
            case 2:
                C24750yX.A0G(view, 0);
                if (((C142926mH) this.A01).A00.A00()) {
                    return;
                }
                ea02 = (EA0) this.A00;
                ea02.BsJ(view, null, 6);
                return;
            default:
                ThreadSettingsButtonImplementation threadSettingsButtonImplementation = (ThreadSettingsButtonImplementation) this.A00;
                ea02 = (EA0) this.A01;
                ((C40371pX) threadSettingsButtonImplementation.A02.get()).A00("Click on thread setting button", C0RG.A15);
                GC4 gc4 = (GC4) AbstractC272018e.A05(82967);
                FbUserSession fbUserSession = threadSettingsButtonImplementation.A01;
                Context context = threadSettingsButtonImplementation.A00;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C134296Sd c134296Sd = threadSettingsButtonImplementation.A07;
                gc4.A01(context, fbUserSession, interfaceC875145mA00, threadSettingsButtonImplementation.A04, threadSettingsButtonImplementation.A05, threadSettingsButtonImplementation.A06, c134296Sd, AbstractC36434HSp.A00(111));
                ea02.BsJ(view, null, 6);
                return;
        }
        ea0.BsJ(view, strA0n, i);
    }
}
