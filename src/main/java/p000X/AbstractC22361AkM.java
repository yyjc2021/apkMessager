package p000X;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AkM */
/* loaded from: classes6.dex */
public abstract class AbstractC22361AkM {
    @NeverInline
    public static float A00(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return ((Number) animatedValue).floatValue();
    }

    public static int A01(int i) {
        int iA00 = C03S.A00(i);
        if (iA00 < 16) {
            return 16;
        }
        return iA00;
    }

    public static int A02(CQLResultSet cQLResultSet, int i) {
        Integer nullableInteger = cQLResultSet.getNullableInteger(0, i);
        if (nullableInteger != null) {
            return nullableInteger.intValue();
        }
        return 0;
    }

    public static long A03(C1DO c1do, Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).AxU(c1do, j) * 60000;
    }

    @NeverInline
    public static Context A04(Fragment fragment) {
        Context applicationContext = fragment.requireContext().getApplicationContext();
        C24750yX.A0K(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return applicationContext;
    }

    @NeverInline
    public static Bundle A05(Object obj, Object obj2, C03R c03r, C03R c03r2, C03R c03r3) {
        return AbstractC071909t.A00(c03r, c03r2, c03r3, new C03R(obj, obj2));
    }

    public static View A06(Fragment fragment) {
        View viewFindViewById = fragment.requireActivity().findViewById(R.id.content);
        C24750yX.A0C(viewFindViewById);
        return viewFindViewById;
    }

    @NeverInline
    public static InputMethodManager A07(Context context) {
        Object systemService = context.getSystemService("input_method");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    public static C06A A08(C189608wU c189608wU, Object obj, Object obj2, List list) {
        C07260Aa.A04(obj, 1);
        list.add(obj);
        C06A c06a = c189608wU.A05;
        C07260Aa.A04(obj, 1);
        c06a.put(obj, obj2);
        return c06a;
    }

    public static C06A A09(C189608wU c189608wU, Object obj, Object obj2, List list) {
        C07260Aa.A04(obj, 1);
        list.add(obj);
        C06A c06a = c189608wU.A05;
        C07260Aa.A04(obj, 1);
        c06a.put(obj, obj2);
        return c06a;
    }

    public static EnumC77263iL A0A(C62112rg c62112rg, ThreadKey threadKey, String str) {
        c62112rg.A7f("selected_item", str);
        if (threadKey != null) {
            return DAO.A00(threadKey);
        }
        return null;
    }

    public static FbUserSession A0B(Activity activity) {
        return ((C19p) C272118f.A01(66011)).A03(activity);
    }

    public static FbUserSession A0C(Fragment fragment, C273418w c273418w) {
        return ((C19p) c273418w.A00.get()).A05(fragment);
    }

    public static C0DK A0D(Context context, CharSequence charSequence) {
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(charSequence);
        return c0dk;
    }

    public static C2G1 A0E(C49352Fl c49352Fl, C29X c29x, C4E5 c4e5, C4FA c4fa, Function1 function1) {
        return new C2G1(c29x, c4fa, new C49402Fq(c4e5, function1, c49352Fl.A02()));
    }

    public static LithoView A0F(Context context, View view) {
        view.setClickable(true);
        return new LithoView(context, (AttributeSet) null);
    }

    public static LithoView A0G(Fragment fragment) {
        return new LithoView(new C41681s6(fragment.requireContext()));
    }

    public static C52122Sr A0H(int i, boolean z) {
        return new C52122Sr(new Object[]{Boolean.valueOf(z)}, i);
    }

    @NeverInline
    public static C29X A0I(C29X c29x) {
        return new C29X(c29x, new C61672qw(C0RG.A01, 1.0f, 1));
    }

    public static C29X A0J(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A00, i, Double.doubleToRawLongBits(d)));
    }

    @NeverInline
    public static C29X A0K(C29X c29x, int i) {
        return new C29X(c29x, new C61692qy(C0RG.A01, "android.widget.Button", i));
    }

    public static C29X A0L(C29X c29x, int i) {
        return new C29X(c29x, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, i));
    }

    public static C29X A0M(C29X c29x, InterfaceC75743dY interfaceC75743dY, Integer num, float f, int i) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61672qw(num, f, i));
    }

    public static C29X A0N(C29X c29x, C49D c49d, Integer num, int i, int i2) {
        return new C29X(c29x, new C61682qx(num, i2, AbstractC480029j.A05(c49d, i)));
    }

    public static C29X A0O(C29X c29x, Integer num, int i) {
        return new C29X(c29x, new C61672qw(num, 1.0f, i));
    }

    public static C29X A0P(C29X c29x, Object obj) {
        return new C29X(c29x, new C61692qy(C0RG.A1G, obj, 2));
    }

    public static C29X A0Q(Integer num, int i, long j) {
        return new C29X(null, new C61682qx(num, i, j));
    }

    public static C6G4 A0R(C1GB c1gb, C41681s6 c41681s6) {
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2d(c1gb);
        c6g4A05.A2Y(C01882._name_removed__res_0x7f19000e);
        return c6g4A05;
    }

    public static C143036mS A0S(Fragment fragment) {
        return (C143036mS) AbstractC272018e.A07(fragment.requireContext(), 82658);
    }

    public static C27464CvY A0T(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return (C27464CvY) AbstractC272018e.A05(82246);
    }

    public static C23061AwO A0U(Context context, C273418w c273418w) {
        return C93784aG.A02(context, (MigColorScheme) c273418w.A00.get());
    }

    public static MigColorScheme A0V(Fragment fragment) {
        return (MigColorScheme) AbstractC272018e.A07(fragment.requireContext(), 66203);
    }

    public static MigColorScheme A0W(Fragment fragment) {
        return (MigColorScheme) AbstractC272018e.A07(fragment.requireContext(), 66204);
    }

    public static C93834aM A0X(Fragment fragment) {
        return (C93834aM) AbstractC272018e.A07(fragment.requireContext(), 67082);
    }

    public static C2HE A0Y(C41681s6 c41681s6, C2H4 c2h4, MigColorScheme migColorScheme, C2HE c2he, int i) {
        c2h4.A00(c2he.A2N());
        C2HE c2heA05 = C2H9.A05(c41681s6, i);
        c2heA05.A2p(migColorScheme);
        return c2heA05;
    }

    public static C4A5 A0Z(C0M4 c0m4) {
        C34781ei.A02((C34781ei) c0m4.get());
        return C1CO.A03();
    }

    public static C4A5 A0a(C23341B4m c23341B4m) {
        C23341B4m.A06(c23341B4m);
        C24750yX.A0G(C23341B4m.A02(c23341B4m), 0);
        return C1CO.A03();
    }

    @NeverInline
    public static InterfaceC90164Io A0b(C273418w c273418w) {
        return ((AnonymousClass223) c273418w.A00.get()).A06();
    }

    @NeverInline
    public static PrivacyContext A0c(C273418w c273418w) {
        return ((C48272Au) c273418w.A00.get()).A00("447151659733423");
    }

    public static C61692qy A0d(Integer num, int i) {
        return new C61692qy(num, new C480229l(i), 2);
    }

    public static C2HS A0e(long j) {
        return new C2HS(null, C2HI.A01(1.0f, j));
    }

    public static InterfaceC30131E9r A0f(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        InterfaceC30131E9r interfaceC30131E9r = (InterfaceC30131E9r) AbstractC29061Hl.A06(anonymousClass473, 83199);
        C24750yX.A0C(interfaceC30131E9r);
        return interfaceC30131E9r;
    }

    public static InterfaceC21900AcK A0g(InterfaceC1518978u interfaceC1518978u, Class cls) {
        return interfaceC1518978u.AW9(AbstractC069308o.A00(new C08O(cls)));
    }

    public static SettableFuture A0h(FbUserSession fbUserSession, GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        return C1O9.A02(fbUserSession).A06(new C99824lL(c84803wu));
    }

    public static IllegalArgumentException A0i(Class cls) {
        Map map = C08O.A03;
        return new IllegalArgumentException(AbstractC10760Rg.A0Z("Could not access CREATOR field in class ", AbstractC069208n.A01(cls)));
    }

    public static Integer A0j(Object obj) {
        C0BU c0bu = (C0BU) obj;
        C24750yX.A0G(c0bu, 0);
        return Integer.valueOf(c0bu.A00);
    }

    @NeverInline
    public static Long A0k(C0Ma c0Ma, String str, String str2) {
        c0Ma.A0C("event", str);
        if (str2 != null) {
            return AbstractC18180ln.A0g(str2);
        }
        return null;
    }

    public static Object A0l(C0X0 c0x0) {
        List listA0B = c0x0.A0U.A0B();
        C24750yX.A0C(listA0B);
        return AbstractC12100Xa.A0W(listA0B);
    }

    public static Object A0m(C52052Sj c52052Sj) {
        return c52052Sj.A00(new C167457sX(), new Object[0]);
    }

    public static Object A0n(Object obj, AbstractMap abstractMap) {
        Object obj2 = abstractMap.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        ArrayList arrayList = new ArrayList();
        abstractMap.put(obj, arrayList);
        return arrayList;
    }

    public static String A0o() {
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null) {
            return c80113nmA00.A04;
        }
        return null;
    }

    public static String A0p(HT4 ht4, Class cls, int i) {
        HT4 ht42 = (HT4) ht4.A0P(cls, i);
        if (ht42 != null) {
            return ht42.A0n();
        }
        return null;
    }

    public static String A0q(HT4 ht4, Class cls, int i, int i2) {
        HT4 ht42 = (HT4) ht4.A0L(i, cls, i2);
        if (ht42 != null) {
            return ht42.A0k();
        }
        return null;
    }

    public static String A0r(HT4 ht4, Class cls, int i, int i2) {
        HT4 ht42 = (HT4) ht4.A0L(i, cls, i2);
        if (ht42 != null) {
            return ht42.A0n();
        }
        return null;
    }

    public static String A0s(C273418w c273418w) {
        return ((C30851Pw) c273418w.A00.get()).A03();
    }

    public static HashSet A0t(Class cls) {
        return new HashSet(Arrays.asList(cls));
    }

    public static C42811uK A0u(InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        return c42811uK;
    }

    public static C0WF A0v(C273418w c273418w) {
        return ((C21y) c273418w.A00.get()).A06();
    }

    public static C43081up A0w(ViewModel viewModel) {
        return AbstractC42831uN.A03(AbstractC43031uk.A02(C0RG.A00), ViewModelKt.getViewModelScope(viewModel));
    }

    public static void A0x(int i, Object obj) {
        C25859CHf c25859CHf;
        if (i == 0 || (c25859CHf = (C25859CHf) obj) == null) {
            return;
        }
        c25859CHf.A0F(CK0.A04);
    }

    @NeverInline
    public static void A0y(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 4);
        C24750yX.A0G(obj3, 5);
    }

    public static void A0z(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 7);
        C24750yX.A0G(obj3, 8);
    }

    public static void A10(Context context, C64X c64x, EnumC45451zD enumC45451zD) {
        c64x.D3p(C0CS.A00(context, enumC45451zD.A00()));
    }

    public static void A11(Intent intent, Fragment fragment) {
        C09a.A00().A05().A0B(fragment.getContext(), intent);
    }

    public static void A12(Uri uri, C53E c53e) {
        c53e.A2S(C53Y.A01(C2F8.A01(uri).A04()));
    }

    public static void A13(Fragment fragment, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("session_id", str);
        fragment.setArguments(bundle);
    }

    public static void A14(AnonymousClass088 anonymousClass088, C0Ma c0Ma, Long l) {
        c0Ma.A0B("persona_id", l);
        c0Ma.A08(anonymousClass088, "entrypoint");
        c0Ma.Beo();
    }

    public static void A15(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f("event", str);
        c62112rg.A5q(anonymousClass088, "entrypoint");
        c62112rg.A7f("session_id", str2);
    }

    public static void A16(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f("event", str);
        c62112rg.A7f("session_id", str2);
        c62112rg.A5q(anonymousClass088, "entrypoint");
    }

    public static void A17(C62112rg c62112rg) {
        c62112rg.A6X("client_timestamp_ms", Long.valueOf(System.currentTimeMillis()));
    }

    public static void A18(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A5N("is_e2ee", Boolean.valueOf(threadKey.A15()));
    }

    public static void A19(C62112rg c62112rg, Long l, String str, String str2) {
        c62112rg.A6X("agent_index", l);
        c62112rg.A7f("agent_name", str);
        c62112rg.A7f("persona_id", str2);
    }

    public static void A1A(C62112rg c62112rg, String str, long j) {
        c62112rg.A7f("event", str);
        c62112rg.A6X("persona_id", Long.valueOf(j));
    }

    public static void A1B(C273418w c273418w) {
        ((C2JA) c273418w.A00.get()).A02 = true;
    }

    public static void A1C(C273418w c273418w, EnumC25999CMt enumC25999CMt) {
        BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) c273418w.A00.get();
        C48M c48m = BlockStoreSetupManager.A07;
        blockStoreSetupManager.A04(enumC25999CMt, null);
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm, C29X c29x, Integer num, Object obj, int i) {
        AbstractC49322Fi.A00(abstractC88894Cm, new C29X(c29x, new C61692qy(num, obj, i)));
    }

    public static void A1E(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x, C2HE c2he) {
        c2h4.A00(c2he.A2N());
        c2h42.A00(C2H5.A0F(c41681s6, c2h4, c29x));
    }

    public static void A1F(C52052Sj c52052Sj, CharSequence charSequence) {
        AnonymousClass815 anonymousClass815 = new AnonymousClass815();
        anonymousClass815.A00 = charSequence;
        c52052Sj.A00(anonymousClass815, new Object[0]);
    }

    public static void A1G(C2H4 c2h4, MigColorScheme migColorScheme, C93934aX c93934aX) {
        c93934aX.A2R(migColorScheme.B7S());
        c2h4.A00(c93934aX.A2N());
    }

    public static void A1H(C2H4 c2h4, C2HE c2he, Function1 function1) {
        c2he.A1a(new C49332Fj(function1));
        c2h4.A00(c2he.A2N());
    }

    public static void A1I(C2H4 c2h4, C93934aX c93934aX, InterfaceC36401HRb interfaceC36401HRb, boolean z) {
        c93934aX.A2V(interfaceC36401HRb);
        c93934aX.A2a(z);
        c2h4.A00(c93934aX.A2N());
    }

    @NeverInline
    public static void A1J(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        Timer timer = (Timer) c1075453g.A00;
        if (timer != null) {
            timer.cancel();
        }
    }

    @NeverInline
    public static void A1K(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        Animator animator = (Animator) c1075453g.A00;
        if (animator != null) {
            animator.cancel();
        }
    }

    public static void A1L(InterfaceC881248q interfaceC881248q, C6G4 c6g4, int i, long j) {
        c6g4.A2W(i);
        c6g4.A2T(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
    }

    public static void A1M(InterfaceC881248q interfaceC881248q, C2IM c2im, long j) {
        c2im.A32(null);
        c2im.A2Y(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
    }

    public static void A1N(C6G4 c6g4, boolean z) {
        c6g4.A2a(-1);
        c6g4.A2g(z);
        c6g4.A2h(z);
        c6g4.A2e(z);
        c6g4.A2f(z);
    }

    public static void A1O(MigColorScheme migColorScheme, C93934aX c93934aX, boolean z) {
        c93934aX.A2T(migColorScheme);
        c93934aX.A2a(z);
        c93934aX.A2R(migColorScheme.B7S());
    }

    public static void A1P(Object obj, Object obj2, Object obj3) {
        ((Number) obj).longValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
    }

    public static void A1Q(Object obj, Set set) {
        if (set.contains(obj)) {
            set.remove(obj);
        } else {
            set.add(obj);
        }
    }

    public static boolean A1R() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322134695496281L);
    }

    public static boolean A1S() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544762400054L);
    }

    public static boolean A1T() {
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343286672860977L);
    }

    public static boolean A1U() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525540338742L);
    }

    public static boolean A1V(Context context) {
        return AbstractC08530Ft.A00(context, "android.permission.RECORD_AUDIO") == 0;
    }

    public static boolean A1W(Fragment fragment) {
        Bundle bundle = fragment.mArguments;
        if (bundle != null) {
            return bundle.getBoolean("isFromRestoreMoreOptions");
        }
        return false;
    }

    public static boolean A1X(C273418w c273418w) {
        return ((C1GO) c273418w.A00.get()).A0K();
    }

    public static boolean A1Y(CQLResultSet cQLResultSet, int i, int i2) {
        Boolean nullableBoolean = cQLResultSet.getNullableBoolean(i, i2);
        if (nullableBoolean != null) {
            return nullableBoolean.booleanValue();
        }
        return false;
    }

    public static boolean A1Z(AnonymousClass289 anonymousClass289, HeterogeneousMap heterogeneousMap) {
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        if (threadViewAiBotParamsMetadata != null) {
            return threadViewAiBotParamsMetadata.A0T;
        }
        return false;
    }

    @NeverInline
    public static boolean A1a(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        C24750yX.A0G(obj3, 2);
        return true;
    }

    public static C1OS[] A1b(int i, int i2) {
        return new C1OS[]{new C1OS(i), new C1OS(i2)};
    }
}
