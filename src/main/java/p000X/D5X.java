package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D5X {
    public String A00;
    public String A01;
    public String A02;
    public ConcurrentLinkedQueue A03;
    public AtomicInteger A04;
    public boolean A05;

    public D5X() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.A00 = "";
        this.A02 = "";
        this.A05 = false;
        this.A03 = concurrentLinkedQueue;
        this.A01 = "";
        this.A04 = atomicInteger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final D5X A00(String str, String str2, String str3, ConcurrentLinkedQueue concurrentLinkedQueue, AtomicInteger atomicInteger, boolean z) {
        C24750yX.A0G(str, 0);
        AbstractC93764aE.A0k(1, str2, concurrentLinkedQueue, str3);
        C24750yX.A0G(atomicInteger, 5);
        D5X d5x = new D5X();
        d5x.A00 = str;
        d5x.A02 = str2;
        d5x.A05 = z;
        d5x.A03 = concurrentLinkedQueue;
        d5x.A01 = str3;
        d5x.A04 = atomicInteger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d5x;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5X) {
                D5X d5x = (D5X) obj;
                if (!C24750yX.areEqual(this.A00, d5x.A00) || !C24750yX.areEqual(this.A02, d5x.A02) || this.A05 != d5x.A05 || !C24750yX.areEqual(this.A03, d5x.A03) || !C24750yX.areEqual(this.A01, d5x.A01) || !C24750yX.areEqual(this.A04, d5x.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass001.A04(this.A01, AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00)), this.A05))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StreamingTextState(firstSentence=");
        sbA0k.append(this.A00);
        sbA0k.append(", remainingText=");
        sbA0k.append(this.A02);
        sbA0k.append(", hasReachedEndOfFirstSentence=");
        sbA0k.append(this.A05);
        sbA0k.append(", queue=");
        sbA0k.append(this.A03);
        sbA0k.append(", lastProcessedText=");
        sbA0k.append(this.A01);
        sbA0k.append(", processedTextLength=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
