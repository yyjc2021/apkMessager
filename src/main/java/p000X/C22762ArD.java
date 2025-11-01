package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.privacydisclaimer.component.BroadcastChannelNonCreatorAdminNuxBottomsheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ArD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22762ArD implements InterfaceC30531Og {
    public final InterfaceC164467mE A00;
    public final InterfaceC163717ku A01;
    public final FbUserSession A02;

    @NeverInline
    public C22762ArD(FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0J(interfaceC164467mE, interfaceC163717ku);
        this.A02 = fbUserSession;
        this.A00 = interfaceC164467mE;
        this.A01 = interfaceC163717ku;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
            throw C18P.A0c(str);
        }
        OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
        C24750yX.A0G(onNewLoaderResult, 0);
        ThreadSummary threadSummary = onNewLoaderResult.A00.A03;
        if (threadSummary != null && C2TH.A07(threadSummary) && ((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary) && ((CYL) C273318u.A05(this.A00.getContext(), 82535)).A01() && C18N.A1X(AbstractC165637oT.A0d(), 36318990788541281L)) {
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            C28051Cd c28051Cd = C1DM.A1D;
            if (fbSharedPreferencesA0W.Ac7(c28051Cd, false)) {
                return;
            }
            CHG chg = MigBottomSheetDialogFragment.A00;
            new BroadcastChannelNonCreatorAdminNuxBottomsheet().A0x(this.A01.BH4(), "BroadcastChannelNonCreatorAdminNuxBottomsheet");
            C18N.A1I(fbSharedPreferencesA0W.edit(), c28051Cd, zA0Q);
        }
    }
}
