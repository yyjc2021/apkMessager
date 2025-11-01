package p000X;

import android.util.Pair;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142606lj implements InterfaceC163837l8 {
    public final /* synthetic */ C145246qI A00;

    public C142606lj(C145246qI c145246qI) {
        this.A00 = c145246qI;
    }

    @Override // p000X.InterfaceC163837l8
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void ClC(Pair pair) {
        C145246qI c145246qI = this.A00;
        C41681s6 c41681s6 = c145246qI.A0Q;
        if (c41681s6 == null || c41681s6.A0C == null) {
            return;
        }
        c145246qI.A0N.set(pair);
        Object obj = pair.first;
        Object obj2 = pair.second;
        C145626r0 c145626r0 = c145246qI.A07;
        if (c145626r0 == null || !c145626r0.A00) {
            c145246qI.A01.A0L(C145246qI.A00(new C41681s6(c41681s6, c41681s6.A07), c145246qI.A08, obj, obj2));
        } else {
            C1GB c1gbA00 = C145246qI.A00(new C41681s6(c41681s6, c41681s6.A07), c145246qI.A08, obj, obj2);
            synchronized (c145246qI.A0L) {
                if (c145246qI.A0A) {
                    c145246qI.A01.A0L(c1gbA00);
                } else {
                    c145246qI.A00 = c1gbA00;
                }
            }
        }
        if (obj != null && C145246qI.A04(c145246qI)) {
            ((QuickPerformanceLogger) c145246qI.A0F.get()).markerPoint(c145246qI.A0R.A01, c145246qI.A0R.A00, "DATA_RECEIVED");
        }
        c145246qI.A0K.ClD(c145246qI.A06);
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClG(Object obj) {
        Object obj2;
        Object obj3;
        C145626r0 c145626r0;
        final Pair pair = (Pair) obj;
        C145246qI c145246qI = this.A00;
        if (c145246qI.A0Q == null) {
            throw AnonymousClass001.A0P("Must have called DataFetchHelper.onCreate() before onCreateView()");
        }
        if (pair != null) {
            obj2 = pair.first;
            obj3 = pair.second;
        } else {
            obj2 = null;
            obj3 = c145246qI.A09;
        }
        C145626r0 c145626r02 = c145246qI.A07;
        if (c145626r02 == null || !c145626r02.A00) {
            C1GB c1gbA00 = C145246qI.A00(c145246qI.A0Q, c145246qI.A08, obj2, obj3);
            C145286qN c145286qN = c145246qI.A03;
            if (pair != null && pair.first != null) {
                c1gbA00 = new C479929i();
            }
            c145246qI.A02 = c145286qN.A04(c1gbA00);
        } else {
            LithoView lithoViewA04 = c145246qI.A03.A04(new C479929i());
            c145246qI.A02 = lithoViewA04;
            ComponentTree componentTree = lithoViewA04.A00;
            componentTree.A0N(new C34948Gi1(componentTree, this, 0));
        }
        ComponentTree componentTree2 = c145246qI.A02.A00;
        c145246qI.A01 = componentTree2;
        if (componentTree2 != null && (c145626r0 = c145246qI.A07) != null && c145626r0.A01) {
            componentTree2.A0R((C6F5) ((C1723583c) c145246qI.A0E.get()).A00.getValue());
        }
        c145246qI.A0K.ClH(c145246qI.A06, C145246qI.A04(c145246qI) ? c145246qI.A0R.A05 : "");
        if (pair == null || pair.first == null) {
            return;
        }
        final Pair pair2 = (Pair) c145246qI.A0N.get();
        c145246qI.A0J.Chr(new Runnable() { // from class: X.86C
            public static final String __redex_internal_original_name = "DataFetchWithStateHelper$1$2";

            @Override // java.lang.Runnable
            public void run() {
                C142606lj c142606lj = this;
                AtomicReference atomicReference = c142606lj.A00.A0N;
                Pair pair3 = pair2;
                Pair pair4 = pair;
                if (C1GT.A00(atomicReference, pair3, pair4)) {
                    c142606lj.ClC(pair4);
                }
            }
        }, "postToReceiveAdditional");
    }
}
