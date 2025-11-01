package p000X;

import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: X.Pv5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52883Pv5 {
    public ProxySelector A00;
    public List A01;
    public List A02;
    public SocketFactory A03;
    public HostnameVerifier A04;
    public SSLSocketFactory A05;
    public InterfaceC56047Ruv A06;
    public C53746QaC A07;
    public InterfaceC56049Rux A08;
    public C54056QnG A09;

    public boolean A00(C52883Pv5 c52883Pv5) {
        return this.A08.equals(c52883Pv5.A08) && this.A06.equals(c52883Pv5.A06) && this.A02.equals(c52883Pv5.A02) && this.A01.equals(c52883Pv5.A01) && this.A00.equals(c52883Pv5.A00) && AbstractC57752iI.A00(this.A05, c52883Pv5.A05) && AbstractC57752iI.A00(this.A04, c52883Pv5.A04) && AbstractC57752iI.A00(this.A07, c52883Pv5.A07) && this.A09.A00 == c52883Pv5.A09.A00;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C52883Pv5)) {
            return false;
        }
        C52883Pv5 c52883Pv5 = (C52883Pv5) obj;
        return this.A09.equals(c52883Pv5.A09) && A00(c52883Pv5);
    }

    public int hashCode() {
        return (((((AnonymousClass002.A03(this.A00, (((AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A09, 527))) + this.A02.hashCode()) * 31) + this.A01.hashCode()) * 31) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Address{");
        C54056QnG c54056QnG = this.A09;
        sbA0k.append(c54056QnG.A02);
        sbA0k.append(":");
        sbA0k.append(c54056QnG.A00);
        sbA0k.append(", proxySelector=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
