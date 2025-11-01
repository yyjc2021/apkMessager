package p000X;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* renamed from: X.Rab, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55120Rab implements InterfaceC55777RpD {
    public Method A00;
    public X509TrustManager A01;

    @Override // p000X.InterfaceC55777RpD
    public X509Certificate AUA(X509Certificate x509Certificate) {
        try {
            TrustAnchor trustAnchor = (TrustAnchor) this.A00.invoke(this.A01, x509Certificate);
            if (trustAnchor != null) {
                return trustAnchor.getTrustedCert();
            }
        } catch (IllegalAccessException e) {
            throw AbstractC53263Q9p.A00("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C55120Rab) {
                C55120Rab c55120Rab = (C55120Rab) obj;
                if (!this.A01.equals(c55120Rab.A01) || !this.A00.equals(c55120Rab.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A01.hashCode() + C18N.A06(this.A00);
    }
}
