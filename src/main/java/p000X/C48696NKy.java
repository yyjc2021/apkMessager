package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerGatingHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.Set;

/* renamed from: X.NKy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48696NKy {
    public Context A00;
    public AnonymousClass497 A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public Set A0J;
    public EnumC46604MHm A0K;
    public EnumC46605MHn A0L;

    public static final void A00(Context context, FbUserSession fbUserSession, AbstractC36523HXa abstractC36523HXa, C48696NKy c48696NKy, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, boolean z, boolean z2) {
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("broadcast_login_update_info_done");
        RunnableFutureC475227d runnableFutureC475227dA0A = C1E6.A0A(new O4Q(0, fbUserSession, C273518x.A00(131577), c48696NKy), C273418w.A0E(c48696NKy.A0D));
        C273418w.A0J(c48696NKy.A0I, new C49930O4p(context, abstractC36523HXa, c48696NKy, c36624HaZ, interfaceC44543KyP, z), runnableFutureC475227dA0A);
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("run_after_login_components_done");
        if (z) {
            A01(context, abstractC36523HXa, c48696NKy, c36624HaZ, interfaceC44543KyP);
        }
        if (z2) {
            C47184Mds c47184Mds = (C47184Mds) C273418w.A0D(c48696NKy.A09);
            AnonymousClass001.A09().postDelayed(new OBP(C273518x.A00(65725), c47184Mds), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
    }

    public static final void A01(Context context, AbstractC36523HXa abstractC36523HXa, C48696NKy c48696NKy, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        NL0 nl0;
        EnumC46604MHm enumC46604MHm;
        FragmentActivity fragmentActivity;
        Context context2;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        String str = "loginSource";
        if (!(abstractC36523HXa instanceof LD7)) {
            nl0 = AbstractC48517N8k.A00;
            enumC46604MHm = c48696NKy.A0K;
            if (enumC46604MHm != null) {
                fragmentActivity = null;
                context2 = context;
                nl0.A02(fragmentActivity, context2, fbUserSessionA0M, c36624HaZ, interfaceC44543KyP, enumC46604MHm);
                return;
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        FragmentActivity activity = ((LD7) abstractC36523HXa).A01.getActivity();
        if (!((C4MQ) C273418w.A0D(c48696NKy.A0G)).Ac4(18303179225576116L)) {
            EnumC46605MHn enumC46605MHn = c48696NKy.A0L;
            if (enumC46605MHn == null) {
                str = "loginType";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (enumC46605MHn == EnumC46605MHn.A0A && activity != null && !((CredentialManagerGatingHelper) C272118f.A01(132395)).isInCredentialManagerHoldoutM4A()) {
                CredentialManagerSaveHelper credentialManagerSaveHelper = (CredentialManagerSaveHelper) AbstractC165627oS.A12(context, 132396);
                C27322Csc c27322Csc = new C27322Csc(context, activity, fbUserSessionA0M, c48696NKy, c36624HaZ, interfaceC44543KyP);
                Context context3 = credentialManagerSaveHelper.A00;
                FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(C273318u.A05(context3, 65552));
                ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A00();
                ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A01("init_save");
                L8B l8b = (L8B) C273418w.A0D(credentialManagerSaveHelper.A02);
                Integer num = C0RG.A0B;
                Integer num2 = C0RG.A01;
                L8B.A00(L8C.A03, l8b, num, num2, num2, C0RG.A15);
                ComponentCallbacks2 componentCallbacks2A04 = C0DE.A04(context3);
                if (!(componentCallbacks2A04 instanceof LifecycleOwner)) {
                    ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A01("credential_manager_save_activity_null");
                    return;
                } else {
                    AbstractC42681u7.A02(null, null, new C29041Dm3(credentialManagerSaveHelper, fbUserSessionA0A, c27322Csc, null, null, null, 0), AbstractC22356AkH.A13((LifecycleOwner) componentCallbacks2A04), 3);
                    return;
                }
            }
        }
        nl0 = AbstractC48517N8k.A00;
        if (!(activity instanceof Activity)) {
            activity = null;
        }
        enumC46604MHm = c48696NKy.A0K;
        if (enumC46604MHm != null) {
            fragmentActivity = activity;
            context2 = context;
            nl0.A02(fragmentActivity, context2, fbUserSessionA0M, c36624HaZ, interfaceC44543KyP, enumC46604MHm);
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C48696NKy c48696NKy) {
        Activity activityA0D = ((C1GO) C272118f.A01(65725)).A0D();
        C0X0 c0x0BH4 = activityA0D != null ? ((FragmentActivity) activityA0D).BH4() : null;
        User userA0Y = C18P.A0Y();
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48696NKy.A08);
        C28051Cd c28051Cd = AbstractC37941kT.A0M;
        if (!fbSharedPreferencesA0B.Ac7(c28051Cd, false) || userA0Y == null) {
            return;
        }
        Name name = userA0Y.A0a;
        if (name.displayName == null || c0x0BH4 == null || c0x0BH4.A0B) {
            return;
        }
        C18P.A14(c48696NKy.A08.A00, c28051Cd, false);
        AbstractC47218MeR.A00(null, name.displayName, userA0Y.A17, null, false, false).A0x(c0x0BH4, "SSO_auto_login_bottom_sheet");
    }
}
