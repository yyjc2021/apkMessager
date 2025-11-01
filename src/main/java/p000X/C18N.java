package p000X;

import android.app.NotificationChannel;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.view.View;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.18N */
/* loaded from: classes2.dex */
public abstract class C18N {
    @NeverInline
    public static float A00(Object obj) {
        return ((Number) obj).floatValue();
    }

    public static int A01(int i, float f) {
        return (i + Float.floatToIntBits(f)) * 31;
    }

    public static int A02(long j) {
        return (int) (j >>> 32);
    }

    @NeverInline
    public static int A03(MobileConfigUnsafeContext mobileConfigUnsafeContext, long j) {
        return (int) mobileConfigUnsafeContext.AxI(j);
    }

    public static int A04(ECS ecs) {
        return ecs.mResultSet.getCount();
    }

    @NeverInline
    public static int A05(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        return fbSharedPreferences.Atr(c28051Cd, 0);
    }

    @NeverInline
    public static int A06(Object obj) {
        return obj.hashCode() * 31;
    }

    @NeverInline
    public static int A07(Object obj, int i) {
        return i + obj.hashCode();
    }

    public static int A08(Object obj, long j) {
        return (int) ((MobileConfigUnsafeContext) obj).AxI(j);
    }

    @NeverInline
    public static int A09(ByteBuffer byteBuffer, int i) {
        return i - byteBuffer.getInt(i);
    }

    public static long A0A(C1DO c1do, Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).AxU(c1do, j);
    }

    public static long A0B(Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).AxI(j);
    }

    @NeverInline
    public static long A0C(String[] strArr, int i) {
        return Long.parseLong(strArr[i]);
    }

    public static Context A0D() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        return contextA00;
    }

    public static Intent A0E(Context context, Class cls) {
        return new Intent(context, (Class<?>) cls);
    }

    public static Resources A0F(Context context) {
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    public static Bundle A0G() {
        return new Bundle();
    }

    @NeverInline
    public static C43461va A0H(View view) {
        return (C43461va) view.getLayoutParams();
    }

    public static C0NH A0I(C0M4 c0m4) {
        return (C0NH) c0m4.get();
    }

    public static HT4 A0J(HT4 ht4, Class cls, int i, int i2) {
        return (HT4) ht4.A0L(i, cls, i2);
    }

    public static C58462jc A0K(HT4 ht4, int i, int i2) {
        return (C58462jc) ht4.A0L(i, C58462jc.class, i2);
    }

    @NeverInline
    public static C273418w A0L() {
        return C273518x.A00(65663);
    }

    @NeverInline
    public static ThreadSummary A0M(Iterator it) {
        return (ThreadSummary) it.next();
    }

    public static InterfaceC88924Cq A0N(C0M4 c0m4) {
        return (InterfaceC88924Cq) c0m4.get();
    }

    public static InterfaceC90164Io A0O(C0M4 c0m4) {
        return (InterfaceC90164Io) c0m4.get();
    }

    public static InterfaceExecutorC879147r A0P(MailboxFeature mailboxFeature, int i) {
        return mailboxFeature.mMailboxApiHandleMetaProvider.ARm(i);
    }

    public static FbSharedPreferences A0Q(C0M4 c0m4) {
        return (FbSharedPreferences) c0m4.get();
    }

    public static FbSharedPreferences A0R(C0M4 c0m4) {
        return (FbSharedPreferences) c0m4.get();
    }

    public static C28051Cd A0S(C4JC c4jc, String str) {
        return (C28051Cd) c4jc.A06(str);
    }

    @NeverInline
    public static C28051Cd A0T(C0K4 c0k4) {
        return (C28051Cd) c0k4.getValue();
    }

    @NeverInline
    public static LightweightQuickPerformanceLogger A0U(C0M4 c0m4) {
        return (LightweightQuickPerformanceLogger) c0m4.get();
    }

    @NeverInline
    public static QuickPerformanceLogger A0V(C0M4 c0m4) {
        return (QuickPerformanceLogger) c0m4.get();
    }

    public static QuickPerformanceLogger A0W(C0M4 c0m4) {
        return (QuickPerformanceLogger) c0m4.get();
    }

    public static UserFlowLogger A0X() {
        return (UserFlowLogger) C272118f.A01(65687);
    }

    public static BasicEmoji A0Y(String str) {
        return new BasicEmoji(str);
    }

    @NeverInline
    public static User A0Z(Iterator it) {
        return (User) it.next();
    }

    public static UserKey A0a(String str) {
        return new UserKey(EnumC27841Bf.FACEBOOK, str);
    }

    @NeverInline
    public static C36881iW A0b(C0M4 c0m4) {
        return (C36881iW) c0m4.get();
    }

    public static ImmutableList A0c() {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static ImmutableList A0d(Collection collection) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(collection);
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    public static C4GG A0e(ImmutableCollection immutableCollection) {
        C4GG it = immutableCollection.iterator();
        C24750yX.A0C(it);
        return it;
    }

    public static SettableFuture A0f() {
        return new SettableFuture();
    }

    public static Boolean A0g() {
        return false;
    }

    public static Double A0h(Object obj, Map map) {
        return (Double) map.get(obj);
    }

    public static IllegalArgumentException A0i() {
        return new IllegalArgumentException("Invalid Static DI binding id");
    }

    @NeverInline
    public static IllegalArgumentException A0j() {
        return new IllegalArgumentException("Required value was null.");
    }

    @NeverInline
    public static IllegalStateException A0k() {
        return new IllegalStateException("Check failed.");
    }

    @NeverInline
    public static Long A0l(int i) {
        return Long.valueOf(i);
    }

    @NeverInline
    public static Number A0m(Object obj, Map map) {
        return (Number) map.get(obj);
    }

    @NeverInline
    public static Object A0n(Context context, int i) {
        return AbstractC272018e.A08(context, null, i);
    }

    @NeverInline
    public static Object A0o(Iterator it) {
        Object next = it.next();
        C24750yX.A0C(next);
        return next;
    }

    public static Object A0p(List list) {
        return list.get(0);
    }

    public static Object A0q(C0K4 c0k4) {
        Object value = c0k4.getValue();
        C24750yX.A0C(value);
        return value;
    }

    public static RuntimeException A0r(String str, Throwable th) {
        return new RuntimeException(str, th);
    }

    public static String A0s(NotificationChannel notificationChannel) {
        String id = notificationChannel.getId();
        C24750yX.A0C(id);
        return id;
    }

    public static String A0t(Context context, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        return string;
    }

    public static String A0u(C1YE c1ye) {
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "refreshOnUserRequest");
        return "refreshOnUserRequest";
    }

    public static String A0v(Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).BGD(j);
    }

    public static String A0w(List list, int i) {
        return (String) list.get(i);
    }

    @NeverInline
    public static String A0x(Locale locale, String str, Object[] objArr) {
        String str2 = String.format(locale, str, objArr);
        C24750yX.A0C(str2);
        return str2;
    }

    public static HashSet A0y(Collection collection) {
        return new HashSet(collection);
    }

    @NeverInline
    public static Iterator A0z(AbstractCollection abstractCollection) {
        Iterator it = abstractCollection.iterator();
        C24750yX.A0C(it);
        return it;
    }

    public static LinkedHashMap A10() {
        return new LinkedHashMap();
    }

    public static LinkedList A11() {
        return new LinkedList();
    }

    @NeverInline
    public static Map A12(Object obj, Map map) {
        return (Map) map.get(obj);
    }

    @NeverInline
    public static Set A13(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        C24750yX.A0C(setSingleton);
        return setSingleton;
    }

    public static Executor A14(C0M4 c0m4) {
        return (Executor) c0m4.get();
    }

    public static AtomicInteger A15() {
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        return atomicInteger;
    }

    public static C0zg A16() {
        return new C0zg();
    }

    public static C03R A17(Object obj, Object obj2) {
        return new C03R(obj, obj2);
    }

    public static JSONObject A18(String str) {
        return new JSONObject(str);
    }

    public static void A19() {
        C1Y5.A04.getAndIncrement();
    }

    public static void A1A() {
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A1B(ContentValues contentValues, String str, int i) {
        contentValues.put(str, Integer.valueOf(i));
    }

    @NeverInline
    public static void A1C(Handler handler, Object obj, int i) {
        handler.sendMessage(handler.obtainMessage(i, obj));
    }

    public static void A1D(Parcel parcel, Enum r2) {
        parcel.writeString(r2.name());
    }

    public static void A1E(C1YE c1ye) {
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "skipRecreation");
    }

    public static void A1F(C1YE c1ye) {
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
    }

    public static void A1G(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.presence.inboxperf.perflogging.PresencePerfLoggingImplementation", str);
    }

    @NeverInline
    public static void A1H(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.aibot.aitab.tabcontent.AiTabContentImplementation", str);
    }

    @NeverInline
    public static void A1I(C48c c48c, C28051Cd c28051Cd, boolean z) {
        c48c.putBoolean(c28051Cd, z).commit();
    }

    @NeverInline
    public static void A1J(Number number) {
        C1H9.A02(number.intValue(), C05A.A0E());
    }

    public static void A1K(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj2, String.valueOf(obj));
    }

    @NeverInline
    public static void A1L(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj.toString());
    }

    @NeverInline
    public static void A1M(Object obj, Map map, int i) {
        map.put(Integer.valueOf(i), obj);
    }

    @NeverInline
    public static void A1N(Object obj, Map map, int i) {
        map.put(obj, Integer.valueOf(i));
    }

    @NeverInline
    public static void A1O(Object obj, boolean z, Map map) {
        map.put(obj, Boolean.valueOf(z));
    }

    public static void A1P(String str, Object[] objArr, int i) {
        objArr[i] = new BasicEmoji(str);
    }

    @NeverInline
    public static void A1Q(StringBuilder sb, int i) {
        sb.append(Integer.toHexString(i));
    }

    public static void A1R(AbstractCollection abstractCollection, long j) {
        abstractCollection.add(Long.valueOf(j));
    }

    @NeverInline
    public static void A1S(List list, int i) {
        list.add(Integer.valueOf(i));
    }

    public static void A1T(boolean z) {
        C0CO.A01(Boolean.valueOf(z));
    }

    public static void A1U(boolean z, int i) {
        AbstractC1070851f.A07(Boolean.valueOf(z), i);
    }

    public static boolean A1V(C1DO c1do, Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).AcD(c1do, j);
    }

    @NeverInline
    public static boolean A1W(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        return fbSharedPreferences.Ac7(c28051Cd, false);
    }

    public static boolean A1X(Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).Ac4(j);
    }

    public static boolean A1Y(String str) {
        return str.equals("MSYS_THREAD_LIST");
    }

    public static Object[] A1Z() {
        return new Object[0];
    }

    @NeverInline
    public static Object[] A1a(long j) {
        return new Object[]{Long.valueOf(j)};
    }

    public static String[] A1b(List list, int i) {
        return (String[]) list.toArray(new String[i]);
    }
}
