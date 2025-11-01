package p000X;

import java.util.HashMap;

/* renamed from: X.Qhp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53878Qhp {
    public static final long A00(long j) {
        if (0 > j || j >= 1356998400) {
            return -1L;
        }
        return j;
    }

    public static final void A01(long j, HashMap map) {
        map.put("dt", String.valueOf(A00(j)));
    }

    public final void A02(InterfaceC55956RtC interfaceC55956RtC, HashMap map) {
        if (interfaceC55956RtC != null) {
            String strAn6 = interfaceC55956RtC.An6();
            String strAmf = interfaceC55956RtC.Amf();
            int iAmb = interfaceC55956RtC.Amb();
            int iAry = interfaceC55956RtC.Ary();
            String strAuB = interfaceC55956RtC.AuB();
            String strBKX = interfaceC55956RtC.BKX();
            if (strAn6 != null && strAn6.length() != 0) {
                map.put("ex_type", strAn6);
            }
            if (strAmf != null && strAmf.length() != 0) {
                map.put("ex_msg", strAmf);
            }
            if (iAmb != -1) {
                AbstractC44810L6p.A1M("ex_code", map, iAmb);
            }
            if (iAry != -1) {
                AbstractC44810L6p.A1M("http_status_code", map, iAry);
            }
            if (strAuB != null && strAuB.length() != 0) {
                map.put("error_type", strAuB);
            }
            if (strBKX == null || strBKX.length() == 0) {
                return;
            }
            map.put("ex_inner_msg", strBKX);
        }
    }
}
