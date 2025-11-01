package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIq */
/* loaded from: classes10.dex */
public final class C54692RIq implements InterfaceC56086Rvb {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.RIw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.Rqq] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.RIs, java.lang.Object] */
    @Override // p000X.InterfaceC56086Rvb
    public InterfaceC55843Rqq AJA(C132756Mc c132756Mc) throws NumberFormatException {
        ?? c54698RIw;
        int i;
        String str = c132756Mc.A0b;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        List list = c132756Mc.A0c;
                        RJ0 rj0 = new RJ0();
                        char[] cArr = C6OJ.A03;
                        C6OJ c6ojA0P = AbstractC50865Og0.A0P(AbstractC50863Ofy.A1X(list, 0));
                        int iA0G = c6ojA0P.A0G();
                        int iA0G2 = c6ojA0P.A0G();
                        Paint paintA0U = AbstractC36435HSq.A0U();
                        rj0.A02 = paintA0U;
                        paintA0U.setStyle(Paint.Style.FILL_AND_STROKE);
                        AbstractC36437HSs.A1E(paintA0U, PorterDuff.Mode.SRC);
                        paintA0U.setPathEffect(null);
                        Paint paintA0U2 = AbstractC36435HSq.A0U();
                        rj0.A03 = paintA0U2;
                        paintA0U2.setStyle(Paint.Style.FILL);
                        AbstractC36437HSs.A1E(paintA0U2, PorterDuff.Mode.DST_OVER);
                        paintA0U2.setPathEffect(null);
                        rj0.A01 = new Canvas();
                        C52673PrR c52673PrR = new C52673PrR();
                        c52673PrR.A05 = 719;
                        c52673PrR.A00 = 575;
                        c52673PrR.A02 = 0;
                        c52673PrR.A01 = 719;
                        c52673PrR.A04 = 0;
                        c52673PrR.A03 = 575;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        rj0.A05 = c52673PrR;
                        int[] iArrA03 = RJ0.A03();
                        int[] iArrA04 = RJ0.A04();
                        C52624PqV c52624PqV = new C52624PqV();
                        c52624PqV.A00 = 0;
                        c52624PqV.A01 = new int[]{0, -1, -16777216, -8421505};
                        c52624PqV.A02 = iArrA03;
                        c52624PqV.A03 = iArrA04;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        rj0.A04 = c52624PqV;
                        C52704Prw c52704Prw = new C52704Prw();
                        c52704Prw.A01 = iA0G;
                        c52704Prw.A00 = iA0G2;
                        c52704Prw.A06 = AbstractC36435HSq.A0f();
                        c52704Prw.A04 = AbstractC36435HSq.A0f();
                        c52704Prw.A05 = AbstractC36435HSq.A0f();
                        c52704Prw.A02 = AbstractC36435HSq.A0f();
                        c52704Prw.A03 = AbstractC36435HSq.A0f();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        rj0.A06 = c52704Prw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return rj0;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return new C54697RIv();
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return new C54695RIt();
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return new C54696RIu();
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        List list2 = c132756Mc.A0c;
                        c54698RIw = new C54698RIw();
                        c54698RIw.A04 = AbstractC50863Ofy.A0Q();
                        if (list2.size() != 1 || (AbstractC50863Ofy.A1X(list2, 0).length != 48 && AbstractC50863Ofy.A1X(list2, 0).length != 53)) {
                            c54698RIw.A02 = -1;
                            c54698RIw.A05 = "sans-serif";
                            c54698RIw.A00 = 0.85f;
                            c54698RIw.A01 = -1;
                            break;
                        } else {
                            byte[] bArrA1X = AbstractC50863Ofy.A1X(list2, 0);
                            c54698RIw.A03 = bArrA1X[24];
                            c54698RIw.A02 = AbstractC50867Og2.A0B(bArrA1X);
                            c54698RIw.A05 = "Serif".equals(AbstractC50863Ofy.A0v(StandardCharsets.UTF_8, bArrA1X, 43, bArrA1X.length - 43)) ? "serif" : "sans-serif";
                            int i2 = bArrA1X[25] * 20;
                            c54698RIw.A01 = i2;
                            boolean z = (bArrA1X[0] & 32) != 0;
                            c54698RIw.A06 = z;
                            if (z) {
                                c54698RIw.A00 = AbstractC50867Og2.A04(i2, (bArrA1X[11] & 255) | ((bArrA1X[10] & 255) << 8));
                                break;
                            } else {
                                c54698RIw.A00 = 0.85f;
                                break;
                            }
                        }
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        List list3 = c132756Mc.A0c;
                        C54700RIy c54700RIy = new C54700RIy();
                        c54700RIy.A01 = -3.4028235E38f;
                        c54700RIy.A00 = -3.4028235E38f;
                        c54700RIy.A02 = AbstractC50863Ofy.A0Q();
                        if (list3 == null || list3.isEmpty()) {
                            c54700RIy.A05 = false;
                            c54700RIy.A03 = null;
                        } else {
                            c54700RIy.A05 = true;
                            byte[] bArrA1X2 = AbstractC50863Ofy.A1X(list3, 0);
                            Charset charset = StandardCharsets.UTF_8;
                            String str2 = new String(bArrA1X2, charset);
                            AbstractC116205dI.A05(str2.startsWith("Format:"));
                            QKP qkpA00 = QKP.A00(str2);
                            AbstractC116205dI.A01(qkpA00);
                            c54700RIy.A03 = qkpA00;
                            C54700RIy.A01(AbstractC50865Og0.A0P(AbstractC50863Ofy.A1X(list3, 1)), c54700RIy, charset);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c54700RIy;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        List list4 = c132756Mc.A0c;
                        c54698RIw = new C54694RIs();
                        c54698RIw.A01 = AbstractC50863Ofy.A0Q();
                        c54698RIw.A00 = AbstractC50863Ofy.A0Q();
                        QXH qxh = new QXH();
                        c54698RIw.A02 = qxh;
                        for (String str3 : new String(AbstractC50863Ofy.A1X(list4, 0), StandardCharsets.UTF_8).trim().split("\\r?\\n", -1)) {
                            if (str3.startsWith("palette: ")) {
                                String[] strArrSplit = str3.substring(9).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                int[] iArr = new int[strArrSplit.length];
                                qxh.A07 = iArr;
                                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                                    try {
                                        i = Integer.parseInt(AbstractC50865Og0.A0z(strArrSplit, i3), 16);
                                    } catch (RuntimeException unused) {
                                        i = 0;
                                    }
                                    iArr[i3] = i;
                                }
                            } else if (str3.startsWith("size: ")) {
                                String[] strArrSplit2 = str3.substring(6).trim().split("x", -1);
                                if (strArrSplit2.length == 2) {
                                    try {
                                        qxh.A03 = AbstractC93734aB.A01(0, strArrSplit2);
                                        qxh.A02 = AbstractC93734aB.A01(1, strArrSplit2);
                                        qxh.A06 = true;
                                    } catch (RuntimeException e) {
                                        AbstractC116545dq.A06("VobsubParser", "Parsing IDX failed", e);
                                    }
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return new C54699RIx();
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return new C54701RIz();
                    }
                    break;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c54698RIw;
        }
        throw AbstractC10760Rg.A04("Unsupported MIME type: ", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003c A[RETURN] */
    @Override // p000X.InterfaceC56086Rvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AhR(C132756Mc c132756Mc) {
        String str;
        String str2;
        String str3 = c132756Mc.A0b;
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -1351681404:
                    str2 = "application/dvbsubs";
                    if (str3.equals(str2)) {
                        return 2;
                    }
                    break;
                case -1248334819:
                    str2 = "application/pgs";
                    if (str3.equals(str2)) {
                    }
                    break;
                case -1026075066:
                    str2 = "application/x-mp4-vtt";
                    if (str3.equals(str2)) {
                    }
                    break;
                case -1004728940:
                    str = "text/vtt";
                    if (str3.equals(str)) {
                        return 1;
                    }
                    break;
                case 691401887:
                    str2 = "application/x-quicktime-tx3g";
                    if (str3.equals(str2)) {
                    }
                    break;
                case 822864842:
                    str = "text/x-ssa";
                    if (str3.equals(str)) {
                    }
                    break;
                case 1157994102:
                    str2 = "application/vobsub";
                    if (str3.equals(str2)) {
                    }
                    break;
                case 1668750253:
                    str = "application/x-subrip";
                    if (str3.equals(str)) {
                    }
                    break;
                case 1693976202:
                    str = "application/ttml+xml";
                    if (str3.equals(str)) {
                    }
                    break;
            }
        }
        throw AbstractC10760Rg.A04("Unsupported MIME type: ", str3);
    }

    @Override // p000X.InterfaceC56086Rvb
    public boolean DEF(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        return AbstractC57752iI.A00(str, "text/x-ssa") || AbstractC57752iI.A00(str, "text/vtt") || AbstractC57752iI.A00(str, "application/x-mp4-vtt") || AbstractC57752iI.A00(str, "application/x-subrip") || AbstractC57752iI.A00(str, "application/x-quicktime-tx3g") || AbstractC57752iI.A00(str, "application/pgs") || AbstractC57752iI.A00(str, "application/vobsub") || AbstractC57752iI.A00(str, "application/dvbsubs") || AbstractC57752iI.A00(str, "application/ttml+xml");
    }
}
