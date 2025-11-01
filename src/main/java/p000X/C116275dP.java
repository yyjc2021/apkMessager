package p000X;

import com.facebook.proxygen.LigerHttpResponseHandler;
import java.io.File;

/* renamed from: X.5dP */
/* loaded from: classes4.dex */
public final class C116275dP {
    public static final long A00(AbstractC54000QlN abstractC54000QlN, long j, boolean z) {
        if (abstractC54000QlN == null) {
            return -1L;
        }
        if (!z) {
            C53607QRo c53607QRoA04 = abstractC54000QlN.A04();
            long j2 = c53607QRoA04 != null ? c53607QRoA04.A01 : 0L;
            C53607QRo c53607QRo = abstractC54000QlN.A04;
            j = (j - j2) - (c53607QRo != null ? c53607QRo.A01 : 0L);
        }
        return ((j * 8) * 1000) / abstractC54000QlN.A03.A05;
    }

    private final void A01(File file) {
        C24750yX.A0G(file, 0);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                File file2 = (File) c09u.next();
                C24750yX.A0F(file2);
                A01(file2);
            }
        }
        file.delete();
    }

    public final void A02(String str, Integer num) {
        String str2;
        boolean zA1W = AbstractC93744aC.A1W(num);
        File fileA00 = AbstractC116315dT.A00(num, str);
        if (fileA00.exists()) {
            try {
                switch (num.intValue()) {
                    case 0:
                        str2 = "GENERAL";
                        break;
                    case 1:
                        str2 = "METADATA";
                        break;
                    default:
                        str2 = "PREFETCH";
                        break;
                }
                AbstractC115865ce.A01(AbstractC10760Rg.A0Z(LigerHttpResponseHandler.DEFAULT_REASON, str2));
                AbstractC103564sq.A01(zA1W ? 1 : 0, C116265dO.A0N, AbstractC10760Rg.A0Z("purging ", str2));
                A01(fileA00);
            } finally {
                AbstractC115865ce.A00();
            }
        }
    }
}
