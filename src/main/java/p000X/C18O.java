package p000X;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.base.Strings;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* renamed from: X.18O */
/* loaded from: classes2.dex */
public abstract class C18O {
    @NeverInline
    public static int A00(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int A01(Parcel parcel, ClassLoader classLoader, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(parcel.readParcelable(classLoader));
        return i + 1;
    }

    public static int A02(Parcel parcel, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(parcel.readString());
        return i + 1;
    }

    public static int A03(ThreadKey threadKey) {
        return threadKey.A0z().hashCode();
    }

    @NeverInline
    public static int A04(Object obj) {
        return String.valueOf(obj).length();
    }

    @NeverInline
    public static long A05(EnumC45451zD enumC45451zD) {
        return Double.doubleToRawLongBits(enumC45451zD.A00());
    }

    public static long A06(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        return fbSharedPreferences.AxM(c28051Cd, 0L);
    }

    @NeverInline
    public static Parcelable A07(Parcel parcel, Class cls) {
        return parcel.readParcelable(cls.getClassLoader());
    }

    public static DisplayMetrics A08(Context context) {
        return context.getResources().getDisplayMetrics();
    }

    public static Pair A09(Object obj, int i) {
        return new Pair(obj, Integer.valueOf(i));
    }

    public static C62112rg A0A(Object obj, String str) {
        return C1NF.A00((C1NF) obj, C1OD.A02, str);
    }

    @NeverInline
    public static FbUserSession A0B(C33891cx c33891cx) {
        return (FbUserSession) c33891cx.A0i.getValue();
    }

    @NeverInline
    public static C19p A0C() {
        return (C19p) C272118f.A01(66011);
    }

    @NeverInline
    public static C0NH A0D() {
        return (C0NH) C272118f.A01(65727);
    }

    public static C06F A0E(C056302e c056302e, String str) {
        return c056302e.A00(str).AQD();
    }

    @NeverInline
    public static C84793wt A0F(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }

    @NeverInline
    public static C22367AkT A0G() {
        return AbstractC30195ECn.A00().A00();
    }

    public static StaticUnitConfig A0H(Integer num, String str, String str2) {
        return new StaticUnitConfig(num, str, str2, true);
    }

    @NeverInline
    public static InterfaceExecutorC879147r A0I(MailboxFeature mailboxFeature) {
        return mailboxFeature.mMailboxApiHandleMetaProvider.ARm(2);
    }

    @NeverInline
    public static C48c A0J(C37611jp c37611jp) {
        return C37611jp.A00(c37611jp).edit();
    }

    public static C28051Cd A0K(C4JC c4jc, String str) {
        C4JC c4jcA06 = c4jc.A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static C877146l A0L(GTG gtg) {
        return (C877146l) gtg.A0I.get();
    }

    @NeverInline
    public static C070909i A0M() {
        return C09a.A00().A05();
    }

    public static C28991He A0N() {
        return (C28991He) AbstractC272018e.A05(69206);
    }

    public static ImmutableMap.Builder A0O() {
        return new ImmutableMap.Builder(4);
    }

    public static IOException A0P(String str, String str2) {
        return new IOException(AbstractC10760Rg.A0Z(str, str2));
    }

    @NeverInline
    public static ClassLoader A0Q(Object obj) {
        return obj.getClass().getClassLoader();
    }

    @NeverInline
    public static IllegalArgumentException A0R(Object obj) {
        return new IllegalArgumentException(obj.toString());
    }

    @NeverInline
    public static IllegalArgumentException A0S(String str, String str2, String str3) {
        return new IllegalArgumentException(AbstractC10760Rg.A0k(str, str2, str3));
    }

    @NeverInline
    public static IllegalArgumentException A0T(String str, Object[] objArr) {
        return new IllegalArgumentException(String.format(str, objArr));
    }

    @NeverInline
    public static IllegalArgumentException A0U(String str, Object[] objArr) {
        return new IllegalArgumentException(Strings.lenientFormat(str, objArr));
    }

    @NeverInline
    public static IllegalStateException A0V(String str, int i) {
        return new IllegalStateException(AbstractC10760Rg.A0V(str, i));
    }

    @NeverInline
    public static IllegalStateException A0W(String str, String str2) {
        return new IllegalStateException(AbstractC10760Rg.A0Z(str, str2));
    }

    @NeverInline
    public static IllegalStateException A0X(String str, String str2, String str3) {
        return new IllegalStateException(AbstractC10760Rg.A0k(str, str2, str3));
    }

    @NeverInline
    public static Integer A0Y(Object obj) {
        return Integer.valueOf(obj.hashCode());
    }

    @NeverInline
    public static Long A0Z() {
        return 0L;
    }

    @NeverInline
    public static Long A0a(Parcel parcel) {
        return Long.valueOf(parcel.readLong());
    }

    @NeverInline
    public static Long A0b(Number number) {
        return Long.valueOf(number.intValue());
    }

    @NeverInline
    public static Long A0c(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @NeverInline
    public static Object A0d(InterfaceC76673fl interfaceC76673fl, int i) {
        return AbstractC272018e.A08(null, interfaceC76673fl, i);
    }

    public static String A0e() {
        return AbstractC066106z.A00().toString();
    }

    @NeverInline
    public static String A0f(Context context, Object obj, int i) {
        return context.getString(i, obj);
    }

    public static String A0g(ThreadKey threadKey) {
        return String.valueOf(threadKey.A0w());
    }

    public static String A0h(ThreadKey threadKey, GQY gqy) {
        return GQY.A01(gqy).A01(threadKey);
    }

    public static String A0i(ECQ ecq, int i) {
        return ecq.A0B(i + ecq.A00);
    }

    public static String A0j(CharSequence charSequence, Iterable iterable, Function1 function1) {
        return AbstractC12100Xa.A0b(charSequence, "", "", iterable, function1, -1);
    }

    public static String A0k(Object obj, long j) {
        String strBGD = ((MobileConfigUnsafeContext) obj).BGD(j);
        C24750yX.A0C(strBGD);
        return strBGD;
    }

    @NeverInline
    public static String A0l(Object obj, String str, long j) {
        String strBGE = ((MobileConfigUnsafeContext) obj).BGE(j, str);
        C24750yX.A0C(strBGE);
        return strBGE;
    }

    public static String A0m(Object obj, Map map) {
        return String.valueOf(map.get(obj));
    }

    @NeverInline
    public static String A0n(StringBuilder sb) {
        sb.append("}");
        return sb.toString();
    }

    @NeverInline
    public static Throwable A0o(Object obj) {
        return (Throwable) C43121ut.A05.get(obj);
    }

    public static ArrayList A0p(Parcel parcel, Class cls) {
        return parcel.readArrayList(cls.getClassLoader());
    }

    @NeverInline
    public static ArrayList A0q(ArrayList arrayList) {
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static ArrayList A0r(List list) {
        return new ArrayList(list.size());
    }

    public static HashSet A0s(Object obj, Collection collection) {
        HashSet hashSet = new HashSet(collection);
        hashSet.add(obj);
        return hashSet;
    }

    @NeverInline
    public static Iterator A0t(AbstractMap abstractMap) {
        return abstractMap.keySet().iterator();
    }

    public static Iterator A0u(Map map) {
        return map.values().iterator();
    }

    @NeverInline
    public static Iterator A0v(Map map) {
        return map.keySet().iterator();
    }

    public static List A0w(CharSequence charSequence, String str, int i) {
        return AbstractC18130li.A0N(charSequence, new String[]{str}, i);
    }

    public static Map A0x(Object obj, Object obj2) {
        return C03S.A01(new C03R(obj, obj2));
    }

    public static C03R A0y(Object obj, int i) {
        return new C03R(obj, Integer.valueOf(i));
    }

    public static void A0z(Parcel parcel, Iterator it) {
        parcel.writeString((String) it.next());
    }

    @NeverInline
    public static void A10(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, Long l) {
        abstractC09640Lv.A06("id", l);
        abstractC09640Lv2.A02(abstractC09640Lv, "user");
    }

    @NeverInline
    public static void A11(C4JC c4jc, C48c c48c, String str, String str2) {
        c48c.CkF((C28051Cd) c4jc.A06(str), str2);
    }

    public static void A12(C0M4 c0m4) {
        ((C1CI) c0m4.get()).A00();
    }

    public static void A13(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277) {
        abstractC88894Cm.A1t(anonymousClass277, enumC45451zD.A00());
    }

    @NeverInline
    public static void A14(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.aibot.aistudiotab.tab.tabcontent.AiStudioTabContentImplementation", str);
    }

    public static void A15(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", str);
    }

    @NeverInline
    public static void A16(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.nativepagereply.toolstab.tabcontent.BusinessToolsTabContentImplementation", str);
    }

    @NeverInline
    public static void A17(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.nativepagereply.privatereplytab.tabcontent.PrivateReplyTabContentImplementation", str);
    }

    @NeverInline
    public static void A18(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", str);
    }

    @NeverInline
    public static void A19(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", str);
    }

    @NeverInline
    public static void A1A(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.fbtab.core.tabcontent.FbTabContentImplementation", str);
    }

    @NeverInline
    public static void A1B(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.peopletab.tab.tabcontent.PeopleTabContentImplementation", str);
    }

    public static void A1C(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation", "getMetadataProvider");
    }

    public static void A1D(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threadlist.core.threadname.standard.StandardThreadNameImplementation", "getThreadName");
    }

    public static void A1E(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threadlist.core.threadsnippet.lastmessage.LastMessageSnippetImpl", "getThreadSnippet");
    }

    public static void A1F(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation", "getMetadataProvider");
    }

    public static void A1G(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation", "getMetadataProvider");
    }

    @NeverInline
    public static void A1H(C48c c48c, C28051Cd c28051Cd, int i) {
        c48c.Ck8(c28051Cd, i + 1);
        c48c.commit();
    }

    @NeverInline
    public static void A1I(UserFlowLogger userFlowLogger, String str, long j, boolean z) {
        userFlowLogger.flowStart(j, new UserFlowConfig(str, z));
    }

    @NeverInline
    public static void A1J(AbstractC82143rW abstractC82143rW, Iterator it) {
        ((AnonymousClass493) it.next()).A01(abstractC82143rW);
    }

    public static void A1K(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 1);
    }

    public static void A1L(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 3);
    }

    public static void A1M(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 4);
    }

    public static void A1N(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 5);
    }

    @NeverInline
    public static void A1O(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 6);
    }

    @NeverInline
    public static void A1P(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 7);
    }

    public static void A1Q(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 9);
    }

    public static void A1R(Throwable th) {
        Throwables.propagateIfPossible(th, IOException.class);
        Throwables.propagate(th);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static boolean A1S(int i) {
        return i >= 0;
    }

    @NeverInline
    public static boolean A1T(int i) {
        return i > 0;
    }

    @NeverInline
    public static boolean A1U(int i, int i2) {
        return i >= i2;
    }

    @NeverInline
    public static boolean A1V(CharSequence charSequence, Pattern pattern) {
        return pattern.matcher(charSequence).matches();
    }

    @NeverInline
    public static boolean A1W(Object obj, Object obj2) {
        return obj == obj2;
    }

    public static boolean A1X(Object obj, Object obj2) {
        System.arraycopy(obj, 0, obj2, 0, 27);
        return false;
    }

    public static boolean A1Y(Object obj, boolean z) {
        return C24750yX.areEqual(obj, Boolean.valueOf(z));
    }

    public static boolean A1Z(AbstractCollection abstractCollection, int i) {
        return abstractCollection.contains(Integer.valueOf(i));
    }

    @NeverInline
    public static Object[] A1a(Object obj, Object obj2, int i) {
        return new Object[]{obj, obj2, Integer.valueOf(i)};
    }

    @NeverInline
    public static String[] A1b(AbstractCollection abstractCollection, int i) {
        return (String[]) abstractCollection.toArray(new String[i]);
    }
}
