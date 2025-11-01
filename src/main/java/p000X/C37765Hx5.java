package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hx5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37765Hx5 extends C62082rd {
    public static final String __redex_internal_original_name = "FbAvatarHomeFragment";
    public FbUserSession A00;
    public JUK A01;
    public C41681s6 A02;
    public LithoView A03;
    public final C273418w A06 = C273518x.A00(131991);
    public final C273418w A09 = C27791Ba.A01(this, 99750);
    public final C273418w A08 = C27791Ba.A01(this, 115562);
    public final C273418w A07 = C27791Ba.A01(this, 115561);
    public final C40585JKb A04 = new C40585JKb(this);
    public final C40586JKc A05 = new C40586JKc(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0K();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AbstractC272018e.A05(164053);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        JUK juk = new JUK();
        juk.A01 = fbUserSession;
        juk.A00 = fragmentActivityRequireActivity;
        juk.A04 = C273318u.A01(fragmentActivityRequireActivity, 131379);
        juk.A05 = C273318u.A01(fragmentActivityRequireActivity, 132838);
        juk.A06 = AbstractC22352AkD.A0L(fragmentActivityRequireActivity);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C273418w.A0G(juk.A05);
        C273418w.A0G(juk.A04);
        ImmutableList immutableListBuild = builderA0x.build();
        juk.A07 = !immutableListBuild.isEmpty();
        C41681s6 c41681s6 = juk.A06;
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6).A00(juk.A00);
        jyrA00.A0C = JCH.A00(c41681s6).A0Q(immutableListBuild);
        jyrA00.A0I = true;
        juk.A03 = jyrA00.A01(JUK.A08);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = juk;
        ((N2U) C273418w.A0D(this.A06)).A03 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(165642176);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01f9, viewGroup, false);
        this.A02 = AbstractC22357AkI.A0I(this);
        this.A03 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0812);
        C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(this.A08);
        AvatarScubaLoggerParams avatarScubaLoggerParams = c42028Ju8.A01;
        c42028Ju8.A0C("avatar_home", avatarScubaLoggerParams.A01, avatarScubaLoggerParams.A00);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            C41681s6 c41681s6 = this.A02;
            C38674IUp c38674IUp = new C38674IUp();
            IGE ige = new IGE(c38674IUp, c41681s6, 0, 0);
            String str = "fbUserSession";
            ige.A03 = new String[]{"avatarImageUri", "fbUserSession", "listener", "showOptionsButton"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            ige.A02 = bitSetA1D;
            ige.A00 = c38674IUp;
            ige.A01 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                c38674IUp.A00 = fbUserSession;
                bitSetA1D.set(1);
                C0M4 c0m4 = this.A06.A00;
                ige.A00.A02 = ((N2U) c0m4.get()).A02;
                String str2 = ((N2U) c0m4.get()).A01;
                C38674IUp c38674IUp2 = ige.A00;
                c38674IUp2.A03 = str2;
                BitSet bitSet = ige.A02;
                bitSet.set(0);
                JUK juk = this.A01;
                if (juk == null) {
                    str = "optionsBottomSheet";
                } else {
                    c38674IUp2.A04 = juk.A07;
                    bitSet.set(3);
                    c38674IUp2.A01 = this.A04;
                    bitSet.set(2);
                    AbstractC88894Cm.A05(bitSet, ige.A03, 4);
                    ige.A0D();
                    lithoView.A10(ige.A00);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C0DX.A08(158186450, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-759599013);
        super.onDestroy();
        C0M4 c0m4 = this.A08.A00;
        if (((C42028Ju8) c0m4.get()).A01 != null) {
            ((C42028Ju8) c0m4.get()).A0A("avatar_home", AbstractC22351AkC.A00(57));
            J45 j45 = (J45) C273418w.A0D(this.A07);
            j45.A01 = 0L;
            j45.A00 = 0L;
        }
        C0DX.A08(-220974321, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1011398000);
        super.onPause();
        J45 j45 = (J45) C273418w.A0D(this.A07);
        j45.A00 += C273418w.A01(j45.A02) - j45.A01;
        C0DX.A08(2058480510, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1014900912);
        super.onResume();
        J45 j45 = (J45) C273418w.A0D(this.A07);
        if (j45.A01 != 0) {
            j45.A00 += C273418w.A01(j45.A02) - j45.A01;
        }
        j45.A01 = C273418w.A01(j45.A02);
        C0DX.A08(-1345556331, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        String str;
        int iA02 = C0DX.A02(1731405319);
        super.onStart();
        if (((C48393N2k) C273418w.A0D(this.A09)).A00 != null) {
            Bundle bundle = this.mArguments;
            if (bundle != null && bundle.containsKey("argument_auto_show_share_options")) {
                boolean z = bundle.getBoolean("argument_auto_show_share_options");
                bundle.remove("argument_auto_show_share_options");
                if (z) {
                    JUK juk = this.A01;
                    str = "optionsBottomSheet";
                    if (juk != null) {
                        juk.A02 = this.A05;
                        juk.A03.A02();
                    }
                }
            }
            LithoView lithoView = this.A03;
            C24750yX.A0K(lithoView, "null cannot be cast to non-null type android.view.View");
            LithoView lithoView2 = this.A03;
            C24750yX.A0K(lithoView2, "null cannot be cast to non-null type android.view.View");
            C24750yX.A0I(lithoView, lithoView2);
            lithoView.postDelayed(new RunnableC42919KQx(lithoView2), 500L);
            C0DX.A08(-1227446653, iA02);
            return;
        }
        str = "delegate";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
