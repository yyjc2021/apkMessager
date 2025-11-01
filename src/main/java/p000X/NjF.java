package p000X;

import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public final class NjF implements CallerContextable {
    public static final CallerContext A0B = CallerContext.A06(NjF.class);
    public static final String __redex_internal_original_name = "LoginOperations";
    public final C43M A00 = (C43M) C272118f.A01(32921);
    public final Set A07 = AbstractC272018e.A0A(381);
    public final Set A0A = C28961Hb.A00(AbstractC272018e.A0A(303), C272118f.A02(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH));
    public final C0M4 A05 = C271818c.A00(101382);
    public final C0M4 A02 = C271818c.A00(101384);
    public final C0M4 A09 = C271818c.A00(131478);
    public final C0M4 A03 = C271918d.A00(131314);
    public final C0M4 A01 = C271818c.A00(131476);
    public final C0M4 A06 = C271918d.A00(131578);
    public final C0M4 A04 = C271818c.A00(16422);
    public final C0M4 A08 = C271818c.A00(65782);

    public void A00(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A01;
        AccountSwitchPerfLogger accountSwitchPerfLoggerA08 = AbstractC44810L6p.A08(c0m4);
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA08, "AccountLogin_start");
        accountSwitchPerfLoggerA08.A01 = C273418w.A00(accountSwitchPerfLoggerA08.A06);
        C0M4 c0m42 = this.A05;
        boolean z = ((C34101G5h) c0m42.get()).A01;
        String strA00 = C18M.A00(1485);
        if (!z) {
            C0M4 c0m43 = this.A09;
            ((C48390N2d) c0m43.get()).A00("start_load_components");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                C49525Npy.A00(arrayListA0t, it);
            }
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "ExperimentOperations_start");
            for (InterfaceC50549OYa interfaceC50549OYa : this.A0A) {
                C48390N2d c48390N2d = (C48390N2d) c0m43.get();
                String strAvF = interfaceC50549OYa.AvF();
                c48390N2d.A00(AbstractC10760Rg.A0Z(":afterLogin_start", strAvF));
                interfaceC50549OYa.A83(fbUserSession);
                ((C48390N2d) c0m43.get()).A00(AbstractC10760Rg.A0Z(":afterLogin_done", strAvF));
                C4ZB c4zbAbK = interfaceC50549OYa.AbK();
                if (c4zbAbK != null) {
                    arrayListA0t.add(c4zbAbK);
                }
            }
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "ExperimentOperations_end");
            C863740i c863740iA0T = AbstractC44812L6r.A0T();
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLoginQueries_start");
            ((C48390N2d) c0m43.get()).A00("fetch_batch_components_start");
            this.A00.A00(AbstractC93744aC.A0C(this), c863740iA0T, arrayListA0t, "handleLogin");
            ((C48390N2d) c0m43.get()).A00("fetch_batch_components_done");
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLoginQueries_end");
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLogin_end");
            ((C2OL) this.A02.get()).A00();
        } else if (((C34101G5h) c0m42.get()).A06) {
            Future futureSubmit = ((ExecutorService) this.A04.get()).submit(new L7R(fbUserSession, this, 3));
            ((C48374N0r) this.A06.get()).A01(fbUserSession, A0B, "fetchPersistentComponents", null);
            futureSubmit.get();
        } else {
            C48374N0r c48374N0r = (C48374N0r) this.A06.get();
            CallerContext callerContext = A0B;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it2 = this.A07.iterator();
            while (it2.hasNext()) {
                C49525Npy.A00(arrayListA0t2, it2);
            }
            c48374N0r.A01(fbUserSession, callerContext, "handleLogin", arrayListA0t2);
        }
        ((C467123s) this.A08.get()).A00(strA00);
    }
}
