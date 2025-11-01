package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AkN */
/* loaded from: classes6.dex */
public abstract class AbstractC22362AkN {
    public static int A00(Bitmap bitmap, Rect rect, int i) {
        return (int) (((i - rect.top) / rect.height()) * bitmap.getHeight());
    }

    public static int A01(Bitmap bitmap, Rect rect, int i) {
        return (int) (((i - rect.left) / rect.width()) * bitmap.getWidth());
    }

    public static int A02(C94074al c94074al, MigColorScheme migColorScheme, float f) {
        c94074al.A2X(AbstractC50172Iv.A03(f, migColorScheme.BCJ(), migColorScheme.AbE()));
        return migColorScheme.B7S();
    }

    public static int A03(C33291be c33291be, MigColorScheme migColorScheme, int i) {
        c33291be.A00 = Integer.valueOf(i);
        return ((Number) migColorScheme.CsK(c33291be.A00())).intValue();
    }

    public static long A04(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey) {
        abstractC09640Lv.A01(anonymousClass088, "event");
        return threadKey.A15() ? threadKey.A01 : threadKey.A0w();
    }

    public static long A05(C273418w c273418w) {
        String str = ((User) c273418w.A00.get()).A17;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    public static Intent A06() {
        Intent type = new Intent("android.intent.action.SEND").setType("text/plain");
        C24750yX.A0C(type);
        return type;
    }

    public static SpannableString A07(C0DK c0dk, String str) {
        c0dk.A06(new URLSpan("https://transparency.meta.com/policies/community-standards/"), "[[community_standards]]", str, 33);
        return c0dk.A00();
    }

    @NeverInline
    public static Qy2 A08(Class cls, AbstractMap abstractMap, Function1 function1) {
        AbstractC52899PvN.A00(abstractMap, function1, new C08O(cls));
        return AbstractC52900PvO.A00(abstractMap.values());
    }

    @NeverInline
    public static CNE A09(String str) {
        if (str == null) {
            return null;
        }
        return str.equals("Meta") ? CNE.FIRST_PARTY : CNE.UGC;
    }

    public static C122435pa A0A(AbstractC09640Lv abstractC09640Lv, Long l) {
        abstractC09640Lv.A01(EnumC131656Hr.A0C, "entry_point");
        C122435pa c122435pa = new C122435pa();
        c122435pa.A06("count", l);
        return c122435pa;
    }

    @NeverInline
    public static FbUserSession A0B(Context context) {
        C271918d c271918d = new C271918d(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06((InterfaceC90234Iy) c271918d.get());
    }

    public static C53F A0C() {
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(interfaceC84623wX);
        ((HTF) c53gA00).A05 = C53V.A05;
        return new C53F(c53gA00);
    }

    public static LithoView A0D(C0K4 c0k4) {
        LithoView lithoView = (LithoView) c0k4.getValue();
        C24750yX.A0C(((LithoView) c0k4.getValue()).A0A);
        return lithoView;
    }

    public static C29X A0E() {
        C29Y c29y = C29X.A02;
        return new C29X(null, new C61672qw(C0RG.A00, 100.0f, 0));
    }

    public static C29X A0F(C29X c29x) {
        return new C29X(c29x, new C61672qw(C0RG.A01, 1.0f, 1));
    }

    public static C29X A0G(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0D, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0H(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A09, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0I(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A06, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0J(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A1O, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0K(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0A, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0L(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0I, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0M(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0u, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0N(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A07, i, Double.doubleToRawLongBits(d)));
    }

    @NeverInline
    public static C29X A0O(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0B, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0P(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A08, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0Q(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0G, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0R(C29X c29x, InterfaceC75743dY interfaceC75743dY) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1));
    }

    @NeverInline
    public static C29X A0S(C29X c29x, InterfaceC75743dY interfaceC75743dY, float f, int i) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61672qw(C0RG.A01, f, i));
    }

    public static C29X A0T(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61672qw(C0RG.A0C, 0.0f, i));
    }

    public static C29X A0U(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A02, i, j));
    }

    @NeverInline
    public static C29X A0V(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A0j, i, j));
    }

    public static C29X A0W(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A1O, i, j));
    }

    public static C29X A0X(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A0A, i, j));
    }

    public static C29X A0Y(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A0D, i, j));
    }

    public static C29X A0Z(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A0H, i, j));
    }

    public static C29X A0a(C29X c29x, InterfaceC75743dY interfaceC75743dY, Integer num, int i) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61672qw(num, 100.0f, i));
    }

    public static C29X A0b(C29X c29x, EnumC49692Gu enumC49692Gu, Integer num, int i) {
        return new C29X(c29x, new C61692qy(num, Integer.valueOf(enumC49692Gu.asInt), i));
    }

    public static C29X A0c(C29X c29x, EnumC45451zD enumC45451zD, Integer num, int i) {
        return new C29X(c29x, new C61682qx(num, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0d(C29X c29x, C49D c49d, int i, int i2) {
        return new C29X(c29x, new C61692qy(C0RG.A0N, AbstractC480029j.A08(c49d, i), i2));
    }

    public static C29X A0e(C29X c29x, C49D c49d, int i, int i2) {
        return new C29X(c29x, new C61682qx(C0RG.A0C, i2, AbstractC480029j.A05(c49d, i)));
    }

    public static C29X A0f(C29X c29x, Integer num, int i) {
        return new C29X(c29x, new C61692qy(num, new C480229l(i), 2));
    }

    public static C29X A0g(C29X c29x, Integer num, boolean z) {
        return new C29X(c29x, new C61692qy(num, Boolean.valueOf(z), 2));
    }

    public static C45141yZ A0h(C45131yY c45131yY, C44101wk c44101wk, C2Q1 c2q1, Class cls, String str) {
        c2q1.A05(AbstractC90174Ip.A07(c44101wk, cls, str));
        c45131yY.A01(c2q1.A01());
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    public static C5L3 A0i(C273418w c273418w) {
        return (C5L3) ((EbIrbBackupProgressApi) c273418w.A00.get()).A01.getValue();
    }

    public static AnonymousClass574 A0j(C1083656w c1083656w) {
        InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
        C24750yX.A0K(interfaceC163557keA00, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
        AnonymousClass574 anonymousClass574 = (AnonymousClass574) interfaceC163557keA00;
        AbstractC272018e.A05(82137);
        return anonymousClass574;
    }

    public static MigColorScheme A0k(Fragment fragment) {
        return (MigColorScheme) C273318u.A01(fragment.requireContext(), 66203).A00.get();
    }

    public static C4GJ A0l(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        return (C4GJ) C1C7.A05(anonymousClass473, 16585);
    }

    public static C61692qy A0m(MigColorScheme migColorScheme) {
        return new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2);
    }

    public static C2HS A0n(C2HH c2hh, int i, long j) {
        return new C2HS(i, C2H6.A00(c2hh.BAl(), j), null);
    }

    public static C39014Iem A0o() {
        C39014Iem c39014Iem = new C39014Iem();
        c39014Iem.A04(2000L);
        c39014Iem.A00.A03 = 0.0f;
        return c39014Iem;
    }

    public static SendMessageEvent A0p(InterfaceC21907AcR interfaceC21907AcR, InterfaceC118405he interfaceC118405he, AbstractC187598s8 abstractC187598s8) {
        abstractC187598s8.A01(interfaceC21907AcR, interfaceC118405he);
        return AbstractC1519979g.A00(abstractC187598s8, AbstractC147366u7.A00(C0RG.A00), null);
    }

    public static C148726wV A0q(ThreadKey threadKey, C148306vn c148306vn, InterfaceC163907lG[] interfaceC163907lGArr) {
        c148306vn.A06 = new C148686wR(interfaceC163907lGArr);
        c148306vn.A07 = new C148706wT(threadKey);
        return new C148726wV(c148306vn);
    }

    public static C1OT A0r(int i, int i2) {
        return new C1OT(AbstractC16250gj.A1H(new C1OS(i)), i2);
    }

    public static C1OT A0s(C1OS c1os, int i, int i2) {
        return new C1OT(AbstractC16250gj.A1H(c1os, new C1OS(i)), i2);
    }

    public static C1OU A0t(Object[] objArr, int i) {
        return new C1OU(new C1OT(AbstractC16250gj.A1H(objArr), i));
    }

    public static HYA A0u(Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(R.id._name_removed__res_0x7f0b0233, obj);
        return new HYA(sparseArray);
    }

    @NeverInline
    public static IllegalArgumentException A0v(int i) {
        return new IllegalArgumentException(String.format("No implementation bound to key: %s", Integer.valueOf(i)));
    }

    @NeverInline
    public static Object A0w(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c1075453g.A00;
        if (interfaceC880948m == null) {
            return null;
        }
        interfaceC880948m.ADv(null);
        return null;
    }

    public static String A0x(Context context, C49D c49d, int i) throws Resources.NotFoundException {
        String string = context.getResources().getString(2132026101);
        C24750yX.A0C(string);
        return AbstractC480029j.A09(c49d, string, i);
    }

    public static String A0y(Resources resources, List list, int i) {
        return resources.getQuantityString(i, list.size(), Integer.valueOf(list.size()));
    }

    public static String A0z(Fragment fragment) throws Resources.NotFoundException {
        String string = fragment.requireContext().getResources().getString(2132018348);
        C24750yX.A0C(string);
        return string;
    }

    public static String A10(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0g;
        if (threadKey != null) {
            return String.valueOf(threadKey.A0w());
        }
        return null;
    }

    public static String A11(InterfaceC23460v8 interfaceC23460v8, C0K8[] c0k8Arr, int i) {
        return String.valueOf(((Number) interfaceC23460v8.BMe(c0k8Arr[i])).longValue());
    }

    public static HttpURLConnection A12(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        C24750yX.A0K(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }

    public static HashSet A13(Object obj, HashSet hashSet) {
        if (hashSet.contains(obj)) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.add(obj);
        return hashSet2;
    }

    @NeverInline
    public static ListIterator A14(C0X0 c0x0) {
        List listA0B = c0x0.A0U.A0B();
        C24750yX.A0C(listA0B);
        return listA0B.listIterator(listA0B.size());
    }

    public static void A15(Context context, Intent intent, C273418w c273418w) {
        ((C06I) c273418w.A00.get()).A06().A0B(context, intent);
    }

    public static void A16(Resources resources, HTF htf, int i) {
        htf.A05 = C53U.A01(resources.getDimension(i), resources.getDimension(i), 0.0f, 0.0f);
    }

    public static void A17(Fragment fragment) {
        Window window;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(16);
    }

    public static void A18(Fragment fragment, Serializable serializable) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("major_surface", serializable);
        bundle.putSerializable("entry_point", null);
        fragment.setArguments(bundle);
    }

    @NeverInline
    public static void A19(Fragment fragment, Object obj, Object obj2) {
        fragment.setArguments(AbstractC071909t.A00(new C03R(obj, obj2)));
    }

    public static void A1A(Fragment fragment, Object obj, Object obj2, C03R c03r) {
        fragment.setArguments(AbstractC071909t.A00(c03r, new C03R(obj, obj2)));
    }

    public static void A1B(Fragment fragment, Object obj, Object obj2, C03R c03r, C03R c03r2) {
        fragment.setArguments(AbstractC071909t.A00(c03r, c03r2, new C03R(obj, obj2)));
    }

    public static void A1C(Fragment fragment, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        C0B1.A03(LifecycleOwnerKt.getLifecycleScope(fragment.getViewLifecycleOwner()), new AnonymousClass189(function2, interfaceC17500kW, 4));
    }

    public static void A1D(AnonymousClass088 anonymousClass088, C0Ma c0Ma, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2) {
        c0Ma.A08(anonymousClass088, "event_type");
        c0Ma.A09(abstractC09640Lv, "surface");
        c0Ma.A09(abstractC09640Lv2, "target");
        c0Ma.Beo();
    }

    public static void A1E(C0Ma c0Ma, String str, long j) {
        c0Ma.A0C("event", str);
        c0Ma.A0B("persona_id", Long.valueOf(j));
        c0Ma.Beo();
    }

    public static void A1F(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, C62112rg c62112rg) {
        c62112rg.A0B();
        c62112rg.A7h(abstractC09640Lv, "surface");
        c62112rg.A7h(abstractC09640Lv2, "target");
        c62112rg.Beo();
    }

    public static void A1G(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey) {
        abstractC09640Lv.A07("key", threadKey.A0z());
        abstractC09640Lv.A01(AbstractC77253iK.A00(threadKey), "type");
    }

    @NeverInline
    public static void A1H(C62112rg c62112rg, Boolean bool, String str, long j) {
        c62112rg.A6X("thread_id", Long.valueOf(j));
        c62112rg.A5N("is_try_again_sticker", bool);
        c62112rg.A7f("search_query", str);
    }

    public static void A1I(C62112rg c62112rg, Object obj) {
        c62112rg.A6Z("extra_data", C03S.A01(new C03R("flow_type", obj)));
    }

    public static void A1J(C62112rg c62112rg, Object obj, Object obj2, C03R c03r) {
        c62112rg.A6Z("extra_data", C05A.A0D(c03r, new C03R(obj, obj2)));
    }

    @NeverInline
    public static void A1K(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(109250890);
        c1f6.build();
    }

    public static void A1L(GraphQlQueryParamSet graphQlQueryParamSet, C273418w c273418w) {
        graphQlQueryParamSet.A01(((C84883x4) c273418w.A00.get()).A00(), "nt_context");
    }

    public static void A1M(AbstractC88894Cm abstractC88894Cm, InterfaceC881248q interfaceC881248q) {
        abstractC88894Cm.A1Q(AbstractC168877uz.A01(AbstractC480329m.A00(interfaceC881248q), Integer.valueOf(R.attr._name_removed__res_0x7f040bc9)));
    }

    public static void A1N(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, EnumC45451zD enumC45451zD2) {
        abstractC88894Cm.A0s(enumC45451zD.A00());
        abstractC88894Cm.A0r(enumC45451zD2.A00());
    }

    public static void A1O(C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(C2H5.A0F(c41681s6, new C2H4(c41681s6, new ArrayList()), c29x));
    }

    public static void A1P(C6G4 c6g4, MigColorScheme migColorScheme) {
        c6g4.A2W(migColorScheme.Az7());
        c6g4.A2X(0);
        c6g4.A2i(true);
        c6g4.A1K(2132344944);
    }

    public static void A1Q(C34446GSu c34446GSu, QuickPerformanceLogger quickPerformanceLogger, String str) {
        quickPerformanceLogger.markerPoint(948058566, 0, str);
        C34446GSu.A00(c34446GSu).markerEnd(948058566, 0, (short) 3);
    }

    public static void A1R(C22F c22f, C48c c48c, C28061Ce c28061Ce) {
        c48c.CkB(AbstractC462821t.A01(C22F.A01(c22f), c28061Ce), C22F.A00(c22f).now());
    }

    @NeverInline
    public static void A1S(MigBottomSheetDialogFragment migBottomSheetDialogFragment) {
        LithoView lithoViewA1d = migBottomSheetDialogFragment.A1d();
        C41681s6 c41681s6 = migBottomSheetDialogFragment.A1d().A0A;
        C24750yX.A0C(c41681s6);
        lithoViewA1d.A11(migBottomSheetDialogFragment.A1c(c41681s6));
    }

    public static void A1T(MigColorScheme migColorScheme, C93934aX c93934aX, boolean z) {
        c93934aX.A2T(migColorScheme);
        c93934aX.A2a(z);
        c93934aX.A2Q();
        c93934aX.A2R(migColorScheme.B7P());
    }

    public static void A1U(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 7);
        C24750yX.A0G(obj2, 8);
        C24750yX.A0G(obj3, 9);
    }

    public static void A1V(AbstractCollection abstractCollection, Iterator it) {
        C22614AoY c22614AoY = (C22614AoY) it.next();
        C24750yX.A0F(c22614AoY);
        abstractCollection.add(new C65012wz(c22614AoY, C0RG.A01));
    }

    public static void A1W(Calendar calendar) {
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static boolean A1X(C0M4 c0m4, C0K4 c0k4) {
        return ((C34781ei) c0m4.get()).A1C((FbUserSession) c0k4.getValue());
    }

    public static boolean A1Y(C0M4 c0m4, C0K4 c0k4) {
        return ((C34781ei) c0m4.get()).A1B((FbUserSession) c0k4.getValue());
    }

    public static boolean A1Z(C33291be c33291be, MigColorScheme migColorScheme) {
        c33291be.A00 = true;
        return ((Boolean) migColorScheme.CsK(c33291be.A00())).booleanValue();
    }

    public static boolean A1a(C23783BLo c23783BLo) {
        C23781BLm c23781BLm = (C23781BLm) c23783BLo.A0L(-1479097612, C23781BLm.class, 1369851692);
        if (c23781BLm != null) {
            return c23781BLm.getBooleanValue(-1728309569);
        }
        return false;
    }

    public static boolean A1b(C0K4 c0k4) {
        return ((C33151bO) AbstractC29061Hl.A06((AnonymousClass473) c0k4.getValue(), 68393)).A00();
    }
}
