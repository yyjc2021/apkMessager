package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicidentity.usernames.quickpromotion.fragments.C0171x405582b1;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AEW implements E8O {
    public final /* synthetic */ C0171x405582b1 A00;

    public AEW(C0171x405582b1 c0171x405582b1) {
        this.A00 = c0171x405582b1;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        C0171x405582b1 c0171x405582b1 = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        FbUserSession fbUserSession = c0171x405582b1.fbUserSession;
        C24750yX.A0G(fbUserSession, 1);
        C195519Jy c195519Jy = new C195519Jy();
        c195519Jy.A00 = fbUserSession;
        c195519Jy.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195519Jy;
    }
}
