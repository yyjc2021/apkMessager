package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;

/* renamed from: X.RaY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55117RaY implements InterfaceC55990Rtr {
    public int A00;
    public long A01;
    public Qm5 A02;
    public RK7 A03;
    public C55484Rie A04;
    public InterfaceC56220RyO A05;
    public InterfaceC56221RyP A06;

    public static Qm5 A00(C55117RaY c55117RaY) {
        QQW qqw = new QQW();
        while (true) {
            String strCl6 = c55117RaY.A06.Cl6(c55117RaY.A01);
            long j = c55117RaY.A01;
            int length = strCl6.length();
            c55117RaY.A01 = j - length;
            if (length == 0) {
                return new Qm5(qqw);
            }
            int iIndexOf = strCl6.indexOf(":", 1);
            if (iIndexOf != -1) {
                qqw.A01(strCl6.substring(0, iIndexOf), AnonymousClass001.A0W(iIndexOf, strCl6));
            } else {
                if (strCl6.startsWith(":")) {
                    strCl6 = strCl6.substring(1);
                }
                qqw.A01("", strCl6);
            }
        }
    }

    public void A01(String str, Qm5 qm5) {
        int i = this.A00;
        if (i != 0) {
            throw C18O.A0V("state: ", i);
        }
        InterfaceC56220RyO interfaceC56220RyO = this.A05;
        interfaceC56220RyO.DMf(str);
        interfaceC56220RyO.DMf("\r\n");
        int length = qm5.A00.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            interfaceC56220RyO.DMf(qm5.A00[i3]);
            interfaceC56220RyO.DMf(": ");
            interfaceC56220RyO.DMf(qm5.A00[i3 + 1]);
            interfaceC56220RyO.DMf("\r\n");
        }
        interfaceC56220RyO.DMf("\r\n");
        this.A00 = 1;
    }

    @Override // p000X.InterfaceC55990Rtr
    public C55484Rie AHp() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55990Rtr
    public InterfaceC56201Ry2 ALc(QON qon) {
        if ("chunked".equalsIgnoreCase(qon.A02.A04("Transfer-Encoding"))) {
            int i = this.A00;
            if (i != 1) {
                throw C18O.A0V("state: ", i);
            }
            this.A00 = 2;
            return new C55122Rad(this);
        }
        int i2 = this.A00;
        if (i2 != 1) {
            throw C18O.A0V("state: ", i2);
        }
        this.A00 = 2;
        return new C55123Rae(this);
    }

    @Override // p000X.InterfaceC55990Rtr
    public void AUl() {
        this.A05.flush();
    }

    @Override // p000X.InterfaceC55990Rtr
    public void AV8() {
        this.A05.flush();
    }

    @Override // p000X.InterfaceC55990Rtr
    public InterfaceC56200Ry1 Cfw(RJO rjo) throws NumberFormatException {
        long j;
        if (AbstractC53965Qk1.A02(rjo)) {
            Qm5 qm5 = rjo.A05;
            String strA04 = qm5.A04("Transfer-Encoding");
            if ("chunked".equalsIgnoreCase(strA04 != null ? strA04 : null)) {
                C54056QnG c54056QnG = rjo.A07.A03;
                int i = this.A00;
                if (i != 4) {
                    throw C18O.A0V("state: ", i);
                }
                this.A00 = 5;
                return new C55482Ric(c54056QnG, this);
            }
            String strA042 = qm5.A04("Content-Length");
            if (strA042 != null) {
                try {
                    j = Long.parseLong(strA042);
                    if (j != -1) {
                    }
                } catch (NumberFormatException unused) {
                }
            }
            int i2 = this.A00;
            if (i2 != 4) {
                throw C18O.A0V("state: ", i2);
            }
            this.A00 = 5;
            this.A04.A01();
            return new C55481Rib(this);
        }
        j = 0;
        int i3 = this.A00;
        if (i3 != 4) {
            throw C18O.A0V("state: ", i3);
        }
        this.A00 = 5;
        return new C55480Ria(this, j);
    }

    @Override // p000X.InterfaceC55990Rtr
    public QZ0 Cl1(boolean z) {
        int i = this.A00;
        if (i != 1 && i != 3) {
            throw C18O.A0V("state: ", i);
        }
        try {
            String strCl6 = this.A06.Cl6(this.A01);
            this.A01 -= strCl6.length();
            C53545QNk c53545QNkA00 = C53545QNk.A00(strCl6);
            QZ0 qz0 = new QZ0();
            qz0.A06 = c53545QNkA00.A02;
            int i2 = c53545QNkA00.A00;
            qz0.A00 = i2;
            qz0.A03 = c53545QNkA00.A01;
            qz0.A05 = Qm5.A00(A00(this));
            if (z && i2 == 100) {
                return null;
            }
            this.A00 = i2 != 100 ? 4 : 3;
            return qz0;
        } catch (EOFException e) {
            C55484Rie c55484Rie = this.A04;
            throw new IOException(AbstractC10760Rg.A0Z("unexpected end of stream on ", c55484Rie != null ? c55484Rie.A0A.A02.A09.A0A() : XplatRemoteAsset.UNKNOWN), e);
        }
    }

    @Override // p000X.InterfaceC55990Rtr
    public long Cr5(RJO rjo) {
        String strA04;
        if (!AbstractC53965Qk1.A02(rjo)) {
            return 0L;
        }
        Qm5 qm5 = rjo.A05;
        String strA042 = qm5.A04("Transfer-Encoding");
        if ("chunked".equalsIgnoreCase(strA042 != null ? strA042 : null) || (strA04 = qm5.A04("Content-Length")) == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA04);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // p000X.InterfaceC55990Rtr
    public void DMW(QON qon) {
        Proxy.Type type = this.A04.A0A.A01.type();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(qon.A00);
        sbA0k.append(' ');
        C54056QnG c54056QnG = qon.A03;
        if (c54056QnG.A04.equals("https") || type != Proxy.Type.HTTP) {
            String strA07 = c54056QnG.A07();
            String strA08 = c54056QnG.A08();
            if (strA08 != null) {
                strA07 = AbstractC10760Rg.A0b(strA07, strA08, '?');
            }
            sbA0k.append(strA07);
        } else {
            sbA0k.append(c54056QnG);
        }
        A01(AnonymousClass001.A0e(" HTTP/1.1", sbA0k), qon.A02);
    }

    @Override // p000X.InterfaceC55990Rtr
    public void cancel() throws IOException {
        C55484Rie c55484Rie = this.A04;
        if (c55484Rie != null) {
            AbstractC54088QoN.A09(c55484Rie.A05);
        }
    }
}
