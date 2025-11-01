package com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C23096Ax2;
import p000X.C24750yX;
import p000X.C27645CzG;
import p000X.C29054DmG;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C462021k;

/* loaded from: classes6.dex */
public final class PinReminderConfirmFragment extends EncryptedBackupsBaseFragment {
    public C462021k A00;
    public C23096Ax2 A01;
    public C27645CzG A02;
    public boolean A04;
    public String A03 = "";
    public final C0K4 A05 = C29687Dwg.A00(C0RG.A0C, this, 47);

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        String str;
        super.A1S(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("pr_entrypoint")) == null) {
            string = "";
        }
        this.A03 = string;
        this.A04 = !string.equals("bottomsheet");
        this.A02 = (C27645CzG) BaseFragment.A03(this, 82203);
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 46);
        C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, C29687Dwg.A01(this, 43), 44);
        this.A01 = (C23096Ax2) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 45), c29687DwgA01, C29677DwW.A00(c0k4A00, null, 26), AbstractC93734aB.A1G(C23096Ax2.class));
        this.A00 = (C462021k) BaseFragment.A03(this, 82261);
        boolean z = this.A04;
        C27645CzG c27645CzG = this.A02;
        if (z) {
            if (c27645CzG != null) {
                str = "HIGH_FRICTION_PIN_REMINDER_IMPRESSION";
                c27645CzG.A01(str);
                return;
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        if (c27645CzG != null) {
            str = "LOW_FRICTION_PIN_REMINDER_IMPRESSION";
            c27645CzG.A01(str);
            return;
        }
        C24750yX.A0O("logger");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0E(this), 44);
    }
}
