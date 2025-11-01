package p000X;

import android.content.Context;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QYs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53711QYs {
    public Context A00;
    public C4GJ A01;
    public QuickPerformanceLogger A02;
    public File A03;
    public String A04;
    public Map A05;
    public Map A06;
    public boolean A07;
    public boolean A08;

    public static final C1290166a A00(C53711QYs c53711QYs) {
        boolean z = c53711QYs.A08;
        boolean z2 = c53711QYs.A07;
        C1290166a c1290166a = new C1290166a();
        c1290166a.A06 = false;
        c1290166a.A07 = false;
        c1290166a.A0F = false;
        c1290166a.A0E = false;
        c1290166a.A04 = 56L;
        c1290166a.A01 = 15;
        c1290166a.A02 = 2;
        c1290166a.A0H = true;
        c1290166a.A0C = false;
        c1290166a.A05 = "";
        c1290166a.A00 = 28;
        c1290166a.A08 = false;
        c1290166a.A03 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        c1290166a.A0A = false;
        c1290166a.A0B = false;
        c1290166a.A0I = z;
        c1290166a.A09 = false;
        c1290166a.A0G = false;
        c1290166a.A0D = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1290166a;
    }

    public static final boolean A01(QPN qpn, C53711QYs c53711QYs) {
        BTL btl;
        qpn.hashCode();
        Map map = c53711QYs.A05;
        if (map.containsKey(qpn)) {
            String strA0c = AnonymousClass001.A0c(qpn, map);
            if (strA0c != null && (btl = (BTL) c53711QYs.A06.get(strA0c)) != null && btl.A01 && btl.A00.length() > 0) {
                c53711QYs.A02(strA0c);
                btl.A01 = false;
                return true;
            }
        } else {
            qpn.hashCode();
        }
        return false;
    }

    public void A02(String str) {
        C24750yX.A0G(str, 0);
        Map map = this.A06;
        map.containsKey(str);
        BTL btl = (BTL) map.get(str);
        QPN qpn = btl != null ? (QPN) btl.A02 : null;
        BTL btl2 = (BTL) map.get(str);
        String str2 = btl2 != null ? btl2.A00 : null;
        if (qpn == null || str2 == null || str2.length() == 0) {
            BTL btl3 = (BTL) map.get(str);
            if (btl3 != null) {
                btl3.A01 = true;
                return;
            }
            return;
        }
        R55 r55 = new R55(qpn, this, this);
        C4GJ c4gj = this.A01;
        C0K4 c0k4 = AbstractC99344kW.A02;
        C24750yX.A0G(c4gj, 0);
        C51034Ois c51034Ois = C51034Ois.A00;
        C56579SIt c56579SIt = new C56579SIt(c4gj);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56579SIt.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new S0X(c56579SIt, mailboxFutureImpl, str2, 8))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(new C56244Ryt(r55, 5));
    }
}
