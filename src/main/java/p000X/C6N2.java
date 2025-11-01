package p000X;

import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.6N2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6N2 {
    public final int A00;
    public final C132726Lz A01;
    public final CopyOnWriteArrayList A02;

    public C6N2(C132726Lz c132726Lz, CopyOnWriteArrayList copyOnWriteArrayList, int i) {
        this.A02 = copyOnWriteArrayList;
        this.A00 = i;
        this.A01 = c132726Lz;
    }

    public void A00() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            final InterfaceC55929Rsf interfaceC55929Rsf = c6ny.A01;
            Util.A0O(c6ny.A00, new Runnable() { // from class: X.RPZ
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N2 c6n2 = this.A00;
                    interfaceC55929Rsf.C2B(c6n2.A01, c6n2.A00);
                }
            });
        }
    }

    public void A01() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            final InterfaceC55929Rsf interfaceC55929Rsf = c6ny.A01;
            Util.A0O(c6ny.A00, new Runnable() { // from class: X.RPY
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N2 c6n2 = this.A00;
                    interfaceC55929Rsf.C2C(c6n2.A01, c6n2.A00);
                }
            });
        }
    }

    public void A02() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            final InterfaceC55929Rsf interfaceC55929Rsf = c6ny.A01;
            Util.A0O(c6ny.A00, new Runnable() { // from class: X.RPa
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N2 c6n2 = this.A00;
                    interfaceC55929Rsf.C2G(c6n2.A01, c6n2.A00);
                }
            });
        }
    }

    public void A03(final int i) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            final InterfaceC55929Rsf interfaceC55929Rsf = c6ny.A01;
            Util.A0O(c6ny.A00, new Runnable() { // from class: X.RSr
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N2 c6n2 = this.A01;
                    InterfaceC55929Rsf interfaceC55929Rsf2 = interfaceC55929Rsf;
                    int i2 = i;
                    interfaceC55929Rsf2.C2D(c6n2.A01, c6n2.A00, i2);
                }
            });
        }
    }

    public void A04(final Exception exc) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            final InterfaceC55929Rsf interfaceC55929Rsf = c6ny.A01;
            Util.A0O(c6ny.A00, new Runnable() { // from class: X.RSq
                public static final String __redex_internal_original_name = "DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C6N2 c6n2 = this.A00;
                    interfaceC55929Rsf.C2E(c6n2.A01, exc, c6n2.A00);
                }
            });
        }
    }

    public C6N2() {
        this(null, new CopyOnWriteArrayList(), 0);
    }
}
