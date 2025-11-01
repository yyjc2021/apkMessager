package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AkE */
/* loaded from: classes6.dex */
public abstract class AbstractC22353AkE {
    public static int A00() {
        return EnumC45451zD.A05.A00();
    }

    public static int A01() {
        return EnumC45451zD.A03.A00();
    }

    public static int A02() {
        return EnumC45451zD.A04.A00();
    }

    public static int A03(Context context, EnumC41571rt enumC41571rt) {
        return C41601rw.A02.A03(context, enumC41571rt);
    }

    public static int A04(String str, int i) {
        return str.hashCode() + i;
    }

    public static int A05(List list, int i) {
        return list.size() - i;
    }

    @NeverInline
    public static long A06(ECS ecs) {
        return ecs.mResultSet.getLong(0, 0);
    }

    public static long A07(ECS ecs, int i, int i2) {
        return ecs.mResultSet.getLong(i, i2);
    }

    public static Context A08(Context context) {
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        return applicationContext;
    }

    @NeverInline
    public static Context A09(C2H4 c2h4) {
        Context context = c2h4.A00.A0C;
        C24750yX.A0C(context);
        return context;
    }

    @NeverInline
    public static Context A0A(Object obj) {
        return AbstractC480329m.A00((C479229a) obj);
    }

    @NeverInline
    public static Context A0B(Object obj) {
        return AbstractC480329m.A00((C2H4) obj);
    }

    @NeverInline
    public static Context A0C(Object obj) {
        return ((Fragment) obj).requireContext();
    }

    public static Bitmap A0D(C2D2 c2d2) {
        return (Bitmap) c2d2.A09();
    }

    @NeverInline
    public static Bundle A0E(Object obj) {
        return ((Fragment) obj).requireArguments();
    }

    public static View A0F(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, boolean z) {
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    public static View A0G(View view, int i) {
        View viewFindViewById = view.findViewById(i);
        C24750yX.A0C(viewFindViewById);
        return viewFindViewById;
    }

    public static C0A7 A0H(Fragment fragment) {
        return new C0A7(fragment.mFragmentManager);
    }

    public static LiveData A0I(C0K4 c0k4) {
        return (LiveData) c0k4.getValue();
    }

    @NeverInline
    public static ViewModel A0J(C0K4 c0k4) {
        return (ViewModel) c0k4.getValue();
    }

    public static C2GG A0K(C2H4 c2h4) {
        return C2GF.A05(c2h4.A00);
    }

    public static C53E A0L(C2H4 c2h4) {
        return C53C.A06(c2h4.A00);
    }

    public static C1OB A0M(FbUserSession fbUserSession) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        return c1obA02;
    }

    public static HT4 A0N(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0T(cls, i);
    }

    @NeverInline
    public static HT4 A0O(HT4 ht4, Class cls, int i, int i2, int i3) {
        return (HT4) ht4.A0W(cls, i, i2, i3);
    }

    @NeverInline
    public static C22455Alv A0P(C0WC c0wc) {
        return (C22455Alv) c0wc.getValue();
    }

    public static C26u A0Q(C41681s6 c41681s6, int i) {
        C26u c26uA01 = C26D.A01(c41681s6, null, i);
        c26uA01.A2U();
        return c26uA01;
    }

    @NeverInline
    public static C41681s6 A0R(Object obj) {
        return ((InterfaceC881248q) obj).AgU();
    }

    public static AnonymousClass273 A0S(C41681s6 c41681s6) {
        return AbstractC474926y.A01(c41681s6, null);
    }

    @NeverInline
    public static C62O A0T() {
        return new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
    }

    public static C2Q1 A0U(C44101wk c44101wk, List list) {
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(list);
        return c2q1A00;
    }

    public static C49312Fh A0V(C2H4 c2h4, int i) {
        return C49302Fg.A05(c2h4.A00, i);
    }

    public static InterfaceC163557ke A0W(C1083656w c1083656w) {
        InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
        C24750yX.A0C(interfaceC163557keA00);
        return interfaceC163557keA00;
    }

    public static C58H A0X(C2H4 c2h4) {
        return C58G.A05(c2h4.A00);
    }

    public static C22456Alw A0Y(C0WC c0wc) {
        return (C22456Alw) c0wc.getValue();
    }

    @NeverInline
    public static AiBotCreationViewModel A0Z(C0K4 c0k4) {
        return (AiBotCreationViewModel) c0k4.getValue();
    }

    public static DMR A0a(EncryptedBackupsBaseFragment encryptedBackupsBaseFragment) {
        DMR dmrA1o = encryptedBackupsBaseFragment.A1o();
        encryptedBackupsBaseFragment.A1b();
        return dmrA1o;
    }

    public static DMU A0b(C0M4 c0m4) {
        return (DMU) c0m4.get();
    }

    public static C23155Ay7 A0c(C0K4 c0k4) {
        return (C23155Ay7) c0k4.getValue();
    }

    @NeverInline
    public static C23144Axv A0d(C0K4 c0k4) {
        return (C23144Axv) c0k4.getValue();
    }

    public static C2HE A0e(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, int i) {
        c2h4.A00(c1gb);
        return C2H9.A05(c41681s6, i);
    }

    public static C2HE A0f(C41681s6 c41681s6, CharSequence charSequence, int i) {
        C2HE c2heA05 = C2H9.A05(c41681s6, i);
        c2heA05.A2q(charSequence);
        return c2heA05;
    }

    public static C2H9 A0g(MigColorScheme migColorScheme, C2HE c2he) {
        c2he.A2p(migColorScheme);
        return c2he.A2N();
    }

    public static C93934aX A0h(C2H4 c2h4) {
        return C93914aV.A05(c2h4.A00);
    }

    public static C4A5 A0i(C34781ei c34781ei) {
        C34781ei.A02(c34781ei);
        return C1CO.A03();
    }

    @NeverInline
    public static C4A5 A0j(C0K4 c0k4) {
        c0k4.getValue();
        return C1CO.A03();
    }

    public static C23105AxC A0k(C0K4 c0k4) {
        return (C23105AxC) c0k4.getValue();
    }

    public static C61682qx A0l(int i, long j) {
        return new C61682qx(C0RG.A1O, i, j);
    }

    public static C61682qx A0m(int i, long j) {
        return new C61682qx(C0RG.A0A, i, j);
    }

    public static C61682qx A0n(int i, long j) {
        return new C61682qx(C0RG.A0G, i, j);
    }

    public static C2TK A0o(InterfaceC90334Jk interfaceC90334Jk, int i, boolean z) {
        return new C2TK(C49382Fo.A00, interfaceC90334Jk, i, z);
    }

    public static ImmutableList A0p(HT4 ht4, Class cls, int i) {
        ImmutableList immutableListA0a = ht4.A0a(i, cls);
        C24750yX.A0C(immutableListA0a);
        return immutableListA0a;
    }

    public static Boolean A0q(boolean z) {
        return Boolean.valueOf(!z);
    }

    @NeverInline
    public static Object A0r(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, int i) {
        return AbstractC29061Hl.A06(baseMigBottomSheetDialogFragment.fbUserSession, i);
    }

    public static Object A0s(L02 l02, C118825ig c118825ig) {
        return HYL.A07(l02, c118825ig);
    }

    @NeverInline
    public static Object A0t(Object obj) {
        return ((Function0) obj).invoke();
    }

    @NeverInline
    public static Object A0u(Object obj, int i) {
        return AbstractC29061Hl.A06((AnonymousClass473) obj, i);
    }

    @NeverInline
    public static String A0v(Context context, int i) {
        String string = context.getString(i);
        C24750yX.A0F(string);
        return string;
    }

    public static String A0w(C41681s6 c41681s6, int i) {
        String strA0P = c41681s6.A0P(i);
        C24750yX.A0F(strA0P);
        return strA0P;
    }

    @NeverInline
    public static String A0x(ThreadKey threadKey) {
        return String.valueOf(threadKey.A04);
    }

    public static String A0y(ThreadSummary threadSummary) {
        return String.valueOf(threadSummary.A06);
    }

    public static String A0z(User user) {
        return user.A0a.A00();
    }

    @NeverInline
    public static Iterator A10(Object obj) {
        return ((List) obj).iterator();
    }

    public static List A11(C0X0 c0x0) {
        return c0x0.A0U.A0B();
    }

    public static C03R A12(Iterator it) {
        return (C03R) it.next();
    }

    public static InterfaceC09350Kg A13(Object obj, Object obj2, AbstractC09620Lt abstractC09620Lt) {
        return abstractC09620Lt.create(obj2, (InterfaceC09350Kg) obj);
    }

    @NeverInline
    public static AbstractC63382tr A14() {
        return AbstractC43031uk.A02(C0RG.A00);
    }

    public static C4D0 A15(ViewModel viewModel, Object obj, int i) {
        C24750yX.A0G(obj, i);
        return ViewModelKt.getViewModelScope(viewModel);
    }

    @NeverInline
    public static C42701u9 A16(InterfaceC09530Lf interfaceC09530Lf, Function2 function2, C4D0 c4d0) {
        return AbstractC42681u7.A02(null, interfaceC09530Lf, function2, c4d0, 2);
    }

    public static void A17(Context context) {
        C24750yX.A0C(context.getApplicationContext());
    }

    public static void A18(Intent intent, Fragment fragment, C10E c10e) {
        c10e.A0B(fragment.requireContext(), intent);
    }

    public static void A19(BaseBundle baseBundle, Number number, String str) {
        baseBundle.putLong(str, number.longValue());
    }

    public static void A1A(Fragment fragment) {
        fragment.requireActivity().onBackPressed();
    }

    public static void A1B(Fragment fragment) {
        fragment.requireActivity().finish();
    }

    @NeverInline
    public static void A1C(C22G c22g, C23J c23j, boolean z) {
        c22g.A01(c23j, Boolean.valueOf(z));
    }

    public static void A1D(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, C49312Fh c49312Fh, int i) {
        c49312Fh.A2S(c45761zk.A0A(enumC34131dQ, i));
    }

    public static void A1E(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, C141436jZ c141436jZ) {
        c141436jZ.A00 = c45761zk.A04(enumC34131dQ);
    }

    public static void A1F(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, C94034ah c94034ah) {
        c94034ah.A2Q(c45761zk.A04(enumC34131dQ));
    }

    public static void A1G(AbstractC88894Cm abstractC88894Cm, MigColorScheme migColorScheme) {
        abstractC88894Cm.A15(migColorScheme.BHB());
    }

    public static void A1H(AbstractC88894Cm abstractC88894Cm, C49D c49d, int i) {
        abstractC88894Cm.A2L(AbstractC480029j.A08(c49d, i));
    }

    public static void A1I(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42) {
        c2h42.A00(C2H5.A03(c41681s6, c2h4));
    }

    public static void A1J(C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h42.A00(C2H5.A0Y(c41681s6, c2h4, c29x));
    }

    @NeverInline
    public static void A1K(C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(C2H5.A0Q(c41681s6, c29x));
    }

    public static void A1L(C2H4 c2h4, C79063lu c79063lu) {
        c2h4.A00(c79063lu.A2O());
    }

    public static void A1M(C187058r7 c187058r7, int i) {
        c187058r7.A00 = Integer.valueOf(i);
    }

    @NeverInline
    public static void A1N(C2JG c2jg, int i) {
        c2jg.A03(Integer.valueOf(i));
    }

    public static void A1O(C33291be c33291be, int i) {
        c33291be.A01 = Integer.valueOf(i);
    }

    public static void A1P(C79063lu c79063lu, C49D c49d, int i) {
        c79063lu.A2L(AbstractC480029j.A08(c49d, i));
    }

    public static void A1Q(MigColorScheme migColorScheme, C93934aX c93934aX) {
        c93934aX.A2R(migColorScheme.B7P());
    }

    public static void A1R(C49412Fr c49412Fr, String str) {
        c49412Fr.A00 = C0CQ.A02(str, StringTreeSet.OFFSET_BASE_ENCODING);
    }

    @NeverInline
    public static void A1S(L02 l02, C118825ig c118825ig, C36443HSz c36443HSz, InterfaceC44543KyP interfaceC44543KyP) {
        AbstractC36766Hcw.A01(l02, c118825ig, c36443HSz.A01(), interfaceC44543KyP);
    }

    public static void A1T(Object obj) {
        obj.getClass().getClassLoader();
    }

    public static void A1U(Object obj) {
        C24750yX.A0G(obj, 0);
        C29Y c29y = C29X.A02;
    }

    @NeverInline
    public static void A1V(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
    }

    public static void A1W(float[] fArr, float f, int i, int i2, int i3) {
        fArr[i] = f;
        fArr[i2] = f;
        fArr[i3] = f;
    }

    public static boolean A1X(TreeJNI treeJNI) {
        return treeJNI.getBooleanValue(-1867169789);
    }

    public static boolean A1Y(TreeJNI treeJNI) {
        return treeJNI.getBooleanValue(-1575811850);
    }

    @NeverInline
    public static boolean A1Z(CharSequence charSequence) {
        return !AbstractC18130li.A0Q(charSequence);
    }

    public static boolean A1a(Object obj) {
        return ((List) obj).isEmpty();
    }

    public static boolean A1b(String str) {
        return str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened");
    }
}
