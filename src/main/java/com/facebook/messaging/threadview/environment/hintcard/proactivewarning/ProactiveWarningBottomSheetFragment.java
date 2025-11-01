package com.facebook.messaging.threadview.environment.hintcard.proactivewarning;

import android.content.DialogInterface;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.C0RG;
import p000X.C135156Vl;
import p000X.C141496jf;
import p000X.C141526ji;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public class ProactiveWarningBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C135156Vl A00;

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C135156Vl c135156Vl = this.A00;
        if (c135156Vl == null || c135156Vl.A09) {
            return;
        }
        Integer num = C0RG.A0C;
        C141496jf c141496jf = c135156Vl.A05;
        if (c141496jf != null) {
            c141496jf.A05(num);
        }
        C141526ji c141526ji = c135156Vl.A04;
        if (c141526ji != null) {
            c141526ji.A01();
        }
        C135156Vl.A02(c135156Vl, true, true);
        c135156Vl.A09 = true;
    }
}
