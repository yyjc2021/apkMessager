package p000X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.util.Pair;
import android.util.Range;
import android.view.WindowManager;
import com.facebook.common.dextricks.Constants;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableSet;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* renamed from: X.Ofz */
/* loaded from: classes10.dex */
public abstract class AbstractC50864Ofz {
    public static char A00(int i) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        return '\u8d65';
    }

    public static float A01(float f, float f2, float f3) {
        return Math.max(f3, Math.min(f, f2));
    }

    public static float A02(List list, int i) {
        return ((Number) list.get(i)).floatValue();
    }

    public static int A03(int i, int i2) {
        return ((i << 28) + (i2 + 112)) >> 30;
    }

    public static int A04(int i, int i2, int i3) {
        return Math.max(i3, Math.min(i, i2));
    }

    public static int A05(Context context) {
        return context.getApplicationContext().checkSelfPermission("android.permission.CAMERA");
    }

    public static int A06(Pair pair) {
        return ((Number) pair.second).intValue();
    }

    public static int A07(Pair pair) {
        return ((Number) pair.first).intValue();
    }

    public static int A08(Range range) {
        return ((Number) range.getUpper()).intValue();
    }

    public static int A09(C53392QFd c53392QFd, QYE qye) {
        return ((Number) qye.A02(c53392QFd)).intValue();
    }

    public static int A0A(JsonReader jsonReader) {
        int i = jsonReader.A03;
        return i == 0 ? jsonReader.A0H() : i;
    }

    public static int A0B(Object obj) {
        C24750yX.A0B(obj);
        return ((Number) obj).intValue();
    }

    public static int A0C(String str, int i, int i2) {
        return Integer.parseInt(str.substring(i, i2).trim());
    }

    public static int A0D(AbstractList abstractList, int i) {
        return ((Number) abstractList.get(i)).intValue();
    }

    public static int A0E(List list) {
        int size = list.size();
        int i = size * 2;
        if (size == 0) {
            return 10;
        }
        return i;
    }

    public static int A0F(Map.Entry entry) {
        return ((Number) entry.getValue()).intValue();
    }

    public static int A0G(Map.Entry entry) {
        return ((Number) entry.getKey()).intValue();
    }

    public static int A0H(Matcher matcher, int i) {
        return Integer.parseInt(matcher.group(i));
    }

    public static int A0I(int[] iArr, boolean[] zArr, int i, int i2, int i3) {
        if (!zArr[i]) {
            return i2;
        }
        int i4 = i2 + 1;
        iArr[i2] = i3;
        return i4;
    }

    public static int A0J(Object[] objArr, Object[] objArr2, int i, int i2) {
        int i3 = i2 + 1;
        objArr2[((i / 3) * 2) + 1] = objArr[i2];
        return i3;
    }

    public static long A0K() {
        return TimeUnit.SECONDS.toNanos(1L);
    }

    public static long A0L(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static long A0M(long j, long j2) {
        return (j + j2) - 1;
    }

    public static long A0N(String str) {
        return new File(str).length();
    }

    public static long A0O(Matcher matcher, int i) {
        String strGroup = matcher.group(i);
        AbstractC116205dI.A01(strGroup);
        return Long.parseLong(strGroup);
    }

    public static long A0P(int[] iArr, int i) {
        return iArr[i + 1] & 1048575;
    }

    public static long A0Q(int[] iArr, int i) {
        return iArr[i + 2] & 1048575;
    }

    public static RectF A0R() {
        return new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static Uri A0S(String str) {
        return Uri.fromFile(new File(str));
    }

    public static GLException A0T(String str, int i) {
        return new GLException(i, AbstractC10760Rg.A0Z(str, Integer.toHexString(i)));
    }

    public static Handler A0U(Handler.Callback callback, Looper looper) {
        if (looper != null) {
            return new Handler(looper, callback);
        }
        return null;
    }

    public static HandlerThread A0V(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        AbstractC11190Tg.A00(handlerThread);
        return handlerThread;
    }

    public static Pair A0W(Object obj, long j) {
        return new Pair(obj, Long.valueOf(j));
    }

    public static WindowManager A0X(Context context) {
        return (WindowManager) context.getSystemService("window");
    }

    public static C152217Ae A0Y(String str, Throwable th) {
        return new C152217Ae(str, th, 1, true);
    }

    public static C6O1 A0Z(C6OB c6ob, C133246Nz c133246Nz) {
        return new C6O1(c133246Nz.A01, c6ob, c133246Nz.A02);
    }

    public static C53992Qki A0a(AbstractC53883Qhv abstractC53883Qhv) {
        return (C53992Qki) abstractC53883Qhv.A05(AbstractC53883Qhv.A0r);
    }

    public static PersistableRect A0b(Parcel parcel) {
        return (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
    }

    public static C6JQ A0c(C118835ih c118835ih) {
        return (C6JQ) c118835ih.A0O.get();
    }

    public static C6JP A0d(C118835ih c118835ih) {
        return (C6JP) c118835ih.A0P.get();
    }

    public static C52891PvD A0e(Collection collection, int i) {
        return (C52891PvD) new ArrayList(collection).get(i);
    }

    public static InterfaceC55988Rtp A0f(Object obj) {
        return C53889Qi4.A00().A01(obj.getClass());
    }

    public static C4GG A0g(Collection collection) {
        return ImmutableSet.A08(collection).iterator();
    }

    public static InterfaceC55997Rtz A0h(Object obj) {
        return QYU.A02.A00(obj.getClass());
    }

    public static QRP A0i(Number number) {
        int iIntValue = number.intValue();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putInt(iIntValue);
        return QRP.A00(byteBufferAllocate.array());
    }

    public static QRP A0j(Number number) {
        int iIntValue = number.intValue();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.putInt(iIntValue);
        return QRP.A00(byteBufferAllocate.array());
    }

    public static TypeAdapter A0k(Gson gson, Type type) {
        return gson.A04(new TypeToken(type));
    }

    public static InterfaceC55989Rtq A0l(Object obj) {
        return C51182Om8.A02.A00(obj.getClass());
    }

    public static IOException A0m(String str, int i) {
        return new IOException(AbstractC10760Rg.A0V(str, i));
    }

    public static IOException A0n(String str, Locale locale, Object[] objArr) {
        return new IOException(String.format(locale, str, objArr));
    }

    public static Double A0o() {
        return Double.valueOf(0.0d);
    }

    public static IllegalArgumentException A0p(String str, String str2, int i, int i2) {
        return new IllegalArgumentException(AbstractC10760Rg.A0C(i, i2, str, str2));
    }

    public static IllegalStateException A0q(Object obj) {
        return new IllegalStateException(obj.toString());
    }

    public static IndexOutOfBoundsException A0r(String str, String str2, int i, int i2) {
        return new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, i2, str, str2));
    }

    public static Long A0s(InterfaceC22337Ajy interfaceC22337Ajy) {
        return Long.valueOf(interfaceC22337Ajy.B6I());
    }

    public static Object A0t(QH2 qh2, Object obj, Object obj2) {
        Object obj3 = qh2.A00.get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public static Object A0u(Class cls) {
        return cls.getConstructor(null).newInstance(null);
    }

    public static Object A0v(String str) {
        return Class.forName(str).getDeclaredConstructor(null).newInstance(null);
    }

    public static Object A0w(AbstractList abstractList) {
        return abstractList.get(abstractList.size() - 1);
    }

    public static Object A0x(Iterator it) {
        return ((Map.Entry) it.next()).getKey();
    }

    public static Object A0y(List list) {
        return list.get(list.size() - 1);
    }

    public static Object A0z(List list) {
        return list.get(list.size() - 1);
    }

    public static Object A10(Field[] fieldArr, int i) throws SecurityException {
        Field field = fieldArr[i];
        field.setAccessible(true);
        return field.get(null);
    }

    public static RuntimeException A11(String str, int i) {
        return new RuntimeException(AbstractC10760Rg.A0V(str, i));
    }

    public static RuntimeException A12(String str, String str2, String str3) {
        return new RuntimeException(AbstractC10760Rg.A0k(str, str2, str3));
    }

    public static String A13(Parcel parcel) {
        String string = parcel.readString();
        return string == null ? "" : string;
    }

    public static String A14(Class cls, String str) {
        return AbstractC10760Rg.A0Z(str, cls.getName());
    }

    public static String A15(Object obj, StringBuilder sb) {
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    public static String A16(String str, String str2) {
        String strA0Z = AbstractC10760Rg.A0Z(str, str2);
        C24750yX.A0G(strA0Z, 1);
        return strA0Z;
    }

    public static String A17(String str, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(z);
        return sb.toString();
    }

    public static StringBuilder A18(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return new StringBuilder();
    }

    public static GeneralSecurityException A19(String str, int i) {
        return new GeneralSecurityException(AbstractC10760Rg.A0V(str, i));
    }

    public static GeneralSecurityException A1A(String str, Object[] objArr) {
        return new GeneralSecurityException(String.format(str, objArr));
    }

    public static InvalidAlgorithmParameterException A1B(String str, Object[] objArr) {
        return new InvalidAlgorithmParameterException(String.format(str, objArr));
    }

    public static ArrayList A1C(List list, int i) {
        return new ArrayList(list.size() + i);
    }

    public static Iterator A1D(AbstractMap abstractMap) {
        Collection collectionValues = abstractMap.values();
        C24750yX.A0C(collectionValues);
        return collectionValues.iterator();
    }

    public static Iterator A1E(Collection collection) {
        return new ArrayList(collection).iterator();
    }

    public static LinkedHashMap A1F(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stream_id", obj);
        return linkedHashMap;
    }

    public static List A1G(Collection collection) {
        return Collections.unmodifiableList(new ArrayList(collection));
    }

    public static List A1H(Object[] objArr, int i) {
        return AbstractC16250gj.A1H(Arrays.copyOf(objArr, i));
    }

    public static void A1I() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
    }

    public static void A1J(int i) {
        GLES20.glDeleteTextures(1, new int[]{i}, 0);
    }

    public static void A1K(Matrix matrix) {
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
    }

    public static void A1L(Paint paint, AbstractC50930OhC abstractC50930OhC) {
        if (abstractC50930OhC != null) {
            paint.setColorFilter((ColorFilter) abstractC50930OhC.A06());
        }
    }

    public static void A1M(C62112rg c62112rg, long j) {
        c62112rg.A6X(TraceFieldType.VideoId, Long.valueOf(j));
    }

    public static void A1N(C53996QlE c53996QlE, long j) {
        c53996QlE.A02(System.nanoTime() - j);
    }

    public static void A1O(C6IC c6ic, String str, String str2) {
        c6ic.A0A(new C197789Va(str, str2));
    }

    public static void A1P(QYN qyn, Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        qyn.A00(Collections.unmodifiableMap(abstractMap));
    }

    public static void A1Q(String str) {
        C18960nH.A0H("lam:LinkedAppManager", str, null);
    }

    public static void A1R(String str, String str2, StringBuilder sb, int i) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
    }

    public static void A1S(StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(";");
        }
    }

    public static void A1T(StringBuilder sb, Object obj) {
        sb.append(obj);
        sb.append(", ");
    }

    public static void A1U(Buffer buffer, int i) {
        buffer.position(buffer.position() + i);
    }

    public static void A1V(Charset charset, List list, byte[] bArr, int i, int i2) {
        list.add(new String(bArr, i, i2, charset));
    }

    public static void A1W(Map.Entry entry, Map map) {
        map.put(entry.getValue(), entry.getKey());
    }

    public static boolean A1X(int i) {
        return i != 0;
    }

    public static boolean A1Y(int i, List list) {
        return list.contains(Integer.valueOf(i));
    }

    public static boolean A1Z(QHj qHj, InterfaceC56101Rvr interfaceC56101Rvr) {
        return ((Boolean) interfaceC56101Rvr.AWK(qHj)).booleanValue();
    }

    public static boolean A1a(C53392QFd c53392QFd, QYE qye) {
        return ((Boolean) qye.A02(c53392QFd)).booleanValue();
    }

    public static int[] A1b(CameraCharacteristics.Key key, CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(key);
        return iArr == null ? AbstractC54091QoY.A00 : iArr;
    }
}
