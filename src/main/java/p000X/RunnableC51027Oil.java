package p000X;

import android.graphics.PorterDuff;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Oil */
/* loaded from: classes10.dex */
public final class RunnableC51027Oil implements Runnable {
    public static final String __redex_internal_original_name = "BufferFrameLoader$loadNextFrames$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C50924Oh6 A02;

    public RunnableC51027Oil(C50924Oh6 c50924Oh6, int i, int i2) {
        this.A02 = c50924Oh6;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x013c, code lost:
    
        r11 = r1.A08();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0140, code lost:
    
        if (r11 == null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0142, code lost:
    
        if (r15 >= r4) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0144, code lost:
    
        r14 = (android.graphics.Bitmap) r11.A09();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x014e, code lost:
    
        if (r6.A0A() == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0158, code lost:
    
        if (p000X.C24750yX.areEqual(r6.A09(), r14) != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x015a, code lost:
    
        r13 = new android.graphics.Canvas((android.graphics.Bitmap) r6.A09());
        r13.drawColor(0, android.graphics.PorterDuff.Mode.CLEAR);
        r13.drawBitmap(r14, 0.0f, 0.0f, (android.graphics.Paint) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x016f, code lost:
    
        r13 = new p000X.C066307b(r15 + 1, r4).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x017e, code lost:
    
        if (r13.hasNext() == false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0180, code lost:
    
        r3.A05.A00((android.graphics.Bitmap) r6.A09(), ((p000X.AbstractC09700Me) r13).A00());
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0193, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0197, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x01d6, code lost:
    
        r1 = move-exception;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C50924Oh6 c50924Oh6;
        int i;
        ArrayList arrayList;
        int iA06;
        C2D2 c2d2A07;
        loop0: while (true) {
            c50924Oh6 = this.A02;
            int i2 = c50924Oh6.A01;
            if (i2 < 0) {
                i2 = 0;
            }
            int i3 = this.A01;
            int i4 = this.A00;
            C52369Pm7 c52369Pm7 = c50924Oh6.A04;
            i = c50924Oh6.A00;
            C066307b c066307bA09 = AbstractC066207a.A09(0, i);
            ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(c066307bA09, 10));
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00() + i2;
                int i5 = c52369Pm7.A00;
                int i6 = iA00 % i5;
                Integer numValueOf = Integer.valueOf(i6);
                if (i6 < 0 || numValueOf == null) {
                    i6 += i5;
                }
                arrayList2.add(Integer.valueOf(i6));
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (c50924Oh6.A08.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList.add(obj);
                }
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayList);
            ConcurrentHashMap concurrentHashMap = c50924Oh6.A09;
            Set setKeySet = concurrentHashMap.keySet();
            C24750yX.A0C(setKeySet);
            ArrayDeque arrayDeque = new ArrayDeque(AbstractC061104s.A02(setA0x, setKeySet));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                if (concurrentHashMap.get(numValueOf2) == null) {
                    int i7 = c50924Oh6.A01;
                    if (i7 == -1 || setA0x.contains(Integer.valueOf(i7))) {
                        Number number = (Number) arrayDeque.pollFirst();
                        Integer numValueOf3 = Integer.valueOf(number != null ? number.intValue() : -1);
                        QHQ qhq = (QHQ) concurrentHashMap.get(numValueOf3);
                        if (qhq == null || (c2d2A07 = qhq.A01.A08()) == null) {
                            qhq = new QHQ(c50924Oh6.A06.A03(i3, i4));
                            c2d2A07 = qhq.A01.A07();
                        }
                        qhq.A00 = true;
                        try {
                            C52369Pm7 c52369Pm72 = c50924Oh6.A04;
                            Iterator it3 = new C066307b(0, c52369Pm72.A00).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                int iA002 = iIntValue - ((AbstractC09700Me) it3).A00();
                                int i8 = c52369Pm72.A00;
                                int i9 = iA002 % i8;
                                Integer numValueOf4 = Integer.valueOf(i9);
                                if (i9 < 0 || numValueOf4 == null) {
                                    i9 += i8;
                                }
                                QHQ qhq2 = (QHQ) c50924Oh6.A09.get(Integer.valueOf(i9));
                                if (qhq2 != null && !qhq2.A00) {
                                    C2D2 c2d2 = qhq2.A01;
                                    if (c2d2.A0A()) {
                                        break;
                                    }
                                }
                            }
                            if (c2d2A07.A0A()) {
                                AbstractC22360AkL.A0D(c2d2A07).drawColor(0, PorterDuff.Mode.CLEAR);
                            }
                            Iterator it4 = new C066307b(0, iIntValue).iterator();
                            while (it4.hasNext()) {
                                c50924Oh6.A05.A00(AbstractC22357AkI.A0C(c2d2A07), ((AbstractC09700Me) it4).A00());
                            }
                            c2d2A07.close();
                            concurrentHashMap.remove(numValueOf3);
                            qhq.A00 = false;
                            concurrentHashMap.put(numValueOf2, qhq);
                        } finally {
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            iA06 = (int) (i * 0.5f);
        } else {
            int size = arrayList.size();
            int i10 = (int) (size * 0.5f);
            int i11 = size - 1;
            if (0 > i11) {
                AbstractC066207a.A02(i10, 0, i11);
                throw C0RU.createAndThrow();
            }
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 > i11) {
                i10 = i11;
            }
            iA06 = AbstractC93754aD.A06(arrayList, i10);
        }
        c50924Oh6.A0A = iA06;
        c50924Oh6.A0B = false;
    }
}
