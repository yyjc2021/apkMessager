package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AkF */
/* loaded from: classes6.dex */
public abstract class AbstractC22354AkF {
    public static double A00() {
        return EnumC45451zD.A03.A00();
    }

    public static int A01(TreeJNI treeJNI) {
        return treeJNI.getIntValue(94851343);
    }

    public static Context A02(Fragment fragment, int i) {
        AbstractC272018e.A05(i);
        return fragment.requireContext();
    }

    @NeverInline
    public static Context A03(Object obj) {
        Context context = ((C41681s6) obj).A0C;
        C24750yX.A0C(context);
        return context;
    }

    public static InterfaceC12540aG A04(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return AbstractC187008qz.A00();
    }

    @NeverInline
    public static C2KN A05(int i) {
        return i != 0 ? C2KN.A05 : C2KN.A0N;
    }

    public static C53E A06(Uri uri, C41681s6 c41681s6) {
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(uri);
        return c53eA06;
    }

    @NeverInline
    public static C84793wt A07(C84783ws c84783ws) {
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }

    public static C95214d3 A08(Context context) {
        C95214d3 c95214d3A00 = C1O9.A00(context);
        C24750yX.A0C(c95214d3A00);
        return c95214d3A00;
    }

    public static C273418w A09() {
        return C273518x.A00(3);
    }

    @NeverInline
    public static C273418w A0A() {
        return C273518x.A00(16436);
    }

    public static C273418w A0B() {
        return C273518x.A00(65687);
    }

    public static C273418w A0C() {
        return C273518x.A00(66011);
    }

    public static C273418w A0D() {
        return C273518x.A00(66287);
    }

    public static C273418w A0E() {
        return C273518x.A00(67219);
    }

    @NeverInline
    public static C273418w A0F() {
        return C273518x.A00(67682);
    }

    public static C273418w A0G() {
        return C273518x.A00(67762);
    }

    @NeverInline
    public static C273418w A0H() {
        return C273518x.A00(67779);
    }

    public static C273418w A0I() {
        return C273518x.A00(68126);
    }

    public static C273418w A0J() {
        return C273518x.A00(68574);
    }

    public static C273418w A0K() {
        return C273518x.A00(82187);
    }

    public static C273418w A0L() {
        return C273518x.A00(82196);
    }

    public static C273418w A0M() {
        return C273518x.A00(114698);
    }

    public static C273418w A0N() {
        return C273318u.A00(66265);
    }

    public static C273418w A0O() {
        return C273318u.A00(68401);
    }

    public static C273418w A0P() {
        return C273318u.A00(68418);
    }

    public static C273418w A0Q() {
        return C273318u.A00(69308);
    }

    public static C273418w A0R() {
        return C273318u.A00(82350);
    }

    public static C273418w A0S() {
        return C273318u.A00(83048);
    }

    public static C273418w A0T() {
        return C273318u.A00(101283);
    }

    @NeverInline
    public static C273418w A0U(Context context) {
        return C273318u.A01(context, 66203);
    }

    public static C273418w A0V(C0LR c0lr) {
        return C273318u.A02(c0lr, 66203);
    }

    public static C273418w A0W(C0LR c0lr) {
        return C273318u.A02(c0lr, 66204);
    }

    public static C26u A0X(C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        return c26uA01;
    }

    public static C26T A0Y(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4) {
        c2h4.A00(c1gb);
        return C2H5.A01(c41681s6, c2h4);
    }

    public static C26T A0Z(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x, EnumC49622Gn enumC49622Gn) {
        c2h4.A00(c1gb);
        return C2H5.A0O(c41681s6, c2h4, c29x, enumC49622Gn);
    }

    public static AnonymousClass209 A0a(LithoView lithoView) {
        return new AnonymousClass209(lithoView.A0A);
    }

    public static AnonymousClass271 A0b(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0Z(c41681s6, c2h4, c29x);
    }

    public static AnonymousClass271 A0c(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x, C28u c28u) {
        c2h4.A00(c1gb);
        return C2H5.A0j(c41681s6, c2h4, c29x, c28u);
    }

    @NeverInline
    public static C2Q6 A0d(C1GB c1gb, C2Q5 c2q5) {
        c2q5.A00 = c1gb;
        return new C2Q6(c2q5);
    }

    public static C49302Fg A0e(C29X c29x, C49312Fh c49312Fh) {
        AbstractC49322Fi.A00(c49312Fh, c29x);
        return c49312Fh.A2N();
    }

    public static C79063lu A0f(FbUserSession fbUserSession, C41681s6 c41681s6) {
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        c79063luA05.A2R(fbUserSession);
        return c79063luA05;
    }

    public static C53402Zq A0g(FbUserSession fbUserSession, C41681s6 c41681s6) {
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
        c53402ZqA05.A2P(fbUserSession);
        return c53402ZqA05;
    }

    public static MigColorScheme A0h(Context context, int i) {
        return (MigColorScheme) AbstractC272018e.A07(context, i);
    }

    public static MigColorScheme A0i(C0M4 c0m4) {
        return (MigColorScheme) c0m4.get();
    }

    public static MigColorScheme A0j(C271918d c271918d) {
        return (MigColorScheme) c271918d.get();
    }

    @NeverInline
    public static MigColorScheme A0k(AbstractC25831CFz abstractC25831CFz) {
        MigColorScheme migColorSchemeA1a = abstractC25831CFz.A1a();
        C24750yX.A0C(migColorSchemeA1a);
        return migColorSchemeA1a;
    }

    public static C93934aX A0l(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2T(migColorScheme);
        return c93934aXA05;
    }

    public static C114015Wm A0m(S2B s2b, C141436jZ c141436jZ) {
        c141436jZ.A04 = s2b;
        return new C114015Wm(c141436jZ);
    }

    public static ECS A0n(MailboxNullable mailboxNullable) {
        C24750yX.A0G(mailboxNullable, 0);
        return (ECS) mailboxNullable.value;
    }

    public static C61682qx A0o(int i, long j) {
        return new C61682qx(C0RG.A09, i, j);
    }

    @NeverInline
    public static C146836tE A0p(C137236bs c137236bs) {
        C146826tD c146826tD = InterfaceC146816tC.A00;
        C146826tD c146826tD2 = C146826tD.A01;
        C146836tE c146836tE = new C146836tE();
        c146836tE.A01 = c137236bs;
        return c146836tE;
    }

    public static ImmutableList A0q(HT4 ht4, Class cls, int i) {
        ImmutableList immutableListA0b = ht4.A0b(i, cls);
        C24750yX.A0C(immutableListA0b);
        return immutableListA0b;
    }

    @NeverInline
    public static Integer A0r() {
        return -1;
    }

    public static Integer A0s() {
        return 2;
    }

    public static Integer A0t(int i) {
        return i != 0 ? C0RG.A01 : C0RG.A00;
    }

    public static Object A0u() {
        return C272118f.A01(16710);
    }

    public static Object A0v(C89744Gn c89744Gn) {
        return c89744Gn.A03[0];
    }

    @NeverInline
    public static Object A0w(Object obj) {
        AbstractC42311tU.A00();
        return ((C1075453g) obj).A00;
    }

    @NeverInline
    public static String A0x(Fragment fragment, int i) {
        String string = fragment.getString(i);
        C24750yX.A0C(string);
        return string;
    }

    public static String A0y(C78543ks c78543ks, Integer num, long j) {
        String strA0U = c78543ks.A0U(num, j);
        C24750yX.A0C(strA0U);
        return strA0U;
    }

    public static Date A0z(Calendar calendar) {
        Date time = calendar.getTime();
        C24750yX.A0C(time);
        return time;
    }

    public static void A10(Context context, Intent intent, C06I c06i) {
        c06i.A06().A0B(context, intent);
    }

    public static void A11(Context context, HT8 ht8, int i) {
        ht8.A0J(context.getString(i));
    }

    public static void A12(Context context, HT8 ht8, int i) {
        ht8.A0P(context.getString(i));
    }

    public static void A13(Resources resources, HT8 ht8, int i) {
        ht8.A0J(resources.getString(i));
    }

    @NeverInline
    public static void A14(Bundle bundle, Fragment fragment, String str) {
        fragment.getParentFragmentManager().A1P(str, bundle);
    }

    @NeverInline
    public static void A15(View.OnClickListener onClickListener, C4b5 c4b5) {
        onClickListener.onClick(c4b5.A00());
    }

    public static void A16(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
        viewPropertyAnimator.withEndAction(runnable).start();
    }

    public static void A17(Fragment fragment) {
        AbstractC1072652a.A00(fragment.getActivity());
    }

    public static void A18(CO7 co7, Long l, Map map, int i, int i2) {
        C22369AkV.A05(co7, l, map, i, i2, C22369AkV.A00());
    }

    public static void A19(C62112rg c62112rg) {
        c62112rg.A7f("picker_type", "chat_colors_picker");
    }

    public static void A1A(C0DK c0dk, C49D c49d, int i) {
        c0dk.A03(AbstractC480029j.A08(c49d, i));
    }

    public static void A1B(C0n4 c0n4, GraphQlCallInput graphQlCallInput, String str) {
        graphQlCallInput.A03().A0I(c0n4, str);
    }

    public static void A1C(C2GG c2gg, MigColorScheme migColorScheme) {
        c2gg.A2P(migColorScheme.B7P());
    }

    public static void A1D(C2GG c2gg, MigColorScheme migColorScheme) {
        c2gg.A2P(migColorScheme.BCP());
    }

    public static void A1E(C53E c53e, String str) {
        c53e.A2P(C0C4.A04(str));
    }

    public static void A1F(C53E c53e, String str) {
        c53e.A2T(CallerContext.A0B(str));
    }

    public static void A1G(C53E c53e, String str) {
        c53e.A2S(C5LL.A02(str, null));
    }

    public static void A1H(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, Class cls, String str, int i) {
        abstractC88894Cm.A1a(c41681s6.A0E(cls, str, i));
    }

    public static void A1I(C1GB c1gb, C41681s6 c41681s6, LithoView lithoView, AbstractC25831CFz abstractC25831CFz, C27357CtL c27357CtL) {
        lithoView.A10(abstractC25831CFz.A1Z(c1gb, c41681s6, c27357CtL));
    }

    public static void A1J(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h42.A00(C2H5.A0F(c41681s6, c2h4, c29x));
    }

    public static void A1K(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h42.A00(C2H5.A0E(c41681s6, c2h4, c29x));
    }

    public static void A1L(AnonymousClass209 anonymousClass209, LithoView lithoView) {
        lithoView.A12(anonymousClass209.A00());
    }

    @NeverInline
    public static void A1M(C45441zC c45441zC, float f) {
        c45441zC.A00(Float.valueOf(f));
    }

    public static void A1N(C2H4 c2h4, C53402Zq c53402Zq) {
        c2h4.A00(c53402Zq.A2N());
    }

    @NeverInline
    public static void A1O(AnonymousClass273 anonymousClass273, C49312Fh c49312Fh) {
        anonymousClass273.A2P(c49312Fh.A2N());
    }

    public static void A1P(C45131yY c45131yY, C51502Pv c51502Pv) {
        c45131yY.A01(c51502Pv.A01());
    }

    public static void A1Q(C58H c58h, C1083656w c1083656w) {
        c58h.A2P(c1083656w.A00());
    }

    @NeverInline
    public static void A1R(C81093pf c81093pf, String str, int i) {
        C81093pf.A00(c81093pf).markerPoint(i, str);
    }

    public static void A1S(EnumC26000CMu enumC26000CMu, EncryptedBackupsBaseFragment encryptedBackupsBaseFragment) {
        encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, Bundle.EMPTY);
    }

    public static void A1T(C79063lu c79063lu, C41731sB c41731sB, int i) {
        c79063lu.A2L(c41731sB.A0C(i));
    }

    public static void A1U(C1083656w c1083656w, C49D c49d, int i) {
        c1083656w.A08(AbstractC480029j.A08(c49d, i));
    }

    public static void A1V(C1083656w c1083656w, ImmutableList.Builder builder) {
        builder.add((Object) c1083656w.A00());
    }

    public static void A1W(C93934aX c93934aX, C49D c49d, int i) {
        c93934aX.A2X(AbstractC480029j.A08(c49d, i));
    }

    @NeverInline
    public static void A1X(C48c c48c, C28051Cd c28051Cd, boolean z) {
        c48c.putBoolean(c28051Cd, z).commitImmediately();
    }

    public static void A1Y(Object obj, Function2 function2, boolean z) {
        function2.invoke(obj, Boolean.valueOf(z));
    }

    @NeverInline
    public static boolean A1Z(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean A1a(CharSequence charSequence, CharSequence charSequence2) {
        return AbstractC18130li.A0V(charSequence, charSequence2, false);
    }

    public static Integer[] A1b() {
        return C0RG.A00(3);
    }
}
