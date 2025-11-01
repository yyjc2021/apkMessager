package p000X;

import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QaC */
/* loaded from: classes10.dex */
public final class C53746QaC {
    public static final C53746QaC A02;
    public Set A00;
    public PlT A01;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet(AnonymousClass001.A0t());
        C53746QaC c53746QaC = new C53746QaC();
        c53746QaC.A00 = linkedHashSet;
        c53746QaC.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53746QaC;
    }

    public static String A00(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw AnonymousClass001.A0L("Certificate pinning requires X509 certificates");
        }
        try {
            return AbstractC10760Rg.A0Z("sha256/", QV1.A00(C111865Md.A04(MessageDigest.getInstance("SHA-256").digest(C111865Md.A04(certificate.getPublicKey().getEncoded()).data)).data));
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.util.AbstractCollection, java.util.AbstractList, java.util.ArrayList] */
    public void A01(String str, List list) {
        List listEmptyList = Collections.emptyList();
        Iterator it = this.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("matches");
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        PlT plT = this.A01;
        if (plT != null) {
            if (plT instanceof C55490Rik) {
                C55490Rik c55490Rik = (C55490Rik) plT;
                ArrayDeque arrayDeque = new ArrayDeque((Collection) list);
                list = AnonymousClass001.A0t();
                list.add(arrayDeque.removeFirst());
                int i = 0;
                boolean z = false;
                do {
                    X509Certificate x509Certificate = (X509Certificate) list.get(list.size() - 1);
                    X509Certificate x509CertificateAUA = c55490Rik.A00.AUA(x509Certificate);
                    if (x509CertificateAUA != null) {
                        if (list.size() > 1 || !x509Certificate.equals(x509CertificateAUA)) {
                            list.add(x509CertificateAUA);
                        }
                        if (x509CertificateAUA.getIssuerDN().equals(x509CertificateAUA.getSubjectDN())) {
                            try {
                                x509CertificateAUA.verify(x509CertificateAUA.getPublicKey());
                            } catch (GeneralSecurityException unused) {
                            }
                        }
                        z = true;
                        i++;
                    } else {
                        Iterator it2 = arrayDeque.iterator();
                        while (it2.hasNext()) {
                            X509Certificate x509Certificate2 = (X509Certificate) it2.next();
                            if (x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
                                try {
                                    x509Certificate.verify(x509Certificate2.getPublicKey());
                                    it2.remove();
                                    list.add(x509Certificate2);
                                    i++;
                                } catch (GeneralSecurityException unused2) {
                                    continue;
                                }
                            }
                        }
                        if (!z) {
                            throw new SSLPeerUnverifiedException(AnonymousClass001.A0Z(x509Certificate, "Failed to find a trusted cert that signed ", AnonymousClass001.A0k()));
                        }
                    }
                } while (i < 9);
                throw new SSLPeerUnverifiedException(AnonymousClass001.A0Z(list, "Certificate chain too long: ", AnonymousClass001.A0k()));
            }
            C55491Ril c55491Ril = (C55491Ril) plT;
            try {
                list = (List) c55491Ril.A01.invoke(c55491Ril.A00, list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw AnonymousClass001.A0J(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            list.get(i2);
            if (0 < listEmptyList.size()) {
                listEmptyList.get(0);
                throw AnonymousClass001.A0R("hashAlgorithm");
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Certificate pinning failure!");
        sbA0k.append("\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            X509Certificate x509Certificate3 = (X509Certificate) list.get(i3);
            sbA0k.append("\n    ");
            sbA0k.append(A00(x509Certificate3));
            sbA0k.append(": ");
            sbA0k.append(x509Certificate3.getSubjectDN().getName());
        }
        sbA0k.append("\n  Pinned certificates for ");
        sbA0k.append(str);
        sbA0k.append(":");
        int size3 = listEmptyList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            listEmptyList.get(i4);
            sbA0k.append("\n    ");
            sbA0k.append((Object) null);
        }
        throw new SSLPeerUnverifiedException(sbA0k.toString());
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C53746QaC)) {
                return false;
            }
            C53746QaC c53746QaC = (C53746QaC) obj;
            if (!AbstractC57752iI.A00(this.A01, c53746QaC.A01) || !this.A00.equals(c53746QaC.A00)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + this.A00.hashCode();
    }
}
