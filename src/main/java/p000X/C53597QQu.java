package p000X;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QQu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53597QQu {
    public List A00;
    public List A01;
    public C53887Qi2 A02;
    public EnumC52237Phh A03;

    public static ArrayList A00(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Certificate certificate = (Certificate) it.next();
            arrayListA0t.add(certificate instanceof X509Certificate ? String.valueOf(((X509Certificate) certificate).getSubjectDN()) : certificate.getType());
        }
        return arrayListA0t;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C53597QQu)) {
            return false;
        }
        C53597QQu c53597QQu = (C53597QQu) obj;
        return this.A03.equals(c53597QQu.A03) && this.A02.equals(c53597QQu.A02) && this.A01.equals(c53597QQu.A01) && this.A00.equals(c53597QQu.A00);
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, 527)) + this.A01.hashCode()) * 31) + this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Handshake{tlsVersion=");
        sbA0k.append(this.A03);
        sbA0k.append(" cipherSuite=");
        sbA0k.append(this.A02);
        sbA0k.append(" peerCertificates=");
        sbA0k.append(A00(this.A01));
        sbA0k.append(" localCertificates=");
        sbA0k.append(A00(this.A00));
        return AnonymousClass001.A0f(sbA0k);
    }
}
