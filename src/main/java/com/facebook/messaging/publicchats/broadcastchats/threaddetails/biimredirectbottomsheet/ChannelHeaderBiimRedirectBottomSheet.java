package com.facebook.messaging.publicchats.broadcastchats.threaddetails.biimredirectbottomsheet;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.user.model.User;
import p000X.A8B;
import p000X.AbstractC93754aD;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C202849jm;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.CAX;
import p000X.CO9;

/* loaded from: classes5.dex */
public final class ChannelHeaderBiimRedirectBottomSheet extends MigNuxBottomSheet {
    public static final C202849jm A06 = new C202849jm();
    public long A00;
    public String A01;
    public final C273418w A03 = C273518x.A00(68618);
    public final C273418w A05 = C273318u.A00(66265);
    public final C273418w A02 = C273318u.A00(68401);
    public final C273418w A04 = C273518x.A00(68126);

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() {
        BT7 bt7;
        AbstractC93754aD.A13(requireContext());
        String string = getString(2132019180);
        String str = this.A01;
        if (str == null) {
            C24750yX.A0O("pageName");
            throw C0RU.createAndThrow();
        }
        String string2 = getString(2132019179, str);
        C24750yX.A0C(string2);
        CAX cax = new CAX(CO9.A05, 1.0080645f, false);
        if (C18N.A1X(C273418w.A08(this.A03), 36318990788082523L)) {
            String string3 = getString(2132019177);
            C24750yX.A0C(string3);
            A8B a8bA00 = A8B.A00(this, 22);
            String str2 = ((User) C273418w.A0D(this.A05)).A0a.displayName;
            if (str2 == null) {
                str2 = "";
            }
            bt7 = new BT7(a8bA00, A8B.A00(this, 23), string3, getString(2132019178, str2));
        } else {
            bt7 = null;
        }
        return new BW5(bt7, cax, string2, null, string, null, true, true);
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-725997434);
        super.onCreate(bundle);
        String string = requireArguments().getString("page_name");
        if (string == null) {
            string = "";
        }
        this.A01 = string;
        this.A00 = requireArguments().getLong("thread_id");
        C0DX.A08(270965132, iA02);
    }
}
