package com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27645CzG;
import p000X.C29687Dwg;
import p000X.C462021k;
import p000X.C77473il;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class PinReminderEducationFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C462021k A00;
    public C27645CzG A01;
    public C77473il A02;
    public final C0K4 A03 = C29687Dwg.A00(C0RG.A0C, this, 42);

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = AbstractC22358AkJ.A0d();
        C462021k c462021k = (C462021k) AbstractC29061Hl.A06(fbUserSessionA0L, 82261);
        this.A00 = c462021k;
        if (c462021k == null) {
            str = "pinReminderV2Provider";
        } else {
            if (!c462021k.A01) {
                C462021k.A01(c462021k).A0C();
                C462021k.A01(c462021k).A09();
            }
            c462021k.A01 = true;
            C27645CzG c27645CzG = (C27645CzG) AbstractC29061Hl.A06(fbUserSessionA0L, 82203);
            this.A01 = c27645CzG;
            str = "logger";
            if (c27645CzG != null) {
                c27645CzG.A02("HIGH");
                C27645CzG c27645CzG2 = this.A01;
                if (c27645CzG2 != null) {
                    c27645CzG2.A01("HIGH_FRICTION_INTRO_IMPRESSION");
                    A1a().putString("pr_entrypoint", "fullscreen");
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        C27645CzG c27645CzG = this.A01;
        String str = "logger";
        if (c27645CzG != null) {
            c27645CzG.A01("HIGH_FRICTION_INTRO_NAVIGATE_BACK");
            C27645CzG c27645CzG2 = this.A01;
            if (c27645CzG2 != null) {
                c27645CzG2.A03("HIGH", "BACK_BUTTON");
                C462021k c462021k = this.A00;
                if (c462021k == null) {
                    str = "pinReminderV2Provider";
                } else {
                    c462021k.A01 = true;
                    C77473il c77473il = this.A02;
                    if (c77473il != null) {
                        c77473il.A00();
                        return false;
                    }
                    str = "cooldownHelper";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        FragmentActivity activity;
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && (activity = getActivity()) != null) {
            activity.finish();
        }
    }
}
