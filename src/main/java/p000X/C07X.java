package p000X;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: X.07X */
/* loaded from: classes.dex */
public final class C07X implements HostnameVerifier {
    public final boolean A01(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        int length;
        int length2;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(x509Certificate, 1);
        if (C0FT.A00.A08(str)) {
            List listA00 = A00(x509Certificate, 7);
            String strA00 = C0FT.A00(str);
            if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
                Iterator it = listA00.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(strA00, C0FT.A00(AnonymousClass001.A0h(it)))) {
                        return true;
                    }
                }
            }
        } else {
            List<String> listA002 = A00(x509Certificate, 2);
            if (C0FT.A02(str)) {
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                str = str.toLowerCase(locale);
                C24750yX.A0C(str);
            }
            if ((listA002 instanceof Collection) && listA002.isEmpty()) {
                return false;
            }
            for (String lowerCase : listA002) {
                String strA0M = str;
                if (str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && lowerCase != null && lowerCase.length() != 0 && !lowerCase.startsWith(".") && !lowerCase.endsWith("..")) {
                    if (!str.endsWith(".")) {
                        strA0M = AbstractC10760Rg.A0M(str, '.');
                    }
                    if (!lowerCase.endsWith(".")) {
                        lowerCase = AbstractC10760Rg.A0M(lowerCase, '.');
                    }
                    if (C0FT.A02(lowerCase)) {
                        Locale locale2 = Locale.US;
                        C24750yX.A0D(locale2);
                        lowerCase = lowerCase.toLowerCase(locale2);
                        C24750yX.A0C(lowerCase);
                    }
                    if (!AbstractC18130li.A0V(lowerCase, "*", false)) {
                        if (C24750yX.areEqual(strA0M, lowerCase)) {
                            return true;
                        }
                    } else if (AbstractC18140lj.A0d(lowerCase, "*.", false) && AbstractC18130li.A04(lowerCase, '*', 1) == -1 && (length = strA0M.length()) >= lowerCase.length() && !"*.".equals(lowerCase)) {
                        String strSubstring = lowerCase.substring(1);
                        C24750yX.A0C(strSubstring);
                        if (strA0M.endsWith(strSubstring) && ((length2 = length - strSubstring.length()) <= 0 || AbstractC18130li.A05(strA0M, '.', length2 - 1) == -1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final List A00(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return C17700kr.A00;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && C24750yX.areEqual(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return C17700kr.A00;
        }
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        boolean zA0U = C24750yX.A0U(str, sSLSession);
        if (!C0FT.A02(str)) {
            return zA0U;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[zA0U ? 1 : 0];
            C24750yX.A0K(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return A01(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return zA0U;
        }
    }
}
