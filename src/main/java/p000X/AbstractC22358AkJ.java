package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkJ */
/* loaded from: classes6.dex */
public abstract class AbstractC22358AkJ {
    public static float A00(C479229a c479229a, Function0 function0, Object[] objArr) {
        return ((Number) C2J4.A00(c479229a, function0, objArr)).floatValue();
    }

    public static float A01(InterfaceC881248q interfaceC881248q, long j) {
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j);
    }

    public static float A02(C2JG c2jg) {
        return ((Number) c2jg.A00()).floatValue();
    }

    public static int A03(long j) {
        return ((int) (j ^ (j >>> 32))) * 31;
    }

    @NeverInline
    public static int A04(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    public static int A05(Object obj, int i) {
        int iA02 = C0DX.A02(i);
        C24750yX.A0G(obj, 0);
        return iA02;
    }

    public static int A06(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    public static long A07() {
        return Double.doubleToRawLongBits(36.0d);
    }

    @NeverInline
    public static long A08() {
        return Double.doubleToRawLongBits(20.0d);
    }

    @NeverInline
    public static long A09(Community community) {
        String str = community.A0T;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    @NeverInline
    public static long A0A(ECS ecs, int i) {
        return ecs.mResultSet.getLong(i, 1);
    }

    @NeverInline
    public static long A0B(User user) {
        String str = user.A17;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    @NeverInline
    public static long A0C(C0K4 c0k4) {
        return ((Number) c0k4.getValue()).longValue();
    }

    public static Context A0D(Fragment fragment) {
        AbstractC272018e.A05(68401);
        return fragment.requireContext();
    }

    public static Resources A0E(C41681s6 c41681s6) {
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    public static LayerDrawable A0F(Drawable drawable, Drawable drawable2) {
        return new LayerDrawable(new Drawable[]{drawable, drawable2});
    }

    @NeverInline
    public static ShapeDrawable A0G() {
        return new ShapeDrawable(new OvalShape());
    }

    public static Handler A0H() {
        return (Handler) AbstractC272018e.A05(16396);
    }

    public static Parcelable A0I(Bundle bundle, Parcelable.Creator creator, Class cls, String str) {
        return (Parcelable) AbstractC08260Ek.A01(creator, bundle.getParcelable(str), cls);
    }

    public static DisplayMetrics A0J(C41681s6 c41681s6) {
        return c41681s6.A0C.getResources().getDisplayMetrics();
    }

    public static FrameLayout A0K(Fragment fragment) {
        return new FrameLayout(fragment.requireContext());
    }

    public static C0A7 A0L(Fragment fragment) {
        return new C0A7(fragment.getChildFragmentManager());
    }

    @NeverInline
    public static C22A A0M(C273418w c273418w) {
        return (C22A) c273418w.A00.get();
    }

    public static FbUserSession A0N(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static C78543ks A0O() {
        return (C78543ks) C272118f.A01(32777);
    }

    public static GraphQlQueryParamSet A0P(GraphQlCallInput graphQlCallInput) {
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(graphQlCallInput, "params");
        return graphQlQueryParamSet;
    }

    public static C271918d A0Q(C41681s6 c41681s6, int i) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return new C271918d(context, i);
    }

    @NeverInline
    public static C273418w A0R(C0K4 c0k4, int i) {
        return AbstractC29061Hl.A02((AnonymousClass473) c0k4.getValue(), i);
    }

    public static C26T A0S(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(c1gb);
        return C2H5.A0F(c41681s6, c2h4, c29x);
    }

    public static C49332Fj A0T(Object obj, int i) {
        return new C49332Fj(new C22433AlX(obj, i));
    }

    public static C2GM A0U(C1GB c1gb, C29X c29x, C2GO c2go) {
        c2go.A2P(c1gb);
        AbstractC49322Fi.A00(c2go, c29x);
        return c2go.A2N();
    }

    public static C62O A0V(GradientDrawable.Orientation orientation, int i, int i2) {
        return new C62O(orientation, new int[]{i, i2});
    }

    public static C2Pu A0W(C1GB c1gb, C51502Pv c51502Pv) {
        c51502Pv.A05(c1gb);
        c51502Pv.A03();
        return c51502Pv.A01();
    }

    @NeverInline
    public static DA3 A0X(C273418w c273418w) {
        return (DA3) c273418w.A00.get();
    }

    public static C143036mS A0Y(Context context) {
        return (C143036mS) AbstractC272018e.A07(context, 82658);
    }

    public static C177708Wo A0Z(AnonymousClass473 anonymousClass473) {
        return (C177708Wo) AbstractC29061Hl.A06(anonymousClass473, 67866);
    }

    public static CommunityExtraData A0a(ParcelableSecondaryData parcelableSecondaryData) {
        return (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
    }

    public static DAX A0b(C273418w c273418w) {
        return (DAX) c273418w.A00.get();
    }

    @NeverInline
    public static C22539AnJ A0c() {
        return (C22539AnJ) AbstractC272018e.A05(83310);
    }

    public static C77473il A0d() {
        return (C77473il) C272118f.A01(82183);
    }

    public static C34841eo A0e() {
        return (C34841eo) C272118f.A01(66949);
    }

    public static C45611zV A0f() {
        return (C45611zV) AbstractC272018e.A05(98361);
    }

    public static C36341hb A0g() {
        return (C36341hb) AbstractC272018e.A05(67996);
    }

    @NeverInline
    public static C120065lK A0h() {
        return (C120065lK) AbstractC272018e.A05(69108);
    }

    public static C120065lK A0i(C273418w c273418w) {
        return (C120065lK) c273418w.A00.get();
    }

    public static ThreadSummary A0j(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        return threadSummaryDataModel.A00;
    }

    public static C27464CvY A0k() {
        return (C27464CvY) AbstractC272018e.A05(82246);
    }

    public static C93784aG A0l() {
        return (C93784aG) AbstractC272018e.A05(68401);
    }

    public static InterfaceC90164Io A0m(C34781ei c34781ei, Object obj) {
        C24750yX.A0G(obj, 0);
        C34781ei.A02(c34781ei);
        return C1CO.A08();
    }

    public static C61692qy A0n(Integer num, int i) {
        return new C61692qy(num, new C480229l(i), 2);
    }

    public static C49402Fq A0o(C49352Fl c49352Fl, C4E5 c4e5, Function1 function1) {
        return new C49402Fq(c4e5, function1, c49352Fl.A02());
    }

    public static C2TK A0p(InterfaceC90334Jk interfaceC90334Jk, boolean z) {
        return new C2TK(C49382Fo.A00, interfaceC90334Jk, 3, z);
    }

    public static C56635SMs A0q(String str, String str2) {
        return new C56635SMs(new Exception(str), str2, str);
    }

    public static ImmutableList A0r(ImmutableList.Builder builder, Object obj) {
        builder.add(obj);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static HTZ A0s(Iterator it) {
        HTZ htz = (HTZ) it.next();
        C24750yX.A0F(htz);
        return htz;
    }

    public static Long A0t(String str) {
        if (str != null) {
            return AbstractC18180ln.A0g(str);
        }
        return null;
    }

    public static Object A0u(AbstractC90674Kz abstractC90674Kz, int i) {
        C24750yX.A0G(abstractC90674Kz, 1);
        return abstractC90674Kz.A00(i);
    }

    public static Object A0v(Object obj) {
        C0BU c0bu = (C0BU) obj;
        C24750yX.A0G(c0bu, 0);
        return c0bu.A01;
    }

    public static Object A0w(Function0 function0, Function0 function02, Function0 function03, InterfaceC09800Mt interfaceC09800Mt) {
        return new ViewModelLazy(interfaceC09800Mt, function0, function02, function03).getValue();
    }

    public static Object A0x(C0WF c0wf) {
        return ((InterfaceC89114Dn) c0wf.getValue()).BeV();
    }

    @NeverInline
    public static String A0y(User user) {
        String strA00 = user.A0a.A00();
        C24750yX.A0C(strA00);
        return strA00;
    }

    public static String A0z(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static Executor A10() {
        return (Executor) C272118f.A01(16436);
    }

    public static C43081up A11(LifecycleOwner lifecycleOwner) {
        return AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A02(C0RG.A00));
    }

    public static void A12(Context context, Function1 function1, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        function1.invoke(string);
    }

    public static void A13(Bundle bundle, FbUserSession fbUserSession, AbstractNavigableFragment abstractNavigableFragment, String str) {
        Intent intentA00 = NL1.A00(bundle, fbUserSession, abstractNavigableFragment, str);
        if (intentA00 != null) {
            abstractNavigableFragment.A1Y(intentA00);
        }
    }

    public static void A14(Interpolator interpolator, C479229a c479229a, C49U c49u, int i) {
        c49u.A02 = new C2S0(interpolator, i);
        C2S1.A00(c479229a, c49u);
    }

    public static void A15(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "major_surface");
        abstractC09640Lv.A01(anonymousClass0882, "minor_surface");
    }

    public static void A16(AbstractC09640Lv abstractC09640Lv, long j) {
        abstractC09640Lv.A06("id", Long.valueOf(j));
    }

    public static void A17(AbstractC09640Lv abstractC09640Lv, long j) {
        abstractC09640Lv.A06("absolute_position", Long.valueOf(j));
    }

    public static void A18(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A7f("thread_key", threadKey.A0z());
    }

    public static void A19(C53E c53e, C53G c53g, C53V c53v) {
        ((HTF) c53g).A05 = c53v;
        c53e.A2R(new C53F(c53g));
    }

    public static void A1A(C1GB c1gb, C41681s6 c41681s6, ComponentTree componentTree, AbstractC25831CFz abstractC25831CFz, C27357CtL c27357CtL) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        componentTree.A0L(abstractC25831CFz.A1Z(c1gb, c41681s6, c27357CtL));
    }

    public static void A1B(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0Z(c41681s6, c2h4, c29x));
    }

    public static void A1C(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0B(c41681s6, c2h4, c29x));
    }

    public static void A1D(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0a(c41681s6, c2h4, c29x));
    }

    public static void A1E(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0C(c41681s6, c2h4, c29x));
    }

    public static void A1F(C1GB c1gb, C41681s6 c41681s6, LithoView lithoView, AbstractC25831CFz abstractC25831CFz, C27357CtL c27357CtL) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(abstractC25831CFz.A1Z(c1gb, c41681s6, c27357CtL));
    }

    public static void A1G(C41681s6 c41681s6, C52052Sj c52052Sj, C4BA c4ba, C44501xT c44501xT) {
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = c4ba;
            c44501xT.A02(c52052Sj);
        }
    }

    public static void A1H(C2H4 c2h4, MigColorScheme migColorScheme, C2HE c2he) {
        c2he.A2p(migColorScheme);
        c2h4.A00(c2he.A2N());
    }

    public static void A1I(C2H4 c2h4, C93934aX c93934aX, InterfaceC36401HRb interfaceC36401HRb) {
        c93934aX.A2V(interfaceC36401HRb);
        c2h4.A00(c93934aX.A2N());
    }

    public static void A1J(C51932Rw c51932Rw) {
        c51932Rw.A01(0.0f);
        c51932Rw.A02(0.0f);
    }

    public static void A1K(AbstractC874845h abstractC874845h, C2Sd c2Sd, int i) {
        c2Sd.A01.A0L = abstractC874845h;
        c2Sd.A02.set(i);
    }

    public static void A1L(C2SW c2sw, C2SY c2sy, C2Sd c2Sd) {
        c2sw.A07 = c2sy;
        c2Sd.A2Y(c2sw.ACS());
    }

    public static void A1M(C2IM c2im, boolean z) {
        c2im.A2h(1.0f);
        c2im.A37(z);
        c2im.A2m(z ? 1 : 0);
    }

    public static void A1N(C1083656w c1083656w, ImmutableList.Builder builder) {
        InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
        C24750yX.A0C(interfaceC163557keA00);
        builder.add((Object) interfaceC163557keA00);
    }

    public static void A1O(MigColorScheme migColorScheme, C2HE c2he) {
        c2he.A2p(migColorScheme);
        c2he.A2d();
        c2he.A2U();
    }

    public static void A1P(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2Z();
        c2he.A2V();
    }

    public static void A1Q(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2c();
        c2he.A2U();
    }

    public static void A1R(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2c();
        c2he.A2V();
    }

    public static void A1S(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2X();
        c2he.A2U();
    }

    public static void A1T(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2Y();
        c2he.A2U();
    }

    public static void A1U(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2d();
        c2he.A2U();
    }

    @NeverInline
    public static void A1V(Object obj, Object obj2, Object obj3, AbstractCollection abstractCollection) {
        if (C24750yX.areEqual(obj, obj2)) {
            return;
        }
        abstractCollection.add(obj3);
    }

    public static void A1W(Object obj, Object obj2, AbstractCollection abstractCollection, Set set) {
        if (set.contains(obj)) {
            return;
        }
        abstractCollection.add(obj2);
    }

    public static void A1X(C0K4 c0k4) {
        ((Dialog) c0k4.getValue()).dismiss();
    }

    public static boolean A1Y() {
        C272118f.A01(68049);
        return C34831en.A00();
    }

    public static boolean A1Z(int i) {
        return i != 0;
    }

    @NeverInline
    public static boolean A1a(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean A1b(Object obj, Object obj2) {
        return C24750yX.areEqual(obj2, ((InterfaceC09210Jk) obj).getFunctionDelegate());
    }
}
