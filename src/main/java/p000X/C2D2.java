package p000X;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.logging.Level;

/* renamed from: X.2D2 */
/* loaded from: classes2.dex */
public abstract class C2D2 implements Closeable, Cloneable {
    public static int A04;
    public boolean A00;
    public final InterfaceC90704Lc A01;
    public final C54202bK A02;
    public final Throwable A03;
    public static final C4AP A06 = new C4AP() { // from class: X.2D3
        @Override // p000X.C4AP
        public /* bridge */ /* synthetic */ void Cml(Object obj) throws IOException {
            Closeable closeable = (Closeable) obj;
            if (closeable != null) {
                try {
                    try {
                        closeable.close();
                    } catch (IOException e) {
                        C4FW.A00.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
                    }
                } catch (IOException unused) {
                }
            }
        }
    };
    public static final InterfaceC90704Lc A05 = new InterfaceC90704Lc() { // from class: X.2D4
        @Override // p000X.InterfaceC90704Lc
        public void Cqq(C54202bK c54202bK, Throwable th) {
            Object objA00 = c54202bK.A00();
            AbstractC17300kB.A04(C2D2.class, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c54202bK)), objA00 == null ? null : objA00.getClass().getName());
        }
    };

    public C2D2(InterfaceC90704Lc interfaceC90704Lc, C4AP c4ap, Object obj, boolean z) {
        this.A00 = false;
        this.A02 = new C54202bK(c4ap, obj, z);
        this.A01 = interfaceC90704Lc;
        this.A03 = null;
    }

    public static C2D2 A00(InterfaceC90704Lc interfaceC90704Lc, C4AP c4ap, Object obj) {
        if (obj != null) {
            return A01(interfaceC90704Lc, c4ap, obj);
        }
        return null;
    }

    public static C2D2 A01(final InterfaceC90704Lc interfaceC90704Lc, final C4AP c4ap, final Object obj) {
        if ((obj instanceof Bitmap) || (obj instanceof InterfaceC90434Jz)) {
            int i = A04;
            if (i == 1) {
                return new C2D2(interfaceC90704Lc, c4ap, obj) { // from class: X.318
                    @Override // p000X.C2D2
                    public /* bridge */ /* synthetic */ Object clone() {
                        return this;
                    }

                    @Override // p000X.C2D2, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }

                    public void finalize() {
                        int i2;
                        int iA03 = C0DX.A03(-924156547);
                        try {
                            synchronized (this) {
                                try {
                                    if (this.A00) {
                                        i2 = 788644167;
                                    } else {
                                        C54202bK c54202bK = this.A02;
                                        Object objA00 = c54202bK.A00();
                                        AbstractC17300kB.A0B("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c54202bK)), objA00 == null ? null : AnonymousClass001.A0Y(objA00));
                                        c54202bK.A01();
                                        i2 = 1346777502;
                                    }
                                } catch (Throwable th) {
                                    C0DX.A09(2123379378, iA03);
                                    throw th;
                                }
                            }
                            C0DX.A09(i2, iA03);
                        } catch (Throwable th2) {
                            C0DX.A09(1299523545, iA03);
                            throw th2;
                        }
                    }
                };
            }
            if (i == 2) {
                return new AnonymousClass316(interfaceC90704Lc, c4ap, obj, false);
            }
            if (i == 3) {
                return new AnonymousClass317(null, null, obj, false);
            }
        }
        return new C54192bJ(interfaceC90704Lc, c4ap, obj);
    }

    public static C2D2 A02(C2D2 c2d2) {
        if (c2d2 != null) {
            return c2d2.A08();
        }
        return null;
    }

    public static C2D2 A03(Closeable closeable) {
        return A00(A05, A06, closeable);
    }

    public static void A04(C2D2 c2d2) {
        if (c2d2 != null) {
            c2d2.close();
        }
    }

    public static void A05(Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                A04((C2D2) it.next());
            }
        }
    }

    public static boolean A06(C2D2 c2d2) {
        return c2d2 != null && c2d2.A0A();
    }

    public C2D2 A07() {
        if (!(this instanceof AnonymousClass316)) {
            return this;
        }
        C0CO.A04(A0A());
        return new AnonymousClass316(this.A01, this.A02, this.A03);
    }

    public synchronized C2D2 A08() {
        if (!A0A()) {
            return null;
        }
        return A07();
    }

    public synchronized Object A09() {
        Object objA00;
        boolean z = !this.A00;
        if (z) {
            objA00 = this.A02.A00();
            if (objA00 == null) {
                C0CO.A02(objA00);
            }
        } else {
            C0CO.A04(z);
        }
        throw C0RU.createAndThrow();
        return objA00;
    }

    public synchronized boolean A0A() {
        return !this.A00;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        throw C0RU.createAndThrow();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (this.A00) {
                return;
            }
            this.A00 = true;
            this.A02.A01();
        }
    }

    public C2D2(InterfaceC90704Lc interfaceC90704Lc, C54202bK c54202bK, Throwable th) {
        this.A00 = false;
        if (c54202bK != null) {
            this.A02 = c54202bK;
            c54202bK.A02();
            this.A01 = interfaceC90704Lc;
            this.A03 = th;
            return;
        }
        C0CO.A02(c54202bK);
        throw C0RU.createAndThrow();
    }
}
