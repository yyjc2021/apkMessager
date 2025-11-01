package com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22353AkE;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27645CzG;
import p000X.C29687Dwg;
import p000X.C462021k;

/* loaded from: classes6.dex */
public final class PinReminderBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C27645CzG A00;
    public boolean A01 = true;
    public final C0K4 A02 = C29687Dwg.A00(C0RG.A0C, this, 41);

    @NeverInline
    public PinReminderBottomSheetFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1471426969);
        super.onCreate(bundle);
        C27645CzG c27645CzG = (C27645CzG) AbstractC22353AkE.A0r(this, 82203);
        this.A00 = c27645CzG;
        if (c27645CzG != null) {
            c27645CzG.A02("LOW");
            C27645CzG c27645CzG2 = this.A00;
            if (c27645CzG2 != null) {
                c27645CzG2.A01("LOW_FRICTION_INTRO_IMPRESSION");
                C462021k c462021k = (C462021k) AbstractC22353AkE.A0r(this, 82261);
                c462021k.A00 = true;
                C462021k.A01(c462021k).A0C();
                C0DX.A08(-362198652, iA02);
                return;
            }
        }
        C24750yX.A0O("logger");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-896018677);
        if (this.A01) {
            C27645CzG c27645CzG = this.A00;
            if (c27645CzG != null) {
                c27645CzG.A01("LOW_FRICTION_INTRO_CLOSED");
                C27645CzG c27645CzG2 = this.A00;
                if (c27645CzG2 != null) {
                    c27645CzG2.A03("LOW", "DISMISSAL");
                }
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        super.onDestroy();
        C0DX.A08(-1490229715, iA02);
    }
}
