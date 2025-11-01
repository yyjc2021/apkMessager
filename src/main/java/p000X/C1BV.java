package p000X;

import java.util.HashSet;
import java.util.concurrent.Executor;

/* renamed from: X.1BV */
/* loaded from: classes2.dex */
public final class C1BV {
    public final C1BW A00;
    public final Executor A01;

    public C1BV(Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A01 = executor;
        this.A00 = new AbstractC62972t5() { // from class: X.1BW
        };
    }

    public void A00(AbstractC70923Ob abstractC70923Ob, int... iArr) {
        C24750yX.A0G(abstractC70923Ob, 0);
        C24750yX.A0G(iArr, 1);
        C1BW c1bw = this.A00;
        HashSet hashSet = new HashSet(iArr.length);
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        c1bw.A03(abstractC70923Ob, hashSet);
    }

    public void A01(AbstractC70923Ob abstractC70923Ob, int... iArr) {
        C1BW c1bw = this.A00;
        HashSet hashSet = new HashSet(1);
        hashSet.add(Integer.valueOf(iArr[0]));
        c1bw.A04(abstractC70923Ob, hashSet);
    }
}
