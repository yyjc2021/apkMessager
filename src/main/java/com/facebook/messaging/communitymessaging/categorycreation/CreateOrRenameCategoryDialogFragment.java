package com.facebook.messaging.communitymessaging.categorycreation;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.InputFilter;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C23061AwO;
import p000X.C24072BZt;
import p000X.C24750yX;
import p000X.C25503Bxf;
import p000X.C29961E3c;
import p000X.C2HE;
import p000X.C41681s6;
import p000X.C41731sB;
import p000X.Cu7;
import p000X.DDE;
import p000X.DDF;
import p000X.DialogInterfaceC37358Hog;
import p000X.EnumC45451zD;
import p000X.HT8;

/* loaded from: classes6.dex */
public final class CreateOrRenameCategoryDialogFragment extends AbstractC48312Ay {
    public static final Cu7 A07 = new Cu7();
    public ThreadKey A00;
    public Long A01;
    public String A02 = "";
    public String A03 = "";
    public String A04;
    public LithoView A05;
    public C22724AqU A06;

    public static final void A06(CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment) {
        IBinder windowToken;
        InputMethodManager inputMethodManager;
        LithoView lithoView = createOrRenameCategoryDialogFragment.A05;
        if (lithoView == null || (windowToken = lithoView.getWindowToken()) == null || (inputMethodManager = (InputMethodManager) createOrRenameCategoryDialogFragment.requireContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment) {
        boolean z;
        Button button;
        String str = createOrRenameCategoryDialogFragment.A02;
        if (str != null) {
            int length = str.length();
            z = 1 <= length && length < 31 && !str.equals(createOrRenameCategoryDialogFragment.A04);
        }
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) createOrRenameCategoryDialogFragment.mDialog;
        if (dialogInterfaceC37358Hog == null || (button = dialogInterfaceC37358Hog.A00.A0K) == null) {
            return;
        }
        button.setEnabled(z);
    }

    public static final void A09(CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment, String str, Map map) {
        String str2;
        C22724AqU c22724AqU = createOrRenameCategoryDialogFragment.A06;
        if (c22724AqU == null) {
            str2 = "communityMessagingLogger";
        } else {
            ThreadKey threadKey = createOrRenameCategoryDialogFragment.A00;
            if (threadKey != null) {
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey), createOrRenameCategoryDialogFragment.A03, null, null, "manage_thread", "messenger", str, null, null, map));
                return;
            }
            str2 = "threadKey";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String string;
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        this.A00 = threadKey;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        if (!threadKey.A1K()) {
            throw C18N.A0k();
        }
        this.A01 = AbstractC22356AkH.A0j(requireArguments(), "category_id");
        this.A04 = requireArguments().getString("category_name_original");
        if ((bundle == null || (string = bundle.getString("category_name")) == null) && (string = this.A04) == null) {
            string = "";
        }
        this.A02 = string;
        String string2 = requireArguments().getString("group_id");
        this.A03 = string2 != null ? string2 : "";
        MigColorScheme migColorSchemeA0k = AbstractC22362AkN.A0k(this);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        this.A05 = new LithoView(c41681s6A0I);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s6A0I);
        c24072BZtA05.A2S(migColorSchemeA0k);
        c24072BZtA05.A2P(2132020120);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A04 = 8193;
        c25503Bxf.A0M = this.A02;
        c25503Bxf.A0U = true;
        c25503Bxf.A05 = 30;
        c24072BZtA05.A2Q(new InputFilter.LengthFilter(30));
        AbstractC93744aC.A1D(c24072BZtA05, EnumC45451zD.A06);
        c24072BZtA05.A0T();
        C24072BZt.A08(c24072BZtA05, C29961E3c.A00(this, 19));
        C25503Bxf c25503BxfA06 = C24072BZt.A06(c24072BZtA05);
        LithoView lithoView = this.A05;
        if (lithoView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        lithoView.A11(c25503BxfA06);
        this.A06 = AbstractC165627oS.A0a();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Context contextA0D = AbstractC22358AkJ.A0D(this);
        C24750yX.A0I(contextA0D, migColorSchemeA0k);
        C23061AwO c23061AwO = new C23061AwO(contextA0D, migColorSchemeA0k);
        String str = this.A04;
        C41731sB c41731sB = c41681s6A0I.A0E;
        String strA0C = str == null ? c41731sB.A0C(2132020123) : c41731sB.A0D(2132020124, str);
        LithoView lithoView2 = new LithoView(c41681s6A0I);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6A0I, strA0C, 0);
        c2heA0f.A2p(migColorSchemeA0k);
        c2heA0f.A2Y();
        c2heA0f.A2U();
        c2heA0f.A2D(true);
        AbstractC165617oR.A1C(c2heA0f, EnumC45451zD.A03);
        c2heA0f.A2S();
        lithoView2.A11(c2heA0f.A2N());
        int i = this.A04 == null ? 2132020122 : 2132020125;
        c23061AwO.A0K(false);
        c23061AwO.A0I(this.A05);
        DDE.A01(c23061AwO, fbUserSessionA0L, this, 4, i);
        c23061AwO.A07(new DDF(this, 22));
        ((HT8) c23061AwO).A00.A0E = lithoView2;
        return c23061AwO.A0L();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        Window window2;
        int iA02 = C0DX.A02(-1913677938);
        super.onResume();
        A08(this);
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
        C0DX.A08(1365670221, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("category_name", this.A02);
    }
}
