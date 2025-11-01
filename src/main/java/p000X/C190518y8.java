package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.rtc.views.self.SelfOverlayContentView;

/* renamed from: X.8y8 */
/* loaded from: classes5.dex */
public final class C190518y8 implements C4JB {

    /* renamed from: $t */
    public final int f580$t;
    public final Object A00;

    public C190518y8(Object obj, int i) {
        this.f580$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JB
    public void CK3() {
        switch (this.f580$t) {
            case 0:
                FbUserSession fbUserSession = C19p.A07;
                C200649fQ c200649fQ = (C200649fQ) this.A00;
                C40601pw c40601pw = (C40601pw) AbstractC165617oR.A0m(c200649fQ.A02, C1BN.A06(c200649fQ.A01), 68132);
                if (c40601pw.A05()) {
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c200649fQ.A00;
                    if (dialogInterfaceC37358Hog != null) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                    c40601pw.A03(this);
                    return;
                }
                return;
            case 1:
                C1921193q c1921193q = (C1921193q) this.A00;
                AbstractC165617oR.A0M(c1921193q.A06).A01();
                C1921193q.A00(c1921193q);
                return;
            case 2:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession2 = baseMigBottomSheetDialogFragment.fbUserSession;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (((C40601pw) C1C7.A05(fbUserSession2, 68132)).A05()) {
                    baseMigBottomSheetDialogFragment.A0z();
                    return;
                }
                return;
            case 3:
                C176268Kv.A00((C176268Kv) this.A00);
                return;
            case 4:
                C176278Kw.A00((C176278Kw) this.A00);
                return;
            case 5:
                C8Kt.A00((C8Kt) this.A00);
                return;
            case 6:
                ProfileCardFragment profileCardFragment = (ProfileCardFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C40601pw c40601pw2 = profileCardFragment.A00;
                if (c40601pw2 == null || !c40601pw2.A05()) {
                    return;
                }
                profileCardFragment.A10();
                return;
            case 7:
                C8KZ.A03((C8KZ) this.A00);
                return;
            case 8:
                SelfOverlayContentView selfOverlayContentView = (SelfOverlayContentView) this.A00;
                SelfOverlayContentView.A01(selfOverlayContentView);
                selfOverlayContentView.A05.setVisibility(((C40601pw) AbstractC29061Hl.A06(selfOverlayContentView.A03, 68132)).A05() ? 8 : 0);
                return;
            default:
                return;
        }
    }
}
