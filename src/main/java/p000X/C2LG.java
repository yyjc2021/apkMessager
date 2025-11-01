package p000X;

import android.util.Pair;
import com.facebook.common.util.TriState;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.2LG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LG {
    public float A00;
    public int A01;
    public C46J A02;
    public C2LI A03;
    public Closeable A04;
    public final Object A05;
    public final CopyOnWriteArraySet A06 = new CopyOnWriteArraySet();
    public final /* synthetic */ AbstractC90374Jr A07;

    public C2LG(AbstractC90374Jr abstractC90374Jr, Object obj) {
        this.A07 = abstractC90374Jr;
        this.A05 = obj;
    }

    private synchronized EnumC49262Fc A00() {
        EnumC49262Fc enumC49262Fc;
        enumC49262Fc = EnumC49262Fc.A03;
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            EnumC49262Fc enumC49262FcB7Z = ((C4Hb) ((Pair) it.next()).second).B7Z();
            C24750yX.A0G(enumC49262FcB7Z, 1);
            if (enumC49262Fc.ordinal() <= enumC49262FcB7Z.ordinal()) {
                enumC49262Fc = enumC49262FcB7Z;
            }
        }
        return enumC49262Fc;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.2LG) */
    public static synchronized ArrayList A01(C2LG c2lg) {
        ArrayList arrayList;
        synchronized (c2lg) {
            C46J c46j = c2lg.A02;
            if (c46j == null) {
                return null;
            }
            boolean zA06 = c2lg.A06();
            synchronized (c46j) {
                if (zA06 == c46j.A01) {
                    arrayList = null;
                } else {
                    c46j.A01 = zA06;
                    arrayList = new ArrayList(c46j.A0B);
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.2LG) */
    public static synchronized ArrayList A02(C2LG c2lg) {
        ArrayList arrayList;
        synchronized (c2lg) {
            C46J c46j = c2lg.A02;
            if (c46j == null) {
                return null;
            }
            boolean zA07 = c2lg.A07();
            synchronized (c46j) {
                if (zA07 == c46j.A02) {
                    arrayList = null;
                } else {
                    c46j.A02 = zA07;
                    arrayList = new ArrayList(c46j.A0B);
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2LG) */
    public static synchronized ArrayList A03(C2LG c2lg) {
        synchronized (c2lg) {
            C46J c46j = c2lg.A02;
            if (c46j == null) {
                return null;
            }
            return c46j.A03(c2lg.A00());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.2LI, X.46o] */
    public static void A04(TriState triState, final C2LG c2lg) {
        synchronized (c2lg) {
            C0CO.A01(Boolean.valueOf(c2lg.A02 == null));
            C0CO.A01(Boolean.valueOf(c2lg.A03 == null));
            CopyOnWriteArraySet copyOnWriteArraySet = c2lg.A06;
            if (copyOnWriteArraySet.isEmpty()) {
                c2lg.A07.A02(c2lg, c2lg.A05);
                return;
            }
            C4Hb c4Hb = (C4Hb) ((Pair) copyOnWriteArraySet.iterator().next()).second;
            C46J c46j = (C46J) c4Hb;
            C46J c46j2 = new C46J(c2lg.A00(), ((C46J) c4Hb).A04, c46j.A05, c46j.A06, c46j.A07, c46j.A08, c46j.A09, null, c2lg.A07(), c2lg.A06());
            c2lg.A02 = c46j2;
            c46j2.Ck5(c4Hb.Anh());
            if (triState.isSet()) {
                c2lg.A02.Ck4("started_as_prefetch", Boolean.valueOf(triState.asBoolean()));
            }
            ?? r2 = new C4EF() { // from class: X.2LI
                @Override // p000X.C4EF
                public void A03() {
                    try {
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("MultiplexProducer#onCancellation");
                        }
                        C2LG c2lg2 = this.A00;
                        synchronized (c2lg2) {
                            if (c2lg2.A03 == this) {
                                c2lg2.A03 = null;
                                c2lg2.A02 = null;
                                C2LG.A05(c2lg2.A04);
                                c2lg2.A04 = null;
                                C2LG.A04(TriState.UNSET, c2lg2);
                            }
                        }
                        if (C2B6.A00().Bc3()) {
                            C2B6.A02();
                        }
                    } catch (Throwable th) {
                        C2B6.A01();
                        throw th;
                    }
                }

                @Override // p000X.C4EF
                public void A04(float f) {
                    C46J c46j3;
                    try {
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("MultiplexProducer#onProgressUpdate");
                        }
                        C2LG c2lg2 = this.A00;
                        C44S c44s = c2lg2.A07.A00;
                        if (!c44s.AnL().A0B && (!c44s.AnL().A0C || (c46j3 = c2lg2.A02) == null || !c46j3.BaC())) {
                            synchronized (c2lg2) {
                                try {
                                    if (c2lg2.A03 == this) {
                                        c2lg2.A00 = f;
                                        Iterator it = c2lg2.A06.iterator();
                                        while (it.hasNext()) {
                                            Pair pair = (Pair) it.next();
                                            synchronized (pair) {
                                                try {
                                                    ((InterfaceC877346o) pair.first).CMz(f);
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (C2B6.A00().Bc3()) {
                            C2B6.A02();
                        }
                    } catch (Throwable th2) {
                        C2B6.A01();
                        throw th2;
                    }
                }

                @Override // p000X.C4EF
                public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                    AbstractC90374Jr abstractC90374Jr;
                    Closeable closeable = (Closeable) obj;
                    try {
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("MultiplexProducer#onNewResult");
                        }
                        C2LG c2lg2 = this.A00;
                        synchronized (c2lg2) {
                            try {
                                if (c2lg2.A03 == this) {
                                    C2LG.A05(c2lg2.A04);
                                    c2lg2.A04 = null;
                                    CopyOnWriteArraySet copyOnWriteArraySet2 = c2lg2.A06;
                                    Iterator it = copyOnWriteArraySet2.iterator();
                                    int size = copyOnWriteArraySet2.size();
                                    int i2 = i & 1;
                                    if (i2 == 1) {
                                        copyOnWriteArraySet2.clear();
                                        abstractC90374Jr = c2lg2.A07;
                                        abstractC90374Jr.A02(c2lg2, c2lg2.A05);
                                    } else {
                                        abstractC90374Jr = c2lg2.A07;
                                        c2lg2.A04 = abstractC90374Jr.A01(closeable);
                                        c2lg2.A01 = i;
                                    }
                                    while (it.hasNext()) {
                                        Pair pair = (Pair) it.next();
                                        synchronized (pair) {
                                            if (i2 == 1) {
                                                try {
                                                    C4Hb c4Hb2 = (C4Hb) pair.second;
                                                    ((C46J) c4Hb2).A05.CMg(c4Hb2, abstractC90374Jr.A03, null);
                                                    C46J c46j3 = c2lg2.A02;
                                                    if (c46j3 != null) {
                                                        ((C4Hb) pair.second).Ck5(c46j3.A0C);
                                                    }
                                                    ((C4Hb) pair.second).Ck4(abstractC90374Jr.A02, Integer.valueOf(size));
                                                } finally {
                                                }
                                            }
                                            ((InterfaceC877346o) pair.first).CHQ(closeable, i);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (C2B6.A00().Bc3()) {
                            C2B6.A02();
                        }
                    } catch (Throwable th2) {
                        C2B6.A01();
                        throw th2;
                    }
                }

                @Override // p000X.C4EF
                public void A06(Throwable th) {
                    try {
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("MultiplexProducer#onFailure");
                        }
                        C2LG c2lg2 = this.A00;
                        synchronized (c2lg2) {
                            try {
                                if (c2lg2.A03 == this) {
                                    CopyOnWriteArraySet copyOnWriteArraySet2 = c2lg2.A06;
                                    Iterator it = copyOnWriteArraySet2.iterator();
                                    copyOnWriteArraySet2.clear();
                                    AbstractC90374Jr abstractC90374Jr = c2lg2.A07;
                                    abstractC90374Jr.A02(c2lg2, c2lg2.A05);
                                    C2LG.A05(c2lg2.A04);
                                    c2lg2.A04 = null;
                                    while (it.hasNext()) {
                                        Pair pair = (Pair) it.next();
                                        synchronized (pair) {
                                            try {
                                                C4Hb c4Hb2 = (C4Hb) pair.second;
                                                ((C46J) c4Hb2).A05.CMe(c4Hb2, abstractC90374Jr.A03, th, null);
                                                C46J c46j3 = c2lg2.A02;
                                                if (c46j3 != null) {
                                                    ((C4Hb) pair.second).Ck5(c46j3.A0C);
                                                }
                                                ((InterfaceC877346o) pair.first).onFailure(th);
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (C2B6.A00().Bc3()) {
                            C2B6.A02();
                        }
                    } catch (Throwable th3) {
                        C2B6.A01();
                        throw th3;
                    }
                }
            };
            c2lg.A03 = r2;
            c2lg.A07.A01.CjS(r2, c2lg.A02);
        }
    }

    public static void A05(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
    }

    private synchronized boolean A06() {
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            if (((C4Hb) ((Pair) it.next()).second).BYd()) {
                return true;
            }
        }
        return false;
    }

    private synchronized boolean A07() {
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            if (!((C4Hb) ((Pair) it.next()).second).BaC()) {
                return false;
            }
        }
        return true;
    }
}
