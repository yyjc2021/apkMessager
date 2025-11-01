package com.facebook.messaging.internalprefs.presence;

import android.app.Dialog;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.user.model.User;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C169037vG;
import p000X.C169057vI;
import p000X.C18P;
import p000X.C22554AnZ;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C35791gc;
import p000X.C41681s6;
import p000X.DBX;
import p000X.DDF;

/* loaded from: classes6.dex */
public final class StatusInjectDialogFragment extends AbstractC48312Ay {
    public User A00;
    public String A02;
    public String A03;
    public LithoView A04;
    public Long A01 = 600000L;
    public final C273418w A05 = AbstractC93734aB.A0d();

    public static final void A06(StatusInjectDialogFragment statusInjectDialogFragment) {
        IBinder windowToken;
        InputMethodManager inputMethodManager;
        LithoView lithoView = statusInjectDialogFragment.A04;
        if (lithoView == null || (windowToken = lithoView.getWindowToken()) == null || (inputMethodManager = (InputMethodManager) statusInjectDialogFragment.requireContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        if (bundle == null) {
            bundle = this.mArguments;
        }
        C169037vG c169037vGA2O = null;
        Parcelable parcelable = bundle != null ? bundle.getParcelable("user") : null;
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.user.model.User");
        this.A00 = (User) parcelable;
        Object objA05 = AbstractC272018e.A05(68418);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        LithoView lithoView = new LithoView(c41681s6A0I);
        this.A04 = lithoView;
        C26u c26uA00 = C26D.A00(c41681s6A0I);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6A0I, 0);
        c169057vIA05.A2X("Status Text");
        c169057vIA05.A2W(AbstractC165607oQ.A0b(new C22554AnZ(this, 4)));
        c26uA00.A2O(c169057vIA05);
        if (!C35791gc.A04(fbUserSessionA0L)) {
            C169057vI c169057vIA052 = C169037vG.A05(c41681s6A0I, 0);
            c169057vIA052.A2X("Emoji");
            c169057vIA052.A2W(AbstractC165607oQ.A0b(new C22554AnZ(this, 5)));
            c169037vGA2O = c169057vIA052.A2O();
        }
        c26uA00.A2P(c169037vGA2O);
        C169057vI c169057vIA053 = C169037vG.A05(c41681s6A0I, 0);
        c169057vIA053.A2X("Expiration Timestamp");
        c169057vIA053.A2Y(String.valueOf(this.A01));
        c169057vIA053.A2W(AbstractC165607oQ.A0b(new C22554AnZ(this, 6)));
        c26uA00.A2O(c169057vIA053);
        lithoView.A11(c26uA00.A00);
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(this, AbstractC22358AkJ.A0l());
        c23061AwOA0V.A0I(this.A04);
        c23061AwOA0V.A0G(new DBX(6, fbUserSessionA0L, objA05, this), "Done");
        DDF.A00(c23061AwOA0V, "Cancel", this, 102);
        return c23061AwOA0V.A0L();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        Window window2;
        int iA02 = C0DX.A02(-1739233461);
        super.onResume();
        Dialog dialog = this.mDialog;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.clearFlags(131080);
        }
        Dialog dialog2 = this.mDialog;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(5);
        }
        Dialog dialog3 = this.mDialog;
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(false);
        }
        C0DX.A08(-354622886, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        User user = this.A00;
        if (user == null) {
            C24750yX.A0O("user");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("user", user);
    }
}
