package p000X;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: X.RYd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55040RYd implements HostnameVerifier {
    public static final C55040RYd A00 = new C55040RYd();

    public static List A00(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Number number;
        Object obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (number = (Number) C18N.A0p(list)) != null && number.intValue() == i && (obj = list.get(1)) != null) {
                    arrayListA0t.add(obj);
                }
            }
            return arrayListA0t;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public boolean A01(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        int length;
        int length2;
        if (C18O.A1V(str, AbstractC54088QoN.A03)) {
            List listA00 = A00(x509Certificate, 7);
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                if (!str.equalsIgnoreCase(C18N.A0w(listA00, i))) {
                }
            }
            return false;
        }
        Locale locale = Locale.US;
        String lowerCase = str.toLowerCase(locale);
        Iterator it = A00(x509Certificate, 2).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String strA0M = lowerCase;
            if (lowerCase != null && lowerCase.length() != 0 && !lowerCase.startsWith(".") && !lowerCase.endsWith("..") && strA0h != null && strA0h.length() != 0 && !strA0h.startsWith(".") && !strA0h.endsWith("..")) {
                if (!lowerCase.endsWith(".")) {
                    strA0M = AbstractC10760Rg.A0M(lowerCase, '.');
                }
                if (!strA0h.endsWith(".")) {
                    strA0h = AbstractC10760Rg.A0M(strA0h, '.');
                }
                String lowerCase2 = strA0h.toLowerCase(locale);
                if (lowerCase2.contains("*")) {
                    if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(42, 1) == -1 && (length = strA0M.length()) >= lowerCase2.length() && !"*.".equals(lowerCase2)) {
                        String strSubstring = lowerCase2.substring(1);
                        if (!strA0M.endsWith(strSubstring) || ((length2 = length - strSubstring.length()) > 0 && strA0M.lastIndexOf(46, length2 - 1) != -1)) {
                        }
                    }
                } else if (strA0M.equals(lowerCase2)) {
                }
            }
        }
        return false;
        return true;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return A01(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
