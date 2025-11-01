package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.7oR */
/* loaded from: classes5.dex */
public abstract class AbstractC165617oR {
    @NeverInline
    public static float A00(Resources resources, float f) {
        return f * resources.getDisplayMetrics().density;
    }

    public static int A01(int i) {
        return (int) ((i * 255) / 100.0f);
    }

    @NeverInline
    public static int A02(InterfaceC881248q interfaceC881248q, long j) {
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j);
    }

    public static long A03() {
        return Double.doubleToRawLongBits(6.0d);
    }

    @NeverInline
    public static long A04() {
        return Double.doubleToRawLongBits(0.0d);
    }

    @NeverInline
    public static long A05() {
        return Double.doubleToRawLongBits(10.0d);
    }

    public static long A06() {
        return Double.doubleToRawLongBits(16.0d);
    }

    @NeverInline
    public static long A07(int i) {
        return i | 9221401712017801216L;
    }

    public static long A08(C41681s6 c41681s6, int i) {
        return AbstractC480029j.A05(new C479229a(c41681s6), i);
    }

    @NeverInline
    public static Context A09(Object obj) {
        Context context = ((C479229a) obj).A06.A0C;
        C24750yX.A0C(context);
        return context;
    }

    public static Configuration A0A(Context context) {
        return context.getResources().getConfiguration();
    }

    public static View A0B(View view, int i) {
        View viewRequireViewById = view.requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        return viewRequireViewById;
    }

    @NeverInline
    public static C2GF A0C(C2GG c2gg) {
        c2gg.A0D();
        C2GF c2gf = c2gg.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }

    public static C45761zk A0D(C273418w c273418w) {
        return (C45761zk) c273418w.A00.get();
    }

    public static C53C A0E(C53E c53e) {
        c53e.A0D();
        C53C c53c = c53e.A00;
        C24750yX.A0C(c53c);
        return c53c;
    }

    @NeverInline
    public static C4b5 A0F(Object obj) {
        C4b5 c4b5 = (C4b5) obj;
        C24750yX.A0G(c4b5, 0);
        return c4b5;
    }

    @NeverInline
    public static C26T A0G(C26u c26u, C1GB c1gb) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26u.A2P(c1gb);
        return c26u.A00;
    }

    public static C26T A0H(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4) {
        c2h4.A00(c1gb);
        return C2H5.A03(c41681s6, c2h4);
    }

    @NeverInline
    public static C41681s6 A0I(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return c479229a.A06;
    }

    public static AnonymousClass271 A0J(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A0Y(c41681s6, c2h4, c29x);
    }

    public static AbstractC64162vT A0K(C41681s6 c41681s6) {
        return c41681s6.A0I().A00();
    }

    @NeverInline
    public static C2BR A0L(C273418w c273418w) {
        return (C2BR) c273418w.A00.get();
    }

    @NeverInline
    public static C40561pr A0M(C273418w c273418w) {
        return (C40561pr) c273418w.A00.get();
    }

    public static C8J7 A0N(C273418w c273418w) {
        return (C8J7) c273418w.A00.get();
    }

    @NeverInline
    public static C8HT A0O(C273418w c273418w) {
        return (C8HT) c273418w.A00.get();
    }

    public static C40601pw A0P(C273418w c273418w) {
        return (C40601pw) c273418w.A00.get();
    }

    @NeverInline
    public static C4A5 A0Q(C273418w c273418w) {
        c273418w.A00.get();
        return C1CO.A03();
    }

    public static MailboxNullable A0R() {
        return new MailboxNullable(null);
    }

    public static C61692qy A0S(Integer num, Object obj) {
        return new C61692qy(num, obj, 2);
    }

    public static C189608wU A0T(Object obj) {
        C189608wU c189608wU = (C189608wU) obj;
        C24750yX.A0G(c189608wU, 0);
        return c189608wU;
    }

    public static InterfaceC186928qq A0U(Object obj) {
        return (InterfaceC186928qq) C8S7.A01.invoke(obj);
    }

    @NeverInline
    public static C49W A0V(C273418w c273418w) {
        return (C49W) c273418w.A00.get();
    }

    public static C78353kW A0W(Object obj) {
        C24750yX.A0G(obj, 0);
        return C78343kV.A03;
    }

    public static GridLayoutInput A0X(Object obj) {
        GridLayoutInput gridLayoutInput = (GridLayoutInput) obj;
        C24750yX.A0G(gridLayoutInput, 0);
        return gridLayoutInput;
    }

    public static C188798v6 A0Y(C167327sI c167327sI) {
        return (C188798v6) c167327sI.A25.get();
    }

    public static C50977Ohx A0Z(C167327sI c167327sI) {
        return (C50977Ohx) c167327sI.A1x.get();
    }

    public static InterfaceC22337Ajy A0a(C167327sI c167327sI) {
        return (InterfaceC22337Ajy) c167327sI.A1z.get();
    }

    @NeverInline
    public static InterfaceC22262Aii A0b(Object obj) {
        InterfaceC22262Aii interfaceC22262Aii = (InterfaceC22262Aii) obj;
        C24750yX.A0G(interfaceC22262Aii, 0);
        return interfaceC22262Aii;
    }

    public static C7YO A0c(String str) {
        return new C7YO(16, str);
    }

    public static C6J9 A0d(C167327sI c167327sI) {
        return (C6J9) c167327sI.A27.get();
    }

    @NeverInline
    public static BotResponseMetadata A0e(InterfaceC164647mX interfaceC164647mX) {
        return (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00);
    }

    public static InterfaceC164647mX A0f(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return ((C131016Ek) obj).A00;
    }

    @NeverInline
    public static StickerPackMetadata A0g(InterfaceC164647mX interfaceC164647mX) {
        return (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
    }

    @NeverInline
    public static FJ2 A0h(Throwable th) {
        FJ2 fj2 = new FJ2();
        fj2.setException(th);
        return fj2;
    }

    public static AnonymousClass473 A0i(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        return anonymousClass473;
    }

    @NeverInline
    public static Long A0j(ThreadKey threadKey) {
        return Long.valueOf(threadKey.A0w());
    }

    public static Long A0k(BaseItem baseItem) {
        return Long.valueOf(baseItem.A01());
    }

    @NeverInline
    public static Object A0l(Fragment fragment, int i) {
        return AbstractC272018e.A07(fragment.requireContext(), i);
    }

    public static Object A0m(C1Ae c1Ae, AnonymousClass473 anonymousClass473, int i) {
        return AbstractC29061Hl.A05(c1Ae.A00.A00, anonymousClass473, i);
    }

    public static Object A0n(C9AM c9am, int i) {
        return AbstractC29061Hl.A04(c9am.A01, c9am.A03, i);
    }

    @NeverInline
    public static Object A0o(Object obj) {
        return ((C273418w) obj).A00.get();
    }

    public static Object A0p(AtomicReference atomicReference) {
        Object obj = atomicReference.get();
        C24750yX.A0C(obj);
        return obj;
    }

    @NeverInline
    public static String A0q(long j) {
        return String.valueOf(Long.valueOf(j));
    }

    @NeverInline
    public static String A0r(long j) {
        return Long.valueOf(j).toString();
    }

    public static String A0s(Context context, Object obj, Object obj2, int i) {
        return context.getString(i, obj, obj2);
    }

    public static String A0t(Resources resources, Object obj, Object obj2, int i) {
        return resources.getString(i, obj, obj2);
    }

    public static String A0u(C41681s6 c41681s6, Object obj, int i) {
        return c41681s6.A0Q(i, obj);
    }

    public static String A0v(Object obj) {
        return Integer.toHexString(obj.hashCode());
    }

    public static ArrayList A0w(Object obj, Map map) {
        ArrayList arrayList = new ArrayList();
        map.put(obj, arrayList);
        return arrayList;
    }

    public static HashSet A0x(String str, String str2, String str3) {
        return AbstractC23750vr.A05(str, str2, str3);
    }

    @NeverInline
    public static List A0y(String str, String str2) {
        return AbstractC16250gj.A1H(str, str2);
    }

    public static C03R A0z(Object obj, Object obj2) {
        return new C03R(obj2, obj.toString());
    }

    @NeverInline
    public static void A10(PorterDuff.Mode mode, Drawable drawable, int i) {
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public static void A11(View view, int i) {
        view.setBackground(new ColorDrawable(i));
    }

    public static void A12(C62112rg c62112rg, String str) {
        c62112rg.A7f("page_id", str);
        c62112rg.Beo();
    }

    public static void A13(C62112rg c62112rg, String str) {
        c62112rg.A7f("thread_id", str);
        c62112rg.Beo();
    }

    @NeverInline
    public static void A14(C62112rg c62112rg, String str) {
        c62112rg.A7f("local_call_id", str);
        c62112rg.Beo();
    }

    @NeverInline
    public static void A15(C0DK c0dk, CharSequence charSequence, Object obj, int i) {
        c0dk.A05(obj, i);
        c0dk.A03(charSequence);
        c0dk.A01();
    }

    @NeverInline
    public static void A16(C2GG c2gg, EnumC34131dQ enumC34131dQ, C45761zk c45761zk) {
        c2gg.A2S(c45761zk.A04(enumC34131dQ));
    }

    public static void A17(C2GG c2gg, C2H4 c2h4) {
        c2gg.A0D();
        c2h4.A00(c2gg.A00);
    }

    public static void A18(C53E c53e, C53G c53g) {
        c53e.A2R(new C53F(c53g));
    }

    @NeverInline
    public static void A19(C273418w c273418w, Object obj, int i) {
        c273418w.A00.get();
        C24750yX.A0G(obj, i);
    }

    public static void A1A(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0q(100.0f);
        abstractC88894Cm.A0b(100.0f);
    }

    public static void A1B(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0x(enumC45451zD.A00());
    }

    public static void A1C(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A11(enumC45451zD.A00());
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0y(enumC45451zD.A00());
    }

    public static void A1E(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0t(enumC45451zD.A00());
    }

    public static void A1F(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0v(enumC45451zD.A00());
    }

    public static void A1G(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0r(enumC45451zD.A00());
    }

    public static void A1H(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0u(enumC45451zD.A00());
    }

    @NeverInline
    public static void A1I(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0w(enumC45451zD.A00());
    }

    @NeverInline
    public static void A1J(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277) {
        abstractC88894Cm.A1s(anonymousClass277, enumC45451zD.A00());
    }

    public static void A1K(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr) {
        AbstractC88894Cm.A05(bitSet, strArr, 6);
        abstractC88894Cm.A0D();
    }

    public static void A1L(AbstractC88894Cm abstractC88894Cm, Function1 function1) {
        abstractC88894Cm.A1a(new C49332Fj(function1));
    }

    public static void A1M(C41681s6 c41681s6, Object[] objArr, int i) {
        c41681s6.A0R(new C52122Sr(objArr, i));
    }

    @NeverInline
    public static void A1N(C52052Sj c52052Sj, Object obj) {
        c52052Sj.A00(obj, new Object[0]);
    }

    public static void A1O(C79083lw c79083lw, Integer num) {
        c79083lw.A2P(C5CC.A00(num));
    }

    @NeverInline
    public static void A1P(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation", str);
    }

    public static void A1Q(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.wearable.hera.impl.HeraMessengerPluginImplementation", str);
    }

    @NeverInline
    public static void A1R(C2HE c2he, int i) {
        c2he.A2n(new C2O6(i, i));
    }

    public static void A1S(C2HE c2he, Function1 function1) {
        c2he.A1a(new C49332Fj(function1));
    }

    @NeverInline
    public static void A1T(C133746Pz c133746Pz, int i) {
        c133746Pz.A01(new C152387Av(i));
    }

    public static void A1U(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 8);
    }

    public static void A1V(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 11);
    }

    public static void A1W(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 12);
    }

    public static void A1X(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 15);
    }

    public static void A1Y(Object obj, Object obj2, Object obj3) {
        C1RM.A00(obj);
        C1RM.A00(obj2);
        C1RM.A00(obj3);
    }

    @NeverInline
    public static void A1Z(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
    }

    public static boolean A1a(Object obj, C0K4 c0k4) {
        return obj.equals(c0k4.getValue());
    }

    public static boolean A1b(Object[] objArr, int i) {
        return ((Boolean) objArr[i]).booleanValue();
    }
}
