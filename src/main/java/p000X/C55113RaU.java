package p000X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55113RaU implements InterfaceC55776RpC {
    public InterfaceC56048Ruw A00;

    @Override // p000X.InterfaceC55776RpC
    public RJO BUO(C52797PtX c52797PtX) throws NumberFormatException {
        QON qon = c52797PtX.A06;
        C54056QnG c54056QnG = qon.A03;
        String str = qon.A00;
        QW9 qw9 = qon.A04;
        Map map = qon.A01;
        Map mapEmptyMap = map.isEmpty() ? Collections.emptyMap() : new LinkedHashMap(map);
        Qm5 qm5 = qon.A02;
        QQW qqwA00 = Qm5.A00(qm5);
        if (qon.A04 != null) {
            qqwA00.A02("Content-Length", Long.toString(0L));
            qqwA00.A00("Transfer-Encoding");
        }
        boolean z = false;
        if (qm5.A04("Host") == null) {
            qqwA00.A02("Host", AbstractC54088QoN.A05(qon.A03, false));
        }
        if (qm5.A04("Connection") == null) {
            qqwA00.A02("Connection", "Keep-Alive");
        }
        String strA00 = C18M.A00(60);
        if (qm5.A04(strA00) == null && qm5.A04("Range") == null) {
            qqwA00.A02(strA00, "gzip");
            z = true;
        }
        InterfaceC56048Ruw interfaceC56048Ruw = this.A00;
        C54056QnG c54056QnG2 = qon.A03;
        List listEmptyList = Collections.emptyList();
        if (!listEmptyList.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int size = listEmptyList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sbA0k.append("; ");
                }
                C53755QaO c53755QaO = (C53755QaO) listEmptyList.get(i);
                sbA0k.append(c53755QaO.A02);
                sbA0k.append('=');
                sbA0k.append(c53755QaO.A04);
            }
            qqwA00.A02("Cookie", sbA0k.toString());
        }
        if (qm5.A04("User-Agent") == null) {
            qqwA00.A02("User-Agent", "okhttp/3.14.9");
        }
        if (c54056QnG == null) {
            throw AnonymousClass001.A0P("url == null");
        }
        RJO rjoA00 = c52797PtX.A00(new QON(str, mapEmptyMap, qqwA00, c54056QnG, qw9), c52797PtX.A07, c52797PtX.A08);
        Qm5 qm52 = rjoA00.A05;
        AbstractC53965Qk1.A01(interfaceC56048Ruw, qm52, c54056QnG2);
        QZ0 qz0 = new QZ0(rjoA00);
        qz0.A07 = qon;
        if (z) {
            String strA002 = AbstractC76793hO.A00(2);
            String strA04 = rjoA00.A05.A04(strA002);
            if ("gzip".equalsIgnoreCase(strA04 != null ? strA04 : null) && AbstractC53965Qk1.A02(rjoA00)) {
                RJM rjm = rjoA00.A0B;
                C55133Rao c55133Rao = new C55133Rao(rjm instanceof C55465RiL ? ((C55465RiL) rjm).A01 : ((C55466RiM) rjm).A00);
                QQW qqwA002 = Qm5.A00(qm52);
                qqwA002.A00(strA002);
                qqwA002.A00("Content-Length");
                qz0.A05 = Qm5.A00(new Qm5(qqwA002));
                C5MW c5mw = new C5MW(c55133Rao);
                C55465RiL c55465RiL = new C55465RiL();
                c55465RiL.A00 = -1L;
                c55465RiL.A01 = c5mw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qz0.A0B = c55465RiL;
            }
        }
        return qz0.A00();
    }
}
