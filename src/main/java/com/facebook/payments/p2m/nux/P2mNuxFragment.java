package com.facebook.payments.p2m.nux;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BYR;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25411BwB;
import p000X.C27039Cnq;
import p000X.C41681s6;
import p000X.S2B;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class P2mNuxFragment extends SlidingSheetFullScreenDialogFragment {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public S2B A02;
    public C27039Cnq A03;

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1403634808);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        C0DX.A08(-1304567890, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-1504610151);
        C24750yX.A0G(layoutInflater, 0);
        Context context = layoutInflater.getContext();
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            P2mNuxModel p2mNuxModel = (P2mNuxModel) bundle2.getParcelable("nux_data");
            if (p2mNuxModel != null) {
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                C25411BwB c25411BwB = new C25411BwB();
                BYR byr = new BYR(c25411BwB, c41681s6A0L, 0, 0);
                String[] strArr = {"fbUserSession", "nuxData"};
                byr.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                byr.A02 = bitSetA1D;
                byr.A01 = c25411BwB;
                byr.A00 = c41681s6A0L;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession == null) {
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                c25411BwB.A01 = fbUserSession;
                bitSetA1D.set(0);
                c25411BwB.A03 = p2mNuxModel;
                bitSetA1D.set(1);
                c25411BwB.A02 = this.A02;
                c25411BwB.A00 = this.A00;
                AbstractC88894Cm.A05(bitSetA1D, strArr, 2);
                byr.A0D();
                C25411BwB c25411BwB2 = byr.A01;
                C24750yX.A0C(c25411BwB2);
                lithoViewA0N.A10(c25411BwB2);
                C0DX.A08(-615619005, iA02);
                return lithoViewA0N;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1374419874;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -570584172;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C27039Cnq c27039Cnq = this.A03;
        if (c27039Cnq != null) {
            P2mPurchaseProtectionBuyerNuxActivity p2mPurchaseProtectionBuyerNuxActivity = c27039Cnq.A00;
            if (p2mPurchaseProtectionBuyerNuxActivity.isFinishing()) {
                return;
            }
            p2mPurchaseProtectionBuyerNuxActivity.finish();
        }
    }
}
