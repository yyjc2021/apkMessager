package p000X;

import android.util.Log;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import java.io.EOFException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.security.AccessControlException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;
import redex.C$StoreFenceHelper;

/* renamed from: X.QjW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C53944QjW {
    public static final Logger A00;
    public static final C53944QjW A01;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    static {
        C53944QjW c53944QjW;
        C53944QjW c53944QjW2;
        if (!"Dalvik".equals(System.getProperty("java.vm.name"))) {
            String str = null;
            byte[] bArr = AbstractC54088QoN.A07;
            try {
                String property = System.getProperty("okhttp.platform");
                if (property != null) {
                    str = property;
                }
            } catch (AccessControlException unused) {
            }
            if ("conscrypt".equals(str) || "Conscrypt".equals(Security.getProviders()[0].getName())) {
                C53944QjW c53944QjWA01 = C55488Rii.A01();
                c53944QjW2 = c53944QjWA01;
                if (c53944QjWA01 == null) {
                    try {
                        try {
                            Method method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                            Method method2 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                            C55486Rig c55486Rig = new C55486Rig();
                            c55486Rig.A01 = method;
                            c55486Rig.A00 = method2;
                            c53944QjW = c55486Rig;
                        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                            c53944QjW2 = new C53944QjW();
                        }
                    } catch (NoSuchMethodException unused3) {
                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls2 = Class.forName(AbstractC10760Rg.A0Z("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, null);
                        Class<?> cls3 = Class.forName(AbstractC10760Rg.A0Z("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, null);
                        Class<?> cls4 = Class.forName(AbstractC10760Rg.A0Z("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, null);
                        Method method3 = cls.getMethod("put", SSLSocket.class, cls2);
                        Method method4 = cls.getMethod("get", SSLSocket.class);
                        Method method5 = cls.getMethod("remove", SSLSocket.class);
                        C55487Rih c55487Rih = new C55487Rih();
                        c55487Rih.A03 = method3;
                        c55487Rih.A02 = method4;
                        c55487Rih.A04 = method5;
                        c55487Rih.A00 = cls3;
                        c55487Rih.A01 = cls4;
                        c53944QjW = c55487Rih;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53944QjW2 = c53944QjW;
                }
            }
        } else if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            if (C55489Rij.A01() >= 29) {
                Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                c53944QjW2 = new C55485Rif(null, null, null, null, null);
            } else {
                C53944QjW c53944QjWA02 = C55489Rij.A02();
                c53944QjW2 = c53944QjWA02;
                if (c53944QjWA02 == null) {
                    throw AnonymousClass001.A0R("No platform found on Android");
                }
            }
        }
        A01 = c53944QjW2;
        A00 = AbstractC50863Ofy.A1A(RK7.class);
    }

    public static ArrayList A00(List list) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj != PhG.HTTP_1_0) {
                arrayListA0r.add(obj.toString());
            }
        }
        return arrayListA0r;
    }

    public void A03(String str, Throwable th, int i) {
        int iMin;
        if (!(this instanceof C55489Rij)) {
            A00.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
            return;
        }
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = AbstractC10760Rg.A0b(str, Log.getStackTraceString(th), '\n');
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            do {
                iMin = Math.min(iIndexOf, i3 + ProcessErrorMonitorANRDetector.START_DELAY_MS);
                Log.println(i2, "OkHttp", str.substring(i3, iMin));
                i3 = iMin;
            } while (iMin < iIndexOf);
            i3 = iMin + 1;
        }
    }

    public void A04(SSLSocket sSLSocket) {
        if (this instanceof C55487Rih) {
            try {
                ((C55487Rih) this).A04.invoke(null, sSLSocket);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw AbstractC53263Q9p.A00("failed to remove ALPN", e);
            }
        }
    }

    public String A05(SSLSocket sSLSocket) {
        if (this instanceof C55486Rig) {
            try {
                String str = (String) ((C55486Rig) this).A00.invoke(sSLSocket, null);
                if (str != null) {
                    if (!str.equals("")) {
                        return str;
                    }
                }
                return null;
            } catch (IllegalAccessException e) {
                throw AbstractC53263Q9p.A00("failed to get ALPN selected protocol", e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof UnsupportedOperationException) {
                    return null;
                }
                throw AbstractC53263Q9p.A00("failed to get ALPN selected protocol", e2);
            }
        }
        if (this instanceof C55487Rih) {
            try {
                C54998RWg c54998RWg = (C54998RWg) Proxy.getInvocationHandler(((C55487Rih) this).A02.invoke(null, sSLSocket));
                boolean z = c54998RWg.A02;
                if (!z && c54998RWg.A00 == null) {
                    A01.A03("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null, 4);
                    return null;
                }
                if (z) {
                    return null;
                }
                return c54998RWg.A00;
            } catch (IllegalAccessException | InvocationTargetException e3) {
                throw AbstractC53263Q9p.A00("failed to get ALPN selected protocol", e3);
            }
        }
        if (!(this instanceof C55489Rij)) {
            return null;
        }
        C55489Rij c55489Rij = (C55489Rij) this;
        if (!c55489Rij.A00.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) c55489Rij.A01.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw AnonymousClass001.A0J(e4);
        }
    }

    public SSLContext A06() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw AbstractC50863Ofy.A0h("No TLS provider", e);
        }
    }

    public void A07(String str, List list, SSLSocket sSLSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str2;
        if (this instanceof C55486Rig) {
            C55486Rig c55486Rig = (C55486Rig) this;
            try {
                SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                ArrayList arrayListA00 = A00(list);
                c55486Rig.A01.invoke(sSLParameters, arrayListA00.toArray(new String[arrayListA00.size()]));
                sSLSocket.setSSLParameters(sSLParameters);
                return;
            } catch (IllegalAccessException | InvocationTargetException e) {
                e = e;
                str2 = "failed to set SSL parameters";
            }
        } else {
            if (!(this instanceof C55487Rih)) {
                if (this instanceof C55489Rij) {
                    C55489Rij c55489Rij = (C55489Rij) this;
                    if (c55489Rij.A00.isInstance(sSLSocket)) {
                        if (str != null) {
                            try {
                                c55489Rij.A04.invoke(sSLSocket, true);
                                c55489Rij.A03.invoke(sSLSocket, str);
                            } catch (IllegalAccessException | InvocationTargetException e2) {
                                throw AnonymousClass001.A0J(e2);
                            }
                        }
                        Method method = c55489Rij.A02;
                        C5MX c5mx = new C5MX();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            Object obj = list.get(i);
                            if (obj != PhG.HTTP_1_0) {
                                String string = obj.toString();
                                c5mx.DME(string.length());
                                c5mx.A0G(string, 0, string.length());
                            }
                        }
                        try {
                            method.invoke(sSLSocket, c5mx.Ckp(c5mx.A00));
                            return;
                        } catch (EOFException e3) {
                            throw AnonymousClass001.A0J(e3);
                        }
                    }
                    return;
                }
                return;
            }
            C55487Rih c55487Rih = (C55487Rih) this;
            ArrayList arrayListA002 = A00(list);
            try {
                ClassLoader classLoader = C53944QjW.class.getClassLoader();
                Class[] clsArr = {c55487Rih.A00, c55487Rih.A01};
                C54998RWg c54998RWg = new C54998RWg();
                c54998RWg.A01 = arrayListA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c55487Rih.A03.invoke(null, sSLSocket, Proxy.newProxyInstance(classLoader, clsArr, c54998RWg));
                return;
            } catch (IllegalAccessException | InvocationTargetException e4) {
                e = e4;
                str2 = "failed to set ALPN";
            }
        }
        throw AbstractC53263Q9p.A00(str2, e);
    }

    public void A08(SSLSocketFactory sSLSocketFactory) {
    }

    public PlT A09(X509TrustManager x509TrustManager) {
        InterfaceC55777RpD interfaceC55777RpDA0A = A0A(x509TrustManager);
        C55490Rik c55490Rik = new C55490Rik();
        c55490Rik.A00 = interfaceC55777RpDA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55490Rik;
    }

    public InterfaceC55777RpD A0A(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        C55119Raa c55119Raa = new C55119Raa();
        c55119Raa.A00 = C18N.A10();
        for (X509Certificate x509Certificate : acceptedIssuers) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set linkedHashSet = (Set) c55119Raa.A00.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet(1);
                c55119Raa.A00.put(subjectX500Principal, linkedHashSet);
            }
            linkedHashSet.add(x509Certificate);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55119Raa;
    }

    public String toString() {
        return AnonymousClass001.A0X(this);
    }
}
