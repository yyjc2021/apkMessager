package p000X;

import java.io.IOException;
import java.net.ProtocolException;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55114RaV implements InterfaceC55776RpC {
    public boolean A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[PHI: r4
      0x005b: PHI (r4v7 X.QZ0) = (r4v0 X.QZ0), (r4v8 X.QZ0) binds: [B:16:0x003a, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.RJM] */
    @Override // p000X.InterfaceC55776RpC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RJO BUO(C52797PtX c52797PtX) throws Throwable {
        boolean z;
        QZ0 qz0;
        C55465RiL c55465RiL;
        QW9 qw9;
        QOG qog = c52797PtX.A07;
        if (qog == null) {
            throw AbstractC50863Ofy.A0g();
        }
        QON qon = c52797PtX.A06;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            qog.A04.DMW(qon);
            String str = qon.A00;
            if (!str.equals("GET")) {
                z = str.equals("HEAD") ? false : true;
            }
            QZ0 qz0A01 = null;
            if (!z || (qw9 = qon.A04) == null) {
                qog.A03.A02(null, qog, true, false);
            } else if ("100-continue".equalsIgnoreCase(qon.A02.A04("Expect"))) {
                qog.A04.AV8();
                qz0A01 = qog.A01(true);
                if (qz0A01 != null) {
                    qog.A03.A02(null, qog, true, false);
                    C55484Rie c55484RieAHp = qog.A04.AHp();
                    if (c55484RieAHp.A0C == null) {
                        c55484RieAHp.A01();
                    }
                } else {
                    C55121Rac c55121Rac = new C55121Rac(new C55127Rai(qog, qog.A04.ALc(qon)));
                    byte[] bArr = qw9.A00;
                    if (c55121Rac.A00) {
                        throw AbstractC50865Og0.A0j();
                    }
                    c55121Rac.A01.A0I(bArr, 0);
                    C55121Rac.A00(c55121Rac);
                    c55121Rac.close();
                }
            }
            qog.A04.AUl();
            if (qz0A01 == null) {
                qz0A01 = qog.A01(false);
            }
            qz0A01.A07 = qon;
            C55484Rie c55484RieAHp2 = qog.A04.AHp();
            qz0A01.A04 = c55484RieAHp2.A08;
            qz0A01.A02 = jCurrentTimeMillis;
            qz0A01.A01 = System.currentTimeMillis();
            RJO rjoA00 = qz0A01.A00();
            int i = rjoA00.A00;
            if (i == 100) {
                QZ0 qz0A012 = qog.A01(false);
                qz0A012.A07 = qon;
                qz0A012.A04 = c55484RieAHp2.A08;
                qz0A012.A02 = jCurrentTimeMillis;
                qz0A012.A01 = System.currentTimeMillis();
                rjoA00 = qz0A012.A00();
                i = rjoA00.A00;
            }
            if (this.A00 && i == 101) {
                qz0 = new QZ0(rjoA00);
                c55465RiL = AbstractC54088QoN.A06;
            } else {
                qz0 = new QZ0(rjoA00);
                InterfaceC55990Rtr interfaceC55990Rtr = qog.A04;
                long jCr5 = interfaceC55990Rtr.Cr5(rjoA00);
                C5MW c5mw = new C5MW(new C55132Ran(qog, interfaceC55990Rtr.Cfw(rjoA00), jCr5));
                C55465RiL c55465RiL2 = new C55465RiL();
                c55465RiL2.A00 = jCr5;
                c55465RiL2.A01 = c5mw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c55465RiL = c55465RiL2;
            }
            qz0.A0B = c55465RiL;
            RJO rjoA002 = qz0.A00();
            if (!"close".equalsIgnoreCase(rjoA002.A07.A02.A04("Connection"))) {
                String strA04 = rjoA002.A05.A04("Connection");
                if ("close".equalsIgnoreCase(strA04 != null ? strA04 : null)) {
                    qog.A04.AHp().A01();
                }
            }
            if (i == 204 || i == 205) {
                RJM rjm = rjoA002.A0B;
                if (rjm instanceof C55465RiL) {
                    long j = ((C55465RiL) rjm).A00;
                    if (j > 0) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("HTTP ");
                        sbA0k.append(i);
                        sbA0k.append(" had non-zero Content-Length: ");
                        throw new ProtocolException(AbstractC50863Ofy.A0u(sbA0k, j));
                    }
                }
            }
            return rjoA002;
        } catch (IOException e) {
            QOG.A00(e, qog);
            throw e;
        }
    }
}
