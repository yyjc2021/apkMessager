package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AkD */
/* loaded from: classes6.dex */
public abstract class AbstractC22352AkD {
    @NeverInline
    public static double A00(EnumC45451zD enumC45451zD) {
        return enumC45451zD.A00();
    }

    public static int A01(AbstractC88894Cm abstractC88894Cm, float f) {
        return abstractC88894Cm.A02.A01(f);
    }

    @NeverInline
    public static int A02(Object obj) {
        return ((List) obj).size();
    }

    @NeverInline
    public static int A03(Object obj) {
        return ((AbstractC09700Me) obj).A00();
    }

    public static long A04(float f) {
        return Double.doubleToRawLongBits(f);
    }

    @NeverInline
    public static long A05(int i) {
        return Double.doubleToRawLongBits(i);
    }

    public static ColorDrawable A06(int i) {
        return new ColorDrawable(i);
    }

    public static View A07(Fragment fragment, int i) {
        return AbstractC07540Bh.A02(fragment.mView, i);
    }

    public static FrameLayout A08(Context context) {
        return new FrameLayout(context);
    }

    public static C0X0 A09(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        C24750yX.A0C(c0x0);
        return c0x0;
    }

    public static MutableLiveData A0A() {
        return new MutableLiveData();
    }

    public static MutableLiveData A0B(Object obj) {
        return new MutableLiveData(obj);
    }

    public static ViewModelLazy A0C(Function0 function0, Function0 function02, Function0 function03, InterfaceC09800Mt interfaceC09800Mt) {
        return new ViewModelLazy(interfaceC09800Mt, function0, function02, function03);
    }

    public static C23J A0D(Object obj) {
        return new C23J(obj);
    }

    public static C2GF A0E(C2GG c2gg) {
        c2gg.A0D();
        return c2gg.A00;
    }

    public static C53C A0F(C53E c53e) {
        c53e.A0D();
        return c53e.A00;
    }

    public static C53F A0G(C53G c53g) {
        return new C53F(c53g);
    }

    public static C58472je A0H(int i) {
        return new C58472je(i);
    }

    public static HT4 A0I(InterfaceC50532OXf interfaceC50532OXf) {
        return (HT4) interfaceC50532OXf.BAr();
    }

    public static C271918d A0J(Context context, int i) {
        return new C271918d(context, i);
    }

    public static C2JO A0K(Function0 function0) {
        return new C2JO(function0);
    }

    public static C41681s6 A0L(Context context) {
        return new C41681s6(context);
    }

    public static C41681s6 A0M(C1GB c1gb, C2H4 c2h4) {
        c2h4.A00(c1gb);
        return c2h4.A00;
    }

    public static C41681s6 A0N(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return c479229a.A06;
    }

    public static C41681s6 A0O(LithoView lithoView) {
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0C(c41681s6);
        return c41681s6;
    }

    public static C479929i A0P() {
        return new C479929i();
    }

    public static C57162hE A0Q() {
        return new C57162hE();
    }

    public static LithoView A0R(View view, int i) {
        return (LithoView) view.findViewById(i);
    }

    public static AnonymousClass271 A0S(C1GB c1gb, AnonymousClass273 anonymousClass273) {
        anonymousClass273.A2P(c1gb);
        return anonymousClass273.A00;
    }

    public static C2JG A0T(C479229a c479229a, Function0 function0) {
        C2JG c2jgA00 = C2JB.A00(c479229a, function0);
        C29Y c29y = C29X.A02;
        return c2jgA00;
    }

    public static C52122Sr A0U(Object[] objArr, int i) {
        return new C52122Sr(objArr, i);
    }

    public static C2YA A0V(C1GB c1gb, C03R[] c03rArr, C03R[] c03rArr2) {
        return new C2YA(c1gb, c03rArr, c03rArr2);
    }

    public static C45131yY A0W() {
        return new C45131yY();
    }

    public static C2Q5 A0X() {
        return new C2Q5();
    }

    public static AnonymousClass655 A0Y(C41681s6 c41681s6) {
        return new AnonymousClass655(c41681s6);
    }

    public static C33291be A0Z() {
        return new C33291be();
    }

    public static ThreadKey A0a(Bundle bundle, String str) {
        return (ThreadKey) bundle.getParcelable(str);
    }

    public static ThreadKey A0b(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        return threadKey;
    }

    public static C1083656w A0c() {
        return new C1083656w();
    }

    @NeverInline
    public static MigColorScheme A0d(C0K4 c0k4) {
        return (MigColorScheme) c0k4.getValue();
    }

    public static ECS A0e(Object obj) {
        return (ECS) ((MailboxNullable) obj).value;
    }

    public static C2H6 A0f(long j) {
        return new C2H6(j);
    }

    public static C1CP A0g() {
        return new C1CP();
    }

    public static AbstractC30254EFd A0h(Context context, View.OnClickListener onClickListener, MigColorScheme migColorScheme, EFW efw) {
        return efw.A01(context, onClickListener, migColorScheme, C0RG.A00);
    }

    public static C1OS A0i(int i) {
        return new C1OS(i);
    }

    public static CharSequence A0j(C2JG c2jg) {
        return (CharSequence) c2jg.A00();
    }

    public static Integer A0k(int i) {
        return new Integer(i);
    }

    public static Long A0l(long j) {
        return new Long(j);
    }

    public static Object A0m(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        return c1075453g.A00;
    }

    @NeverInline
    public static Object A0n(Object obj) {
        return ((C2JG) obj).A00();
    }

    public static Object A0o(Object obj, int i) {
        return ((List) obj).get(i);
    }

    public static String A0p(AbstractC88894Cm abstractC88894Cm, int i) {
        return abstractC88894Cm.A02.A0C(i);
    }

    public static String A0q(C2JG c2jg) {
        return (String) c2jg.A00();
    }

    @NeverInline
    public static ArrayList A0r(Object obj) {
        return AbstractC12100Xa.A0g((Collection) obj);
    }

    public static LinkedHashMap A0s(int i) {
        return new LinkedHashMap(i);
    }

    public static C20440pp A0t() {
        return new C20440pp();
    }

    public static C0AK A0u(Throwable th) {
        return new C0AK(th);
    }

    public static C22433AlX A0v(Object obj, int i) {
        return new C22433AlX(obj, i);
    }

    public static C22615AoZ A0w(Object obj, int i) {
        return new C22615AoZ(obj, i);
    }

    public static C03G A0x() {
        return new C03G();
    }

    public static C03L A0y(String str) {
        return new C03L(str);
    }

    public static C07290Ad A0z(C0WF c0wf) {
        return new C07290Ad(null, c0wf);
    }

    public static C0VW A10(Object obj) {
        return new C0VW(obj);
    }

    public static void A11() {
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    public static void A12() {
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    public static void A13() {
        C24750yX.A0O("threadKey");
        throw C0RU.createAndThrow();
    }

    public static void A14() {
        C24750yX.A0O("viewModel");
        throw C0RU.createAndThrow();
    }

    public static void A15() {
        C24750yX.A0O("colorScheme");
        throw C0RU.createAndThrow();
    }

    public static void A16() {
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static void A17(Fragment fragment, InterfaceC875145m interfaceC875145m, String str) {
        interfaceC875145m.DA6(fragment, C0RG.A01, str);
    }

    public static void A18(Fragment fragment, InterfaceC875145m interfaceC875145m, String str) {
        interfaceC875145m.DA6(fragment, C0RG.A0Y, str);
    }

    public static void A19(Fragment fragment, InterfaceC875145m interfaceC875145m, String str) {
        interfaceC875145m.DA6(fragment, C0RG.A0j, str);
    }

    public static void A1A(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "type");
    }

    public static void A1B(C0Ma c0Ma, String str) {
        c0Ma.A0C("event", str);
    }

    public static void A1C(C62112rg c62112rg, Long l) {
        c62112rg.A6X("persona_id", l);
    }

    public static void A1D(C62112rg c62112rg, String str) {
        c62112rg.A7f("event", str);
    }

    public static void A1E(C62112rg c62112rg, Map map) {
        c62112rg.A6Z("extra_data", map);
    }

    public static void A1F(HTF htf) {
        htf.A01(InterfaceC84623wX.A01);
    }

    public static void A1G(C26u c26u, C26u c26u2) {
        c26u2.A2P(c26u.A00);
    }

    public static void A1H(C26u c26u, AnonymousClass273 anonymousClass273) {
        anonymousClass273.A2P(c26u.A00);
    }

    public static void A1I(C41681s6 c41681s6) {
        new C44101wk(c41681s6);
    }

    public static void A1J(C52052Sj c52052Sj, Object obj) {
        c52052Sj.A00(obj, new Object[0]);
    }

    public static void A1K(AnonymousClass273 anonymousClass273, AnonymousClass273 anonymousClass2732) {
        anonymousClass2732.A2P(anonymousClass273.A00);
    }

    public static void A1L(C51932Rw c51932Rw) {
        c51932Rw.A03(C2IU.A00);
    }

    public static void A1M(EnumC26000CMu enumC26000CMu, EncryptedBackupsBaseFragment encryptedBackupsBaseFragment) {
        encryptedBackupsBaseFragment.A1t(Bundle.EMPTY, enumC26000CMu);
    }

    public static void A1N(C2HE c2he) {
        c2he.A2n(C29V.A07);
    }

    public static void A1O(C2HE c2he) {
        c2he.A2o(C29T.A05);
    }

    public static void A1P(Object obj) {
        ((Number) obj).intValue();
    }

    public static void A1Q(Object obj) {
        ((C09Z) obj).A0z();
    }

    public static void A1R(Object obj) {
        ((Function0) obj).invoke();
    }

    public static void A1S(Object obj) {
        ((C09Z) obj).A10();
    }

    public static void A1T(Object obj) {
        ((C2JG) obj).A01();
    }

    public static void A1U(Object obj, Object obj2) {
        ((C2JG) obj).A03(obj2);
    }

    public static void A1V(Object obj, Object obj2) {
        ((Function1) obj).invoke(obj2);
    }

    public static void A1W(Object obj, Object obj2, Object obj3) {
        C0VW.A00(obj2, obj3, (C0VW) obj);
    }

    public static void A1X(AbstractCollection abstractCollection) {
        abstractCollection.add(C0Es.A00);
    }

    public static boolean A1Y(EnumC26000CMu enumC26000CMu, Object obj) {
        return C24750yX.areEqual(obj, enumC26000CMu.key);
    }

    public static boolean A1Z(String str) {
        return str.equals("All");
    }

    @NeverInline
    public static Object[] A1a() {
        return new Object[]{C0Es.A00};
    }

    public static Object[] A1b(Object obj) {
        C24750yX.A0G(obj, 0);
        return new Object[0];
    }
}
