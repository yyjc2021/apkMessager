package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.4zC */
/* loaded from: classes4.dex */
public final class C106374zC implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "ContactsUploadConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 49611);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 132471);
    public final C0M4 A06 = new C271818c(65663);
    public final InterfaceC12750aj A0B = new C44825L7h(this, 2);
    public final C0M4 A03 = new C271818c(131160);
    public final C0M4 A05 = new C271818c(131140);
    public final C0M4 A09 = new C271818c(65777);
    public final C0M4 A07 = new C271818c(66262);
    public final C0M4 A01 = new C271818c(65725);
    public final InterfaceC12750aj A0C = new C44825L7h(this, 3);
    public final C0M4 A08 = new C271818c(16518);
    public final InterfaceC12750aj A0A = new C187298rX((Context) AbstractC272018e.A09(null, 66026), 4);

    public C106374zC(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        ((C51E) this.A0A.get()).A00("conditional_worker_event", "get_conditional_worker_provider", null);
        return this.A0C;
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        ((C51E) this.A0A.get()).A00("conditional_worker_event", "get_interval_in_milliseconds", null);
        C0M4 c0m4 = this.A02;
        if (!C18N.A1X(AbstractC93744aC.A0L(((C51G) c0m4.get()).A00), 36319231297469557L)) {
            throw AnonymousClass001.A0p();
        }
        long jAxJ = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(((C51G) c0m4.get()).A00)).AxJ(36600706274235926L, 24L) * 3600000;
        if (jAxJ <= 0) {
            return 86400000L;
        }
        return jAxJ;
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        ((C51E) this.A0A.get()).A00("conditional_worker_event", "get_privacy_context", null);
        return AbstractC93734aB.A0P(3154899401446273L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        try {
            C51E c51e = (C51E) this.A0A.get();
            C0M4 c0m4 = this.A07;
            c51e.A00("conditional_worker_event", "get_required_states", AbstractC10760Rg.A0k((!((C4BJ) c0m4.get()).BYw() || ((C4BJ) c0m4.get()).BZ1()) ? (AbstractC93754aD.A1W(c0m4) && ((C4BJ) c0m4.get()).BZ1()) ? "LoginState.LOGGING_OUT" : "LoginState.NOT_LOGGED_IN" : "LoginState.LOGGED_IN", " ", ((C1GO) this.A01.get()).A0J() ? "AppState.FOREGROUND" : "AppState.BACKGROUND"));
        } catch (Exception e) {
            e.getMessage();
            ((C51E) this.A0A.get()).A00("conditional_worker_event", "get_required_states", e.getMessage());
        }
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
        c106094yj.A01.A00 = C0RG.A0Y;
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        ((C51E) this.A0A.get()).A00("conditional_worker_event", "get_trigger", null);
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C51G) this.A02.get()).A00.A00.get())).Ac4(36319231297469557L) ? AnonymousClass501.INTERVAL : AnonymousClass501.ON_DEMAND;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        C51E c51e;
        String str;
        InterfaceC12750aj interfaceC12750aj = this.A0A;
        ((C51E) interfaceC12750aj.get()).A00("conditional_worker_event", "should_execute_conditional_worker", null);
        this.A05.get();
        String str2 = "background_job";
        ((C51E) interfaceC12750aj.get()).A00("background_job", "start_background_job", null);
        boolean zAsBoolean = ((TriState) this.A0B.get()).asBoolean(false);
        String strA00 = AbstractC56223RyW.A00(142);
        if (zAsBoolean) {
            boolean zA08 = ((L77) this.A09.get()).A08("android.permission.READ_CONTACTS");
            C0M4 c0m4 = this.A06;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = C51H.A01;
            long jAxM = fbSharedPreferencesA0Q.AxM(c28051Cd, -1L);
            long jAxM2 = C18N.A0Q(c0m4).AxM(AbstractC56222fA.A05, 86400000L);
            long j = jAxM2 < 86400000 ? 60000L : 28800000L;
            long jAxM3 = C18N.A0Q(c0m4).AxM(((C29051Hk) ((C51H) this.A04.get()).A00.get()).A03(AbstractC28041Cc.A0B, "contacts_upload/last_full_upload_success_timestamp"), -1L);
            C0M4 c0m42 = this.A03;
            long jA0D = C18P.A0D(c0m42);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A08), C18M.A00(384));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("contacts_term_accepted", "");
                c62112rgA0A.A5N("has_os_permission", Boolean.valueOf(zA08));
                c62112rgA0A.A6X("analytics_contacts_upload_interval_pref_in_ms", Long.valueOf(jAxM2));
                c62112rgA0A.A6X("last_contacts_upload_attempt_timestamp_in_ms", Long.valueOf(jAxM));
                c62112rgA0A.A6X("upload_attempt_interval_in_ms", Long.valueOf(j));
                c62112rgA0A.A6X("last_full_upload_success_timestamp_in_ms", Long.valueOf(jAxM3));
                c62112rgA0A.A6X("now_in_ms", Long.valueOf(jA0D));
                c62112rgA0A.Beo();
            }
            str2 = "background_job__protocol_remote_setting";
            if (!zA08) {
                c51e = (C51E) interfaceC12750aj.get();
                str = "no_os_permission";
            } else if (jA0D - jAxM < j) {
                c51e = (C51E) interfaceC12750aj.get();
                str = "time_interval_attempt";
            } else {
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkB(c28051Cd, C18P.A0D(c0m42));
                c48cA0V.commit();
                if (jA0D - jAxM3 >= jAxM2) {
                    return C18N.A1X(AbstractC93744aC.A0L(((C51G) this.A02.get()).A00), 2342164362225010153L);
                }
                c51e = (C51E) interfaceC12750aj.get();
                str = "time_interval_success";
            }
        } else {
            c51e = (C51E) interfaceC12750aj.get();
            str = "fail_killswitch";
        }
        c51e.A00(str2, strA00, str);
        return false;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}
