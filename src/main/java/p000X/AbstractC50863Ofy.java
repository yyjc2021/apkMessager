package p000X;

import android.hardware.camera2.CaptureRequest;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfigBuilder;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfigBuilder;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ofy */
/* loaded from: classes10.dex */
public abstract class AbstractC50863Ofy {
    public static double A00(double d, double d2) {
        return Math.abs(d - d2);
    }

    public static double A01(Object obj) {
        return ((Number) obj).doubleValue();
    }

    public static float A02(float f, float f2, float f3, int i) {
        if (i != 0) {
            return (f - f2) / f3;
        }
        return 0.0f;
    }

    public static int A03(float f, float f2) {
        return Math.round(f / f2);
    }

    public static int A04(int i) {
        return (i & 267386880) >>> 20;
    }

    public static int A05(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static int A06(int i, int i2, int i3) {
        return i3 | ((i & 8191) << i2);
    }

    public static int A07(int i, int i2, int i3) {
        return Math.min(i3, i - i2);
    }

    public static int A08(int i, byte[] bArr, int i2, int i3) {
        bArr[i2] = (byte) i;
        return i3 + 1;
    }

    public static int A09(long j, long j2) {
        return (int) Math.min(j, j2);
    }

    public static int A0A(C6OJ c6oj, int i) {
        c6oj.A0Y(i);
        return c6oj.A0G();
    }

    public static int A0B(C6OJ c6oj, int i) {
        c6oj.A0Y(i);
        return c6oj.A0B();
    }

    public static int A0C(ImmutableList.Builder builder, Object obj, int i) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add(obj);
        return i + 1;
    }

    public static int A0D(Number number) {
        C24750yX.A0F(number);
        return number.intValue();
    }

    public static int A0E(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public static int A0F(List list) {
        C24750yX.A0C(list);
        return list.size();
    }

    public static int A0G(int[] iArr) {
        return iArr[0];
    }

    public static long A0H(int i) {
        return i & 1048575;
    }

    public static long A0I(long j) {
        return SystemClock.elapsedRealtime() - j;
    }

    public static long A0J(long j) {
        return System.nanoTime() - j;
    }

    public static long A0K(long j) {
        return System.currentTimeMillis() - j;
    }

    public static Looper A0L(HandlerThread handlerThread) {
        handlerThread.start();
        return handlerThread.getLooper();
    }

    public static C133136No A0M() {
        return new C133136No();
    }

    public static C133136No A0N(C132756Mc c132756Mc) {
        return new C133136No(c132756Mc);
    }

    public static C132756Mc A0O(C133136No c133136No) {
        return new C132756Mc(c133136No);
    }

    public static C132756Mc A0P(C133136No c133136No, String str) {
        c133136No.A02(str);
        return new C132756Mc(c133136No);
    }

    public static C6OJ A0Q() {
        return new C6OJ();
    }

    public static C6OJ A0R(int i) {
        return new C6OJ(i);
    }

    public static C54193Qy1 A0S(Iterator it) {
        return (C54193Qy1) it.next();
    }

    public static InspirationZoomCropParams A0T(Parcel parcel) {
        return (InspirationZoomCropParams) InspirationZoomCropParams.CREATOR.createFromParcel(parcel);
    }

    public static C8F9 A0U() {
        return new C8F9();
    }

    public static InterfaceC56032Rue A0V(Iterator it) {
        return (InterfaceC56032Rue) it.next();
    }

    public static C52891PvD A0W(Iterator it) {
        return (C52891PvD) it.next();
    }

    public static HeraContext A0X(HeraCallEngineConfigBuilder heraCallEngineConfigBuilder, Object obj) {
        C24750yX.A0G(obj, 0);
        return heraCallEngineConfigBuilder.heraContext;
    }

    public static HeraContext A0Y(HeraHostConfigBuilder heraHostConfigBuilder, Object obj) {
        C24750yX.A0G(obj, 0);
        return heraHostConfigBuilder.heraContext;
    }

    public static QXX A0Z(Iterator it) {
        return (QXX) it.next();
    }

    public static QXX A0a(List list, int i) {
        return (QXX) list.get(i);
    }

    public static AbstractC54000QlN A0b(Iterator it) {
        return (AbstractC54000QlN) it.next();
    }

    public static EOFException A0c() {
        return new EOFException();
    }

    public static CharSequence A0d(List list, int i) {
        return (CharSequence) list.get(i);
    }

    public static IllegalArgumentException A0e() {
        return new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static IllegalArgumentException A0f() {
        return new IllegalArgumentException();
    }

    public static IllegalStateException A0g() {
        return new IllegalStateException();
    }

    public static IllegalStateException A0h(String str, Throwable th) {
        return new IllegalStateException(str, th);
    }

    public static NullPointerException A0i() {
        return new NullPointerException("addInt");
    }

    public static Number A0j(Object obj, AbstractMap abstractMap) {
        return (Number) abstractMap.get(obj);
    }

    public static NumberFormatException A0k(String str) {
        return new NumberFormatException(str);
    }

    public static Object A0l(C53393QFe c53393QFe, AbstractC53883Qhv abstractC53883Qhv) {
        Object objA05 = abstractC53883Qhv.A05(c53393QFe);
        C06D.A02(objA05);
        return objA05;
    }

    public static Object A0m(C51991PRg c51991PRg) {
        return c51991PRg.A02[c51991PRg.A00 - 1];
    }

    public static Object A0n(AbstractList abstractList, int i) {
        Object obj = abstractList.get(i);
        C24750yX.A0C(obj);
        return obj;
    }

    public static Object A0o(AbstractMap abstractMap, int i) {
        return abstractMap.get(Integer.valueOf(i));
    }

    public static RuntimeException A0p() {
        return new RuntimeException("nativeRef is zero");
    }

    public static String A0q(MediaFormat mediaFormat) {
        return mediaFormat.getString("mime");
    }

    public static String A0r(C6PD c6pd) {
        if (c6pd != null) {
            return c6pd.f385id;
        }
        return null;
    }

    public static String A0s(File file) {
        String path = file.getPath();
        C24750yX.A0C(path);
        return path;
    }

    public static String A0t(Class cls) {
        Map map = C08O.A03;
        return AbstractC069208n.A00(cls);
    }

    public static String A0u(StringBuilder sb, long j) {
        sb.append(j);
        return sb.toString();
    }

    public static String A0v(Charset charset, byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, charset);
    }

    public static String A0w(Matcher matcher, int i) {
        String strGroup = matcher.group(i);
        AbstractC116205dI.A01(strGroup);
        return strGroup;
    }

    public static Thread A0x(Handler handler) {
        return handler.getLooper().getThread();
    }

    public static ByteBuffer A0y(ByteBuffer byteBuffer, int i) {
        byteBuffer.limit(i);
        return byteBuffer.slice();
    }

    public static GeneralSecurityException A0z() {
        return new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    }

    public static AbstractMap A10(Object obj, AbstractMap abstractMap) {
        return (AbstractMap) abstractMap.get(obj);
    }

    public static ArrayDeque A11() {
        return new ArrayDeque();
    }

    public static HashMap A12(Map map) {
        return new HashMap(map);
    }

    public static List A13(C53392QFd c53392QFd, QYE qye) {
        return (List) qye.A02(c53392QFd);
    }

    public static List A14(Object obj, AbstractMap abstractMap) {
        return (List) abstractMap.get(obj);
    }

    public static ConcurrentHashMap A15() {
        return new ConcurrentHashMap();
    }

    public static CopyOnWriteArrayList A16() {
        return new CopyOnWriteArrayList();
    }

    public static CountDownLatch A17() {
        return new CountDownLatch(1);
    }

    public static AtomicInteger A18(int i) {
        return new AtomicInteger(i);
    }

    public static AtomicReference A19(Object obj) {
        return new AtomicReference(obj);
    }

    public static Logger A1A(Class cls) {
        return Logger.getLogger(cls.getName());
    }

    public static void A1B() {
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    public static void A1C(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
    }

    public static void A1D(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i & 63) | 128);
    }

    public static void A1E(long j, List list) {
        list.add(Long.valueOf(j));
    }

    public static void A1F(CaptureRequest.Builder builder, CaptureRequest.Key key, int i) {
        builder.set(key, Integer.valueOf(i));
    }

    public static void A1G(EGLDisplay eGLDisplay) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
    }

    public static void A1H(Handler handler, int i) {
        handler.obtainMessage(i).sendToTarget();
    }

    public static void A1I(Handler handler, C118835ih c118835ih, Object obj, int i) {
        C118835ih.A02(handler.obtainMessage(i, obj), c118835ih);
    }

    public static void A1J(Parcel parcel, AbstractCollection abstractCollection) {
        abstractCollection.add(parcel.readString());
    }

    public static void A1K(A16 a16, String str) {
        a16.A05.A01(str);
    }

    public static void A1L(ValueMapFilterModel valueMapFilterModel, String str, float f) {
        valueMapFilterModel.A04(str, Float.valueOf(f));
    }

    public static void A1M(C4HE c4he, AbstractC38111ku abstractC38111ku, String str, Object[] objArr) {
        c4he.A0C(abstractC38111ku, String.format(str, objArr));
        throw C0RU.createAndThrow();
    }

    public static void A1N(Object obj) {
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
    }

    public static void A1O(Object obj, int i) {
        ((C6LR) obj).A00.sendEmptyMessage(i);
    }

    public static void A1P(Object obj, String str, String str2) {
        AbstractC19000nL.A04(str, str2, obj);
    }

    public static void A1Q(String str) {
        AbstractC56314S0i.A02(str, new Object[0]);
    }

    public static void A1R(String str, String str2, String str3) {
        Log.e(str3, AbstractC10760Rg.A0Z(str, str2));
    }

    public static void A1S(AbstractCollection abstractCollection, float f) {
        abstractCollection.add(Float.valueOf(f));
    }

    public static boolean A1T(AbstractCollection abstractCollection) {
        return !abstractCollection.isEmpty();
    }

    public static boolean A1U(Map map, int i) {
        return map.containsKey(Integer.valueOf(i));
    }

    public static boolean A1V(AtomicBoolean atomicBoolean) {
        return atomicBoolean.getAndSet(true);
    }

    public static byte[] A1W(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static byte[] A1X(List list, int i) {
        return (byte[]) list.get(i);
    }

    public static float[] A1Y() {
        return new float[16];
    }

    public static Object[] A1Z(Object obj, long j) {
        return new Object[]{obj, Long.valueOf(j)};
    }

    public static Object[] A1a(Throwable th) {
        return new Object[]{th.getMessage()};
    }

    public static String[] A1b(String str, String str2) {
        return str.split(str2, -1);
    }
}
