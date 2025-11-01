package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Preconditions;
import java.util.Map;

/* renamed from: X.3Lb */
/* loaded from: classes2.dex */
public final class C70453Lb {
    public final C0M4 A00 = C271818c.A00(65727);
    public final AnonymousClass497 A02 = (AnonymousClass497) C272118f.A01(65648);
    public final C1GO A03 = (C1GO) C272118f.A01(65725);
    public final C0M4 A01 = C271818c.A00(16518);
    public final C0M4 A04 = C271818c.A00(16518);

    public static void A00(C70453Lb c70453Lb, String str, Throwable th, Map map) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c70453Lb.A04.get(), "android_messenger_failed_fetch");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("type", (th.getCause() == null ? th.getClass() : th.getCause().getClass()).getName());
            c62112rgA0A.A7f("reason", th.getMessage());
            c62112rgA0A.A7f("extra", map.toString());
            c62112rgA0A.Beo();
        }
    }

    public void A01(CallerContext callerContext) {
        C0NH c0nhA0I = C18N.A0I(this.A00);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Got a null ViewerContextUser, caller context:");
        sbA0k.append(callerContext);
        sbA0k.append(", LoggedInUser: ");
        AnonymousClass497 anonymousClass497 = this.A02;
        sbA0k.append(anonymousClass497.Awz());
        sbA0k.append(", ViewerContextUserId: ");
        sbA0k.append(anonymousClass497.Ax1() == ViewerContext.A01 ? null : anonymousClass497.Ax1().mUserId);
        sbA0k.append(", isMaskingCurrentCredentials: ");
        sbA0k.append(((AnonymousClass194) anonymousClass497).A0H.A04);
        sbA0k.append(", hasReportedAuthSyncError: ");
        sbA0k.append(false);
        sbA0k.append(", isLoggedIn: ");
        sbA0k.append(anonymousClass497.BYw());
        sbA0k.append(", isLoggingOut: ");
        sbA0k.append(anonymousClass497.BZ1());
        sbA0k.append(", isAppBackgrounded: ");
        C1GO c1go = this.A03;
        sbA0k.append(c1go.A0I());
        sbA0k.append(", isUserInApp: ");
        sbA0k.append(c1go.A0J());
        sbA0k.append(", isAppInitialized: ");
        sbA0k.append(C18O.A1T((c1go.A0X > 0L ? 1 : (c1go.A0X == 0L ? 0 : -1))));
        sbA0k.append(", isApplicationFirstRunOnInstall: ");
        sbA0k.append(C1GO.A04());
        sbA0k.append(", isApplicationFirstRunOnUpgrade: ");
        sbA0k.append(C1GO.A05());
        sbA0k.append(", isAppStartedInBackground: ");
        c0nhA0I.DBI("null_logged_in_user", AnonymousClass001.A0b(c1go.A0E(), sbA0k));
    }

    public void A02(String str) {
        Preconditions.checkNotNull(str);
        C18N.A0I(this.A00).DBH(C09D.A00("gql_threads_null", str));
    }

    public void A03(String str, long j, String str2, String str3, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A01.get(), "orca_thread_list_query");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5N(AbstractC165597oP.A00(199), Boolean.valueOf(z));
            c62112rgA0A.A6X("latency", Long.valueOf(j));
            c62112rgA0A.A0E("is_resubmit");
            c62112rgA0A.A0E("is_split");
            c62112rgA0A.A7f("extra", str);
            c62112rgA0A.A7f("error", str2);
            c62112rgA0A.A7f("caller_context", str3);
            c62112rgA0A.Beo();
        }
    }

    public void A04(String str, Object... objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                C18N.A0I(this.A00).DBH(C09D.A00("gql_threads_null", str));
                throw AnonymousClass001.A0R(AbstractC10760Rg.A0k("gql_threads_null", ": ", str));
            }
        }
    }
}
