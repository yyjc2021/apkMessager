package p000X;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.net.ProtocolException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* renamed from: X.002 */
/* loaded from: classes.dex */
public abstract class AnonymousClass002 {
    public static int A04(int[] iArr, int i, int i2, int i3) {
        return i3 + iArr[(i ^ i2) >>> 4];
    }

    public static String A08(String str, Object[] objArr) {
        return String.format(null, str, objArr);
    }

    public static Field A0C(EnumC17120jf enumC17120jf, Class cls, Class cls2, String str) throws SecurityException {
        Field fieldA07 = C17140ji.A07(enumC17120jf, cls, cls2, str);
        if (fieldA07 != null) {
            fieldA07.setAccessible(true);
        }
        return fieldA07;
    }

    public static void A0F(OutputStream outputStream, int i) throws IOException {
        outputStream.write(new byte[]{(byte) i}, 0, 1);
    }

    public static int A00(long j) {
        return ((int) (j ^ (j >>> 32))) * 31;
    }

    public static int A01(long j, int i) {
        return (i + ((int) (j ^ (j >>> 32)))) * 31;
    }

    public static int A02(long j, int i) {
        return i + ((int) (j ^ (j >>> 32)));
    }

    public static Throwable A0A(Throwable th) {
        return new NoClassDefFoundError().initCause(th);
    }

    public static UnsupportedOperationException A0B() {
        return new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NeverInline
    public static void A0E(C20680qL c20680qL, int i, long j) {
        if (i != 0) {
            c20680qL.A02("<T");
            c20680qL.A02(Long.toString(j));
            c20680qL.A02(">");
        }
    }

    public static void A0H(AbstractMap abstractMap) {
        abstractMap.put(Byte.TYPE, "B");
        abstractMap.put(Character.TYPE, "C");
        abstractMap.put(Short.TYPE, "S");
        abstractMap.put(Integer.TYPE, "I");
        abstractMap.put(Long.TYPE, "J");
        abstractMap.put(Float.TYPE, "F");
        abstractMap.put(Double.TYPE, "D");
    }

    public static void A0I(CountDownLatch countDownLatch) throws InterruptedException {
        countDownLatch.await(5L, TimeUnit.SECONDS);
    }

    public static int A03(Object obj, int i) {
        return (i + obj.hashCode()) * 31;
    }

    @NeverInline
    public static IllegalArgumentException A05(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        return new IllegalArgumentException(sb.toString());
    }

    @NeverInline
    public static Long A06() {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static Object A07(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static String A09(StringBuilder sb, long j) {
        sb.append(j);
        sb.append('}');
        return sb.toString();
    }

    public static void A0D(Context context, String str, StringBuilder sb) {
        sb.append(str);
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return;
        }
        sb.append('.');
        sb.append(packageName);
    }

    public static void A0G(PrintWriter printWriter, String str, int i) {
        printWriter.print(str);
        printWriter.print("  #");
        printWriter.print(i);
        printWriter.print(": ");
    }

    public static byte[] A0J(String str, HttpsURLConnection httpsURLConnection, SSLContext sSLContext) throws ProtocolException {
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        httpsURLConnection.setConnectTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        httpsURLConnection.setReadTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        httpsURLConnection.setDoOutput(true);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
        return bytes;
    }
}
