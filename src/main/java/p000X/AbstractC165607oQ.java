package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import org.webrtc.Logging;

/* renamed from: X.7oQ */
/* loaded from: classes5.dex */
public abstract class AbstractC165607oQ {
    public static float A00() {
        return EnumC45451zD.A05.A00();
    }

    @NeverInline
    public static float A01(float f, float f2) {
        return Math.abs(f - f2);
    }

    public static float A02(EnumC45451zD enumC45451zD) {
        return enumC45451zD.A00();
    }

    public static float A03(C29T c29t) {
        return AbstractC49822Hj.A03(c29t).textSizeSp;
    }

    public static int A04(TreeJNI treeJNI) {
        return treeJNI.getIntValue(-1221029593);
    }

    public static int A05(TreeJNI treeJNI) {
        return treeJNI.getIntValue(113126854);
    }

    public static long A06(Object obj) {
        return obj.hashCode();
    }

    public static Context A07(InterfaceC76673fl interfaceC76673fl) {
        return (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
    }

    @NeverInline
    public static Resources A08(View view) {
        Resources resources = view.getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    public static Resources A09(C41681s6 c41681s6) {
        return c41681s6.A0C.getResources();
    }

    public static SpannableStringBuilder A0A(CharSequence charSequence) {
        return new SpannableStringBuilder(charSequence);
    }

    @NeverInline
    public static TextView A0B(View view, int i) {
        return (TextView) view.requireViewById(i);
    }

    public static FbUserSession A0C(C0K4 c0k4) {
        return (FbUserSession) c0k4.getValue();
    }

    public static N3I A0D(String str) {
        return new N3I(str);
    }

    public static C53G A0E() {
        return C53T.A00(C53F.A0P);
    }

    @NeverInline
    public static HT4 A0F(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0O(cls, i);
    }

    @NeverInline
    public static HT4 A0G(List list, int i) {
        return (HT4) list.get(i);
    }

    public static TreeJNI A0H(HT4 ht4, Class cls, int i, int i2) {
        return ht4.A0M(i, cls, i2);
    }

    public static C0M4 A0I(C273418w c273418w) {
        C0M4 c0m4 = c273418w.A00;
        c0m4.get();
        return c0m4;
    }

    @NeverInline
    public static C273418w A0J() {
        return C273518x.A00(16398);
    }

    public static C273418w A0K() {
        return C273518x.A00(16421);
    }

    @NeverInline
    public static C273418w A0L() {
        return C273518x.A00(16494);
    }

    @NeverInline
    public static C273418w A0M() {
        return C273518x.A00(16710);
    }

    public static C273418w A0N() {
        return C273518x.A00(65574);
    }

    @NeverInline
    public static C273418w A0O() {
        return C273518x.A00(65727);
    }

    public static C273418w A0P() {
        return C273518x.A00(65750);
    }

    public static C273418w A0Q() {
        return C273518x.A00(100027);
    }

    public static C273418w A0R(Context context, AnonymousClass473 anonymousClass473) {
        return AbstractC29061Hl.A00(context, anonymousClass473, 68177);
    }

    public static C273418w A0S(AnonymousClass473 anonymousClass473) {
        return AbstractC29061Hl.A02(anonymousClass473, 65713);
    }

    public static C273418w A0T(AnonymousClass473 anonymousClass473) {
        return AbstractC29061Hl.A02(anonymousClass473, 68177);
    }

    @NeverInline
    public static C186288pk A0U(InterfaceC164647mX interfaceC164647mX, InterfaceC21907AcR interfaceC21907AcR) {
        return (C186288pk) interfaceC164647mX.B09(interfaceC21907AcR);
    }

    public static C26u A0V(C1GB c1gb, C41681s6 c41681s6) {
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(c1gb);
        return c26uA00;
    }

    @NeverInline
    public static C26u A0W(C1GB c1gb, C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        return c26uA01;
    }

    public static C26T A0X(C26u c26u, C1GB c1gb) {
        c26u.A2P(c1gb);
        return c26u.A00;
    }

    @NeverInline
    public static C26T A0Y(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0F(c41681s6, c2h4, c29x);
    }

    public static C26T A0Z(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0E(c41681s6, c2h4, c29x);
    }

    public static C26T A0a(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0B(c41681s6, c2h4, c29x);
    }

    public static C49332Fj A0b(Function1 function1) {
        return new C49332Fj(function1);
    }

    public static AnonymousClass271 A0c(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0W(c41681s6, c2h4, c29x);
    }

    public static C29X A0d(C29X c29x, InterfaceC75743dY interfaceC75743dY) {
        return new C29X(c29x, interfaceC75743dY);
    }

    public static C2GO A0e(C1GB c1gb, C41681s6 c41681s6) {
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        return c2goA00;
    }

    public static C480229l A0f(int i) {
        return new C480229l(i);
    }

    @NeverInline
    public static C49312Fh A0g(Drawable drawable, C41681s6 c41681s6, int i) {
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, i);
        c49312FhA05.A2S(drawable);
        return c49312FhA05;
    }

    public static C2IM A0h(C41681s6 c41681s6, CharSequence charSequence, int i) {
        C2IM c2imA05 = C2IK.A05(c41681s6, i);
        c2imA05.A34(charSequence);
        return c2imA05;
    }

    @NeverInline
    public static C2IK A0i(InterfaceC90634Ku interfaceC90634Ku, C2IM c2im) {
        c2im.A2y(interfaceC90634Ku);
        return c2im.A2N();
    }

    @NeverInline
    public static C189968xA A0j(C0K4 c0k4) {
        return (C189968xA) c0k4.getValue();
    }

    public static C176168Kf A0k(C0K4 c0k4) {
        return (C176168Kf) c0k4.getValue();
    }

    public static C8JB A0l(C0M4 c0m4) {
        return (C8JB) c0m4.get();
    }

    public static C56842ge A0m(FbUserSession fbUserSession, C41681s6 c41681s6) {
        C56842ge c56842geA05 = C56832gd.A05(c41681s6);
        c56842geA05.A2T(fbUserSession);
        return c56842geA05;
    }

    @NeverInline
    public static C2HE A0n(C41681s6 c41681s6, MigColorScheme migColorScheme, int i) {
        C2HE c2heA05 = C2H9.A05(c41681s6, i);
        c2heA05.A2p(migColorScheme);
        return c2heA05;
    }

    public static C2HE A0o(C41681s6 c41681s6, boolean z) {
        C2HE c2heA05 = C2H9.A05(c41681s6, z ? 1 : 0);
        c2heA05.A2v(z);
        return c2heA05;
    }

    @NeverInline
    public static C2HE A0p(C2H4 c2h4, int i) {
        return C2H9.A05(c2h4.A00, i);
    }

    public static C61672qw A0q(Integer num, float f, int i) {
        return new C61672qw(num, f, i);
    }

    public static C61682qx A0r(int i, long j) {
        return new C61682qx(C0RG.A06, i, j);
    }

    public static C61682qx A0s(Integer num, int i, long j) {
        return new C61682qx(num, i, j);
    }

    public static C61692qy A0t(Integer num, Object obj, int i) {
        return new C61692qy(num, obj, i);
    }

    public static C80023nd A0u(HTN htn) {
        return (C80023nd) htn.AqB().invoke();
    }

    public static InterfaceC22337Ajy A0v(AtomicReference atomicReference) {
        return (InterfaceC22337Ajy) atomicReference.get();
    }

    @NeverInline
    public static AbstractC187088rA A0w(Object obj) {
        return (AbstractC187088rA) ((C131016Ek) obj).A00;
    }

    @NeverInline
    public static ImmutableList A0x(HT4 ht4, Class cls, int i, int i2) {
        ImmutableList immutableListA0c = ht4.A0c(i, cls, i2);
        C24750yX.A0C(immutableListA0c);
        return immutableListA0c;
    }

    public static ImmutableMap A0y(Map map) {
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }

    @NeverInline
    public static IllegalStateException A0z() {
        return new IllegalStateException("Missing required params");
    }

    @NeverInline
    public static IllegalStateException A10() {
        return new IllegalStateException("afterCallbacks already set.  Overriding afterCallbacks is not supported and will lead to unpredictable behavior.");
    }

    @NeverInline
    public static Integer A11() {
        return 3;
    }

    @NeverInline
    public static Long A12(ThreadKey threadKey) {
        return Long.valueOf(threadKey.A04);
    }

    @NeverInline
    public static Object A13(Context context, int i) {
        C24750yX.A0C(context);
        return AbstractC272018e.A07(context, i);
    }

    @NeverInline
    public static Object A14(Object obj) {
        return ((C0K4) obj).getValue();
    }

    public static String A15(HT4 ht4) {
        return ht4.A0t(116076);
    }

    public static String A16(HT4 ht4) {
        return ht4.A0t(3575610);
    }

    public static String A17(HT4 ht4) {
        return ht4.A0t(1852205030);
    }

    public static String A18(C6BA c6ba, CharSequence charSequence) {
        String strAMf = c6ba.AMf(charSequence);
        C24750yX.A0C(strAMf);
        return strAMf;
    }

    public static String A19(C1DO c1do, Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).BGU(c1do, j);
    }

    @NeverInline
    public static String A1A(ImmutableMap immutableMap, Object obj) {
        return (String) immutableMap.get(obj);
    }

    public static LinkedHashSet A1B() {
        return new LinkedHashSet();
    }

    public static void A1C() {
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A1D(Context context, int i, int i2) {
        Toast.makeText(context, i, i2).show();
    }

    public static void A1E(Context context, View view, int i) {
        view.setContentDescription(context.getString(i));
    }

    public static void A1F(Context context, C44827L7j c44827L7j, N3I n3i) {
        c44827L7j.A0B(context, n3i.A00());
    }

    @NeverInline
    public static void A1G(Context context, CharSequence charSequence, int i) {
        Toast.makeText(context, charSequence, i).show();
    }

    @NeverInline
    public static void A1H(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        spannableStringBuilder.setSpan(obj, i, spannableStringBuilder.length(), i2);
    }

    @NeverInline
    public static void A1I(AbstractC09640Lv abstractC09640Lv, String str, int i) {
        abstractC09640Lv.A05(str, Integer.valueOf(i));
    }

    @NeverInline
    public static void A1J(HTF htf, float f) {
        htf.A05 = C53U.A00(f);
    }

    public static void A1K(C26u c26u, AnonymousClass273 anonymousClass273) {
        c26u.A2P(anonymousClass273.A00);
    }

    public static void A1L(C26u c26u, C2HE c2he) {
        c26u.A2P(c2he.A2N());
    }

    public static void A1M(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A28("android.widget.Button");
    }

    @NeverInline
    public static void A1N(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, Class cls, String str) {
        abstractC88894Cm.A1a(c41681s6.A0B(cls, str));
    }

    public static void A1O(C41681s6 c41681s6) {
        C24750yX.A0C(c41681s6.A0C);
    }

    public static void A1P(C41681s6 c41681s6, C2HE c2he, int i) {
        c2he.A2q(c41681s6.A0P(i));
    }

    public static void A1Q(C2H4 c2h4, C49312Fh c49312Fh) {
        c2h4.A00(c49312Fh.A2N());
    }

    public static void A1R(C49U c49u, int i) {
        c49u.A02 = new C2S0(i);
    }

    public static void A1S(C2HE c2he, C49D c49d, int i) {
        c2he.A2q(AbstractC480029j.A08(c49d, i));
    }

    public static void A1T(C78353kW c78353kW, String str, String str2) {
        c78353kW.A05(str, str2, new Object[0]);
    }

    public static void A1U(C9ZB c9zb, C4H5 c4h5, InterfaceC164647mX interfaceC164647mX) {
        c4h5.ARf(AbstractC26593CgI.A00(c9zb, interfaceC164647mX));
    }

    public static void A1V(String str, int i, String str2) {
        Logging.m493d(str2, AbstractC10760Rg.A0V(str, i));
    }

    public static void A1W(boolean z) {
        C1RM.A00(Boolean.valueOf(z));
    }

    public static void A1X(Object[] objArr, int i, int i2) {
        objArr[i2] = Integer.valueOf(i);
    }

    public static boolean A1Y(GenericAdminMessageInfo genericAdminMessageInfo, String str) {
        return str.equals(genericAdminMessageInfo.A09);
    }

    public static boolean A1Z(InterfaceC164647mX interfaceC164647mX) {
        return !C6E4.A01(interfaceC164647mX);
    }

    public static boolean A1a(List list) {
        C24750yX.A0C(list);
        return list.isEmpty();
    }

    @NeverInline
    public static boolean A1b(List list) {
        return !list.isEmpty();
    }
}
