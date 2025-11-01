package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R58 implements InterfaceC164187lj {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Uri A03;
    public final R55 A04;
    public final C53711QYs A05;
    public final /* synthetic */ C53711QYs A06;

    public R58(Uri uri, R55 r55, C53711QYs c53711QYs, C53711QYs c53711QYs2, int i, int i2, long j) {
        this.A06 = c53711QYs;
        this.A05 = c53711QYs2;
        this.A03 = uri;
        this.A02 = j;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = r55;
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void Bvk(C2D2 c2d2) {
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void CEJ(C1291466p c1291466p, String str) {
    }

    @Override // p000X.InterfaceC164187lj
    public void CFS(C1290466e c1290466e, String str) {
        QPN qpn;
        String str2;
        String str3 = str;
        if (c1290466e == null || str != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onMetaData() error, metadata: ");
            sbA0k.append(c1290466e);
            C18960nH.A0E("MsysStreamingDownload", C18P.A0n(", errorMsg: ", str3, sbA0k));
            QPN qpn2 = this.A04.A01;
            if (str == null) {
                str3 = "Invalid Metadata - null";
            }
            qpn2.A00(str3);
            return;
        }
        Uri uri = c1290466e.A01;
        if (uri != null) {
            Map map = this.A06.A05;
            QPN qpn3 = this.A04.A01;
            String strA0c = AnonymousClass001.A0c(qpn3, map);
            qpn3.A01(strA0c != null ? strA0c : "", uri);
            return;
        }
        C1291766s c1291766s = c1290466e.A03;
        if (c1291766s == null) {
            qpn = this.A04.A01;
            str2 = "Invalid Metadata - null encryptedPayload";
        } else {
            byte[] bArr = c1291766s.A0C;
            C24750yX.A0G(bArr, 0);
            String strA16 = AbstractC44812L6r.A16(bArr);
            C53711QYs c53711QYs = this.A06;
            File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0x(c53711QYs.A03.getCanonicalPath(), "/media_bank/AdvancedCrypto/", c53711QYs.A04, "/persistent"));
            Integer num = C0RG.A0C;
            File fileA01 = C5KD.A01(fileA0G, strA16, c1290466e.A06, AbstractC1291566q.A00(num), true, true);
            if (fileA01.exists() && fileA01.isFile()) {
                fileA01.getPath();
                Map map2 = c53711QYs.A05;
                QPN qpn4 = this.A04.A01;
                String strA0c2 = AnonymousClass001.A0c(qpn4, map2);
                String str4 = strA0c2 != null ? strA0c2 : "";
                Uri uriFromFile = Uri.fromFile(fileA01);
                C24750yX.A0C(uriFromFile);
                qpn4.A01(str4, uriFromFile);
                return;
            }
            Uri uri2 = c1290466e.A00;
            if (uri2 == null) {
                qpn = this.A04.A01;
                str2 = "Invalid Metadata - DestinationUri is null";
            } else {
                C53711QYs c53711QYs2 = this.A05;
                R55 r55 = this.A04;
                qpn = r55.A01;
                if (!C53711QYs.A01(qpn, c53711QYs2)) {
                    C1292166w c1292166w = new C1292166w(num, num, null, false);
                    C0K4 c0k4 = AbstractC99344kW.A02;
                    Context context = c53711QYs.A00;
                    C4GJ c4gj = c53711QYs.A01;
                    Uri uri3 = this.A03;
                    String str5 = c53711QYs.A04;
                    long j = this.A02;
                    int i = this.A01;
                    int i2 = this.A00;
                    QuickPerformanceLogger quickPerformanceLogger = c53711QYs.A02;
                    R5C r5c = new R5C();
                    r5c.A00 = quickPerformanceLogger;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC99344kW.A03(context, uri3, uri2, null, null, r55, null, r5c, c1291766s, c4gj, str5, c1292166w.toString(), i, i2, j, false, false);
                    return;
                }
                str2 = "Download cancelled in onMetadata()";
            }
        }
        qpn.A00(str2);
    }
}
