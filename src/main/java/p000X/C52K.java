package p000X;

import android.net.Uri;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.IOException;
import java.util.List;

/* renamed from: X.52K */
/* loaded from: classes4.dex */
public final class C52K {
    public final /* synthetic */ InterfaceC162037i5 A00;
    public final /* synthetic */ C52B A01;

    public C52K(InterfaceC162037i5 interfaceC162037i5, C52B c52b) {
        this.A01 = c52b;
        this.A00 = interfaceC162037i5;
    }

    public final void A00(NQD nqd, QuickPerformanceLogger quickPerformanceLogger, String str, int i) throws IOException {
        Integer numValueOf;
        String str2;
        String str3;
        String str4;
        Integer numValueOf2;
        Integer numValueOf3;
        C7JN c7jn;
        if (nqd == null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(637347993, i, "load_page_end");
                quickPerformanceLogger.markerEnd(637347993, i, (short) 3);
                return;
            }
            return;
        }
        C52B c52b = this.A01;
        C52C c52c = C52B.A06;
        C52H c52h = c52b.A02;
        Uri uriA00 = C52H.A00(c52h, nqd.A0K);
        Uri uriA002 = C52H.A00(c52h, nqd.A0L);
        String str5 = nqd.A0H;
        C7JN c7jn2 = null;
        if (str5 == null && nqd.A0G == null && nqd.A0K == null && nqd.A0L == null && uriA00 == null && uriA002 == null) {
            c7jn = null;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(637347993, i, "load_page_end");
                quickPerformanceLogger.markerEnd(637347993, i, (short) 3);
            }
        } else {
            String str6 = nqd.A0P;
            String str7 = nqd.A0A;
            if (str7 == null || str7.length() == 0) {
                str7 = str6;
            }
            String str8 = nqd.A0G;
            String str9 = nqd.A0C;
            String str10 = nqd.A0B;
            String str11 = nqd.A0D;
            String str12 = nqd.A0F;
            MS3 ms3 = nqd.A08;
            if (ms3 != null) {
                numValueOf = Integer.valueOf(ms3.A00);
                str2 = ms3.A01;
                str3 = ms3.A02;
            } else {
                numValueOf = null;
                str2 = null;
                str3 = null;
            }
            C48077MtE c48077MtE = nqd.A07;
            if (c48077MtE != null) {
                str4 = c48077MtE.A02;
                numValueOf2 = Integer.valueOf(c48077MtE.A00);
                numValueOf3 = Integer.valueOf(c48077MtE.A01);
            } else {
                str4 = null;
                numValueOf2 = null;
                numValueOf3 = null;
            }
            String str13 = nqd.A09;
            List list = nqd.A0J;
            if (list == null) {
                list = C17700kr.A00;
            }
            String str14 = nqd.A0E;
            if (str14 == null) {
                str14 = null;
            } else if (C24750yX.A0W("/image/", 1, str14)) {
                str14 = "png";
            }
            c7jn = new C7JN(uriA00, uriA002, numValueOf, numValueOf2, numValueOf3, Integer.valueOf(nqd.A05), Integer.valueOf(nqd.A04), Integer.valueOf(nqd.A03), Integer.valueOf(nqd.A02), C0RG.A00, str6, str5, str9, str10, str11, str8, str7, null, str12, str3, str2, str4, str13, str14, list, nqd.A0K, nqd.A0L, false);
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(637347993, i, "load_page_end");
                quickPerformanceLogger.markerEnd(637347993, i, (short) 2);
            }
        }
        InterfaceC162037i5 interfaceC162037i5 = this.A00;
        if (c7jn != null) {
            String strA01 = C52L.A01(str);
            String str15 = c7jn.A0I;
            String str16 = c7jn.A0M;
            String str17 = c7jn.A0F;
            String str18 = c7jn.A0E;
            String str19 = c7jn.A0H;
            String str20 = c7jn.A0K;
            String str21 = c7jn.A0B;
            String str22 = c7jn.A0J;
            String str23 = c7jn.A0D;
            String str24 = c7jn.A0C;
            Integer num = c7jn.A02;
            String str25 = c7jn.A0N;
            Integer num2 = c7jn.A08;
            Integer num3 = c7jn.A09;
            String str26 = c7jn.A0A;
            List list2 = c7jn.A0O;
            Uri uri = c7jn.A00;
            Uri uri2 = c7jn.A01;
            String str27 = c7jn.A0L;
            byte[] bArr = c7jn.A0R;
            byte[] bArr2 = c7jn.A0Q;
            Integer num4 = c7jn.A07;
            Integer num5 = c7jn.A06;
            Integer num6 = c7jn.A05;
            Integer num7 = c7jn.A04;
            boolean z = c7jn.A0P;
            Integer num8 = c7jn.A03;
            C24750yX.A0G(str15, 0);
            C24750yX.A0G(list2, 16);
            C24750yX.A0G(num8, 27);
            c7jn2 = new C7JN(uri, uri2, num, num2, num3, num4, num5, num6, num7, num8, str15, str16, str17, str18, str19, str20, str21, strA01, str22, str23, str24, str25, str26, str27, list2, bArr, bArr2, z);
        }
        interfaceC162037i5.ADN(c7jn2);
    }
}
