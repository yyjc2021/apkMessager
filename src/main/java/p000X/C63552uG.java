package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.moretab.plugins.core.tabcontent.MoreTabContentImplementation;
import redex.C$StoreFenceHelper;

/* renamed from: X.2uG */
/* loaded from: classes2.dex */
public final class C63552uG implements C4D7 {

    /* renamed from: $t */
    public final int f236$t;
    public final Object A00;

    public C63552uG(Object obj, int i) {
        this.f236$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4D7
    public final void CDM(Context context) {
        int i = this.f236$t;
        C24750yX.A0G(context, 0);
        Object obj = this.A00;
        C47697Mmh c47697Mmh = (C47697Mmh) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_tabtoolbartitleshortcut_TabToolbarTitleShortcutHandlerInterfaceSpec", "TitleShortcut", new Object[]{1 - i != 0 ? (FbUserSession) obj : ((MoreTabContentImplementation) obj).A01, context});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC47217MeQ.A00(c47697Mmh);
    }
}
