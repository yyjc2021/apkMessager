package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4D extends C62082rd {
    public static final String __redex_internal_original_name = "SelectChannelFragment";
    public LithoView A01;
    public C26805Cjq A02;
    public ImmutableList A03;
    public long A04;
    public FbUserSession A05;
    public long A00 = -1;
    public final C273418w A06 = AbstractC22354AkF.A0C();
    public final C26789Cja A07 = new C26789Cja(this);

    public static final void A01(B4D b4d) {
        String str;
        if (b4d.getContext() != null) {
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b4d);
            C26789Cja c26789Cja = b4d.A07;
            ImmutableList immutableList = b4d.A03;
            long j = b4d.A00;
            String string = b4d.requireArguments().getString("error_message_if_no_eligible_chats");
            FbUserSession fbUserSession = b4d.A05;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C18P.A1I(migColorSchemeA0V, c26789Cja);
                C24585BiA c24585BiA = new C24585BiA();
                c24585BiA.A03 = migColorSchemeA0V;
                c24585BiA.A02 = c26789Cja;
                c24585BiA.A04 = immutableList;
                c24585BiA.A00 = j;
                c24585BiA.A05 = string;
                c24585BiA.A01 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoView = b4d.A01;
                if (lithoView != null) {
                    lithoView.A10(c24585BiA);
                    return;
                }
                str = "lithoView";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = requireArguments().getLong("community_id");
        this.A00 = bundle != null ? bundle.getLong("selected_thread_fbid") : -1L;
        this.A05 = AbstractC22361AkM.A0C(this, this.A06);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-255978922);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(439316875, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        InputMethodManager inputMethodManager;
        int iA02 = C0DX.A02(618441113);
        super.onResume();
        A01(this);
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            IBinder windowToken = lithoView.getWindowToken();
            if (windowToken != null && (inputMethodManager = (InputMethodManager) requireContext().getSystemService("input_method")) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
            Bundle bundleRequireArguments = requireArguments();
            C32839Fd6 c32839Fd6 = (C32839Fd6) AbstractC22356AkH.A0l(this, 99363);
            long j = this.A04;
            boolean z = bundleRequireArguments.getBoolean("display_categories");
            boolean z2 = bundleRequireArguments.getBoolean("display_empty_categories");
            boolean z3 = bundleRequireArguments.getBoolean("display_unjoined_channels");
            int[] intArray = bundleRequireArguments.getIntArray("thread_caopability_filters");
            if (intArray == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(271823502, iA02);
                throw illegalStateExceptionA0O;
            }
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession != null) {
                c32839Fd6.A00(fbUserSession, AbstractC22352AkD.A0v(this, 33), intArray, j, z, z2, z3);
                C0DX.A08(359253386, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("selected_thread_fbid", this.A00);
    }
}
