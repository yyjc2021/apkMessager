package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.webrtc.Logging;

/* renamed from: X.7oS */
/* loaded from: classes5.dex */
public abstract class AbstractC165627oS {
    public static int A00(int i) {
        return i != 0 ? 1 : 2;
    }

    @NeverInline
    public static int A01(int i) {
        return i != 0 ? 0 : 8;
    }

    public static int A02(Context context) {
        return context.getResources().getDimensionPixelSize(2132344837);
    }

    public static int A03(Context context) {
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
    }

    @NeverInline
    public static int A04(Context context) {
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
    }

    @NeverInline
    public static int A05(Context context) {
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
    }

    public static int A06(SpannableStringBuilder spannableStringBuilder, Object obj, int i) {
        spannableStringBuilder.setSpan(obj, i, spannableStringBuilder.length(), 33);
        return 33;
    }

    public static int A07(InterfaceC881248q interfaceC881248q, C2IM c2im, long j) {
        c2im.A32(null);
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j);
    }

    @NeverInline
    public static int A08(C2JG c2jg) {
        return ((Number) c2jg.A00()).intValue();
    }

    public static int A09(Object obj, int i) {
        int iA05 = C0DX.A05(i);
        C24750yX.A0G(obj, 0);
        return iA05;
    }

    @NeverInline
    public static int A0A(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 3);
        return 3;
    }

    public static long A0B() {
        return Double.doubleToRawLongBits(8.0d);
    }

    public static long A0C() {
        return Double.doubleToRawLongBits(14.0d);
    }

    public static long A0D() {
        return Double.doubleToRawLongBits(32.0d);
    }

    public static long A0E() {
        return Double.doubleToRawLongBits(24.0d);
    }

    public static long A0F() {
        return Double.doubleToRawLongBits(4.0d);
    }

    public static long A0G() {
        return Double.doubleToRawLongBits(12.0d);
    }

    public static long A0H() {
        return Double.doubleToRawLongBits(2.0d);
    }

    public static ViewPropertyAnimator A0I(View view) {
        return view.animate().alpha(0.0f);
    }

    public static FrameLayout.LayoutParams A0J(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        return (FrameLayout.LayoutParams) layoutParams;
    }

    public static FragmentActivity A0K(Context context) {
        return (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
    }

    @NeverInline
    public static C19p A0L() {
        return (C19p) C272118f.A01(66011);
    }

    public static C49946O5f A0M() {
        return new C49946O5f(new C48198Mvn());
    }

    @NeverInline
    public static C1CI A0N() {
        return (C1CI) C272118f.A01(16424);
    }

    public static C8HU A0O(C273418w c273418w) {
        return (C8HU) c273418w.A00.get();
    }

    @NeverInline
    public static C53G A0P() {
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(InterfaceC84623wX.A01);
        return c53gA00;
    }

    public static C53G A0Q() {
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(InterfaceC84623wX.A05);
        return c53gA00;
    }

    public static C186248pg A0R(InterfaceC164647mX interfaceC164647mX, int i) {
        C24750yX.A0G(interfaceC164647mX, i);
        return (C186248pg) interfaceC164647mX.B09(C69M.A00);
    }

    @NeverInline
    public static C2JO A0S(int i) {
        return new C2JO(new C8sD(i));
    }

    @NeverInline
    public static C26u A0T(C1GB c1gb, C1GB c1gb2, C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        c26uA01.A2P(c1gb2);
        return c26uA01;
    }

    public static C1GB A0U(C1GB c1gb) {
        if (c1gb == null) {
            return null;
        }
        return c1gb.makeShallowCopy();
    }

    public static C2H4 A0V(C41681s6 c41681s6) {
        return new C2H4(c41681s6, new ArrayList());
    }

    @NeverInline
    public static C52122Sr A0W(Object obj, int i) {
        return new C52122Sr(new Object[]{obj}, i);
    }

    public static C29X A0X(C41681s6 c41681s6, C29X c29x, EnumC51922Rv enumC51922Rv, String str) {
        return new C29X(c29x, new C123305rI(c41681s6, enumC51922Rv, str));
    }

    public static C29X A0Y(C29X c29x, Integer num, Object obj) {
        return new C29X(c29x, new C50192Ix(num, obj));
    }

    public static C2IK A0Z(C29X c29x, C2IM c2im) {
        c2im.A2y(null);
        AbstractC49322Fi.A00(c2im, c29x);
        return c2im.A2N();
    }

    @NeverInline
    public static C22724AqU A0a() {
        return (C22724AqU) AbstractC272018e.A05(83048);
    }

    public static C31690Eqr A0b(HT4 ht4) {
        return (C31690Eqr) ht4.A0T(C31690Eqr.class, -817923101);
    }

    @NeverInline
    public static C187228rQ A0c() {
        return (C187228rQ) AbstractC272018e.A05(66261);
    }

    @NeverInline
    public static InterfaceC22289Aj9 A0d(C273418w c273418w) {
        return (InterfaceC22289Aj9) c273418w.A00.get();
    }

    public static C8GR A0e(C0M4 c0m4) {
        return (C8GR) ((InterfaceC22289Aj9) c0m4.get());
    }

    public static C8I7 A0f(C273418w c273418w) {
        return (C8I7) c273418w.A00.get();
    }

    @NeverInline
    public static C8QA A0g(C273418w c273418w) {
        return (C8QA) c273418w.A00.get();
    }

    public static C8JB A0h(C273418w c273418w) {
        return (C8JB) c273418w.A00.get();
    }

    public static C8JB A0i(C9AM c9am) {
        return (C8JB) AbstractC29061Hl.A04(c9am.A01, c9am.A03, 66075);
    }

    @NeverInline
    public static C40611px A0j(C273418w c273418w) {
        return (C40611px) c273418w.A00.get();
    }

    public static InterfaceC22287Aj7 A0k(C273418w c273418w) {
        return (InterfaceC22287Aj7) c273418w.A00.get();
    }

    @NeverInline
    public static C191188zH A0l(C273418w c273418w) {
        return (C191188zH) ((InterfaceC22288Aj8) c273418w.A00.get());
    }

    @NeverInline
    public static InterfaceC22288Aj8 A0m(C273418w c273418w) {
        return (InterfaceC22288Aj8) c273418w.A00.get();
    }

    public static VideoChatLink A0n(C0M4 c0m4) {
        return ((C40611px) c0m4.get()).A01;
    }

    public static MigColorScheme A0o(C273418w c273418w) {
        return (MigColorScheme) c273418w.A00.get();
    }

    public static EFW A0p() {
        return (EFW) AbstractC272018e.A05(101105);
    }

    public static C80023nd A0q(String str) {
        return (C80023nd) AbstractC79973nY.A02(str).AqB().invoke();
    }

    @NeverInline
    public static C80023nd A0r(String str) {
        return (C80023nd) AbstractC79973nY.A01(null, str, false).AqB().invoke();
    }

    @NeverInline
    public static AbstractC186988qx A0s(C0M4 c0m4) {
        return ((C40561pr) c0m4.get()).A01();
    }

    public static AbstractC186988qx A0t(AnonymousClass473 anonymousClass473) {
        return ((C40561pr) AbstractC29061Hl.A06(anonymousClass473, 68177)).A01();
    }

    public static C40531pn A0u(C0M4 c0m4) {
        return (C40531pn) ((C49W) c0m4.get());
    }

    @NeverInline
    public static C8BY A0v(C273418w c273418w) {
        return (C8BY) c273418w.A00.get();
    }

    @NeverInline
    public static C49W A0w(AnonymousClass473 anonymousClass473) {
        return (C49W) AbstractC29061Hl.A06(anonymousClass473, 65713);
    }

    @NeverInline
    public static InterfaceC77103i2 A0x() {
        return (InterfaceC77103i2) C272118f.A01(66287);
    }

    @NeverInline
    public static InterfaceC77103i2 A0y(C273418w c273418w) {
        return (InterfaceC77103i2) c273418w.A00.get();
    }

    @NeverInline
    public static C131276Fw A0z() {
        return (C131276Fw) C272118f.A01(66885);
    }

    public static C2J8 A10() {
        return (C2J8) AbstractC272018e.A05(69308);
    }

    public static C131016Ek A11(Object obj) {
        C24750yX.A0G(obj, 0);
        return (C131016Ek) obj;
    }

    public static Object A12(Context context, int i) {
        C24750yX.A0G(context, 1);
        return C28231Dh.A01(context, i);
    }

    public static Object A13(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy) {
        return C6E1.A00(AbstractC130916Dv.A00(interfaceC162707jE, zonePolicy), C0RG.A0H);
    }

    public static String A14(Context context, Object obj, int i) {
        String string = context.getString(i, obj);
        C24750yX.A0C(string);
        return string;
    }

    public static String A15(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        return parcel.readString();
    }

    public static String A16(Object obj) {
        String hexString = Integer.toHexString(obj.hashCode());
        C24750yX.A0C(hexString);
        return hexString;
    }

    public static String A17(AtomicReference atomicReference) {
        String strA00 = AbstractC18990nK.A00(atomicReference.get());
        C24750yX.A0C(strA00);
        return strA00;
    }

    public static List A18() {
        return AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    }

    public static C03b A19(Object obj, int i) {
        return AnonymousClass016.A01(new EGH(obj, i));
    }

    public static void A1A(Context context, AbstractCollection abstractCollection, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        abstractCollection.add(string);
    }

    public static void A1B(Drawable drawable, C49312Fh c49312Fh, C2GD c2gd) {
        c49312Fh.A2S(drawable);
        c49312Fh.A25(c2gd);
        c49312Fh.A0Q();
    }

    public static void A1C(TextView textView, float f, int i) {
        textView.setShadowLayer(f, 0.0f, 0.0f, Color.argb(i, 0, 0, 0));
    }

    @NeverInline
    public static void A1D(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, CharSequence charSequence) {
        accessibilityNodeInfoCompat.A0A(new C0QJ(16, charSequence));
    }

    public static void A1E(C53E c53e, C2H4 c2h4) {
        c53e.A0D();
        C53C c53c = c53e.A00;
        C24750yX.A0C(c53c);
        c2h4.A00(c53c);
    }

    public static void A1F(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr, int i) {
        AbstractC88894Cm.A05(bitSet, strArr, i);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            abstractC88894Cm.A0D();
        }
    }

    public static void A1G(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A03(c41681s6, c2h4));
    }

    public static void A1H(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0Y(c41681s6, c2h4, c29x));
    }

    public static void A1I(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0F(c41681s6, c2h4, c29x));
    }

    public static void A1J(AnonymousClass209 anonymousClass209, LithoView lithoView, boolean z) {
        anonymousClass209.A01(z);
        lithoView.A12(anonymousClass209.A00());
    }

    public static void A1K(C2H4 c2h4, C2IM c2im) {
        c2im.A2y(null);
        c2h4.A00(c2im.A2N());
    }

    public static void A1L(C2IM c2im, C29W c29w, int i) {
        c2im.A30(c29w);
        c2im.A2k(i);
        c2im.A2X();
    }

    public static void A1M(C2IM c2im, C41731sB c41731sB, int i, long j) {
        c2im.A2s(C2H6.A00(c41731sB, j));
        c2im.A2u(i);
    }

    public static void A1N(MigColorScheme migColorScheme, C2HE c2he, CharSequence charSequence) {
        c2he.A2p(migColorScheme);
        c2he.A2q(charSequence);
        c2he.A2Q();
    }

    public static void A1O(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2W();
        c2he.A2V();
    }

    @NeverInline
    public static void A1P(C78353kW c78353kW, Object obj, Object obj2) {
        c78353kW.A05("VideoChatLinksAnalyticsLogger", "Event: %s., Link: %s", obj, obj2);
    }

    public static void A1Q(Object obj, int i) {
        C1RM.A00(obj);
        C1RM.A00(Integer.valueOf(i));
    }

    public static void A1R(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, 2);
        C24750yX.A0G(obj2, i);
    }

    public static void A1S(Object obj, boolean z) {
        C1RM.A00(obj);
        C1RM.A00(Boolean.valueOf(z));
    }

    public static void A1T(String str, String str2, StringBuilder sb) {
        sb.append(str);
        Logging.m493d(str2, sb.toString());
    }

    public static void A1U(StringBuilder sb, int[] iArr) {
        sb.append(Arrays.toString(iArr));
        sb.append(", ");
    }

    @NeverInline
    public static boolean A1V(int i) {
        return i == 1;
    }

    public static boolean A1W(int i, int i2) {
        return i > i2;
    }

    public static boolean A1X(int i, Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, i);
        return false;
    }

    public static boolean A1Y(C2JG c2jg) {
        return ((Boolean) c2jg.A00()).booleanValue();
    }

    @NeverInline
    public static boolean A1Z(Object obj, Function1 function1) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static boolean A1a(Function0 function0) {
        return ((Boolean) function0.invoke()).booleanValue();
    }

    public static boolean A1b(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Preconditions.checkNotNull(boolValueOf);
        return boolValueOf.booleanValue();
    }
}
