package com.facebook.bugreporter.m4a.thankyou;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import java.lang.ref.SoftReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.AbstractC48312Ay;
import p000X.AbstractC65092x8;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18O;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C45661za;
import p000X.C47905MqF;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECI;
import p000X.MenuItemOnMenuItemClickListenerC48787Nb0;
import p000X.RunnableC50053OAr;

/* loaded from: classes9.dex */
public final class BugReporterM4aThankYouFragment extends AbstractC48312Ay {
    public C47905MqF A00;

    @Override // p000X.C09Z
    public void A0x(C0X0 c0x0, String str) {
        C24750yX.A0G(c0x0, 0);
        try {
            AbstractC44812L6r.A1N(this, c0x0, str);
        } catch (IllegalStateException e) {
            C18P.A0O().softReport("BugReporterM4aThankYouFragment", "Encountered IllegalStateException when showing ThankYouFragment for Messenger", e);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        String strA01 = AbstractC65092x8.A01(contextRequireContext, (C45661za) C272118f.A01(16709));
        C24750yX.A0C(strA01);
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextRequireContext);
        c23061AwOA0b.A0M(2132019483);
        c23061AwOA0b.A0J(C18O.A0f(contextRequireContext, strA01, 2132019484));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0b.A0L();
        View view = this.mView;
        if (view != null) {
            onViewCreated(view, null);
        }
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C47905MqF c47905MqF = this.A00;
        if (c47905MqF != null) {
            BugReportFragment bugReportFragment = ((MenuItemOnMenuItemClickListenerC48787Nb0) c47905MqF.A01.A00).A00;
            bugReportFragment.A0B = false;
            BugReportFragment.A03(c47905MqF.A00, bugReportFragment);
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(896517532);
        super.onStart();
        SoftReference softReference = new SoftReference(this);
        ((Handler) AbstractC272018e.A05(131276)).postAtTime(new RunnableC50053OAr(this, softReference), this, ECI.A0G().now() + 4000);
        C0DX.A08(1237297254, iA02);
    }
}
