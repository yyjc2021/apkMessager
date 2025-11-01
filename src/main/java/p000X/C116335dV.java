package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.util.Util;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.regex.Matcher;

/* renamed from: X.5dV */
/* loaded from: classes4.dex */
public final class C116335dV extends AbstractC50944OhQ {
    public boolean A00;
    public int A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final File A06;
    public final Object A07;
    public final Handler A08;
    public final HashMap A09;
    public final HashMap A0A;
    public final Random A0B;

    public C116335dV(Handler handler, C115605cA c115605cA, InterfaceC165517o7 interfaceC165517o7, File file, ArrayList arrayList, int i, long j, boolean z, boolean z2, boolean z3) {
        super(c115605cA, interfaceC165517o7, arrayList);
        this.A07 = new Object();
        try {
            AbstractC115865ce.A01("VPS-SimpleCacheConstructor");
            this.A04 = z2;
            this.A06 = file;
            this.A0A = new HashMap();
            this.A09 = new HashMap();
            this.A0B = new Random();
            this.A03 = z3;
            this.A01 = i;
            this.A05 = z;
            this.A02 = j;
            this.A08 = handler;
            new Thread() { // from class: X.5dX
                public static final String __redex_internal_original_name = "SimpleCache$1";

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    C116335dV c116335dV = this.A00;
                    synchronized (c116335dV) {
                        try {
                            AbstractC115865ce.A01("VPS-SimpleCacheInit");
                            File file2 = c116335dV.A06;
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            C116335dV.A03(c116335dV, file2, true);
                            AbstractC115865ce.A00();
                            Object obj = c116335dV.A07;
                            synchronized (obj) {
                                try {
                                    c116335dV.A00 = true;
                                    obj.notifyAll();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            AbstractC115865ce.A00();
                            throw th2;
                        }
                    }
                }
            }.start();
        } finally {
            AbstractC115865ce.A00();
        }
    }

    private C116825eJ A00(C116825eJ c116825eJ) {
        String str = c116825eJ.A06;
        long j = c116825eJ.A04;
        NavigableSet navigableSet = (NavigableSet) super.A01.get(str);
        if (navigableSet != null) {
            C116825eJ c116825eJ2 = (C116825eJ) navigableSet.floor(c116825eJ);
            if (c116825eJ2 != null) {
                long j2 = c116825eJ2.A04;
                if (j2 <= j && j < j2 + c116825eJ2.A03) {
                    if (c116825eJ2.A05.exists()) {
                        return c116825eJ2;
                    }
                    A02();
                    return A00(c116825eJ);
                }
            }
            C116825eJ c116825eJ3 = (C116825eJ) navigableSet.ceiling(c116825eJ);
            if (c116825eJ3 != null) {
                return new C116825eJ(null, str, j, c116825eJ3.A04 - j, -1L, false);
            }
        }
        return new C116825eJ(null, str, j, -1L, -1L, false);
    }

    private synchronized C116825eJ A01(C116825eJ c116825eJ, Integer num) {
        try {
            AbstractC115865ce.A01("exo-startReadWriteNonBlocking");
            C116825eJ c116825eJA00 = A00(c116825eJ);
            if (!c116825eJA00.A07) {
                HashMap map = this.A0A;
                String str = c116825eJ.A06;
                if (map.containsKey(str)) {
                    return null;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c116825eJA00.A01 = jElapsedRealtime;
                c116825eJA00.A08 = jElapsedRealtime;
                map.put(str, c116825eJA00);
                return c116825eJA00;
            }
            AbstractMap abstractMap = super.A01;
            String str2 = c116825eJA00.A06;
            NavigableSet navigableSet = (NavigableSet) abstractMap.get(str2);
            if (navigableSet == null || !navigableSet.remove(c116825eJA00)) {
                InterfaceC165517o7 interfaceC165517o7 = super.A00;
                int i = (int) c116825eJA00.A04;
                int i2 = (int) c116825eJA00.A03;
                interfaceC165517o7.C3Q("startReadWriteNonBlocking", str2, i, i2);
                Iterator it = super.A02.iterator();
                while (it.hasNext()) {
                    ((InterfaceC165517o7) it.next()).C3Q("startReadWriteNonBlocking", str2, i, i2);
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = c116825eJA00.A05;
            File parentFile = file.getParentFile();
            long j = c116825eJA00.A04;
            File fileA00 = AbstractC139636gD.A00(parentFile, str2, j, jCurrentTimeMillis, true);
            file.renameTo(fileA00);
            C116825eJ c116825eJ2 = new C116825eJ(fileA00, str2, j, fileA00.length(), jCurrentTimeMillis, true);
            navigableSet.add(c116825eJ2);
            List list = (List) super.A03.get(str2);
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    ((InterfaceC164547mM) list.get(size)).CVQ(this, c116825eJA00, c116825eJ2, num);
                }
            }
            super.A00.CVQ(this, c116825eJA00, c116825eJ2, num);
            Iterator it2 = super.A02.iterator();
            while (it2.hasNext()) {
                ((InterfaceC164547mM) it2.next()).CVQ(this, c116825eJA00, c116825eJ2, num);
            }
            return c116825eJ2;
        } finally {
            AbstractC115865ce.A00();
        }
    }

    private void A02() {
        Iterator itA10 = AnonymousClass001.A10(super.A01);
        while (itA10.hasNext()) {
            Iterator it = ((NavigableSet) C18P.A0g(itA10)).iterator();
            boolean z = true;
            while (it.hasNext()) {
                C116825eJ c116825eJ = (C116825eJ) it.next();
                if (c116825eJ.A05.exists()) {
                    z = false;
                } else {
                    it.remove();
                    if (c116825eJ.A07) {
                        super.A06 -= c116825eJ.A03;
                    }
                    A0A(c116825eJ);
                }
            }
            if (z) {
                itA10.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C116335dV c116335dV, File file, boolean z) throws NumberFormatException {
        int iLastIndexOf;
        int iLastIndexOf2;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            if (!z && fileArrListFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.getName().indexOf(46) == -1) {
                    A03(c116335dV, file2, false);
                } else {
                    long length = file2.length();
                    String name = file2.getName();
                    int iLastIndexOf3 = name.lastIndexOf(46);
                    if (iLastIndexOf3 == -1 || (iLastIndexOf = name.lastIndexOf(46, iLastIndexOf3 - 1)) == -1 || (iLastIndexOf2 = name.lastIndexOf(46, iLastIndexOf - 1)) == -1) {
                        file2.delete();
                    } else {
                        String strSubstring = name.substring(iLastIndexOf2 + 1, iLastIndexOf);
                        int iLastIndexOf4 = name.lastIndexOf(46, iLastIndexOf2 - 1);
                        if (iLastIndexOf4 != -1) {
                            String strSubstring2 = name.substring(iLastIndexOf4 + 1, iLastIndexOf2);
                            String strSubstring3 = name.substring(0, iLastIndexOf4);
                            if (length == -1) {
                                length = file2.length();
                            }
                            if (length != 0) {
                                try {
                                    long j = Long.parseLong(strSubstring);
                                    long j2 = Long.parseLong(strSubstring2);
                                    if (length <= 0) {
                                        length = file2.length();
                                    }
                                    c116335dV.A04(new C116825eJ(file2, strSubstring3, j2, length, j, true));
                                } catch (NumberFormatException e) {
                                    Log.e("CacheSpan", AbstractC10760Rg.A0Z("invalid filename: ", name), e);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void A04(C116825eJ c116825eJ) {
        AbstractMap abstractMap = super.A01;
        String str = c116825eJ.A06;
        Collection treeSet = (Collection) abstractMap.get(str);
        if (treeSet == null) {
            treeSet = new TreeSet();
            abstractMap.put(str, treeSet);
        }
        treeSet.add(c116825eJ);
        super.A06 += c116825eJ.A03;
        List list = (List) super.A03.get(str);
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((InterfaceC164547mM) list.get(size)).CVN(this, c116825eJ);
                }
            }
        }
        super.A00.CVN(this, c116825eJ);
        Iterator it = super.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC164547mM) it.next()).CVN(this, c116825eJ);
        }
    }

    @Override // p000X.AbstractC50944OhQ
    public synchronized long A06(String str) {
        Long l;
        l = (Long) this.A09.get(str);
        return l == null ? -1L : l.longValue();
    }

    @Override // p000X.AbstractC50944OhQ
    public synchronized String A07() {
        StringBuilder sbA0k;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        sbA0k = AnonymousClass001.A0k();
        Iterator itA11 = AnonymousClass001.A11(this.A0A);
        while (itA11.hasNext()) {
            C116825eJ c116825eJ = (C116825eJ) itA11.next();
            long j = jElapsedRealtime - c116825eJ.A01;
            sbA0k.append("lockDurationMs:");
            sbA0k.append(j);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append("waitCount:");
            sbA0k.append(c116825eJ.A00);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append("key:");
            sbA0k.append(c116825eJ.A06);
            sbA0k.append("\r\n");
        }
        return sbA0k.toString();
    }

    @Override // p000X.AbstractC50944OhQ
    public void A08() {
        Object obj = this.A07;
        synchronized (obj) {
            if (!this.A00) {
                obj.wait();
            }
        }
    }

    @Override // p000X.AbstractC50944OhQ
    public synchronized void A09(InterfaceC165517o7 interfaceC165517o7) {
        super.A02.add(interfaceC165517o7);
    }

    @Override // p000X.AbstractC50944OhQ
    public void A0A(C116825eJ c116825eJ) {
        List list = (List) super.A03.get(c116825eJ.A06);
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((InterfaceC164547mM) list.get(size)).CVO(this, c116825eJ);
                }
            }
        }
        super.A00.CVO(this, c116825eJ);
        Iterator it = super.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC164547mM) it.next()).CVO(this, c116825eJ);
        }
    }

    @Override // p000X.AbstractC50944OhQ
    public synchronized void A0B(String str, long j) {
        this.A09.put(str, Long.valueOf(j));
    }

    @Override // p000X.AbstractC50944OhQ
    public boolean A0C() {
        return this.A00;
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized NavigableSet A6T(InterfaceC164547mM interfaceC164547mM, String str) {
        Map map = super.A03;
        List arrayList = (List) map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(str, arrayList);
        }
        arrayList.add(interfaceC164547mM);
        return AdC(str);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void A6V(String str) {
        super.A04.add(str);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void A94(C53857QhR c53857QhR, String str) {
        throw new C160187f4();
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void AH0(File file, long j) {
        boolean zContainsKey;
        String strA0L;
        Matcher matcher = AbstractC139636gD.A01.matcher(file.getName());
        if (!matcher.matches() || (strA0L = Util.A0L(matcher.group(1))) == null) {
            zContainsKey = false;
        } else {
            C116825eJ c116825eJ = new C116825eJ(file, strA0L, Long.parseLong(matcher.group(2)), file.length(), Long.parseLong(matcher.group(3)), true);
            zContainsKey = this.A0A.containsKey(c116825eJ.A06);
            if (zContainsKey) {
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                    } else {
                        A04(c116825eJ);
                        notifyAll();
                    }
                }
            }
        }
        AbstractC116205dI.A06(zContainsKey);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized long Ad7() {
        return super.A06;
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized NavigableSet AdC(String str) {
        NavigableSet navigableSet;
        navigableSet = (NavigableSet) super.A01.get(str);
        return (navigableSet == null || navigableSet.isEmpty()) ? new TreeSet() : new TreeSet((SortedSet) navigableSet);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized InterfaceC55562RkV AgK(String str) {
        throw new C160187f4();
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized Set AvA() {
        return new HashSet(super.A01.keySet());
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized boolean BVk(String str, long j, long j2) {
        C116825eJ c116825eJ;
        NavigableSet navigableSet = (NavigableSet) super.A01.get(str);
        if (navigableSet != null && (c116825eJ = (C116825eJ) navigableSet.floor(new C116825eJ(null, str, j, -1L, -1L, false))) != null) {
            long jMax = c116825eJ.A04 + c116825eJ.A03;
            if (jMax > j) {
                long j3 = j + j2;
                if (jMax < j3) {
                    for (C116825eJ c116825eJ2 : navigableSet.tailSet(c116825eJ, false)) {
                        long j4 = c116825eJ2.A04;
                        if (j4 > jMax) {
                            break;
                        }
                        jMax = Math.max(jMax, j4 + c116825eJ2.A03);
                        if (jMax >= j3) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BVm(String str, long j, long j2) {
        if (!this.A05 || this.A00) {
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
        if (c116825eJ != this.A0A.remove(c116825eJ.A06)) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        notifyAll();
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void Cp0(InterfaceC164547mM interfaceC164547mM, String str) {
        Map map = super.A03;
        List list = (List) map.get(str);
        if (list != null) {
            list.remove(interfaceC164547mM);
            if (list.isEmpty()) {
                map.remove(str);
            }
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void CpW(String str) {
        Iterator it = AdC(str).iterator();
        while (it.hasNext()) {
            Cpa((C116825eJ) it.next());
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized void Cpa(C116825eJ c116825eJ) {
        AbstractMap abstractMap = super.A01;
        String str = c116825eJ.A06;
        NavigableSet navigableSet = (NavigableSet) abstractMap.get(str);
        long j = super.A06;
        long j2 = c116825eJ.A03;
        super.A06 = j - j2;
        if (navigableSet == null || !navigableSet.remove(c116825eJ)) {
            super.A00.C3Q("removeSpan failed", str, (int) c116825eJ.A04, (int) j2);
        }
        c116825eJ.A05.delete();
        if (navigableSet != null && navigableSet.isEmpty()) {
            abstractMap.remove(str);
            super.A04.remove(str);
            this.A09.remove(str);
        }
        A0A(c116825eJ);
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized File DC8(String str, long j, long j2) {
        File fileA00;
        boolean zContainsKey = this.A0A.containsKey(str);
        if (!zContainsKey) {
            AbstractC116205dI.A06(zContainsKey);
            throw C0RU.createAndThrow();
        }
        File file = this.A06;
        if (!file.exists()) {
            A02();
            file.mkdirs();
        }
        super.A00.CVv(this, str, j, j2);
        Iterator it = super.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC165517o7) it.next()).CVv(this, str, j, j2);
        }
        if (this.A03) {
            File file2 = new File(file, Integer.toString(this.A0B.nextInt(this.A01)));
            if (!file2.exists()) {
                file2.mkdir();
            }
            fileA00 = AbstractC139636gD.A00(file2, str, j, System.currentTimeMillis(), true);
        } else {
            fileA00 = AbstractC139636gD.A00(file, str, j, System.currentTimeMillis(), true);
        }
        return fileA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x00ad, code lost:
    
        android.util.Log.w("SimpleCache", p000X.AbstractC10760Rg.A0u("lock expired after ", "ms for span: ", r9, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x00dc, code lost:
    
        r0 = -868297321;
     */
    @Override // p000X.InterfaceC165007nB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized C116825eJ DCa(Integer num, String str, long j, long j2) {
        int i;
        C02M.A05("SimpleCache.startReadWrite", 237154934);
        try {
            C116825eJ c116825eJ = new C116825eJ(null, str, j, -1L, -1L, false);
            long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
            boolean z = j2 == 0;
            while (true) {
                C116825eJ c116825eJA01 = A01(c116825eJ, num);
                if (c116825eJA01 != null) {
                    C02M.A00(-1178141630);
                    return c116825eJA01;
                }
                if (this.A04 && z) {
                    HashMap map = this.A0A;
                    String str2 = c116825eJ.A06;
                    if (map.containsKey(str2)) {
                        C116825eJ c116825eJ2 = (C116825eJ) map.get(str2);
                        long j3 = this.A02;
                        if (j3 > 0 && num != C0RG.A00 && num != C0RG.A0N && c116825eJ2.A08 > 0 && SystemClock.elapsedRealtime() - c116825eJ2.A08 > j3) {
                            i = 1247417628;
                            break;
                        }
                        c116825eJ2.A00++;
                    }
                    wait();
                    if (map.containsKey(str2)) {
                        ((C116825eJ) map.get(str2)).A00--;
                    }
                } else {
                    long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
                    HashMap map2 = this.A0A;
                    String str3 = c116825eJ.A06;
                    if (map2.containsKey(str3)) {
                        long j4 = ((C116825eJ) map2.get(str3)).A01;
                        if (j4 > 0) {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j4;
                            if (jElapsedRealtime3 > j2) {
                                break;
                            }
                            jElapsedRealtime2 = j2 - jElapsedRealtime3;
                        }
                    }
                    if (!z) {
                        if (jElapsedRealtime2 <= 0) {
                            i = -1276384190;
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
            C02M.A00(1808147101);
            throw th;
        }
    }

    @Override // p000X.InterfaceC165007nB
    public synchronized C116825eJ DCb(Integer num, String str, long j, long j2) {
        return A01(new C116825eJ(null, str, j, -1L, -1L, false), num);
    }
}
