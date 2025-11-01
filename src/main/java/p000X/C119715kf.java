package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119715kf implements InterfaceC30531Og {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02 = C273318u.A00(67032);
    public final C273418w A03 = C273518x.A00(67028);
    public final FbUserSession A04;

    @NeverInline
    public C119715kf(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A04 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67841);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C1I7 c1i7;
        Runnable runnable;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            c1i7 = (C1I7) this.A02.A00.get();
            runnable = new Runnable() { // from class: X.5kg
                public static final String __redex_internal_original_name = "BusinessChatDisclosureInboxEventHandler$onInboxFragmentCreate$task$1";

                @Override // java.lang.Runnable
                public final void run() {
                    ((C119775kl) this.A00.A01.A00.get()).A01();
                }
            };
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                throw C18P.A0c(str);
            }
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322624322423987L)) {
                return;
            }
            c1i7 = (C1I7) this.A02.A00.get();
            runnable = new Runnable() { // from class: X.5lB
                public static final String __redex_internal_original_name = "BusinessChatDisclosureInboxEventHandler$onInboxVisible$task$1";

                @Override // java.lang.Runnable
                public final void run() {
                    ((C119775kl) this.A00.A01.A00.get()).A01();
                }
            };
        }
        c1i7.A01 = runnable;
        c1i7.A03 = "GraphQL";
        c1i7.A03("BusinessChatDisclosureStatusQuery");
        ((C1IT) this.A03.A00.get()).A03(c1i7.A01(), "ReplaceExisting");
    }
}
