package p000X;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class QPN {
    public final QLC A00;
    public final /* synthetic */ QLC A01;

    public QPN(QLC qlc, QLC qlc2) {
        this.A01 = qlc;
        this.A00 = qlc2;
    }

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        hashCode();
        QLC qlc = this.A01;
        qlc.A0B.set(false);
        qlc.A0C.set(false);
        Object obj = qlc.A08;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public void A01(String str, Uri uri) {
        QLC qlc;
        InterfaceC56106Rw6 c133106Nl;
        C115635cD c115635cDA02;
        C116265dO c116265dO;
        int i;
        int iA01;
        int i2;
        hashCode();
        AtomicReference atomicReference = this.A00.A0H;
        Object obj = atomicReference.get();
        C24750yX.A0C(obj);
        if (((CharSequence) obj).length() <= 0 || str.length() <= 0 || str.equals(atomicReference.get())) {
            if ("file".equals(uri.getScheme())) {
                this.A01.A0D.set(true);
                hashCode();
            }
            qlc = this.A01;
            if (qlc.A06 == null || (c115635cDA02 = C115635cD.A02()) == null || (c116265dO = c115635cDA02.A06) == null) {
                c133106Nl = null;
            } else {
                C02M.A05("CacheManager.getE2EELegacyAttachmentDataSource", -1603101425);
                c133106Nl = null;
                try {
                    String string = uri.toString();
                    if (string == null || string.length() == 0) {
                        i = 463969520;
                    } else {
                        String scheme = uri.getScheme();
                        if ("file".equalsIgnoreCase(scheme)) {
                            c133106Nl = new C54241Qyt(c116265dO.A0C, c116265dO.A0H.userAgent);
                            i2 = 528505228;
                        } else if ("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) {
                            C133096Nk c133096Nk = new C133096Nk();
                            String str2 = c116265dO.A0H.userAgent;
                            C115755cT c115755cT = c116265dO.A0F;
                            int iA012 = -1;
                            if (c115755cT != null) {
                                iA01 = C115755cT.A01(c115755cT, 8);
                                iA012 = C115755cT.A01(c115755cT, 0);
                            } else {
                                iA01 = -1;
                            }
                            c133106Nl = new C133106Nl(c133096Nk, str2, iA01, iA012);
                            i2 = -1670864806;
                        } else {
                            i = 1023711649;
                        }
                        C02M.A00(i2);
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(290211358);
                    throw th;
                }
            }
            AtomicReference atomicReference2 = qlc.A0I;
            atomicReference2.set(c133106Nl);
            hashCode();
            Object obj2 = atomicReference2.get();
            if (obj2 != null) {
                obj2.hashCode();
            }
            if (c133106Nl != null) {
                try {
                    C6OD c6od = new C6OD();
                    C6OB c6ob = C6OB.$redex_init_class;
                    AtomicReference atomicReference3 = qlc.A0G;
                    C6OB c6ob2 = (C6OB) atomicReference3.get();
                    long j = c6ob2 != null ? c6ob2.A04 : 0L;
                    C6OB c6ob3 = (C6OB) atomicReference3.get();
                    C53713QYu c53713QYu = new C53713QYu(new C6OB(uri, null, j, c6ob3 != null ? c6ob3.A03 : -1L));
                    c53713QYu.A06 = c6od;
                    qlc.A0F.set(c133106Nl.Cf9(c53713QYu.A00()));
                } catch (IOException e) {
                    hashCode();
                    e.getMessage();
                }
            }
        } else {
            hashCode();
            qlc = this.A01;
        }
        qlc.A0C.set(false);
        Object obj3 = qlc.A08;
        synchronized (obj3) {
            obj3.notifyAll();
        }
    }
}
