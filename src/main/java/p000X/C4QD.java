package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.4QD */
/* loaded from: classes3.dex */
public abstract class C4QD extends AbstractC878046y {
    public static final C89764Gp A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C89764Gp c89764Gp = new C89764Gp();
        c89764Gp.A00 = fbUserSession;
        c89764Gp.A08 = AbstractC29061Hl.A02(fbUserSession, 16585);
        c89764Gp.A07 = AbstractC29061Hl.A02(fbUserSession, 98354);
        c89764Gp.A06 = AbstractC29061Hl.A02(fbUserSession, 82293);
        c89764Gp.A0C = AbstractC29061Hl.A02(fbUserSession, 16585);
        c89764Gp.A0E = AbstractC29061Hl.A02(fbUserSession, 98575);
        c89764Gp.A0F = AbstractC29061Hl.A02(fbUserSession, 98576);
        c89764Gp.A0G = AbstractC29061Hl.A02(fbUserSession, 98374);
        c89764Gp.A09 = C273318u.A00(100464);
        c89764Gp.A0L = C273318u.A00(67523);
        c89764Gp.A0B = C273518x.A00(68117);
        c89764Gp.A01 = C273318u.A00(68883);
        c89764Gp.A0D = C273518x.A00(68893);
        c89764Gp.A0N = C273318u.A00(66216);
        c89764Gp.A0M = AbstractC29061Hl.A02(fbUserSession, 100465);
        c89764Gp.A0A = C273318u.A00(82985);
        c89764Gp.A0K = AbstractC29061Hl.A02(fbUserSession, 98567);
        c89764Gp.A0P = ((C1ZH) C271818c.A00(16645).get()).A00("notification_instance");
        c89764Gp.A0H = C273518x.A00(16436);
        c89764Gp.A03 = C273518x.A00(16429);
        c89764Gp.A04 = C18N.A0L();
        c89764Gp.A05 = C273518x.A00(98707);
        c89764Gp.A0J = AbstractC29061Hl.A02(fbUserSession, 100467);
        c89764Gp.A0I = AbstractC29061Hl.A02(fbUserSession, 49302);
        c89764Gp.A02 = C273318u.A00(100471);
        C883049l c883049l = (C883049l) C1Y5.A00("com_facebook_messaging_msys_pushnotifications_plugins_interfaces_armadillonotificationclient_ArmadilloNotificationClientInterfaceSpec", "All", new Object[]{fbUserSession, FbInjector.A00()});
        C48L c48l = new C48L();
        c48l.A00 = c883049l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c89764Gp.A0O = c48l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c89764Gp;
    }
}
