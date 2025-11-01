package p000X;

import android.app.Dialog;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.Hoh */
/* loaded from: classes8.dex */
public abstract class AbstractC37359Hoh extends AbstractC37433HqZ {
    public static final String __redex_internal_original_name = "BottomSheetDialogFragment";
    public boolean A00;

    public static void A0C(AbstractC37359Hoh abstractC37359Hoh) {
        if (abstractC37359Hoh.A00) {
            super.A10();
        } else {
            super.A0z();
        }
    }

    private boolean A0D(boolean z) {
        Dialog dialog = this.mDialog;
        if (!(dialog instanceof DialogC36869Hee)) {
            return false;
        }
        DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
        BottomSheetBehavior bottomSheetBehaviorA06 = dialogC36869Hee.A06();
        if (!bottomSheetBehaviorA06.A0R || !dialogC36869Hee.A07) {
            return false;
        }
        this.A00 = z;
        if (bottomSheetBehaviorA06.A0G == 5) {
            A0C(this);
            return true;
        }
        Dialog dialog2 = this.mDialog;
        if (dialog2 instanceof DialogC36869Hee) {
            DialogC36869Hee dialogC36869Hee2 = (DialogC36869Hee) dialog2;
            BottomSheetBehavior bottomSheetBehavior = dialogC36869Hee2.A03;
            bottomSheetBehavior.A0l.remove(dialogC36869Hee2.A01);
        }
        bottomSheetBehaviorA06.A0G(new C39305Imc(this));
        bottomSheetBehaviorA06.A0B(5);
        return true;
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        return new DialogC36869Hee(getContext(), A0w());
    }

    @Override // p000X.C09Z
    public void A0z() {
        if (A0D(false)) {
            return;
        }
        super.A0z();
    }

    @Override // p000X.C09Z
    public void A10() {
        if (A0D(true)) {
            return;
        }
        super.A10();
    }
}
