package com.facebook.messaging.accountswitch.fragment;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1EO;
import p000X.C1ER;
import p000X.ECG;
import p000X.HJ5;

/* loaded from: classes7.dex */
public final class SaveLoginInfoDialogFragment extends BaseLoadingActionDialogFragment {
    public BlueServiceOperationFactory A01;
    public String A02;
    public final CallerContext A03 = CallerContext.A06(SaveLoginInfoDialogFragment.class);
    public Function0 A00 = HJ5.A00;

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public int A1R() {
        return C01932._name_removed__res_0x7f1e0787;
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1S() {
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        A1b(AbstractC93744aC.A0k(resourcesA05, 2132029821));
        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06a2);
        ECG.A1B(textView, this.A09);
        textView.setText(resourcesA05.getString(2132019625));
        A1c(resourcesA05.getString(2132023207));
        A1d(resourcesA05.getString(2132021593));
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1T() {
        A10();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Bundle bundleA0G = C18N.A0G();
        String str = this.A02;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bundleA0G.putString("account_id", str);
        bundleA0G.putString("flow", "account_switch_logout_dbl_opt_in");
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        if (blueServiceOperationFactory == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSessionA0L, this.A03, blueServiceOperationFactory, C18M.A00(1363), -2045015741);
        c1erA00.A0A = true;
        C1ER.A00(c1erA00, true);
        this.A00.invoke();
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1U() {
        A10();
        this.A00.invoke();
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1X(Dialog dialog) {
        this.A01 = AbstractC22359AkK.A0J();
        this.A02 = ((FbUserSessionImpl) C18P.A0L(this)).A00;
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public boolean A1g(ServiceException serviceException) {
        return false;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return AbstractC44809L6o.A00(470);
    }
}
