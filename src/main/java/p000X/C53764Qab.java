package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocket;

/* renamed from: X.Qab, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53764Qab {
    public static final C53764Qab A04;
    public static final C53764Qab A05;
    public static final C53764Qab A06;
    public static final C53764Qab A07;
    public static final C53887Qi2[] A08;
    public static final C53887Qi2[] A09;
    public final boolean A00;
    public final boolean A01;
    public final String[] A02;
    public final String[] A03;

    static {
        C53887Qi2 c53887Qi2 = C53887Qi2.A04;
        C53887Qi2 c53887Qi22 = C53887Qi2.A05;
        C53887Qi2 c53887Qi23 = C53887Qi2.A06;
        C53887Qi2 c53887Qi24 = C53887Qi2.A0i;
        C53887Qi2 c53887Qi25 = C53887Qi2.A0v;
        C53887Qi2 c53887Qi26 = C53887Qi2.A0l;
        C53887Qi2 c53887Qi27 = C53887Qi2.A0y;
        C53887Qi2 c53887Qi28 = C53887Qi2.A0m;
        C53887Qi2 c53887Qi29 = C53887Qi2.A0z;
        C53887Qi2[] c53887Qi2Arr = {c53887Qi2, c53887Qi22, c53887Qi23, c53887Qi24, c53887Qi25, c53887Qi26, c53887Qi27, c53887Qi28, c53887Qi29};
        A09 = c53887Qi2Arr;
        C53887Qi2[] c53887Qi2Arr2 = {c53887Qi2, c53887Qi22, c53887Qi23, c53887Qi24, c53887Qi25, c53887Qi26, c53887Qi27, c53887Qi28, c53887Qi29, C53887Qi2.A0t, C53887Qi2.A0w, C53887Qi2.A1k, C53887Qi2.A1n, C53887Qi2.A1i, C53887Qi2.A1l, C53887Qi2.A1h};
        A08 = c53887Qi2Arr2;
        C52880Pv1 c52880Pv1 = new C52880Pv1();
        c52880Pv1.A01 = true;
        c52880Pv1.A02(c53887Qi2Arr);
        EnumC52237Phh enumC52237Phh = EnumC52237Phh.TLS_1_3;
        EnumC52237Phh enumC52237Phh2 = EnumC52237Phh.TLS_1_2;
        c52880Pv1.A03(enumC52237Phh, enumC52237Phh2);
        if (!c52880Pv1.A01) {
            throw AnonymousClass001.A0P("no TLS extensions for cleartext connections");
        }
        c52880Pv1.A00 = true;
        A07 = new C53764Qab(c52880Pv1);
        C52880Pv1 c52880Pv12 = new C52880Pv1();
        c52880Pv12.A01 = true;
        c52880Pv12.A02(c53887Qi2Arr2);
        c52880Pv12.A03(enumC52237Phh, enumC52237Phh2);
        if (!c52880Pv12.A01) {
            throw AnonymousClass001.A0P("no TLS extensions for cleartext connections");
        }
        c52880Pv12.A00 = true;
        A06 = new C53764Qab(c52880Pv12);
        C52880Pv1 c52880Pv13 = new C52880Pv1();
        c52880Pv13.A01 = true;
        c52880Pv13.A02(c53887Qi2Arr2);
        c52880Pv13.A03(enumC52237Phh, enumC52237Phh2, EnumC52237Phh.TLS_1_1, EnumC52237Phh.TLS_1_0);
        if (!c52880Pv13.A01) {
            throw AnonymousClass001.A0P("no TLS extensions for cleartext connections");
        }
        c52880Pv13.A00 = true;
        A05 = new C53764Qab(c52880Pv13);
        C52880Pv1 c52880Pv14 = new C52880Pv1();
        c52880Pv14.A01 = false;
        A04 = new C53764Qab(c52880Pv14);
    }

    public C53764Qab(C52880Pv1 c52880Pv1) {
        this.A01 = c52880Pv1.A01;
        this.A02 = c52880Pv1.A02;
        this.A03 = c52880Pv1.A03;
        this.A00 = c52880Pv1.A00;
    }

    public boolean A00(SSLSocket sSLSocket) {
        int length;
        int length2;
        int length3;
        int length4;
        if (!this.A01) {
            return false;
        }
        String[] strArr = this.A03;
        if (strArr != null) {
            Comparator comparator = AbstractC54088QoN.A01;
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            if (enabledProtocols == null || (length3 = strArr.length) == 0 || (length4 = enabledProtocols.length) == 0) {
                return false;
            }
            int i = 0;
            do {
                String str = strArr[i];
                int i2 = 0;
                while (comparator.compare(str, enabledProtocols[i2]) != 0) {
                    i2++;
                    if (i2 >= length4) {
                        i++;
                    }
                }
            } while (i < length3);
            return false;
        }
        String[] strArr2 = this.A02;
        if (strArr2 != null) {
            Comparator comparator2 = C53887Qi2.A01;
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            byte[] bArr = AbstractC54088QoN.A07;
            if (enabledCipherSuites == null || (length = strArr2.length) == 0 || (length2 = enabledCipherSuites.length) == 0) {
                return false;
            }
            int i3 = 0;
            do {
                String str2 = strArr2[i3];
                int i4 = 0;
                while (comparator2.compare(str2, enabledCipherSuites[i4]) != 0) {
                    i4++;
                    if (i4 >= length2) {
                        i3++;
                    }
                }
            } while (i3 < length);
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C53764Qab) {
            if (obj != this) {
                C53764Qab c53764Qab = (C53764Qab) obj;
                boolean z = this.A01;
                if (z != c53764Qab.A01 || (z && (!Arrays.equals(this.A02, c53764Qab.A02) || !Arrays.equals(this.A03, c53764Qab.A03) || this.A00 != c53764Qab.A00))) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (!this.A01) {
            return 17;
        }
        return (!this.A00 ? 1 : 0) + ((((527 + Arrays.hashCode(this.A02)) * 31) + Arrays.hashCode(this.A03)) * 31);
    }

    public String toString() {
        List listUnmodifiableList;
        List listUnmodifiableList2;
        if (!this.A01) {
            return "ConnectionSpec()";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConnectionSpec(cipherSuites=");
        String[] strArr = this.A02;
        if (strArr != null) {
            Map map = C53887Qi2.A1x;
            ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
            for (String str : strArr) {
                arrayListA0u.add(C53887Qi2.A01(str));
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayListA0u);
        } else {
            listUnmodifiableList = null;
        }
        sbA0k.append(listUnmodifiableList != null ? listUnmodifiableList.toString() : "[all enabled]");
        sbA0k.append(", tlsVersions=");
        String[] strArr2 = this.A03;
        if (strArr2 != null) {
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(strArr2.length);
            for (String str2 : strArr2) {
                arrayListA0u2.add(EnumC52237Phh.A00(str2));
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayListA0u2);
        } else {
            listUnmodifiableList2 = null;
        }
        sbA0k.append(listUnmodifiableList2 != null ? listUnmodifiableList2.toString() : "[all enabled]");
        sbA0k.append(", supportsTlsExtensions=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
