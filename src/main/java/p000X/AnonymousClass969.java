package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.adminactions.removemessageoptions.ProfileMoreActionsBottomSheet;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import kotlin.jvm.functions.Function1;

/* renamed from: X.969 */
/* loaded from: classes5.dex */
public final class AnonymousClass969 implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f651$t;
    public final Object A00;
    public final Object A01;

    public AnonymousClass969(Object obj, Object obj2, int i) {
        this.f651$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        switch (this.f651$t) {
            case 0:
                C1924395n c1924395n = (C1924395n) this.A01;
                c1924395n.A00 = user;
                if (user == null || !user.A0D()) {
                    return;
                }
                ((C866941r) C273418w.A0D(c1924395n.A03)).A01(C18O.A0g(((OnThreadOpened) this.A00).A01), C21772Aa9.A00);
                return;
            case 1:
                if (user != null) {
                    AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation = (AdmodRemoveMessageCtaImplementation) this.A01;
                    MemberActionsState memberActionsState = (MemberActionsState) this.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    ThreadSummary threadSummary = admodRemoveMessageCtaImplementation.A06;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C0X0 c0x0 = admodRemoveMessageCtaImplementation.A01;
                    C24750yX.A0G(c0x0, 3);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("user", user);
                    bundleA0G.putParcelable("thread_summary", threadSummary);
                    bundleA0G.putParcelable("member_action_state", memberActionsState);
                    ProfileMoreActionsBottomSheet profileMoreActionsBottomSheet = new ProfileMoreActionsBottomSheet();
                    profileMoreActionsBottomSheet.setArguments(bundleA0G);
                    profileMoreActionsBottomSheet.A0x(c0x0, "ProfileMoreActionsBottomSheet");
                    return;
                }
                return;
            default:
                if (user == null) {
                    C1CP c1cp = new C1CP();
                    c1cp.A04(((UserKey) this.A01).f3830id);
                    c1cp.A1w = true;
                    user = new User(c1cp);
                }
                ((Function1) this.A00).invoke(user);
                return;
        }
    }
}
