package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4E extends C62082rd {
    public static final String __redex_internal_original_name = "SelectCategoryFragment";
    public LithoView A00;
    public EA5 A01;
    public ThreadKey A02;
    public CommunityCategory A03;
    public String A05;
    public FbUserSession A06;
    public final C273418w A08 = AbstractC22354AkF.A0C();
    public ImmutableList A04 = C18N.A0c();
    public Boolean A07 = C18N.A0g();
    public final DQI A09 = new DQI(this);

    public static final void A01(B4E b4e) {
        String str;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b4e);
        FbUserSession fbUserSession = b4e.A06;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            DQI dqi = b4e.A09;
            CommunityCategory communityCategory = b4e.A03;
            ImmutableList immutableList = b4e.A04;
            Boolean bool = b4e.A07;
            C29Y c29y = C29X.A02;
            C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A00, AbstractC165607oQ.A0f(migColorSchemeA0V.BHB()), 2), C0RG.A01, 2, true);
            C18O.A1N(dqi, 3, immutableList);
            C24667BjU c24667BjU = new C24667BjU();
            c24667BjU.A00 = fbUserSession;
            c24667BjU.A03 = migColorSchemeA0V;
            c24667BjU.A02 = dqi;
            c24667BjU.A04 = communityCategory;
            c24667BjU.A05 = immutableList;
            c24667BjU.A06 = bool;
            c24667BjU.A01 = c29xA0R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = b4e.A00;
            if (lithoView != null) {
                lithoView.A10(c24667BjU);
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = C18P.A0L(this);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A03 = (CommunityCategory) bundle.getParcelable("selected_category");
        String string = requireArguments().getString("group_id");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A05 = string;
        Parcelable parcelable = requireArguments().getParcelable("folder_thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = (ThreadKey) parcelable;
        this.A07 = AbstractC22355AkG.A0m(bundle, "hide_add_category_button");
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            C24750yX.A0O("folderThreadKey");
            throw C0RU.createAndThrow();
        }
        if (!threadKey.A1K()) {
            throw C18N.A0k();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-819898640);
        C29046Dm8.A00(AbstractC29061Hl.A02(AbstractC22361AkM.A0C(this, this.A08), 82579), this, AbstractC22356AkH.A13(getViewLifecycleOwner()), 22);
        LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
        this.A00 = lithoView;
        C0DX.A08(220305617, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        InputMethodManager inputMethodManager;
        int iA02 = C0DX.A02(1436989007);
        super.onResume();
        A01(this);
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        IBinder windowToken = lithoView.getWindowToken();
        if (windowToken != null && (inputMethodManager = (InputMethodManager) requireContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        C0DX.A08(-947972090, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("selected_category", this.A03);
    }
}
