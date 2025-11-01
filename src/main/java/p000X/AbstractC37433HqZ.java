package p000X;

import android.app.Dialog;

/* renamed from: X.HqZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37433HqZ extends C09Z {
    public static final String __redex_internal_original_name = "AppCompatDialogFragment";

    @Override // p000X.C09Z
    public void A0r(int i, Dialog dialog) {
        if (!(dialog instanceof AbstractDialogC36569HYz)) {
            super.A0r(i, dialog);
            return;
        }
        AbstractDialogC36569HYz abstractDialogC36569HYz = (AbstractDialogC36569HYz) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        HZ0 hz0 = (HZ0) AbstractDialogC36569HYz.A01(abstractDialogC36569HYz);
        if (hz0.A0X) {
            hz0.A0X = false;
        }
        HZ0.A0B(hz0);
        hz0.A0e = true;
    }
}
