package com.facebook.surfaces.p112fb;

import android.app.Activity;
import android.content.Context;
import com.facebook.inject.FbInjector;
import java.lang.ref.WeakReference;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC84203vl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass519;
import p000X.C06A;
import p000X.C0M4;
import p000X.C118815if;
import p000X.C118935ir;
import p000X.C157237Za;
import p000X.C1GT;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C29561Jx;
import p000X.C4H3;
import p000X.C4N1;
import p000X.C59174Tjc;
import p000X.C84213vm;
import p000X.C84223vn;
import p000X.C84233vo;
import p000X.C96114ek;
import p000X.C96524fb;
import p000X.RunnableC59731TwS;

/* loaded from: classes4.dex */
public final class PrewarmingJobsQueue implements C4H3 {
    public final Context A00;
    public final C06A A01;
    public final Object A05;
    public final Deque A06;
    public final AtomicBoolean A07;
    public final AtomicReference A08;
    public final C0M4 A04 = new C271818c(65728);
    public final C0M4 A02 = new C271818c(65725);
    public final C0M4 A03 = new C271818c(49157);

    public PrewarmingJobsQueue() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new Object();
        this.A08 = new AtomicReference(null);
        this.A06 = new LinkedList();
        this.A01 = new C06A(0);
        this.A07 = new AtomicBoolean(false);
        ((C29561Jx) C272118f.A01(67657)).A01.add(this);
    }

    public static void A00(PrewarmingJobsQueue prewarmingJobsQueue) {
        AtomicReference atomicReference = prewarmingJobsQueue.A08;
        C96524fb c96524fb = (C96524fb) atomicReference.get();
        if (c96524fb == null || !C1GT.A00(atomicReference, c96524fb, null)) {
            return;
        }
        ((C96114ek) prewarmingJobsQueue.A03.get()).A06(c96524fb);
    }

    public static void A01(PrewarmingJobsQueue prewarmingJobsQueue) {
        synchronized (prewarmingJobsQueue.A05) {
            AnonymousClass519 anonymousClass519 = (AnonymousClass519) prewarmingJobsQueue.A06.poll();
            if (anonymousClass519 != null) {
                anonymousClass519.A04 = false;
            }
        }
    }

    public static void A02(PrewarmingJobsQueue prewarmingJobsQueue) {
        Context baseContext;
        synchronized (prewarmingJobsQueue.A05) {
            AnonymousClass519 anonymousClass519 = (AnonymousClass519) prewarmingJobsQueue.A06.peekFirst();
            if (anonymousClass519 != null && !anonymousClass519.A04) {
                prewarmingJobsQueue.A07.get();
                if (!A03(anonymousClass519, prewarmingJobsQueue)) {
                    anonymousClass519.A04 = true;
                    Activity activityA0B = AbstractC93754aD.A0B(prewarmingJobsQueue.A02);
                    WeakReference weakReferenceA1C = null;
                    if (activityA0B != null && !activityA0B.isFinishing() && (baseContext = activityA0B.getBaseContext()) != null && baseContext.getApplicationContext() != null) {
                        weakReferenceA1C = AbstractC93734aB.A1C(activityA0B);
                    }
                    C4N1 c4n1 = anonymousClass519.A01;
                    C157237Za c157237Za = anonymousClass519.A02;
                    ((Executor) prewarmingJobsQueue.A04.get()).execute(new RunnableC59731TwS(new C59174Tjc(anonymousClass519.A00, c4n1, anonymousClass519, c157237Za, prewarmingJobsQueue, weakReferenceA1C), c4n1, anonymousClass519, c157237Za, prewarmingJobsQueue));
                }
            }
        }
    }

    public static boolean A03(AnonymousClass519 anonymousClass519, PrewarmingJobsQueue prewarmingJobsQueue) {
        if (!anonymousClass519.A03) {
            return false;
        }
        A01(prewarmingJobsQueue);
        A02(prewarmingJobsQueue);
        return true;
    }

    public void A04(C4N1 c4n1) {
        synchronized (this.A05) {
            Deque deque = this.A06;
            if (!deque.isEmpty()) {
                Iterator it = deque.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AnonymousClass519 anonymousClass519 = (AnonymousClass519) it.next();
                    if (anonymousClass519.A01.equals(c4n1)) {
                        anonymousClass519.A03 = true;
                        break;
                    }
                }
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        C118935ir c118935ir;
        C84223vn c84223vn;
        synchronized (this.A05) {
            this.A06.clear();
            this.A01.clear();
        }
        C84213vm c84213vm = AbstractC84203vl.A00;
        synchronized (c84213vm.A03) {
            c84213vm.A02.clear();
            c84213vm.A01.clear();
            c118935ir = C118935ir.A03;
            c84223vn = c118935ir.A02;
            synchronized (c84223vn) {
                c118935ir.A01.clear();
            }
        }
        C84233vo c84233vo = c84213vm.A04;
        synchronized (c84233vo.A03) {
            c84233vo.A02.clear();
            synchronized (c84223vn) {
                c118935ir.A00.clear();
            }
            c84233vo.A01.clear();
            C118815if.A04.set(1);
        }
        A00(this);
    }
}
