package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import java.util.Set;

/* renamed from: X.KGi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42664KGi implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f2417$t;
    public final Object A00;
    public final Object A01;

    public C42664KGi(Object obj, Object obj2, int i) {
        this.f2417$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        boolean z;
        int iA00;
        int i;
        switch (this.f2417$t) {
            case 0:
                iA00 = C0D8.A00(-208879983);
                BugReportFragment.A02((Intent) this.A01, (BugReportFragment) this.A00);
                i = 1828320658;
                break;
            case 1:
                C42039JuN c42039JuN = (C42039JuN) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String stringExtra = intent.getStringExtra("fetch_token_join_id");
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C40691qE c40691qEA0t = AbstractC93734aB.A0t(((JXH) c42039JuN.A09.get()).A05);
                Set set = JXH.A09;
                if (c40691qEA0t.A07(set)) {
                    z = C18N.A1X(interfaceC90164IoA08, 36310632788853795L);
                }
                if (z) {
                    C42039JuN.A06(fbUserSession, c42039JuN, "zero_rating_state_changed_received", stringExtra);
                }
                if (c42039JuN.A04 == null && c42039JuN.A01 == null) {
                    return;
                }
                if (AbstractC93734aB.A0t(((JXH) c42039JuN.A09.get()).A05).A07(set) && C18N.A1X(interfaceC90164IoA08, 36310632788591649L)) {
                    C42039JuN.A06(fbUserSession, c42039JuN, "zero_rating_state_changed_received", stringExtra);
                }
                C39293IlR c39293IlRA00 = C42039JuN.A00(c42039JuN, "zero_rating_state_changed_received", intent.getStringExtra(C18M.A00(2149)));
                C42039JuN.A05(fbUserSession, c42039JuN, c39293IlRA00, "zero_rating_state_changed_received", stringExtra);
                C42039JuN.A0A(c42039JuN, c39293IlRA00, "end_zero_rating_state_changed");
                return;
            case 2:
                iA00 = C0D8.A00(-848296866);
                C24750yX.A0G(context, 0);
                ForegroundLocationFrameworkController foregroundLocationFrameworkController = (ForegroundLocationFrameworkController) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                synchronized (foregroundLocationFrameworkController) {
                    C273418w.A0G(foregroundLocationFrameworkController.A0F);
                    C1BN.A09();
                    if (!C18N.A1X(C1CO.A08(), 36310671431894161L) && foregroundLocationFrameworkController.A05) {
                        ForegroundLocationFrameworkController.A05(foregroundLocationFrameworkController);
                        if (ForegroundLocationFrameworkController.A08(foregroundLocationFrameworkController)) {
                            ForegroundLocationFrameworkController.A04(context, fbUserSession2, foregroundLocationFrameworkController, 500L);
                        }
                    }
                }
                i = 1479677853;
                break;
            case 3:
                iA00 = C0D8.A00(2080672629);
                C41863Jqj.A01((FbUserSession) this.A01, (C41863Jqj) this.A00);
                i = 2134029094;
                break;
            default:
                iA00 = C0D8.A00(-1476431520);
                C41621Jkb c41621Jkb = (C41621Jkb) this.A01;
                if (!c41621Jkb.A01) {
                    C41621Jkb.A00(c41621Jkb);
                }
                i = 55181989;
                break;
        }
        C0D8.A01(i, iA00);
    }
}
