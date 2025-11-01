package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4C extends C62082rd {
    public static final int A06 = View.generateViewId();
    public static final String __redex_internal_original_name = "DiscoverablePublicBroadcastChatCreationNuxFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public CJW A02;
    public boolean A03;
    public LithoView A04;
    public final C273418w A05 = C273518x.A00(68618);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Serializable serializable;
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (serializable = bundle2.getSerializable("arg_entrypoint")) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (CJW) serializable;
        this.A03 = bundle != null ? bundle.getBoolean("broadcast_channel_nux_impression_logged") : this.A03;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-753592402);
        Context contextRequireContext = requireContext();
        this.A04 = AbstractC22356AkH.A0N(contextRequireContext);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            AbstractC165627oS.A1J(new AnonymousClass209(c41681s6A0L), lithoView, false);
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
            frameLayoutA08.setId(A06);
            frameLayoutA08.setClickable(true);
            LithoView lithoView2 = this.A04;
            if (lithoView2 != null) {
                frameLayoutA08.addView(lithoView2);
                C0DX.A08(-1899198140, iA02);
                return frameLayoutA08;
            }
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("broadcast_channel_nux_impression_logged", this.A03);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        CO7 co7;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A04;
        String str = "lithoView";
        if (lithoView != null) {
            C24750yX.A0C(lithoView.A0A);
            C271918d c271918dA0K = AbstractC22364AkP.A0K(this);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
                DFH dfhA01 = DFH.A01(this, 80);
                C28262DSi c28262DSi = new C28262DSi(this, 8);
                CJW cjw = this.A02;
                if (cjw != null) {
                    C24750yX.A0G(migColorSchemeA0j, 2);
                    C24524BhB c24524BhB = new C24524BhB();
                    c24524BhB.A01 = fbUserSession;
                    c24524BhB.A03 = migColorSchemeA0j;
                    c24524BhB.A00 = dfhA01;
                    c24524BhB.A04 = c28262DSi;
                    c24524BhB.A02 = cjw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24524BhB);
                    this.A01 = AbstractC44921yC.A00(view);
                    AbstractC22354AkF.A17(this);
                    if (this.A03) {
                        return;
                    }
                    C272118f.A01(68126);
                    if (this.A00 != null) {
                        CJW cjw2 = this.A02;
                        if (cjw2 != null) {
                            int iOrdinal = cjw2.ordinal();
                            if (iOrdinal == 1) {
                                i = 86;
                                co7 = CO7.A03;
                            } else if (iOrdinal != 2) {
                                i = 16;
                                co7 = CO7.A0a;
                            } else {
                                i = 5;
                                co7 = CO7.A0G;
                            }
                            C22369AkV.A03(co7, null, 146, 2, i, C118315hS.A00(cjw2));
                            this.A03 = true;
                            return;
                        }
                    }
                    str = "fbUserSession";
                }
                str = "entryPoint";
            } else {
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
