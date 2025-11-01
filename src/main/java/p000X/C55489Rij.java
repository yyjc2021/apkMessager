package p000X;

import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rij */
/* loaded from: classes10.dex */
public class C55489Rij extends C53944QjW {
    public final Class A00;
    public final Method A01;
    public final Method A02;
    public final Method A03;
    public final Method A04;
    public final C52572Ppf A05;

    public C55489Rij(Class cls, Method method, Method method2, Method method3, Method method4) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method5;
        Method method6;
        Method method7 = null;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method8 = cls2.getMethod("get", null);
            method6 = cls2.getMethod("open", String.class);
            method5 = cls2.getMethod("warnIfOpen", null);
            method7 = method8;
        } catch (Exception unused) {
            method5 = method7;
            method6 = method7;
        }
        C52572Ppf c52572Ppf = new C52572Ppf();
        c52572Ppf.A00 = method7;
        c52572Ppf.A01 = method6;
        c52572Ppf.A02 = method5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c52572Ppf;
        this.A00 = cls;
        this.A04 = method;
        this.A03 = method2;
        this.A01 = method3;
        this.A02 = method4;
    }

    public static int A01() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    public static C55489Rij A02() throws ClassNotFoundException {
        if (!"Dalvik".equals(System.getProperty("java.vm.name"))) {
            return null;
        }
        try {
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            try {
                return new C55489Rij(cls, cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls.getMethod("setHostname", String.class), cls.getMethod("getAlpnSelectedProtocol", null), cls.getMethod("setAlpnProtocols", byte[].class));
            } catch (NoSuchMethodException unused) {
                throw C18O.A0V("Expected Android API level 21+ but was ", Build.VERSION.SDK_INT);
            }
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // p000X.C53944QjW
    public PlT A09(X509TrustManager x509TrustManager) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            Object objNewInstance = cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager);
            Method method = cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class);
            C55491Ril c55491Ril = new C55491Ril();
            c55491Ril.A00 = objNewInstance;
            c55491Ril.A01 = method;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c55491Ril;
        } catch (Exception unused) {
            return super.A09(x509TrustManager);
        }
    }

    @Override // p000X.C53944QjW
    public InterfaceC55777RpD A0A(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            C55120Rab c55120Rab = new C55120Rab();
            c55120Rab.A00 = declaredMethod;
            c55120Rab.A01 = x509TrustManager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c55120Rab;
        } catch (NoSuchMethodException unused) {
            return super.A0A(x509TrustManager);
        }
    }
}
