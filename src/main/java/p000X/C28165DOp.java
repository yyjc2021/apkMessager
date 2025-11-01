package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DOp */
/* loaded from: classes6.dex */
public final class C28165DOp implements InterfaceC30161EAv {
    public final /* synthetic */ AiBotBottomSheetDialogFragment A00;

    public C28165DOp(AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment) {
        this.A00 = aiBotBottomSheetDialogFragment;
    }

    @Override // p000X.InterfaceC30161EAv
    public void A5O(AbstractC40277J7w abstractC40277J7w) {
        DialogC36869Hee dialogC36869Hee;
        BottomSheetBehavior bottomSheetBehaviorA06;
        C24750yX.A0G(abstractC40277J7w, 0);
        Dialog dialog = this.A00.mDialog;
        if (!(dialog instanceof DialogC36869Hee) || (dialogC36869Hee = (DialogC36869Hee) dialog) == null || (bottomSheetBehaviorA06 = dialogC36869Hee.A06()) == null) {
            return;
        }
        bottomSheetBehaviorA06.A0G(abstractC40277J7w);
    }

    @Override // p000X.InterfaceC30161EAv
    public void ASr() {
        Dialog dialog = this.A00.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
            dialogC36869Hee.A06().A0B(3);
            dialogC36869Hee.A06().A0W = true;
        }
    }

    @Override // p000X.InterfaceC30161EAv
    public void CS3(int i) {
    }

    @Override // p000X.InterfaceC30161EAv
    public void CgL() {
        AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        View view = aiBotBottomSheetDialogFragment.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
        aiBotBottomSheetDialogFragment.A0z();
    }

    @Override // p000X.InterfaceC30161EAv
    public void CoL(AbstractC40277J7w abstractC40277J7w) {
        DialogC36869Hee dialogC36869Hee;
        BottomSheetBehavior bottomSheetBehaviorA06;
        C24750yX.A0G(abstractC40277J7w, 0);
        Dialog dialog = this.A00.mDialog;
        if (!(dialog instanceof DialogC36869Hee) || (dialogC36869Hee = (DialogC36869Hee) dialog) == null || (bottomSheetBehaviorA06 = dialogC36869Hee.A06()) == null) {
            return;
        }
        bottomSheetBehaviorA06.A0l.remove(abstractC40277J7w);
    }

    @Override // p000X.InterfaceC30161EAv
    public void Cw3(Function1 function1) {
        AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = this.A00;
        C26745Cis c26745Cis = new C26745Cis(function1);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        aiBotBottomSheetDialogFragment.A02 = c26745Cis;
    }

    @Override // p000X.InterfaceC30161EAv
    public void D1f(float f) {
        Window window;
        Dialog dialog = this.A00.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        int iA06 = AbstractC43351vP.A06(window.getNavigationBarColor(), (int) (f * 255.0f));
        Context context = window.getContext();
        AbstractC43401vU.A01(context instanceof Activity ? (Activity) context : null, window, iA06);
    }
}
