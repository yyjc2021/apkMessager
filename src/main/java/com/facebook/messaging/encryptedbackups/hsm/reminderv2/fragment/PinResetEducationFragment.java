package com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27645CzG;

/* loaded from: classes6.dex */
public final class PinResetEducationFragment extends EncryptedBackupsBaseFragment {
    public C27645CzG A00;
    public boolean A02;
    public String A01 = "";
    public String A03 = "";

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        String str;
        C27645CzG c27645CzG;
        String string;
        super.A1S(bundle);
        Bundle bundle2 = this.mArguments;
        String string2 = bundle2 != null ? bundle2.getString("pr_entrypoint") : null;
        String str2 = "";
        if (string2 == null) {
            string2 = "";
        }
        this.A01 = string2;
        this.A02 = !string2.equals("bottomsheet");
        this.A00 = (C27645CzG) AbstractC29061Hl.A04(requireContext(), A1b(), 82203);
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null && (string = bundle3.getString("RESET_ENTRY_POINT")) != null) {
            str2 = string;
        }
        this.A03 = str2;
        boolean z = this.A02;
        C27645CzG c27645CzG2 = this.A00;
        if (z) {
            if (c27645CzG2 != null) {
                str = "HIGH_FRICTION_PIN_RESET_INTRO_IMPRESSION";
                c27645CzG2.A01(str);
                c27645CzG = this.A00;
                if (c27645CzG != null) {
                    String str3 = this.A03;
                    C24750yX.A0G(str3, 0);
                    AbstractC93744aC.A0O(c27645CzG.A01).flowAnnotate(c27645CzG.A00, "RESET_ENTRY_POINT", str3);
                    return;
                }
            }
        } else if (c27645CzG2 != null) {
            str = "LOW_FRICTION_PIN_RESET_INTRO_IMPRESSION";
            c27645CzG2.A01(str);
            c27645CzG = this.A00;
            if (c27645CzG != null) {
            }
        }
        C24750yX.A0O("logger");
        throw C0RU.createAndThrow();
    }
}
