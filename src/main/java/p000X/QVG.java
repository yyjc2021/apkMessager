package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class QVG {
    public static final Map A00;
    public static final C53918Qir[] A01;

    static {
        C53918Qir[] c53918QirArr = new C53918Qir[61];
        C53918Qir c53918Qir = new C53918Qir("", C53918Qir.A05);
        C111865Md c111865Md = C53918Qir.A06;
        C53918Qir c53918Qir2 = new C53918Qir("GET", c111865Md);
        C53918Qir c53918Qir3 = new C53918Qir("POST", c111865Md);
        C111865Md c111865Md2 = C53918Qir.A07;
        C53918Qir c53918Qir4 = new C53918Qir("/", c111865Md2);
        C53918Qir c53918Qir5 = new C53918Qir("/index.html", c111865Md2);
        C111865Md c111865Md3 = C53918Qir.A08;
        C53918Qir c53918Qir6 = new C53918Qir("http", c111865Md3);
        C53918Qir c53918Qir7 = new C53918Qir("https", c111865Md3);
        C111865Md c111865Md4 = C53918Qir.A04;
        int i = 0;
        System.arraycopy(new C53918Qir[]{c53918Qir, c53918Qir2, c53918Qir3, c53918Qir4, c53918Qir5, c53918Qir6, c53918Qir7, new C53918Qir("200", c111865Md4), new C53918Qir("204", c111865Md4), new C53918Qir("206", c111865Md4), new C53918Qir("304", c111865Md4), new C53918Qir("400", c111865Md4), new C53918Qir("404", c111865Md4), new C53918Qir("500", c111865Md4), AbstractC50865Og0.A1A("accept-charset", ""), AbstractC50865Og0.A1A("accept-encoding", "gzip, deflate"), AbstractC50865Og0.A1A("accept-language", ""), AbstractC50865Og0.A1A("accept-ranges", ""), AbstractC50865Og0.A1A("accept", ""), AbstractC50865Og0.A1A("access-control-allow-origin", ""), AbstractC50865Og0.A1A("age", ""), AbstractC50865Og0.A1A("allow", ""), AbstractC50865Og0.A1A("authorization", ""), AbstractC50865Og0.A1A("cache-control", ""), AbstractC50865Og0.A1A("content-disposition", ""), AbstractC50865Og0.A1A("content-encoding", ""), AbstractC50865Og0.A1A("content-language", "")}, 0, c53918QirArr, 0, 27);
        System.arraycopy(new C53918Qir[]{AbstractC50865Og0.A1A("content-length", ""), AbstractC50865Og0.A1A("content-location", ""), AbstractC50865Og0.A1A("content-range", ""), AbstractC50865Og0.A1A("content-type", ""), AbstractC50865Og0.A1A("cookie", ""), AbstractC50865Og0.A1A("date", ""), AbstractC50865Og0.A1A("etag", ""), AbstractC50865Og0.A1A("expect", ""), AbstractC50865Og0.A1A("expires", ""), AbstractC50865Og0.A1A("from", ""), AbstractC50865Og0.A1A(ConstantsKt.DEVICE_ID_HOST, ""), AbstractC50865Og0.A1A("if-match", ""), AbstractC50865Og0.A1A("if-modified-since", ""), AbstractC50865Og0.A1A("if-none-match", ""), AbstractC50865Og0.A1A("if-range", ""), AbstractC50865Og0.A1A("if-unmodified-since", ""), AbstractC50865Og0.A1A("last-modified", ""), AbstractC50865Og0.A1A("link", ""), AbstractC50865Og0.A1A("location", ""), AbstractC50865Og0.A1A("max-forwards", ""), AbstractC50865Og0.A1A("proxy-authenticate", ""), AbstractC50865Og0.A1A("proxy-authorization", ""), AbstractC50865Og0.A1A("range", ""), AbstractC50865Og0.A1A("referer", ""), AbstractC50865Og0.A1A("refresh", ""), AbstractC50865Og0.A1A("retry-after", ""), AbstractC50865Og0.A1A("server", "")}, 0, c53918QirArr, 27, 27);
        System.arraycopy(new C53918Qir[]{AbstractC50865Og0.A1A("set-cookie", ""), AbstractC50865Og0.A1A("strict-transport-security", ""), AbstractC50865Og0.A1A("transfer-encoding", ""), AbstractC50865Og0.A1A("user-agent", ""), AbstractC50865Og0.A1A("vary", ""), AbstractC50865Og0.A1A("via", ""), AbstractC50865Og0.A1A("www-authenticate", "")}, 0, c53918QirArr, 54, 7);
        A01 = c53918QirArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        do {
            if (!linkedHashMap.containsKey(c53918QirArr[i].A01)) {
                C18N.A1N(c53918QirArr[i].A01, linkedHashMap, i);
            }
            i++;
        } while (i < 61);
        A00 = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void A00(C111865Md c111865Md) throws IOException {
        int iA06 = c111865Md.A06();
        for (int i = 0; i < iA06; i++) {
            byte bA05 = c111865Md.A05(i);
            if (bA05 >= 65 && bA05 <= 90) {
                throw C18O.A0P("PROTOCOL_ERROR response malformed: mixed case name: ", c111865Md.A09());
            }
        }
    }
}
