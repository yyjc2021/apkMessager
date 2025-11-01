package com.facebook.messaging.contactacquisition;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.growth.model.Contactpoint;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C1GB;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C31794EtV;
import p000X.C34820Gfu;
import p000X.C41681s6;
import p000X.C44984LFy;
import p000X.C45221La5;
import p000X.C5LB;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECJ;
import p000X.ECK;
import p000X.EZ7;
import p000X.ExD;
import p000X.L7R;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class GmailAcquisitionBottomSheetDialogFragment extends MigBottomSheetDialogFragment implements CallerContextable {
    public FbUserSession A02;
    public C34820Gfu A03;
    public int A00 = 3;
    public int A01 = 3;
    public final CallerContext A08 = CallerContext.A06(GmailAcquisitionBottomSheetDialogFragment.class);
    public final C0M4 A05 = C271818c.A00(100027);
    public final C0M4 A04 = C271918d.A00(164258);
    public final C0M4 A09 = ECK.A0P();
    public final C0M4 A06 = C271818c.A00(131612);
    public final C0M4 A0A = C271918d.A00(49277);
    public final C0M4 A07 = new C27801Bb(this, 49494);

    public static void A06(Account account, GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment, String str) {
        if (account.type != null) {
            C0M4 c0m4 = gmailAcquisitionBottomSheetDialogFragment.A06;
            Integer numA01 = ((C44984LFy) c0m4.get()).A01(account.type);
            if (numA01 == null) {
                A0C(gmailAcquisitionBottomSheetDialogFragment, 2132024964);
                return;
            }
            C44984LFy c44984LFy = (C44984LFy) c0m4.get();
            String strA0Q = AbstractC10760Rg.A0Q("GOOGLE", '_', account.hashCode());
            HashMap map = c44984LFy.A07;
            ListenableFuture listenableFutureA0k = (ListenableFuture) map.get(strA0Q);
            if (listenableFutureA0k == null || listenableFutureA0k.isDone()) {
                listenableFutureA0k = ECG.A0k(ECH.A0p(c44984LFy.A02), new L7R(account, c44984LFy));
                map.put(strA0Q, listenableFutureA0k);
            }
            ((C5LB) gmailAcquisitionBottomSheetDialogFragment.A0A.get()).A04(new EZ7(account, gmailAcquisitionBottomSheetDialogFragment, numA01, str), listenableFutureA0k, "GET_OPEN_ID_TOKEN_CONF_FUTURE");
        }
    }

    public static void A0B(Contactpoint contactpoint, GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment, Integer num, String str) {
        Integer num2 = C0RG.A0N;
        GmailConfirmationMethod$Params gmailConfirmationMethod$Params = new GmailConfirmationMethod$Params();
        gmailConfirmationMethod$Params.A00 = contactpoint;
        gmailConfirmationMethod$Params.A03 = str;
        gmailConfirmationMethod$Params.A01 = num2;
        gmailConfirmationMethod$Params.A02 = num;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("messenger_gmail_confirmation_param_key", gmailConfirmationMethod$Params);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) gmailAcquisitionBottomSheetDialogFragment.A09.get();
        CallerContext callerContext = gmailAcquisitionBottomSheetDialogFragment.A08;
        FbUserSession fbUserSession = gmailAcquisitionBottomSheetDialogFragment.A02;
        AnonymousClass066.A00(fbUserSession);
        ((C5LB) gmailAcquisitionBottomSheetDialogFragment.A0A.get()).A04(new C45221La5(contactpoint, gmailAcquisitionBottomSheetDialogFragment, num, str, 0), C1ER.A00(C1EO.A01(bundleA07, fbUserSession, callerContext, blueServiceOperationFactory, C18M.A00(484), 0, 584207084), true), "CONFIRM_OAUTH_FUTURE");
    }

    public static void A0C(GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment, int i) {
        ECH.A1T(ECF.A10(gmailAcquisitionBottomSheetDialogFragment.A07), i);
        gmailAcquisitionBottomSheetDialogFragment.A04.get();
        AnonymousClass066.A00(gmailAcquisitionBottomSheetDialogFragment.A02);
        C34820Gfu c34820Gfu = gmailAcquisitionBottomSheetDialogFragment.A03;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        gmailAcquisitionBottomSheetDialogFragment.A0z();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        ExD exD = new ExD();
        C31794EtV c31794EtV = new C31794EtV(exD, c41681s6, 0, 0);
        c31794EtV.A03 = new String[]{"colorScheme", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31794EtV.A02 = bitSetA1D;
        c31794EtV.A01 = exD;
        c31794EtV.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        c31794EtV.A01.A00 = fbUserSession;
        c31794EtV.A02.set(1);
        MigColorScheme migColorSchemeA1U = A1U();
        ExD exD2 = c31794EtV.A01;
        exD2.A02 = migColorSchemeA1U;
        BitSet bitSet = c31794EtV.A02;
        bitSet.set(0);
        exD2.A01 = this;
        bitSet.set(2);
        AbstractC88894Cm.A03(bitSet, c31794EtV.A03);
        c31794EtV.A0D();
        return c31794EtV.A01;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1469286032);
        super.onCreate(bundle);
        this.A02 = ECJ.A09(this);
        Context context = getContext();
        if (context != null) {
            this.A03 = new C34820Gfu(context, 2132024959);
        }
        C0DX.A08(-2062656949, iA02);
    }
}
