package p000X;

import java.util.Comparator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qi2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53887Qi2 {
    public String A00;
    public static final Comparator A01 = new C50913Ogt(25);
    public static final Map A1x = C18N.A10();
    public static final C53887Qi2 A1r = A00("SSL_RSA_WITH_NULL_MD5");
    public static final C53887Qi2 A1s = A00("SSL_RSA_WITH_NULL_SHA");
    public static final C53887Qi2 A1g = A00("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
    public static final C53887Qi2 A1u = A00("SSL_RSA_WITH_RC4_128_MD5");
    public static final C53887Qi2 A1v = A00("SSL_RSA_WITH_RC4_128_SHA");
    public static final C53887Qi2 A1f = A00("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
    public static final C53887Qi2 A1q = A00("SSL_RSA_WITH_DES_CBC_SHA");
    public static final C53887Qi2 A1h = A00("SSL_RSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A07 = A00("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
    public static final C53887Qi2 A0H = A00("SSL_DHE_DSS_WITH_DES_CBC_SHA");
    public static final C53887Qi2 A08 = A00("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A0I = A00("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
    public static final C53887Qi2 A0T = A00("SSL_DHE_RSA_WITH_DES_CBC_SHA");
    public static final C53887Qi2 A0J = A00("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A0V = A00("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
    public static final C53887Qi2 A0e = A00("SSL_DH_anon_WITH_RC4_128_MD5");
    public static final C53887Qi2 A0U = A00("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
    public static final C53887Qi2 A0d = A00("SSL_DH_anon_WITH_DES_CBC_SHA");
    public static final C53887Qi2 A0W = A00("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A1Y = A00("TLS_KRB5_WITH_DES_CBC_SHA");
    public static final C53887Qi2 A1W = A00("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A1a = A00("TLS_KRB5_WITH_RC4_128_SHA");
    public static final C53887Qi2 A1X = A00("TLS_KRB5_WITH_DES_CBC_MD5");
    public static final C53887Qi2 A1V = A00("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
    public static final C53887Qi2 A1Z = A00("TLS_KRB5_WITH_RC4_128_MD5");
    public static final C53887Qi2 A1S = A00("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
    public static final C53887Qi2 A1U = A00("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
    public static final C53887Qi2 A1R = A00("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
    public static final C53887Qi2 A1T = A00("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
    public static final C53887Qi2 A1i = A00("TLS_RSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A09 = A00("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A0K = A00("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A0X = A00("TLS_DH_anon_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A1l = A00("TLS_RSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0C = A00("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0N = A00("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0a = A00("TLS_DH_anon_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A1t = A00("TLS_RSA_WITH_NULL_SHA256");
    public static final C53887Qi2 A1j = A00("TLS_RSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A1m = A00("TLS_RSA_WITH_AES_256_CBC_SHA256");
    public static final C53887Qi2 A0A = A00("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A1o = A00("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
    public static final C53887Qi2 A0F = A00("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
    public static final C53887Qi2 A0Q = A00("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
    public static final C53887Qi2 A0L = A00("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A0D = A00("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
    public static final C53887Qi2 A0O = A00("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
    public static final C53887Qi2 A0Y = A00("TLS_DH_anon_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A0b = A00("TLS_DH_anon_WITH_AES_256_CBC_SHA256");
    public static final C53887Qi2 A1p = A00("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
    public static final C53887Qi2 A0G = A00("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
    public static final C53887Qi2 A0R = A00("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
    public static final C53887Qi2 A1e = A00("TLS_PSK_WITH_RC4_128_SHA");
    public static final C53887Qi2 A1b = A00("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A1c = A00("TLS_PSK_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A1d = A00("TLS_PSK_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A1w = A00("TLS_RSA_WITH_SEED_CBC_SHA");
    public static final C53887Qi2 A1k = A00("TLS_RSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A1n = A00("TLS_RSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A0M = A00("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A0P = A00("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A0B = A00("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A0E = A00("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A0Z = A00("TLS_DH_anon_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A0c = A00("TLS_DH_anon_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A1P = A00("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
    public static final C53887Qi2 A1Q = A00("TLS_FALLBACK_SCSV");
    public static final C53887Qi2 A19 = A00("TLS_ECDH_ECDSA_WITH_NULL_SHA");
    public static final C53887Qi2 A1A = A00("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
    public static final C53887Qi2 A12 = A00("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A13 = A00("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A16 = A00("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0n = A00("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
    public static final C53887Qi2 A0o = A00("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
    public static final C53887Qi2 A0f = A00("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A0g = A00("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A0j = A00("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A1I = A00("TLS_ECDH_RSA_WITH_NULL_SHA");
    public static final C53887Qi2 A1J = A00("TLS_ECDH_RSA_WITH_RC4_128_SHA");
    public static final C53887Qi2 A1B = A00("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A1C = A00("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A1F = A00("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A10 = A00("TLS_ECDHE_RSA_WITH_NULL_SHA");
    public static final C53887Qi2 A11 = A00("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
    public static final C53887Qi2 A0s = A00("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A0t = A00("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A0w = A00("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A1N = A00("TLS_ECDH_anon_WITH_NULL_SHA");
    public static final C53887Qi2 A1O = A00("TLS_ECDH_anon_WITH_RC4_128_SHA");
    public static final C53887Qi2 A1K = A00("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
    public static final C53887Qi2 A1L = A00("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A1M = A00("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0h = A00("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A0k = A00("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
    public static final C53887Qi2 A14 = A00("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A17 = A00("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
    public static final C53887Qi2 A0u = A00("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A0x = A00("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
    public static final C53887Qi2 A1D = A00("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
    public static final C53887Qi2 A1G = A00("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
    public static final C53887Qi2 A0i = A00("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A0l = A00("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A15 = A00("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A18 = A00("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A0v = A00("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A0y = A00("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A1E = A00("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
    public static final C53887Qi2 A1H = A00("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
    public static final C53887Qi2 A0p = A00("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
    public static final C53887Qi2 A0q = A00("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
    public static final C53887Qi2 A0z = A00("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
    public static final C53887Qi2 A0m = A00("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
    public static final C53887Qi2 A0S = A00("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
    public static final C53887Qi2 A0r = A00("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
    public static final C53887Qi2 A04 = A00("TLS_AES_128_GCM_SHA256");
    public static final C53887Qi2 A05 = A00("TLS_AES_256_GCM_SHA384");
    public static final C53887Qi2 A06 = A00("TLS_CHACHA20_POLY1305_SHA256");
    public static final C53887Qi2 A03 = A00("TLS_AES_128_CCM_SHA256");
    public static final C53887Qi2 A02 = A00("TLS_AES_128_CCM_8_SHA256");

    public static C53887Qi2 A00(String str) {
        C53887Qi2 c53887Qi2 = new C53887Qi2();
        c53887Qi2.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A1x.put(str, c53887Qi2);
        return c53887Qi2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[Catch: all -> 0x0052, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000d, B:8:0x0019, B:9:0x0024, B:10:0x0028, B:12:0x0030, B:17:0x004d, B:13:0x0038, B:15:0x003e), top: B:23:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized C53887Qi2 A01(String str) {
        C53887Qi2 c53887Qi2;
        StringBuilder sbA0n;
        Map map = A1x;
        c53887Qi2 = (C53887Qi2) map.get(str);
        if (c53887Qi2 == null) {
            String string = str;
            if (str.startsWith("TLS_")) {
                sbA0n = AnonymousClass001.A0n("SSL_");
                sbA0n.append(str.substring(4));
            } else {
                if (str.startsWith("SSL_")) {
                    sbA0n = AnonymousClass001.A0n("TLS_");
                    sbA0n.append(str.substring(4));
                }
                c53887Qi2 = (C53887Qi2) map.get(string);
                if (c53887Qi2 == null) {
                    c53887Qi2 = new C53887Qi2();
                    c53887Qi2.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                map.put(str, c53887Qi2);
            }
            string = sbA0n.toString();
            c53887Qi2 = (C53887Qi2) map.get(string);
            if (c53887Qi2 == null) {
            }
            map.put(str, c53887Qi2);
        }
        return c53887Qi2;
    }

    public String toString() {
        return this.A00;
    }
}
