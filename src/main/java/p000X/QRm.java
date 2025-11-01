package p000X;

import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QRm {
    public CopyOnWriteArrayList A02 = AbstractC50863Ofy.A16();
    public int A00 = 0;
    public C52830Pu9 A01 = null;

    public QRm() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C52495PoN c52495PoN = (C52495PoN) it.next();
            final C53863Qha c53863Qha = c52495PoN.A01;
            Util.A0O(c52495PoN.A00, new Runnable() { // from class: X.RSU
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    QRm qRm = this.A00;
                    C53863Qha c53863Qha2 = c53863Qha;
                    if (C53863Qha.A01(c53863Qha2, qRm.A01, qRm.A00)) {
                        c53863Qha2.A00.A00();
                    }
                }
            });
        }
    }

    public void A01() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C52495PoN c52495PoN = (C52495PoN) it.next();
            final C53863Qha c53863Qha = c52495PoN.A01;
            Util.A0O(c52495PoN.A00, new Runnable() { // from class: X.RSV
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    QRm qRm = this.A00;
                    C53863Qha c53863Qha2 = c53863Qha;
                    if (C53863Qha.A01(c53863Qha2, qRm.A01, qRm.A00)) {
                        c53863Qha2.A00.A01();
                    }
                }
            });
        }
    }

    public void A02() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C52495PoN c52495PoN = (C52495PoN) it.next();
            final C53863Qha c53863Qha = c52495PoN.A01;
            Util.A0O(c52495PoN.A00, new Runnable() { // from class: X.RST
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    QRm qRm = this.A00;
                    C53863Qha c53863Qha2 = c53863Qha;
                    if (C53863Qha.A01(c53863Qha2, qRm.A01, qRm.A00)) {
                        c53863Qha2.A00.A02();
                    }
                }
            });
        }
    }

    public void A03(final int i) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C52495PoN c52495PoN = (C52495PoN) it.next();
            final C53863Qha c53863Qha = c52495PoN.A01;
            Util.A0O(c52495PoN.A00, new Runnable() { // from class: X.RUO
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    QRm qRm = this.A01;
                    C53863Qha c53863Qha2 = c53863Qha;
                    int i2 = i;
                    if (C53863Qha.A01(c53863Qha2, qRm.A01, qRm.A00)) {
                        c53863Qha2.A00.A03(i2);
                    }
                }
            });
        }
    }

    public void A04(final Exception exc) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C52495PoN c52495PoN = (C52495PoN) it.next();
            final C53863Qha c53863Qha = c52495PoN.A01;
            Util.A0O(c52495PoN.A00, new Runnable() { // from class: X.RUP
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    QRm qRm = this.A00;
                    C53863Qha c53863Qha2 = c53863Qha;
                    Exception exc2 = exc;
                    if (C53863Qha.A01(c53863Qha2, qRm.A01, qRm.A00)) {
                        c53863Qha2.A00.A04(exc2);
                    }
                }
            });
        }
    }
}
