package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes6.dex */
public final class B48 extends C62082rd {
    public static final CuZ A05 = new CuZ();
    public static final String __redex_internal_original_name = "PinnedMessagesListViewFragment";
    public InterfaceC875145m A00;
    public LithoView A01;
    public MigColorScheme A02;
    public C26169CVr A03;
    public final AbstractC90674Kz A04 = new C34921ew(this, "PinnedMessagesListViewFragment");

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1103705575);
        LithoView lithoViewA0N = AbstractC22364AkP.A0N(this);
        lithoViewA0N.setId(R.id._name_removed__res_0x7f0b1193);
        this.A01 = lithoViewA0N;
        lithoViewA0N.setOnTouchListener(DFW.A00);
        this.A02 = AbstractC22362AkN.A0k(this);
        this.A03 = (C26169CVr) AbstractC165617oR.A0l(this, 83082);
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-1621243603, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1014142601);
        super.onStart();
        C0DX.A08(902535954, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Parcelable parcelable;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (parcelable = bundle2.getParcelable("thread_key")) == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelable;
        Bundle bundle3 = this.mArguments;
        boolean z = false;
        if (bundle3 != null && (z = bundle3.getBoolean("from_content_manager", false))) {
            this.A00 = AbstractC44921yC.A00(view);
        }
        C26169CVr c26169CVr = this.A03;
        if (c26169CVr == null) {
            C24750yX.A0O("pinnedMessagesRepository");
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        C18P.A1I(threadKey, fbUserSessionA0L);
        C273418w.A0G(c26169CVr.A07);
        DGL.A00(this, new C27374Ctn(contextRequireContext, fbUserSessionA0L, threadKey, "ALL").A04, new C22400Al0(15, this, fbUserSessionA0L, z), 96);
    }
}
