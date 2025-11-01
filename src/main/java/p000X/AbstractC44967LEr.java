package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSearch;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOInstagram;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.LEr */
/* loaded from: classes9.dex */
public abstract class AbstractC44967LEr extends C62082rd {
    public static final String __redex_internal_original_name = "AccountLoginBaseFragment";
    public FbUserSession A00;
    public NM3 A01;
    public AccountLoginSegueBase A02;
    public InterfaceC50460OTs A03;
    public InterfaceC50408ORj A04;
    public EnumC46585MGs A05;
    public boolean A06;
    public boolean A07;
    public View A08;
    public InputMethodManager A09;
    public FbFragmentActivity A0A;
    public final C49N A0C = new LWE(this, 1);
    public final C0NN A0B = new C36868Hed(this, 2);

    public static C46208LtM A01(Fragment fragment) {
        Context context = fragment.getContext();
        C46208LtM c46208LtM = new C46208LtM();
        c46208LtM.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46208LtM;
    }

    public static String A02(AbstractC44967LEr abstractC44967LEr) {
        return TextUtils.isEmpty(((AccountLoginSegueRecBaseData) abstractC44967LEr.A02).A06) ? "" : ((AccountLoginSegueRecBaseData) abstractC44967LEr.A02).A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03() {
        A04();
        if (this.A06) {
            return;
        }
        InterfaceC50408ORj interfaceC50408ORj = this.A04;
        if (interfaceC50408ORj != null) {
            AccountLoginSegueBase accountLoginSegueBase = this.A02;
            AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50408ORj;
            EnumC46585MGs enumC46585MGs = accountLoginActivity.A09;
            if (enumC46585MGs == null || enumC46585MGs == accountLoginSegueBase.A01) {
                AccountLoginSegueBase accountLoginSegueBase2 = accountLoginActivity.A06;
                if (accountLoginSegueBase2 != null) {
                    accountLoginSegueBase.A04(accountLoginSegueBase2);
                    accountLoginActivity.A06 = null;
                }
                NM3 nm3 = accountLoginActivity.A04;
                AnonymousClass066.A00(nm3);
                accountLoginActivity.A2g();
                nm3.A03(accountLoginSegueBase);
                accountLoginActivity.A05 = accountLoginSegueBase;
                accountLoginActivity.A09 = null;
            }
        }
        this.A06 = true;
        if (this instanceof C46177Lsm) {
            ((C46177Lsm) this).A00.A05(C18N.A0G(), "action_logout", 2132024867);
            return;
        }
        if (this instanceof C46179Lsp) {
            ((C46179Lsp) this).A02.A05(C18N.A0G(), "action_login_silent", 0);
            return;
        }
        if (this instanceof C46178Lso) {
            C46178Lso c46178Lso = (C46178Lso) this;
            if (((C44955LEa) c46178Lso.A0F.get()).A01(MJG.A0X) == 1) {
                C18N.A14(c46178Lso.A08).execute(new O84(c46178Lso));
                return;
            } else {
                C46178Lso.A05(c46178Lso);
                return;
            }
        }
        if (this instanceof C46184Lsu) {
            C46184Lsu c46184Lsu = (C46184Lsu) this;
            AccountLoginSegueSSOInstagram accountLoginSegueSSOInstagram = (AccountLoginSegueSSOInstagram) ((AbstractC44967LEr) c46184Lsu).A02;
            C47921MqW c47921MqW = c46184Lsu.A02;
            AnonymousClass066.A00(c47921MqW);
            accountLoginSegueSSOInstagram.A02 = c47921MqW;
            return;
        }
        if (!(this instanceof C46192Lt2)) {
            if (this instanceof C46190Lt0) {
                C46190Lt0 c46190Lt0 = (C46190Lt0) this;
                if (TextUtils.isEmpty(((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02).A09) || TextUtils.isEmpty(((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02).A0A)) {
                    return;
                }
                AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02;
                C46190Lt0.A03(c46190Lt0, accountLoginSegueRegSoftMatchLogin.A09, accountLoginSegueRegSoftMatchLogin.A0A);
                AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin2 = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02;
                accountLoginSegueRegSoftMatchLogin2.A09 = "";
                accountLoginSegueRegSoftMatchLogin2.A0A = "";
                return;
            }
            if (this instanceof LtJ) {
                LtJ ltJ = (LtJ) this;
                AccountLoginSegueBase accountLoginSegueBase3 = ((AbstractC44967LEr) ltJ).A02;
                if (((AccountLoginSegueRecAccountSearch) accountLoginSegueBase3).A01) {
                    if (TextUtils.isEmpty(((AccountLoginSegueRecBaseData) accountLoginSegueBase3).A06)) {
                        RecoveredAccount recoveredAccount = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02).A04;
                        if (!TextUtils.isEmpty(recoveredAccount != null ? recoveredAccount.A01 : "")) {
                        }
                    } else {
                        LtJ.A03(ltJ);
                        LtJ.A04(ltJ, EnumC46611MHt.A2L);
                    }
                }
                LtJ.A04(ltJ, EnumC46611MHt.A2O);
                ((AccountLoginSegueRecAccountSearch) ((AbstractC44967LEr) ltJ).A02).A01 = false;
                return;
            }
            return;
        }
        C46192Lt2 c46192Lt2 = (C46192Lt2) this;
        List list = c46192Lt2.A02;
        if (list != null && c46192Lt2.A01 != null) {
            int size = list.size();
            String[] strArr = new String[size];
            String[] strArr2 = new String[size];
            for (int i = 0; i < size; i++) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfoA07 = AbstractC44811L6q.A07(c46192Lt2, i);
                if (firstPartySsoSessionInfoA07 != null) {
                    strArr[i] = firstPartySsoSessionInfoA07.A08;
                    strArr2[i] = firstPartySsoSessionInfoA07.A05;
                }
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putStringArray("user_ids", strArr);
            bundleA0G.putStringArray("access_tokens", strArr2);
            c46192Lt2.A01.A05(bundleA0G, null, 0);
        }
        int size2 = c46192Lt2.A02.size();
        for (int i2 = 0; i2 < size2; i2++) {
            FirstPartySsoSessionInfo firstPartySsoSessionInfoA072 = AbstractC44811L6q.A07(c46192Lt2, i2);
            if (firstPartySsoSessionInfoA072 != null) {
                String str = firstPartySsoSessionInfoA072.A08;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                boolean zA1O = AnonymousClass001.A1O(AbstractC47177Mdh.A00(firstPartySsoSessionInfoA072) ? 1 : 0);
                NPK npk = (NPK) c46192Lt2.A06.get();
                if (zIsEmpty) {
                    npk.A0J(EnumC46611MHt.A0a, "");
                } else {
                    npk.A0J(zA1O ? EnumC46611MHt.A0b : EnumC46611MHt.A0Z, str);
                }
            }
        }
    }

    private void A04() {
        if (this.A02 == null) {
            if (!requireArguments().containsKey("segue_params")) {
                throw AnonymousClass001.A0L("Fragment's arguments can not have empty segue.");
            }
            this.A02 = (AccountLoginSegueBase) requireArguments().getParcelable("segue_params");
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A09 = (InputMethodManager) C28231Dh.A01(requireContext(), 131209);
        this.A01 = (NM3) AbstractC272018e.A05(132364);
        A04();
        requireActivity().BH4().A1J(this.A0B);
    }

    public MGO A1X() {
        InterfaceC50460OTs interfaceC50460OTs = this.A03;
        return interfaceC50460OTs != null ? ((AccountLoginActivity) interfaceC50460OTs).A08 : MGO.A03;
    }

    public void A1Y() {
        if (this instanceof C46193Lt3) {
            C46193Lt3 c46193Lt3 = (C46193Lt3) this;
            if (TextUtils.isEmpty(((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0G) || TextUtils.isEmpty(((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0F)) {
                C46193Lt3.A04(c46193Lt3);
            } else {
                AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
                C46193Lt3.A07(c46193Lt3, accountLoginSegueCredentials.A0G, accountLoginSegueCredentials.A0F, accountLoginSegueCredentials.A0E, false);
                AccountLoginSegueCredentials accountLoginSegueCredentials2 = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
                accountLoginSegueCredentials2.A0G = "";
                accountLoginSegueCredentials2.A0F = "";
                accountLoginSegueCredentials2.A0E = "";
            }
            C46193Lt3.A05(c46193Lt3);
            if (c46193Lt3.A0E) {
                c46193Lt3.A0E = false;
                c46193Lt3.A1d();
            }
            if (c46193Lt3.A0F) {
                c46193Lt3.A0F = false;
                c46193Lt3.A1d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1Z() {
        EnumC46585MGs enumC46585MGs;
        Intent intent;
        Intent intent2;
        Serializable serializableExtra = MGO.A03;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent2 = activity.getIntent()) != null && intent2.hasExtra("flow_type") && intent2.getSerializableExtra("flow_type") != null) {
            serializableExtra = intent2.getSerializableExtra("flow_type");
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (intent = activity2.getIntent()) == null || !intent.getBooleanExtra("bloks_redirect_to_native_login_flow", false)) {
            C1YE c1yeA00 = NCD.A00();
            c1yeA00.A05("messaging.accountlogin.accesstoken.AccessTokenRetrieverSpec", "shouldUseNativeLogin");
            c1yeA00.A00();
            if (serializableExtra != MGO.A05) {
                AbstractC272018e.A05(115611);
                AbstractC272018e.A05(115611);
                ((ExecutorService) C272118f.A01(16422)).submit(new LAp(this, 11));
                enumC46585MGs = EnumC46585MGs.A03;
            } else {
                enumC46585MGs = EnumC46585MGs.A0B;
            }
        }
        A1b(enumC46585MGs);
    }

    public final void A1a() {
        if (this.A08 != null) {
            InputMethodManager inputMethodManager = this.A09;
            AnonymousClass066.A00(inputMethodManager);
            AbstractC22359AkK.A1A(this.A08, inputMethodManager);
        }
    }

    public final void A1b(EnumC46585MGs enumC46585MGs) {
        if (!this.A07) {
            this.A05 = enumC46585MGs;
            return;
        }
        InterfaceC50408ORj interfaceC50408ORj = this.A04;
        if (interfaceC50408ORj != null) {
            AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50408ORj;
            accountLoginActivity.runOnUiThread(new OBH(accountLoginActivity, enumC46585MGs));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC50408ORj) {
            this.A04 = (InterfaceC50408ORj) context;
        }
        if (context instanceof InterfaceC50460OTs) {
            this.A03 = (InterfaceC50460OTs) context;
        }
        if (context instanceof FbFragmentActivity) {
            this.A0A = (FbFragmentActivity) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) throws Resources.NotFoundException {
        if (i2 == 0) {
            A1Y();
            return null;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i2);
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC48833Nbk(this, 0));
        return animationLoadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1591725124);
        super.onDestroy();
        C0X0 c0x0BH4 = requireActivity().BH4();
        c0x0BH4.A0A.remove(this.A0B);
        C0DX.A08(45153633, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1074822862);
        super.onDestroyView();
        this.A06 = false;
        this.A08 = null;
        C0DX.A08(2036527574, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(95944438);
        super.onDetach();
        this.A04 = null;
        this.A0A = null;
        C0DX.A08(-344532887, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(677155153);
        super.onStart();
        A03();
        FbFragmentActivity fbFragmentActivity = this.A0A;
        if (fbFragmentActivity != null) {
            fbFragmentActivity.A5G(this.A0C);
        }
        C0DX.A08(-1434357737, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-128884996);
        super.onStop();
        this.A06 = false;
        FbFragmentActivity fbFragmentActivity = this.A0A;
        if (fbFragmentActivity != null) {
            fbFragmentActivity.Co8(this.A0C);
        }
        C0DX.A08(-1745675168, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        A03();
        this.A08 = view;
    }
}
