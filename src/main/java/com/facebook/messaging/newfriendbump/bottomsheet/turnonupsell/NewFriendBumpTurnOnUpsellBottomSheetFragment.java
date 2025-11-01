package com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C18N;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C25126Bqt;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C39E;
import p000X.C41681s6;
import p000X.C82653sT;
import p000X.CAZ;
import p000X.CJ9;
import p000X.COA;
import p000X.ECI;
import p000X.EnumC34121dP;
import p000X.EnumC93924aW;
import p000X.GwU;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class NewFriendBumpTurnOnUpsellBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C39E A00;
    public final C82653sT A04 = (C82653sT) AbstractC272018e.A05(99588);
    public final C273418w A02 = C18N.A0L();
    public final ExecutorService A03 = ECI.A19();
    public String A01 = "";

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(new C25126Bqt(null, migColorSchemeA0d, EnumC93924aW.A02, EnumC34121dP.A03, GwU.A00(this, 22), null, null, null, 0, true, false, false, true));
        CAZ caz = new CAZ(COA.A0h, null);
        String strA0P = c41681s6.A0P(2132029092);
        String strA0P2 = c41681s6.A0P(2132029091);
        String strA0P3 = c41681s6.A0P(2132029089);
        return AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, new BW5(new BT7(ViewOnClickListenerC34510Gai.A00(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), ViewOnClickListenerC34510Gai.A00(this, 105), strA0P3, c41681s6.A0P(2132029090)), caz, strA0P2, null, strA0P, null, true, true), null, migColorSchemeA0d, false));
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1402770294);
        super.onCreate(bundle);
        Serializable serializable = requireArguments().getSerializable("arg_entrypoint");
        this.A00 = serializable instanceof C39E ? (C39E) serializable : null;
        String string = requireArguments().getString("arg_other_recipient_id");
        if (string == null) {
            string = "";
        }
        this.A01 = string;
        C0DX.A08(1578795010, iA02);
    }
}
