package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187638sG implements S2B {

    /* renamed from: $t */
    public final int f517$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C187638sG(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f517$t = i;
        this.A03 = obj2;
        this.A02 = obj4;
        this.A01 = obj;
        this.A04 = obj3;
        this.A00 = obj5;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        if (this.f517$t != 0) {
            C181488gO c181488gO = (C181488gO) this.A02;
            ThreadKey threadKey = c181488gO.A03.A0V;
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            boolean zA01 = !C18N.A1X(C1CO.A08(), 36313544765742400L) ? false : AbstractC125395vI.A01(c181488gO.A05, ((FbUserSessionImpl) fbUserSession).A00);
            ThreadSummary threadSummary = c181488gO.A05;
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams = new GamesDiscoveryExtensionParams(threadKey, zA01, AbstractC125395vI.A02(threadSummary, str), AbstractC125395vI.A03(threadSummary, str));
            InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) this.A00;
            if (interfaceC141096ir != null) {
                interfaceC141096ir.AGV(EDJ.A01(gamesDiscoveryExtensionParams, new ExtensionIconModel(EnumC34141dR.A1h, ((InterfaceC187048r6) this.A03).B0P().Axd())));
                return;
            }
            return;
        }
        C24750yX.A0G(view, 0);
        C5TV c5tv = (C5TV) this.A03;
        if (c5tv.A0P() && C18N.A1X(C1CO.A03(), 72343308147959631L)) {
            c5tv.A04();
        }
        C142906mF c142906mF = (C142906mF) this.A04;
        C273318u.A06(c142906mF.A02.A00.A00, 67335);
        C2B8 c2b8 = C2B8.A0O;
        FbUserSession fbUserSession2 = (FbUserSession) this.A01;
        C2BJ c2bjA00 = C2B3.A00(c142906mF.A01, fbUserSession2, c2b8);
        if (c2bjA00.A0G() && ((C41321rL) this.A02).A0G(fbUserSession2)) {
            c2bjA00.A02();
        }
        ((EA0) this.A00).BsJ(view, null, 10);
    }
}
