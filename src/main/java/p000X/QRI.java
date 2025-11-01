package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.common.dextricks.Constants;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.videolite.transcoder.resizer.DummySurface;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QRI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public DummySurface A05;
    public final Context A06;
    public final C53734QZx A07;
    public final QRt A08;
    public final C52400Pmg A09;
    public final C53904QiK A0A;
    public final QSX A0B;
    public final InterfaceC55826RqM A0C;
    public final Map A0D;

    public QRI(Context context, C53734QZx c53734QZx, QRt qRt, C52400Pmg c52400Pmg, C53904QiK c53904QiK, QSX qsx, InterfaceC55826RqM interfaceC55826RqM, C54578RBn c54578RBn) {
        long j;
        this.A08 = qRt;
        this.A0C = interfaceC55826RqM;
        this.A06 = context;
        this.A07 = c53734QZx;
        this.A0B = qsx;
        this.A09 = c52400Pmg;
        this.A0A = c53904QiK;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        this.A0D = linkedHashMapA10;
        this.A02 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        this.A03 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        if (c54578RBn != null) {
            C18N.A1M(c54578RBn, linkedHashMapA10, 0);
        }
        if (qsx != null) {
            this.A02 = AnonymousClass001.A01(qsx.A0N().first);
            this.A03 = AbstractC22356AkH.A04(qsx.A0N());
            ((Number) qsx.A0L().first).intValue();
            ((Number) qsx.A0L().second).intValue();
            this.A00 = AnonymousClass001.A01(qsx.A0M().first) * Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
            this.A01 = AbstractC22356AkH.A04(qsx.A0M()) * Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
            if (context != null) {
                if (c53904QiK != null) {
                    ActivityManager activityManagerA0C = AbstractC165637oT.A0C(context);
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManagerA0C.getMemoryInfo(memoryInfo);
                    j = memoryInfo.availMem;
                } else {
                    j = 0;
                }
                this.A04 = j;
            }
        }
    }

    public final void A00(long j) {
        Iterator itA12 = AnonymousClass001.A12(this.A0D);
        while (itA12.hasNext()) {
            C54578RBn c54578RBnA0V = AbstractC50865Og0.A0V(itA12);
            C52400Pmg c52400Pmg = this.A09;
            C24750yX.A0F(c52400Pmg);
            if (c52400Pmg == null) {
                throw AnonymousClass001.A0O();
            }
            c54578RBnA0V.AP3(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(long j) {
        int i;
        int i2;
        Iterator itA12 = AnonymousClass001.A12(this.A0D);
        while (itA12.hasNext()) {
            C54578RBn c54578RBn = (C54578RBn) C18P.A0g(itA12);
            C53904QiK c53904QiK = this.A0A;
            if (c53904QiK != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - 2000;
                RXZ rxz = c53904QiK.A0E;
                i = 0;
                if (!(rxz instanceof Collection) || !rxz.isEmpty()) {
                    Iterator it = rxz.iterator();
                    while (it.hasNext()) {
                        if (ECI.A07(it) >= jCurrentTimeMillis && (i = i + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
            } else {
                i = 0;
            }
            if (i <= this.A03) {
                i2 = 540;
                if (i <= this.A02) {
                    long j2 = this.A04;
                    if (j2 > 0 && j2 < this.A00) {
                        i2 = 480;
                    } else if (j2 <= 0 || j2 >= this.A01) {
                        i2 = 720;
                    }
                }
            }
            InterfaceC56024RuU interfaceC56024RuU = c54578RBn.A00;
            if (interfaceC56024RuU != null) {
                interfaceC56024RuU.Cya(i2);
            }
            c54578RBn.Cpy(j);
        }
    }

    public final void A02(C53733QZw c53733QZw, C54044Qmv c54044Qmv, QSX qsx) {
        C24750yX.A0G(qsx, 0);
        C53734QZx c53734QZx = this.A07;
        if (c53734QZx != null) {
            c53734QZx.A09 = 3;
        }
        boolean z = false;
        if (c53734QZx != null && c53734QZx.A0M) {
            z = true;
        }
        Iterator it = QlX.A01(c53733QZw, c54044Qmv, null, qsx, z).iterator();
        while (it.hasNext()) {
            if (((C52872Pus) it.next()).A04) {
                if (!qsx.A0c() || c53734QZx == null) {
                    return;
                }
                c53734QZx.A09 = 7;
                return;
            }
        }
    }
}
