package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9XF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9XF extends AbstractC188148tm {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final InterfaceC875945w A02;
    public final InterfaceC22078AfE A03;

    @NeverInline
    public C9XF(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC22078AfE interfaceC22078AfE) {
        C18Q.A0J(1, fbUserSession, migColorScheme, interfaceC22078AfE, interfaceC875945w);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A03 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
    }

    public static final void A00(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf, C9XF c9xf) {
        if (!c9xf.A03.Buz(view, interfaceC1519178w, c113955Wf)) {
            C18960nH.A0E("MentionsCustomTemplateXmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
        }
        OnXmaCtaClicked.A00(interfaceC1519178w, c9xf.A02, c113955Wf, null);
    }
}
