package p000X;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: X.Puh */
/* loaded from: classes10.dex */
public final class C52861Puh {
    public InetSocketAddress A00;
    public Proxy A01;
    public C52883Pv5 A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof C52861Puh)) {
            return false;
        }
        C52861Puh c52861Puh = (C52861Puh) obj;
        return c52861Puh.A02.equals(this.A02) && c52861Puh.A01.equals(this.A01) && c52861Puh.A00.equals(this.A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Route{");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
