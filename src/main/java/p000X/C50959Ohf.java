package p000X;

import android.os.ConditionVariable;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ohf */
/* loaded from: classes10.dex */
public final class C50959Ohf extends AbstractC50944OhQ implements InterfaceC165007nB {
    public static final HashSet A0G = AnonymousClass001.A0x();
    public C52128Pcc A00;
    public boolean A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public long A06;
    public final InterfaceC165517o7 A07;
    public final C50951OhX A08;
    public final File A09;
    public final Object A0A;
    public final ArrayList A0B;
    public final HashMap A0C;
    public final Random A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C50959Ohf(C115605cA c115605cA, InterfaceC165517o7 interfaceC165517o7, C50951OhX c50951OhX, File file, ArrayList arrayList, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(c115605cA, interfaceC165517o7, arrayList);
        this.A0A = AnonymousClass001.A0S();
        this.A06 = 0L;
        try {
            AbstractC115865ce.A01("VPS-SimpleCacheV2Constructor");
            this.A09 = file;
            this.A07 = interfaceC165517o7;
            this.A08 = c50951OhX;
            this.A0C = AnonymousClass001.A0w();
            this.A0D = new Random();
            this.A0B = AnonymousClass001.A0v(arrayList);
            this.A05 = z;
            this.A04 = z2;
            this.A02 = j;
            this.A0F = z3;
            this.A0E = z4;
            this.A03 = z5;
            ConditionVariable conditionVariable = z6 ? null : new ConditionVariable();
            new C50960Ohg(conditionVariable, this).start();
            if (conditionVariable != null) {
                conditionVariable.block();
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }

    private void A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = Collections.unmodifiableCollection(this.A08.A03.values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C51020Oie) it.next()).A04.iterator();
            while (it2.hasNext()) {
                C116825eJ c116825eJ = (C116825eJ) it2.next();
                if (c116825eJ.A05.length() != c116825eJ.A03) {
                    arrayListA0t.add(c116825eJ);
                }
            }
        }
        for (int i = 0; i < arrayListA0t.size(); i++) {
            A03((C116825eJ) arrayListA0t.get(i));
        }
    }

    private synchronized void A01() {
        C52128Pcc c52128Pcc = this.A00;
        if (c52128Pcc != null) {
            throw c52128Pcc;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C50959Ohf c50959Ohf, File file, File[] fileArr, boolean z) {
        if (fileArr == null || (fileArr.length) == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (!z) {
                C51014OiY c51014OiYA00 = C51014OiY.A00(c50959Ohf.A08, file2, -1L);
                if (c51014OiYA00 != null) {
                    c50959Ohf.A04(c51014OiYA00);
                } else if (!c50959Ohf.A0E) {
                    file2.delete();
                }
            } else if (name.indexOf(46) == -1) {
                A02(c50959Ohf, file2, file2.listFiles(), false);
            } else if (name.startsWith("cached_content_index.exi") || name.endsWith(".uid")) {
            }
        }
    }

    private void A03(C116825eJ c116825eJ) {
        C50951OhX c50951OhX = this.A08;
        String str = c116825eJ.A06;
        C51020Oie c51020Oie = (C51020Oie) c50951OhX.A03.get(str);
        if (c51020Oie == null || !c51020Oie.A04.remove(c116825eJ)) {
            return;
        }
        File file = c116825eJ.A05;
        if (file != null) {
            file.delete();
        }
        this.A06 -= c116825eJ.A03;
        super.A04.remove(str);
        c50951OhX.A02(c51020Oie.A02);
        A0A(c116825eJ);
    }

    private void A04(C51014OiY c51014OiY) {
        C50951OhX c50951OhX = this.A08;
        String str = c51014OiY.A06;
        c50951OhX.A00(str).A04.add(c51014OiY);
        this.A06 += c51014OiY.A03;
        List list = (List) this.A0C.get(str);
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((InterfaceC164547mM) list.get(size)).CVN(this, c51014OiY);
                }
            }
        }
        this.A07.CVN(this, c51014OiY);
    }

    public static void A05(File file) throws C52128Pcc {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String strA0Z = AnonymousClass001.A0Z(file, "Failed to create cache directory: ", AnonymousClass001.A0k());
        C18960nH.A0E("SimpleCacheV2", strA0Z);
        throw new C52128Pcc(strA0Z);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized NavigableSet A6T(InterfaceC164547mM interfaceC164547mM, String str) {
        AbstractC116205dI.A01(str);
        AbstractC116205dI.A01(interfaceC164547mM);
        HashMap map = this.A0C;
        List listA14 = AbstractC50863Ofy.A14(str, map);
        if (listA14 == null) {
            listA14 = AnonymousClass001.A0t();
            map.put(str, listA14);
        }
        listA14.add(interfaceC164547mM);
        return AdC(str);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void A6V(String str) {
        super.A04.add(str);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void A94(C53857QhR c53857QhR, String str) {
        A01();
        C50951OhX c50951OhX = this.A08;
        C51020Oie c51020OieA00 = c50951OhX.A00(str);
        c51020OieA00.A00 = c51020OieA00.A00.A01(c53857QhR);
        if (!r0.equals(r1)) {
            ((C50952OhY) c50951OhX.A00).A01 = true;
        }
        try {
            c50951OhX.A01();
        } catch (IOException e) {
            throw new C52128Pcc(e);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void AH0(File file, long j) {
        if (file.exists()) {
            if (j == 0) {
                file.delete();
            } else {
                C50951OhX c50951OhX = this.A08;
                C51014OiY c51014OiYA00 = C51014OiY.A00(c50951OhX, file, j);
                AbstractC116205dI.A01(c51014OiYA00);
                C51020Oie c51020Oie = (C51020Oie) c50951OhX.A03.get(c51014OiYA00.A06);
                AbstractC116205dI.A01(c51020Oie);
                long j2 = c51014OiYA00.A04;
                long j3 = c51014OiYA00.A03;
                AbstractC116205dI.A06(c51020Oie.A01(j2, j3));
                long jA00 = AbstractC53264Q9q.A00(c51020Oie.A00);
                if (jA00 != -1) {
                    AbstractC116205dI.A06(j2 + j3 <= jA00);
                }
                A04(c51014OiYA00);
                try {
                    c50951OhX.A01();
                    notifyAll();
                } catch (IOException e) {
                    throw new C52128Pcc(e);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized long Ad7() {
        return this.A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001b A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {, blocks: (B:18:0x0001, B:20:0x000d, B:22:0x0015, B:23:0x001b), top: B:29:0x0001 }] */
    @Override // p000X.InterfaceC165007nB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized NavigableSet AdC(String str) {
        TreeSet treeSet;
        C51020Oie c51020Oie = (C51020Oie) this.A08.A03.get(str);
        if (c51020Oie != null) {
            TreeSet treeSet2 = c51020Oie.A04;
            treeSet = !treeSet2.isEmpty() ? new TreeSet((Collection) treeSet2) : new TreeSet();
        }
        return treeSet;
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized InterfaceC55562RkV AgK(String str) {
        C51020Oie c51020Oie;
        c51020Oie = (C51020Oie) this.A08.A03.get(str);
        return c51020Oie != null ? c51020Oie.A00 : C51018Oic.A02;
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized Set AvA() {
        return C18N.A0y(this.A08.A03.keySet());
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x008b  */
    @Override // p000X.InterfaceC165007nB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean BVk(String str, long j, long j2) {
        boolean z;
        long jMin;
        z = true;
        C51020Oie c51020Oie = (C51020Oie) this.A08.A03.get(str);
        if (c51020Oie != null) {
            AbstractC116205dI.A05(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))));
            AbstractC116205dI.A05(j2 >= 0);
            C51014OiY c51014OiYA00 = c51020Oie.A00(j, j2);
            if (!c51014OiYA00.A07) {
                long j3 = c51014OiYA00.A03;
                jMin = -Math.min(j3 != -1 ? j3 : Long.MAX_VALUE, j2);
            } else {
                long j4 = j + j2;
                long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
                long jMax = c51014OiYA00.A04 + c51014OiYA00.A03;
                if (jMax < j5) {
                    for (C116825eJ c116825eJ : c51020Oie.A04.tailSet(c51014OiYA00, false)) {
                        long j6 = c116825eJ.A04;
                        if (j6 > jMax) {
                            break;
                        }
                        jMax = Math.max(jMax, j6 + c116825eJ.A03);
                        if (jMax >= j5) {
                            break;
                        }
                    }
                }
                jMin = Math.min(jMax - j, j2);
            }
            if (jMin < j2) {
                z = false;
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BVm(String str, long j, long j2) {
        if (!this.A05 || this.A01) {
            return BVk(str, j, j2);
        }
        return false;
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BYs(String str) {
        return super.A04.contains(str);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void Cmp(C116825eJ c116825eJ) {
        C50951OhX c50951OhX = this.A08;
        C51020Oie c51020Oie = (C51020Oie) c50951OhX.A03.get(c116825eJ.A06);
        AbstractC116205dI.A01(c51020Oie);
        long j = c116825eJ.A04;
        int i = 0;
        while (true) {
            ArrayList arrayList = c51020Oie.A03;
            if (i >= arrayList.size()) {
                throw AbstractC50863Ofy.A0g();
            }
            if (((C52485PoA) arrayList.get(i)).A01 == j) {
                arrayList.remove(i);
                c50951OhX.A02(c51020Oie.A02);
                notifyAll();
            } else {
                i++;
            }
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void Cp0(InterfaceC164547mM interfaceC164547mM, String str) {
        HashMap map = this.A0C;
        List listA14 = AbstractC50863Ofy.A14(str, map);
        if (listA14 != null) {
            listA14.remove(interfaceC164547mM);
            if (listA14.isEmpty()) {
                map.remove(str);
            }
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void CpW(String str) {
        Iterator it = AdC(str).iterator();
        while (it.hasNext()) {
            A03((C116825eJ) it.next());
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void Cpa(C116825eJ c116825eJ) {
        A03(c116825eJ);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized File DC8(String str, long j, long j2) {
        File fileA0F;
        StringBuilder sbA0k;
        A01();
        C51020Oie c51020Oie = (C51020Oie) this.A08.A03.get(str);
        AbstractC116205dI.A01(c51020Oie);
        AbstractC116205dI.A06(c51020Oie.A01(j, j2));
        File file = this.A09;
        if (!file.exists()) {
            A05(file);
            A00();
        }
        this.A07.CVv(this, str, j, j2);
        String string = Integer.toString(this.A0D.nextInt(10));
        if (this.A0F && str != null && !str.isEmpty()) {
            string = str.replaceAll("[^a-z0-9.-]", "_");
            if (string.length() > 64) {
                string = string.substring(0, 64);
            }
        }
        fileA0F = AnonymousClass001.A0F(file, string);
        if (!fileA0F.exists()) {
            A05(fileA0F);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = c51020Oie.A01;
        sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append(".");
        sbA0k.append(j);
        sbA0k.append(".");
        sbA0k.append(jCurrentTimeMillis);
        return AnonymousClass001.A0F(fileA0F, AnonymousClass001.A0e(".v3.exo", sbA0k));
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00c2, code lost:
    
        p000X.C18960nH.A0F("SimpleCacheV2", p000X.AbstractC10760Rg.A0u(p000X.AbstractC93724aA.A00(1289), p000X.AbstractC93724aA.A00(1398), r30, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00f7, code lost:
    
        r0 = -173080962;
     */
    @Override // p000X.InterfaceC165007nB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized C116825eJ DCa(Integer num, String str, long j, long j2) {
        int i;
        C02M.A05("SimpleCacheV2.startReadWrite", 1923924612);
        try {
            A01();
            long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
            boolean zA1O = AnonymousClass001.A1O((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)));
            while (true) {
                C116825eJ c116825eJDCb = DCb(num, str, j, -1L);
                if (c116825eJDCb != null) {
                    C02M.A00(1687021248);
                    return c116825eJDCb;
                }
                if (this.A04 && zA1O) {
                    HashMap map = this.A08.A03;
                    if (((C51020Oie) map.get(str)) != null) {
                        C51014OiY c51014OiYA00 = ((C51020Oie) map.get(str)).A00(j, -1L);
                        long j3 = this.A02;
                        if (j3 > 0 && num != C0RG.A00 && num != C0RG.A0N && c51014OiYA00.A08 > 0 && SystemClock.elapsedRealtime() - c51014OiYA00.A08 > j3) {
                            i = 999459697;
                            break;
                        }
                        c51014OiYA00.A00++;
                    }
                    wait();
                    if (((C51020Oie) map.get(str)) != null) {
                        ((C51020Oie) map.get(str)).A00(j, -1L).A00--;
                    }
                } else {
                    long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
                    HashMap map2 = this.A08.A03;
                    if (((C51020Oie) map2.get(str)) != null) {
                        long j4 = ((C51020Oie) map2.get(str)).A00(j, -1L).A01;
                        if (j4 > 0) {
                            long jA0I = AbstractC50863Ofy.A0I(j4);
                            if (jA0I > j2) {
                                break;
                            }
                            jElapsedRealtime2 = j2 - jA0I;
                        }
                    }
                    if (!zA1O) {
                        if (jElapsedRealtime2 <= 0) {
                            i = 639375512;
                            break;
                        }
                    } else {
                        jElapsedRealtime2 = 0;
                    }
                    wait(jElapsedRealtime2);
                }
            }
            C02M.A00(i);
            return null;
        } catch (Throwable th) {
            C02M.A00(-704966203);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00dc A[Catch: all -> 0x0104, LOOP:1: B:100:0x00b1->B:112:0x00dc, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:70:0x0005, B:72:0x0018, B:73:0x0028, B:75:0x002c, B:77:0x0060, B:83:0x007d, B:85:0x0081, B:86:0x008b, B:89:0x0092, B:91:0x0096, B:99:0x00ac, B:100:0x00b1, B:102:0x00b9, B:104:0x00c7, B:110:0x00d7, B:112:0x00dc, B:109:0x00d2, B:116:0x00e2, B:118:0x00f3, B:78:0x0065, B:80:0x006d, B:82:0x0079), top: B:124:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00df A[EDGE_INSN: B:129:0x00df->B:113:0x00df BREAK  A[LOOP:1: B:100:0x00b1->B:112:0x00dc], SYNTHETIC] */
    @Override // p000X.InterfaceC165007nB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized C116825eJ DCb(Integer num, String str, long j, long j2) {
        C51014OiY c51014OiYA00;
        int i;
        long j3 = j2;
        synchronized (this) {
            A01();
            C50951OhX c50951OhX = this.A08;
            HashMap map = c50951OhX.A03;
            C51020Oie c51020Oie = (C51020Oie) map.get(str);
            if (c51020Oie == null) {
                c51014OiYA00 = new C51014OiY(null, str, j, j3, -9223372036854775807L);
            } else {
                while (true) {
                    c51014OiYA00 = c51020Oie.A00(j, j3);
                    if (!c51014OiYA00.A07 || c51014OiYA00.A05.length() == c51014OiYA00.A03) {
                        break;
                    }
                    A00();
                }
            }
            if (c51014OiYA00.A07) {
                C51020Oie c51020Oie2 = (C51020Oie) map.get(str);
                long j4 = c51014OiYA00.A02;
                TreeSet treeSet = c51020Oie2.A04;
                AbstractC116205dI.A06(treeSet.remove(c51014OiYA00));
                File file = c51014OiYA00.A05;
                AbstractC116205dI.A01(file);
                String str2 = c51014OiYA00.A06;
                C51014OiY c51014OiY = new C51014OiY(file, str2, c51014OiYA00.A04, c51014OiYA00.A03, j4);
                treeSet.add(c51014OiY);
                List listA14 = AbstractC50863Ofy.A14(str2, this.A0C);
                if (listA14 != null) {
                    int size = listA14.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ((InterfaceC164547mM) listA14.get(size)).CVP(this, c51014OiYA00, c51014OiY);
                    }
                }
                this.A07.CVP(this, c51014OiYA00, c51014OiY);
                return c51014OiY;
            }
            boolean z = this.A03;
            if (z && num == C0RG.A00) {
                long j5 = 2097152;
                if (j2 <= 2097152) {
                    j5 = 81920;
                    if (j2 >= 81920) {
                        j5 = j3;
                    }
                }
                j3 = j5;
            }
            C51020Oie c51020OieA00 = c50951OhX.A00(str);
            int i2 = 0;
            while (true) {
                ArrayList arrayList = c51020OieA00.A03;
                if (i2 >= arrayList.size()) {
                    C52485PoA c52485PoA = new C52485PoA();
                    c52485PoA.A01 = j;
                    c52485PoA.A00 = j3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayList.add(c52485PoA);
                    if (z) {
                        c51014OiYA00 = new C51014OiY(null, str, j, j3, -9223372036854775807L);
                    }
                    return c51014OiYA00;
                }
                C52485PoA c52485PoA2 = (C52485PoA) arrayList.get(i2);
                long j6 = c52485PoA2.A01;
                if (j6 > j) {
                    if (j3 == -1) {
                        break;
                    }
                    i = ((j + j3) > j6 ? 1 : ((j + j3) == j6 ? 0 : -1));
                    if (i <= 0) {
                    }
                } else {
                    long j7 = c52485PoA2.A00;
                    if (j7 == -1) {
                        break;
                    }
                    i = ((j6 + j7) > j ? 1 : ((j6 + j7) == j ? 0 : -1));
                    if (i <= 0) {
                        break;
                    }
                    i2++;
                }
            }
            return null;
        }
    }
}
