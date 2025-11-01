package p000X;

import android.os.SystemClock;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: X.19e, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C19e extends C3K3 {
    public int A00;
    public ArrayList A01;
    public final C274219h A02;
    public final Map A03;
    public final PriorityQueue A05 = new PriorityQueue(16, C274119f.A00);
    public final PriorityQueue A04 = new PriorityQueue(64, C19g.A00);

    public C19e(int i) {
        this.A02 = new C274219h(i);
        this.A03 = new HashMap(i);
    }

    @Override // p000X.C3K3
    public void A04() {
    }

    @Override // p000X.C3K3
    public void A05() {
    }

    @Override // p000X.C3K3
    public void A06(C1AQ c1aq) {
    }

    @Override // p000X.C3K3
    public void A07(C1AQ c1aq) {
        this.A04.offer(c1aq);
    }

    @Override // p000X.C3K3
    public void A08(C1AQ c1aq) {
        C274219h c274219h = this.A02;
        int i = c274219h.A00;
        if (i < 1) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        c274219h.A00 = i - 1;
        this.A03.remove(c1aq);
    }

    @Override // p000X.C3K3
    public void A09(C1AQ c1aq) {
        int i = this.A00;
        if (i <= 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        this.A00 = i - 1;
        this.A02.A00();
        this.A03.put(c1aq, Long.valueOf(SystemClock.uptimeMillis()));
    }

    @Override // p000X.C3K3
    public boolean A0B() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        r0 = r5.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r0.A00 >= r0.A01) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r6 != p000X.C0RG.A01) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        r2 = (p000X.C1AQ) r4.poll();
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r3 != r2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        com.google.common.base.Preconditions.checkState(r0);
        r1 = r2.ASg();
        r0 = r1 instanceof p000X.C275519z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r0 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r1.A09(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r1 = r3.ASg();
        r0 = r1 instanceof p000X.C275519z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r0 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        if (r1.A02 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r4.poll();
        r0 = r5.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r0 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        r0 = p000X.AnonymousClass001.A0t();
        r5.A01 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        r0.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r4 = r5.A04;
        r3 = (p000X.C1AQ) r4.peek();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1AQ A0D(Integer num, long j) {
        boolean z;
        while (true) {
            PriorityQueue priorityQueue = this.A05;
            C1AQ c1aq = (C1C8) priorityQueue.peek();
            if (c1aq != null && j >= c1aq.BBs()) {
                priorityQueue.poll();
                this.A00++;
                C275519z c275519zASg = c1aq.ASg();
                z = c275519zASg instanceof C275519z;
                if (!z) {
                    break;
                }
                c275519zASg.A07(c1aq);
            } else {
                break;
            }
        }
        Preconditions.checkState(z);
        throw C0RU.createAndThrow();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("active", this.A02.A00);
        stringHelper.add("pending", this.A00);
        stringHelper.add("ready", this.A04.size());
        stringHelper.add("timer", this.A05.size());
        return stringHelper.toString();
    }
}
