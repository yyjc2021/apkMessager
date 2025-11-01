package p000X;

import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public final class DW5 implements C4HL {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ActiveSessionsDetailMenuFragment A01;

    public DW5(FbUserSession fbUserSession, ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment) {
        this.A00 = fbUserSession;
        this.A01 = activeSessionsDetailMenuFragment;
    }

    @Override // p000X.C4HL
    public void Bon(Fragment fragment) {
    }

    @Override // p000X.C4HL
    public void C05(Fragment fragment) {
    }

    @Override // p000X.C4HL
    public void CU0(Fragment fragment, boolean z, boolean z2) {
    }

    @Override // p000X.C4HL
    public void CVk(Fragment fragment) {
        DialogC36869Hee dialogC36869Hee;
        if (fragment instanceof AbstractC48312Ay) {
            Dialog dialog = ((C09Z) fragment).mDialog;
            if (!(dialog instanceof DialogC36869Hee) || (dialogC36869Hee = (DialogC36869Hee) dialog) == null) {
                return;
            }
            BottomSheetBehavior bottomSheetBehaviorA06 = dialogC36869Hee.A06();
            C24750yX.A0C(bottomSheetBehaviorA06);
            bottomSheetBehaviorA06.A0D((int) (AbstractC22356AkH.A0D().heightPixels * 0.4d), false);
            bottomSheetBehaviorA06.A0G(new CHJ(this.A00, this.A01, 0));
        }
    }

    @Override // p000X.C4HL
    public void CWv(Fragment fragment) {
    }
}
