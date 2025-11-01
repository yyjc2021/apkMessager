package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Patterns;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.KbI */
/* loaded from: classes8.dex */
public final class C43231KbI implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2474$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C43231KbI(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2474$t = i;
        this.A00 = obj3;
        this.A01 = obj5;
        this.A02 = obj2;
        this.A03 = obj;
        this.A04 = obj4;
        this.A05 = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        ExecutorService executorService;
        OG6 og6;
        switch (this.f2474$t) {
            case 0:
                TUX[] tuxArr = (TUX[]) this.A00;
                List list = (List) this.A01;
                InterfaceC60176UCg interfaceC60176UCg = (InterfaceC60176UCg) this.A02;
                C0CN c0cn = (C0CN) this.A03;
                C0CN c0cn2 = (C0CN) this.A04;
                C58696Tb8 c58696Tb8 = (C58696Tb8) this.A05;
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                int length = tuxArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    TUX tux = tuxArr[i];
                    C24750yX.A0K(tux, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC58569TUj.A04(c58696Tb8.A00, (UCI) list.get(i2), abstractC58758TcA, tux, interfaceC60176UCg.Avp(), c0cn.element, c0cn2.element);
                    i++;
                    i2++;
                }
                break;
            case 1:
                final AccountLoginSegueBloksLogin accountLoginSegueBloksLogin = (AccountLoginSegueBloksLogin) this.A00;
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A01;
                final FbUserSession fbUserSession = (FbUserSession) this.A02;
                Context context = (Context) this.A03;
                final InterfaceC50460OTs interfaceC50460OTs = (InterfaceC50460OTs) this.A04;
                Map map = (Map) this.A05;
                List list2 = (List) obj;
                quickPerformanceLogger.markerPoint(896612552, "client_data_fetch_end");
                if (accountLoginSegueBloksLogin.A01 == null) {
                    accountLoginSegueBloksLogin.A01 = (NNI) AbstractC272018e.A07(context, 115613);
                }
                Activity activity = (Activity) interfaceC50460OTs;
                JSONObject jSONObject = new JSONObject(map);
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(new JSONObject((Map) it.next()));
                    }
                    jSONObject.put("account_list", jSONArray);
                    String strA00 = AbstractC44809L6o.A00(49);
                    NNI nni = accountLoginSegueBloksLogin.A01;
                    C24750yX.A0G(activity, 2);
                    C51q c51qA0C = ((C186188pa) C273418w.A0D(nni.A02)).A0C(activity);
                    TreeSet treeSet = new TreeSet();
                    if (c51qA0C.BRi(NNI.A0F)) {
                        AccountManager accountManager = AccountManager.get(context);
                        C24750yX.A0C(accountManager);
                        Account[] accounts = accountManager.getAccounts();
                        if (accounts != null) {
                            for (Account account : accounts) {
                                if (C18O.A1V(account.name, Patterns.EMAIL_ADDRESS)) {
                                    treeSet.add(account.name);
                                }
                            }
                        }
                    }
                    jSONObject.put(strA00, new JSONArray((Collection) treeSet));
                    AbstractC272018e.A05(115549);
                    jSONObject.put("INTERNAL_INFRA_THEME", "THREE_C");
                    jSONObject.put(AbstractC44809L6o.A00(142), new JSONObject(AnonymousClass001.A0w()));
                } catch (JSONException e) {
                    C18960nH.A05(AccountLoginSegueBloksLogin.class, AbstractC44809L6o.A00(240), e);
                }
                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                LEM lem = (LEM) C272118f.A01(131715);
                LEO leo = new LEO(jSONObject);
                AbstractC85643yp.A01(quickPerformanceLoggerA0m, C0RG.A00, ConstantsKt.CAMERA_ID_BACK, TimeUnit.NANOSECONDS, 896612552, 0);
                Runnable runnable = new Runnable() { // from class: X.KWL
                    public static final String __redex_internal_original_name = "AccountLoginSegueBloksLogin$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        AccountLoginSegueBloksLogin.A00(fbUserSession, accountLoginSegueBloksLogin, interfaceC50460OTs);
                    }
                };
                JXA jxa = (JXA) C28231Dh.A01(activity, 115614);
                C41681Jlg c41681Jlg = (C41681Jlg) C28231Dh.A01(context, 115612);
                C24750yX.A0G(fbUserSession, 0);
                JP6 jp6 = (JP6) AbstractC36439HSu.A0o(fbUserSession, JP6.class, C43505KgY.A00);
                quickPerformanceLoggerA0m.markerPoint(896612552, "request_login_screen_start");
                C37794Hxb c37794Hxb = new C37794Hxb(activity, fbUserSession, accountLoginSegueBloksLogin, c41681Jlg, jxa, quickPerformanceLoggerA0m, jp6, runnable);
                C0M4 c0m4 = ((C85863zD) AbstractC272018e.A05(115611)).A01.A00;
                C44955LEa c44955LEa = (C44955LEa) c0m4.get();
                MJG mjg = MJG.A0S;
                String strA002 = mjg.A00(c44955LEa.A03(mjg, false));
                C24750yX.A0C(strA002);
                if (!strA002.equals(AbstractC44809L6o.A00(480))) {
                    quickPerformanceLoggerA0m.markerAnnotate(896612552, "m4a_fallback_graphql_timeout_group", strA002);
                }
                if (((C44955LEa) c0m4.get()).A03(mjg, true) == 1) {
                    executorService = (ExecutorService) (C18N.A1X(C18N.A0N(accountLoginSegueBloksLogin.A03), 18310596634105896L) ? accountLoginSegueBloksLogin.A04 : accountLoginSegueBloksLogin.A02).get();
                    C24750yX.A0G(executorService, 4);
                    og6 = new OG6(context, fbUserSession, c37794Hxb, lem, leo, null, 896612552, 4, C05A.A0E(), executorService);
                } else {
                    jp6.A00 = new JP5();
                    jxa.A07 = activity.getIntent().getBooleanExtra("caa_add_account_flow", false);
                    KWM kwm = new KWM(fbUserSession, jxa, runnable);
                    jxa.A06 = kwm;
                    jxa.A01.postDelayed(kwm, JXA.A00(jxa) ? 4000L : 60000L);
                    C40754JQz c40754JQz = jp6.A00.A00;
                    executorService = (ExecutorService) (C18N.A1X(C18N.A0N(accountLoginSegueBloksLogin.A03), 18310596634105896L) ? accountLoginSegueBloksLogin.A04 : accountLoginSegueBloksLogin.A02).get();
                    C24750yX.A0G(executorService, 5);
                    og6 = new OG6(context, fbUserSession, c37794Hxb, lem, leo, c40754JQz, 896612552, null, C05A.A0E(), executorService);
                }
                executorService.execute(og6);
                break;
            default:
                return NOC.A03((NOC) this.A00, (InterfaceC09350Kg) obj, (C22775ArS[]) this.A01, (C23944BRv[]) this.A05, (BTO[]) this.A02, (C46095Lq4[]) this.A04, (C46115Lqi[]) this.A03);
        }
        return C0Es.A00;
    }
}
