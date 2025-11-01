package p000X;

import android.util.Pair;
import com.facebook.common.util.TriState;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.4Jr */
/* loaded from: classes3.dex */
public abstract class AbstractC90374Jr implements InterfaceC88784By {
    public final C44S A00;
    public final InterfaceC88784By A01;
    public final String A02;
    public final String A03;
    public final Map A04 = new HashMap();
    public final boolean A05;

    public AbstractC90374Jr(C44S c44s, InterfaceC88784By interfaceC88784By, String str, String str2, boolean z) {
        this.A01 = interfaceC88784By;
        this.A05 = z;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = c44s;
    }

    public abstract Pair A00(C4Hb c4Hb);

    public abstract Closeable A01(Closeable closeable);

    public synchronized void A02(C2LG c2lg, Object obj) {
        Map map = this.A04;
        if (map.get(obj) == c2lg) {
            map.remove(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC88784By
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        Map map;
        C2LG c2lg;
        boolean z;
        Pair pairCreate;
        AbstractC90374Jr abstractC90374Jr;
        C2LG c2lg2;
        Closeable closeableA01;
        float f;
        int i;
        boolean zBc3;
        try {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("MultiplexProducer#produceResults");
            }
            ((C46J) c4Hb).A05.CMi(c4Hb, this.A03);
            Pair pairA00 = A00(c4Hb);
            while (true) {
                synchronized (this) {
                    try {
                        synchronized (this) {
                            try {
                                map = this.A04;
                                c2lg = (C2LG) map.get(pairA00);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        pairCreate = Pair.create(interfaceC877346o, c4Hb);
                        synchronized (c2lg) {
                            try {
                                abstractC90374Jr = c2lg.A07;
                                Object obj = c2lg.A05;
                                synchronized (abstractC90374Jr) {
                                    c2lg2 = (C2LG) abstractC90374Jr.A04.get(obj);
                                }
                                if (c2lg2 == c2lg) {
                                    break;
                                }
                            } finally {
                            }
                        }
                        C46J.A01(arrayListA02);
                        C46J.A02(arrayListA03);
                        C46J.A00(arrayListA01);
                        synchronized (pairCreate) {
                            try {
                                synchronized (c2lg) {
                                    if (closeableA01 != c2lg.A04) {
                                        closeableA01 = null;
                                    } else if (closeableA01 != null) {
                                        closeableA01 = abstractC90374Jr.A01(closeableA01);
                                    }
                                }
                                if (closeableA01 != null) {
                                    if (f > 0.0f) {
                                        interfaceC877346o.CMz(f);
                                    }
                                    interfaceC877346o.CHQ(closeableA01, i);
                                    C2LG.A05(closeableA01);
                                }
                            } finally {
                            }
                        }
                        c4Hb.A5V(new C4MZ(pairCreate, c2lg));
                        if (z) {
                            C2LG.A04(TriState.valueOf(c4Hb.BaC()), c2lg);
                        }
                        if (zBc3) {
                            return;
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c2lg == null) {
                    synchronized (this) {
                        try {
                            c2lg = new C2LG(this, pairA00);
                            map.put(pairA00, c2lg);
                            z = true;
                        } finally {
                        }
                    }
                } else {
                    z = false;
                }
                pairCreate = Pair.create(interfaceC877346o, c4Hb);
                synchronized (c2lg) {
                }
            }
            c2lg.A06.add(pairCreate);
            ArrayList arrayListA02 = C2LG.A02(c2lg);
            ArrayList arrayListA03 = C2LG.A03(c2lg);
            ArrayList arrayListA01 = C2LG.A01(c2lg);
            closeableA01 = c2lg.A04;
            f = c2lg.A00;
            i = c2lg.A01;
            C46J.A01(arrayListA02);
            C46J.A02(arrayListA03);
            C46J.A00(arrayListA01);
            synchronized (pairCreate) {
            }
        } finally {
            if (C2B6.A00().Bc3()) {
                C2B6.A02();
            }
        }
    }
}
