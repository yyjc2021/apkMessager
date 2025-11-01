package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.preference.Preference;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.rsys.state.gen.State;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkG */
/* loaded from: classes6.dex */
public abstract class AbstractC22355AkG {
    @NeverInline
    public static int A00(int i) {
        return View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    public static int A01(Drawable drawable) {
        return drawable.getBounds().width();
    }

    public static int A02(Object obj) {
        return ((Number) obj).intValue() & 3;
    }

    public static int A03(Object obj, int i) {
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        C24750yX.A0G(obj, i);
        return i2;
    }

    public static long A04(int i) {
        return i * 1000;
    }

    public static long A05(long j, long j2) {
        return C1289065j.A00(j2, Long.valueOf(j));
    }

    @NeverInline
    public static long A06(Object obj) {
        return Long.parseLong(((FbUserSessionImpl) obj).A02);
    }

    @NeverInline
    public static Application A07(Fragment fragment) {
        return fragment.requireActivity().getApplication();
    }

    @NeverInline
    public static Context A08(Object obj) {
        return ((InterfaceC881248q) obj).AgU().A0C;
    }

    public static GradientDrawable A09(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i);
        return gradientDrawable;
    }

    @NeverInline
    public static Preference A0A(Object obj) {
        Preference preference = (Preference) obj;
        C24750yX.A0G(preference, 0);
        return preference;
    }

    public static View A0B(Activity activity) {
        return activity.getWindow().getDecorView();
    }

    public static C0X0 A0C(Fragment fragment) {
        C0X0 childFragmentManager = fragment.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        return childFragmentManager;
    }

    @NeverInline
    public static LifecycleCoroutineScope A0D(Fragment fragment) {
        return LifecycleOwnerKt.getLifecycleScope(fragment.getViewLifecycleOwner());
    }

    public static LifecycleCoroutineScope A0E(LifecycleOwner lifecycleOwner) {
        return LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle());
    }

    @NeverInline
    public static C45761zk A0F() {
        return (C45761zk) C272118f.A01(16710);
    }

    public static C53C A0G(C53E c53e, Object obj) {
        c53e.A2T(obj);
        c53e.A0D();
        return c53e.A00;
    }

    @NeverInline
    public static HTL A0H(int i) {
        return (HTL) AbstractC272018e.A05(i);
    }

    public static C26T A0I(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0C(c41681s6, c2h4, c29x);
    }

    public static C45441zC A0J(C479229a c479229a, float f) {
        return AbstractC120625mK.A01(c479229a, Float.valueOf(f));
    }

    public static AnonymousClass271 A0K(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4) {
        c2h4.A00(c1gb);
        return C2H5.A0T(c41681s6, c2h4);
    }

    public static C29X A0L(InterfaceC75743dY interfaceC75743dY) {
        return new C29X(null, interfaceC75743dY);
    }

    @NeverInline
    public static C112665Pu A0M(Object obj) {
        C112665Pu c112665Pu = (C112665Pu) obj;
        C24750yX.A0G(c112665Pu, 0);
        return c112665Pu;
    }

    public static C45131yY A0N(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return new C45131yY();
    }

    public static C6G4 A0O(C41681s6 c41681s6, boolean z) {
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2i(z);
        return c6g4A05;
    }

    @NeverInline
    public static C27484Cvt A0P(Object obj) {
        C27484Cvt c27484Cvt = (C27484Cvt) obj;
        C24750yX.A0G(c27484Cvt, 0);
        return c27484Cvt;
    }

    public static C23156Ay8 A0Q(B6C b6c) {
        return (C23156Ay8) b6c.viewModel$delegate.getValue();
    }

    public static C34781ei A0R(C0M4 c0m4) {
        return (C34781ei) c0m4.get();
    }

    public static C22F A0S(C0M4 c0m4) {
        return (C22F) c0m4.get();
    }

    public static ThreadKey A0T(Bundle bundle) {
        return (ThreadKey) bundle.getParcelable("thread_key");
    }

    @NeverInline
    public static C23139Axq A0U(MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet) {
        return (C23139Axq) metaAiThreadSummaryBottomSheet.A05.getValue();
    }

    public static C23061AwO A0V(Fragment fragment, C93784aG c93784aG) {
        return c93784aG.A04(fragment.requireContext());
    }

    public static C1083656w A0W(MigColorScheme migColorScheme) {
        C1083656w c1083656w = new C1083656w();
        c1083656w.A05(migColorScheme);
        return c1083656w;
    }

    public static C93934aX A0X(C41681s6 c41681s6, boolean z) {
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(z);
        return c93934aXA05;
    }

    public static InterfaceC90164Io A0Y(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        return C131156Fa.A00(GeneratedThemeCreationFragment.A06(generatedThemeCreationFragment));
    }

    public static MailboxFeature A0Z(AnonymousClass473 anonymousClass473, int i) {
        return (MailboxFeature) C1C7.A05(anonymousClass473, i);
    }

    public static C81443qI A0a(NotesCreationFragment notesCreationFragment) {
        return (C81443qI) notesCreationFragment.A0X.getValue();
    }

    @NeverInline
    public static UserFlowLogger A0b(C0M4 c0m4) {
        return (UserFlowLogger) c0m4.get();
    }

    public static AnonymousClass189 A0c(Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        return new AnonymousClass189(function2, interfaceC17500kW, 4);
    }

    public static C61672qw A0d(Integer num) {
        return new C61672qw(num, 1.0f, 1);
    }

    public static C61672qw A0e(Integer num, int i) {
        return new C61672qw(num, 0.0f, i);
    }

    public static C61672qw A0f(Integer num, int i) {
        return new C61672qw(num, 100.0f, i);
    }

    public static C49412Fr A0g(Object obj) {
        C49412Fr c49412Fr = (C49412Fr) obj;
        C24750yX.A0G(c49412Fr, 0);
        return c49412Fr;
    }

    @NeverInline
    public static C27372Ctf A0h(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        return (C27372Ctf) metaAiRsysSdkRealTimeSession.A0G.getValue();
    }

    public static User A0i(C1CP c1cp, String str) {
        c1cp.A04(str);
        return new User(c1cp);
    }

    @NeverInline
    public static C5NW A0j(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        return new C5NW(migColorScheme);
    }

    public static C36443HSz A0k(Object obj) {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(obj);
        return c36443HSz;
    }

    @NeverInline
    public static C23154Ay6 A0l(C25859CHf c25859CHf) {
        return (C23154Ay6) c25859CHf.A0A.getValue();
    }

    public static Boolean A0m(BaseBundle baseBundle, String str) {
        return Boolean.valueOf(baseBundle.getBoolean(str));
    }

    @NeverInline
    public static Boolean A0n(TreeJNI treeJNI, int i) {
        return Boolean.valueOf(treeJNI.getBooleanValue(i));
    }

    public static Float A0o() {
        return Float.valueOf(0.0f);
    }

    public static Integer A0p(Object obj) {
        return Integer.valueOf(((State) obj).callState);
    }

    @NeverInline
    public static Object A0q(InterfaceC881248q interfaceC881248q, int i) {
        return C273318u.A05(AbstractC480329m.A00(interfaceC881248q), i);
    }

    public static Object A0r(Class cls) {
        return cls.getDeclaredField("CREATOR").get(null);
    }

    public static String A0s(C21D c21d) {
        String str = c21d.A02;
        return str == null ? "" : str;
    }

    public static String A0t(C49D c49d, int i, int i2) {
        return AbstractC480029j.A09(c49d, Integer.valueOf(i), i2);
    }

    public static String A0u(List list, int i) {
        return ((MsgrQuicksnapAudience) list.get(i)).A04;
    }

    @NeverInline
    public static ArrayList A0v(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return new ArrayList();
    }

    public static List A0w(BSR bsr, BSR bsr2) {
        return AbstractC16250gj.A1H(bsr, bsr2);
    }

    public static List A0x(Object obj) {
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        return list;
    }

    public static Map A0y(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        return map;
    }

    public static InterfaceC09350Kg A0z(Object obj, Object obj2) {
        C0VW.A00(null, obj2, (C0VW) obj);
        return null;
    }

    public static C08O A10() {
        return new C08O(AiBotCreationViewModel.class);
    }

    public static C0VW A11(Object obj) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C0VW(obj);
    }

    public static void A12(int i) {
        new C271918d(i).get();
    }

    public static void A13(Context context, FbUserSession fbUserSession, GTB gtb, String str) {
        LruCache lruCache = C0C4.A00;
        gtb.A0B(context, Uri.parse(str), fbUserSession);
    }

    public static void A14(Resources resources, HT8 ht8, int i) {
        ht8.A0P(resources.getString(i));
    }

    public static void A15(View view, int i) {
        view.setLayoutParams(new ViewGroup.LayoutParams(i, i));
    }

    public static void A16(TextView textView, MigColorScheme migColorScheme) {
        textView.setTextColor(migColorScheme.B7S());
    }

    @NeverInline
    public static void A17(HT8 ht8) {
        ht8.A0L().show();
    }

    public static void A18(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2) {
        abstractC09640Lv.A01(anonymousClass088, "type");
        abstractC09640Lv.A02(abstractC09640Lv2, "button");
    }

    public static void A19(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2) {
        abstractC09640Lv.A01(anonymousClass088, "type");
        abstractC09640Lv2.A02(abstractC09640Lv, "button");
    }

    public static void A1A(GraphQlQueryParamSet graphQlQueryParamSet, String str, boolean z) {
        graphQlQueryParamSet.A04(str, Boolean.valueOf(z));
    }

    public static void A1B(C1287564u c1287564u, C41731sB c41731sB, AnonymousClass277 anonymousClass277, long j) {
        c1287564u.A0A(anonymousClass277, C2H6.A00(c41731sB, j));
    }

    public static void A1C(C26u c26u, C26u c26u2, C1GB c1gb) {
        c26u.A2P(c1gb);
        c26u2.A2P(c26u.A00);
    }

    public static void A1D(C26u c26u, C1GB c1gb, AnonymousClass273 anonymousClass273) {
        anonymousClass273.A2P(c1gb);
        c26u.A2P(anonymousClass273.A00);
    }

    public static void A1E(C26u c26u, C93934aX c93934aX) {
        c26u.A2P(c93934aX.A2N());
    }

    public static void A1F(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0z(enumC45451zD.A00());
    }

    public static void A1G(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277) {
        abstractC88894Cm.A1v(anonymousClass277, enumC45451zD.A00());
    }

    public static void A1H(AbstractC88894Cm abstractC88894Cm, Function1 function1) {
        abstractC88894Cm.A1l(new C49332Fj(function1));
    }

    public static void A1I(C41681s6 c41681s6, C52052Sj c52052Sj, C4BA c4ba, C44501xT c44501xT) {
        c52052Sj.A00 = c41681s6;
        c52052Sj.A01 = c4ba;
        c44501xT.A02(c52052Sj);
    }

    public static void A1J(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h42.A00(C2H5.A0Z(c41681s6, c2h4, c29x));
    }

    public static void A1K(C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(C2H5.A0q(c41681s6, c29x));
    }

    public static void A1L(C2H4 c2h4, C93934aX c93934aX) {
        c2h4.A00(c93934aX.A2N());
    }

    public static void A1M(LithoView lithoView, C93934aX c93934aX) {
        lithoView.A10(c93934aX.A2N());
    }

    @NeverInline
    public static void A1N(C1075453g c1075453g) {
        c1075453g.A01(new Timer());
    }

    public static void A1O(AnonymousClass273 anonymousClass273, C2HE c2he) {
        anonymousClass273.A2P(c2he.A2N());
    }

    @NeverInline
    public static void A1P(C2JG c2jg, boolean z) {
        c2jg.A03(Boolean.valueOf(z));
    }

    public static void A1Q(C6G4 c6g4, MigColorScheme migColorScheme) {
        c6g4.A2W(migColorScheme.AeB());
    }

    public static void A1R(C94074al c94074al, EnumC45451zD enumC45451zD) {
        c94074al.A2S(enumC45451zD.A00());
    }

    public static void A1S(C1083656w c1083656w, Object obj) {
        c1083656w.A06(ImmutableList.m411of(obj));
    }

    @NeverInline
    public static void A1T(UserFlowLogger userFlowLogger, String str, long j, boolean z) {
        userFlowLogger.flowStartIfNotOngoing(j, new UserFlowConfig(str, z));
    }

    public static void A1U(C49412Fr c49412Fr, Object obj, Object[] objArr, int i) {
        c49412Fr.A02(new HTW(obj, i), objArr);
    }

    @NeverInline
    public static void A1V(C133746Pz c133746Pz, CharSequence charSequence) {
        c133746Pz.A01(new C152387Av(charSequence));
    }

    @NeverInline
    public static void A1W(C0WC c0wc, boolean z) {
        c0wc.D60(Boolean.valueOf(z));
    }

    @NeverInline
    public static boolean A1X(FbSharedPreferences fbSharedPreferences, C29071Hm c29071Hm, String str) {
        return fbSharedPreferences.Ac7(c29071Hm.A00(str), false);
    }

    public static boolean A1Y(Integer num, Object obj) {
        return C24750yX.areEqual(obj, AnonymousClass856.A00(num));
    }

    public static boolean A1Z(Object obj, Object obj2) {
        return C24750yX.areEqual(obj2, ((FbUserSessionImpl) obj).A00);
    }

    @NeverInline
    public static boolean A1a(Object obj, C0WC c0wc) {
        return c0wc.AH4(c0wc.getValue(), obj);
    }

    public static Object[] A1b(Object obj) {
        C24750yX.A0G(obj, 0);
        return new Object[0];
    }
}
