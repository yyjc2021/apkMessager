package com.facebook.messaging.publicchats.messageaspage.voiceswitch;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.A8B;
import p000X.AnonymousClass001;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.CAa;

/* loaded from: classes5.dex */
public final class MessageAsPageDisclosureBottomsheet extends MigNuxBottomSheet {
    public String A00;
    public String A01;

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() {
        String str = this.A00;
        if (str == null) {
            C24750yX.A0O("profileName");
            throw C0RU.createAndThrow();
        }
        String string = getString(2132025696, str);
        CAa cAa = new CAa(null, null, null, this.A01);
        String string2 = getString(2132025693);
        String string3 = getString(2132025694);
        C24750yX.A0C(string3);
        return new BW5(new BT7(A8B.A00(this, 27), null, string3, null), cAa, string2, null, string, null, true, true);
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String string2;
        int iA02 = C0DX.A02(-568454728);
        super.onCreate(bundle);
        if ((bundle == null || (string = bundle.getString("thread_image_url")) == null) && (string = requireArguments().getString("thread_image_url")) == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 2131377230;
        } else {
            this.A01 = string;
            if ((bundle != null && (string2 = bundle.getString("profile_name")) != null) || (string2 = requireArguments().getString("profile_name")) != null) {
                this.A00 = string2;
                C0DX.A08(-708419770, iA02);
                return;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1040316947;
            }
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A00;
        if (str == null) {
            C24750yX.A0O("profileName");
            throw C0RU.createAndThrow();
        }
        bundle.putString("profile_name", str);
        bundle.putString("thread_image_url", this.A01);
    }
}
