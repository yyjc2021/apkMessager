package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.lang.ref.WeakReference;
import java.util.Random;

/* renamed from: X.AUq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21644AUq implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedSubscriptionManager$processSubscriptionForRequest$r$1";
    public final /* synthetic */ C53403QFu A00;
    public final /* synthetic */ C200529er A01;
    public final /* synthetic */ P5A A02;
    public final /* synthetic */ boolean[] A03;

    public RunnableC21644AUq(C53403QFu c53403QFu, C200529er c200529er, P5A p5a, boolean[] zArr) {
        this.A03 = zArr;
        this.A01 = c200529er;
        this.A02 = p5a;
        this.A00 = c53403QFu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        WeakReference weakReference;
        boolean zA1V;
        boolean[] zArr = this.A03;
        C200529er c200529er = this.A01;
        Random random = QOH.A05;
        C53403QFu c53403QFu = this.A00;
        C24750yX.A0G(c53403QFu, 1);
        if (c200529er.A03.get() == null || (weakReference = c200529er.A02) == null || weakReference.get() == null) {
            z = false;
        } else {
            WeakReference weakReference2 = c200529er.A04;
            if (weakReference2 != null) {
                C1734988i c1734988i = (C1734988i) weakReference2.get();
                if (c1734988i != null) {
                    C52700Prs c52700Prs = c200529er.A01;
                    Boolean boolValueOf = null;
                    c52700Prs.A05 = null;
                    C207769tX c207769tX = c52700Prs.A00;
                    if (c207769tX == null) {
                        c52700Prs.A00 = new C207769tX();
                    } else {
                        C207769tX c207769tX2 = c52700Prs.A01;
                        if (c207769tX2 == null) {
                            c207769tX2 = new C207769tX();
                            c52700Prs.A01 = c207769tX2;
                        }
                        c52700Prs.A00 = c207769tX2;
                        c207769tX2.A03 = false;
                        c207769tX2.A00 = 0;
                        c207769tX2.A01 = 0;
                        c207769tX2.A02 = XplatRemoteAsset.UNKNOWN;
                        c52700Prs.A01 = c207769tX;
                    }
                    C167327sI c167327sI = (C167327sI) c1734988i.A03.get();
                    if (c167327sI == null) {
                        c1734988i.A00 = null;
                    } else {
                        C6IX c6ixB6L = c167327sI.B6L();
                        if (c6ixB6L.A00()) {
                            c6ixB6L = C6IX.A08;
                        }
                        C119055j4 c119055j4 = (C119055j4) C273418w.A0D(c1734988i.A05);
                        if (c119055j4.A05) {
                            zA1V = c119055j4.A04;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140319101421L);
                            c119055j4.A04 = zA1V;
                            c119055j4.A05 = true;
                        }
                        if (zA1V) {
                            boolValueOf = Boolean.valueOf(c167327sI.B6N() == C6I3.A09);
                        }
                        c52700Prs.A02 = boolValueOf;
                        c52700Prs.A05 = c167327sI.B6J().toString();
                        C207769tX c207769tX3 = c52700Prs.A00;
                        if (c207769tX3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c207769tX3.A03 = c167327sI.BZT();
                        c207769tX3.A02 = c6ixB6L.value;
                        c207769tX3.A01 = c167327sI.A10();
                        c207769tX3.A00 = c167327sI.Ahp() - c167327sI.A10();
                    }
                }
                z = false;
            }
            c53403QFu.A00.add(c200529er.A01);
            z = true;
        }
        zArr[0] = z;
    }
}
