package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* renamed from: X.001 */
/* loaded from: classes.dex */
public abstract class AnonymousClass001 {
    public static Boolean A0K() {
        return true;
    }

    public static String A0d(String str, int i) {
        return str.substring(0, i);
    }

    public static Field A0r(Class cls, String str) throws NoSuchFieldException, SecurityException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static void A18(C20650qH c20650qH, Integer num) {
        C20650qH.A02(c20650qH, num, new byte[0]);
    }

    @NeverInline
    public static boolean A1N(int i) {
        return i != 0;
    }

    @NeverInline
    public static boolean A1O(int i) {
        return i == 0;
    }

    @NeverInline
    public static boolean A1P(int i, int i2) {
        return i == i2;
    }

    @NeverInline
    public static boolean A1S(Object obj) {
        return obj != null;
    }

    @NeverInline
    public static boolean A1T(Object obj) {
        return obj == null;
    }

    @NeverInline
    public static int A00(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static int A01(Object obj) {
        return ((Number) obj).intValue();
    }

    @NeverInline
    public static int A02(Object obj) {
        return ((Integer) obj).intValue();
    }

    public static int A03(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static long A07(Object obj) {
        return ((Number) obj).longValue();
    }

    public static Intent A08(String str) {
        return new Intent(str);
    }

    @NeverInline
    public static C19740oc A0B(C21070r1 c21070r1) {
        C19740oc c19740oc = c21070r1.A09;
        return c19740oc == null ? c21070r1.A04() : c19740oc;
    }

    public static C22800u2 A0C(C19740oc c19740oc) {
        return (C22800u2) c19740oc.A06(C22800u2.class);
    }

    @NeverInline
    public static C0v3 A0D(C21070r1 c21070r1) {
        C0v3 c0v3 = c21070r1.A0B;
        return c0v3 == null ? c21070r1.A05() : c0v3;
    }

    @NeverInline
    public static BufferedReader A0E(File file) {
        return new BufferedReader(new FileReader(file));
    }

    public static File A0F(File file, String str) {
        return new File(file, str);
    }

    public static File A0G(String str) {
        return new File(str);
    }

    public static IOException A0H(String str) {
        return new IOException(str);
    }

    public static RandomAccessFile A0I(File file) {
        return new RandomAccessFile(file, "r");
    }

    public static AssertionError A0J(Object obj) {
        return new AssertionError(obj);
    }

    public static IllegalArgumentException A0L(String str) {
        return new IllegalArgumentException(str);
    }

    @NeverInline
    public static IllegalStateException A0N() {
        return new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NeverInline
    public static IllegalStateException A0O() {
        return new IllegalStateException("Required value was null.");
    }

    public static IllegalStateException A0P(String str) {
        return new IllegalStateException(str);
    }

    public static NullPointerException A0R(String str) {
        return new NullPointerException(str);
    }

    public static Object A0S() {
        return new Object();
    }

    public static RuntimeException A0T(String str) {
        return new RuntimeException(str);
    }

    public static RuntimeException A0U(Throwable th) {
        return new RuntimeException(th);
    }

    public static SecurityException A0V(String str) {
        return new SecurityException(str);
    }

    public static String A0W(int i, String str) {
        return str.substring(i + 1);
    }

    public static String A0f(StringBuilder sb) {
        sb.append('}');
        return sb.toString();
    }

    public static StringBuilder A0k() {
        return new StringBuilder();
    }

    public static StringBuilder A0l(int i) {
        return new StringBuilder(i);
    }

    @NeverInline
    public static StringBuilder A0m(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Fragment ");
        sb.append(obj);
        return sb;
    }

    public static StringBuilder A0n(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder A0o(String str) {
        return new StringBuilder(str);
    }

    public static UnsupportedOperationException A0p() {
        return new UnsupportedOperationException();
    }

    public static UnsupportedOperationException A0q(String str) {
        return new UnsupportedOperationException(str);
    }

    public static ArrayList A0t() {
        return new ArrayList();
    }

    public static ArrayList A0u(int i) {
        return new ArrayList(i);
    }

    public static ArrayList A0v(Collection collection) {
        return new ArrayList(collection);
    }

    public static HashMap A0w() {
        return new HashMap();
    }

    public static HashSet A0x() {
        return new HashSet();
    }

    public static NoSuchElementException A14() {
        return new NoSuchElementException();
    }

    public static JSONObject A15() {
        return new JSONObject();
    }

    @NeverInline
    public static void A17(C19700oY c19700oY, C19740oc c19740oc, InterfaceC21340rU interfaceC21340rU) {
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        c19740oc.A0E(enumC20320pd, interfaceC21340rU);
        c19740oc.A08(c19700oY, enumC20320pd, interfaceC21340rU);
        c19740oc.A0D(enumC20320pd, interfaceC21340rU);
    }

    public static void A1G(StringBuilder sb) {
        sb.append(", ");
    }

    @NeverInline
    public static boolean A1R(File file, String str) {
        return new File(file, str).exists();
    }

    public static boolean A1U(Object obj) {
        return ((Boolean) obj).booleanValue();
    }

    public static boolean A1V(String str) {
        return new File(str).exists();
    }

    public static int A04(String str, int i) {
        return (i + str.hashCode()) * 31;
    }

    public static int A05(List list) {
        return list.size() - 1;
    }

    @NeverInline
    public static long A06() {
        return System.currentTimeMillis() / 1000;
    }

    public static Handler A09() {
        return new Handler(Looper.getMainLooper());
    }

    @NeverInline
    public static Handler A0A(HandlerThread handlerThread) {
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    @NeverInline
    public static IllegalArgumentException A0M(String str, StringBuilder sb) {
        sb.append(str);
        return new IllegalArgumentException(sb.toString());
    }

    @NeverInline
    public static IllegalStateException A0Q(String str, StringBuilder sb) {
        sb.append(str);
        return new IllegalStateException(sb.toString());
    }

    public static String A0X(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static String A0Y(Object obj) {
        return obj.getClass().getName();
    }

    @NeverInline
    public static String A0Z(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        return sb.toString();
    }

    @NeverInline
    public static String A0a(Object obj, StringBuilder sb) {
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }

    @NeverInline
    public static String A0b(Object obj, StringBuilder sb) {
        sb.append(obj);
        return sb.toString();
    }

    public static String A0c(Object obj, Map map) {
        return (String) map.get(obj);
    }

    public static String A0e(String str, StringBuilder sb) {
        sb.append(str);
        return sb.toString();
    }

    public static String A0g(StringBuilder sb, char c) {
        sb.append(c);
        return sb.toString();
    }

    public static String A0h(Iterator it) {
        return (String) it.next();
    }

    @NeverInline
    public static String A0i(Map.Entry entry) {
        return (String) entry.getValue();
    }

    @NeverInline
    public static String A0j(Map.Entry entry) {
        return (String) entry.getKey();
    }

    public static Field A0s(Class cls, String str) throws NoSuchFieldException, SecurityException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static HashSet A0y(Object[] objArr) {
        return new HashSet(Arrays.asList(objArr));
    }

    @NeverInline
    public static Iterator A0z(BaseBundle baseBundle) {
        return baseBundle.keySet().iterator();
    }

    public static Iterator A10(AbstractMap abstractMap) {
        return abstractMap.entrySet().iterator();
    }

    public static Iterator A11(AbstractMap abstractMap) {
        return abstractMap.values().iterator();
    }

    public static Iterator A12(Map map) {
        return map.entrySet().iterator();
    }

    public static Map.Entry A13(Iterator it) {
        return (Map.Entry) it.next();
    }

    @NeverInline
    public static void A16() {
        Thread.currentThread().interrupt();
    }

    public static void A19(PrintWriter printWriter, int i) {
        printWriter.print(Integer.toHexString(i));
    }

    @NeverInline
    public static void A1A(Object obj) throws IOException {
        AbstractC20550q5.A00(obj.toString());
    }

    public static void A1B(Object obj, long j, Map map) {
        map.put(obj, Long.valueOf(j));
    }

    public static void A1C(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    @NeverInline
    public static void A1D(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj.getClass());
    }

    public static void A1E(Object obj, AbstractMap abstractMap, int i) {
        abstractMap.put(obj, Integer.valueOf(i));
    }

    @NeverInline
    public static void A1F(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    @NeverInline
    public static void A1H(StringBuilder sb, Object obj) {
        sb.append(obj.toString());
    }

    @NeverInline
    public static void A1I(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("\n");
    }

    @NeverInline
    public static void A1J(AbstractCollection abstractCollection, int i) {
        abstractCollection.add(Integer.valueOf(i));
    }

    public static void A1K(ReadWriteLock readWriteLock) {
        readWriteLock.readLock().unlock();
    }

    public static void A1L(ReentrantReadWriteLock reentrantReadWriteLock) {
        reentrantReadWriteLock.writeLock().unlock();
    }

    public static void A1M(ReentrantReadWriteLock reentrantReadWriteLock) {
        reentrantReadWriteLock.readLock().unlock();
    }

    public static boolean A1Q(Uri uri, String str) {
        return str.equals(uri.getScheme());
    }

    @NeverInline
    public static boolean A1W(String str, Intent intent) {
        return str.equals(intent.getAction());
    }

    @NeverInline
    public static boolean A1X(Throwable th) {
        return th.getCause() instanceof DeadObjectException;
    }

    @NeverInline
    public static InterfaceC21510rm[] A1Y(AtomicReference atomicReference) {
        return (InterfaceC21510rm[]) atomicReference.get();
    }

    public static Object[] A1Z(int i) {
        return new Object[]{Integer.valueOf(i)};
    }

    public static Object[] A1a(Object obj, int i) {
        return new Object[]{obj, Integer.valueOf(i)};
    }

    public static String[] A1b(AbstractCollection abstractCollection) {
        return (String[]) abstractCollection.toArray(new String[abstractCollection.size()]);
    }
}
