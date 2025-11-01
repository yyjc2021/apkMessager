package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.facebook.litho.ComponentTree;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.O8x */
/* loaded from: classes9.dex */
public final class RunnableC50029O8x implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$1";
    public final /* synthetic */ O0T A00;

    public RunnableC50029O8x(O0T o0t) {
        this.A00 = o0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x005c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        ComponentTree componentTreeA00;
        int i;
        int i2;
        Context context;
        ArrayList arrayListA0v;
        C1GB c1gbA01;
        O0T o0t = this.A00;
        if (O0T.A03(o0t)) {
            return;
        }
        C1279160u.A00();
        try {
            Object obj = o0t.A09;
            synchronized (obj) {
                try {
                    componentTreeA00 = o0t.A02;
                    i = o0t.A01;
                    i2 = o0t.A00;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (componentTreeA00 == null) {
                o0t.A04.AQK(o0t.A0R, "Create_ComponentTree_During_Rendering");
                componentTreeA00 = O0T.A00(o0t, i, i2);
            }
            synchronized (obj) {
                try {
                    if (!O0T.A03(o0t)) {
                        ComponentTree componentTree = o0t.A02;
                        if (componentTree == null) {
                            o0t.A02 = componentTreeA00;
                        } else {
                            componentTreeA00 = componentTree;
                        }
                        AbstractC49534NqB abstractC49534NqB = o0t.A0Q;
                        if (abstractC49534NqB == null) {
                            throw AnonymousClass001.A0P("Surface instance is not expected to be null.");
                        }
                        AtomicBoolean atomicBoolean = o0t.A0E;
                        if (!atomicBoolean.get()) {
                            boolean z = o0t.A0G.get() == null;
                            if (z) {
                                C1279160u.A00();
                                abstractC49534NqB.A07();
                                C1279160u.A00();
                            }
                            o0t.A0D.set(false);
                            C46135Lrp c46135Lrp = abstractC49534NqB.A02;
                            if (!O0T.A03(o0t)) {
                                if (c46135Lrp == null || (context = c46135Lrp.A0C) == null) {
                                    C18960nH.A0G("SurfaceManager", "Surface context is null.");
                                } else {
                                    Activity activityA00 = AbstractC460220k.A00(context);
                                    if (activityA00 != null && !activityA00.isFinishing() && !activityA00.isDestroyed()) {
                                        if ((context instanceof ContextWrapper) && AbstractC36435HSq.A0R(context) == null) {
                                            C18960nH.A0P("SurfaceManager", "ContextWrapper %s has a null base context.", context.toString());
                                        } else {
                                            AtomicReference atomicReference = o0t.A0I;
                                            Object obj2 = atomicReference.get();
                                            AtomicReference atomicReference2 = o0t.A0H;
                                            atomicReference2.set(obj2);
                                            boolean z2 = o0t.A0X;
                                            if (obj2 != null && ((!(obj2 instanceof C112265Nr) || ((C112265Nr) obj2).A02(z2)) && !atomicBoolean.getAndSet(true))) {
                                                C1279160u.A00();
                                                o0t.A04.AQK(o0t.A0R, "onSetupForRenderData");
                                                o0t.A0Q.A0B(c46135Lrp);
                                                C1279160u.A00();
                                            }
                                            C1279160u.A00();
                                            AbstractC49534NqB abstractC49534NqBA04 = abstractC49534NqB.A04();
                                            boolean z3 = o0t.A0X;
                                            C46135Lrp c46135Lrp2 = new C46135Lrp(context);
                                            c46135Lrp2.A00 = z3 ? 1 : 0;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c46135Lrp2.A01 = abstractC49534NqBA04;
                                            c46135Lrp2.A02 = c46135Lrp.A02;
                                            abstractC49534NqBA04.A02 = c46135Lrp2;
                                            abstractC49534NqBA04.A09(abstractC49534NqBA04.A00, abstractC49534NqB.A00);
                                            abstractC49534NqBA04.A0A(abstractC49534NqB.A01, abstractC49534NqBA04.A01);
                                            synchronized (obj) {
                                                try {
                                                    List list = o0t.A0C;
                                                    arrayListA0v = AnonymousClass001.A0v(list);
                                                    list.clear();
                                                    o0t.A0F.set(false);
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            Iterator it = arrayListA0v.iterator();
                                            while (it.hasNext()) {
                                                abstractC49534NqBA04.A01.A02((C52122Sr) it.next());
                                            }
                                            InterfaceC50849OfL interfaceC50849OfL = o0t.A04;
                                            interfaceC50849OfL.AQK(o0t.A0R, "handleStateUpdates");
                                            C1279160u.A00();
                                            C1279160u.A00();
                                            try {
                                                o0t.A0Q = abstractC49534NqBA04;
                                                Object obj3 = atomicReference.get();
                                                boolean z4 = o0t.A0X;
                                                if (obj3 == null || (((obj3 instanceof C112265Nr) && !((C112265Nr) obj3).A02(z4)) || !atomicBoolean.get())) {
                                                    AtomicReference atomicReference3 = o0t.A0G;
                                                    c1gbA01 = (C1GB) atomicReference3.get();
                                                    if (c1gbA01 == null) {
                                                        C1GT.A00(atomicReference3, null, abstractC49534NqBA04.A00(c46135Lrp));
                                                        c1gbA01 = (C1GB) atomicReference3.get();
                                                    }
                                                    interfaceC50849OfL.AQK(o0t.A0R, "renderInitialLoad");
                                                } else {
                                                    c1gbA01 = abstractC49534NqBA04.A01(c46135Lrp, obj3);
                                                    interfaceC50849OfL.AQK(o0t.A0R, "renderWithData");
                                                    interfaceC50849OfL.CPC(o0t.A0R, o0t.A06.A00);
                                                }
                                                if (c1gbA01 == null) {
                                                    C1279160u.A00();
                                                } else {
                                                    componentTreeA00.A0L(O0T.A01(c1gbA01, c46135Lrp, o0t));
                                                    C1279160u.A00();
                                                    atomicReference2.set(obj2);
                                                    if (z && o0t.A06.A00 == 1 && !o0t.A0W) {
                                                        o0t.A0W = true;
                                                    } else {
                                                        if (!o0t.A0V) {
                                                            interfaceC50849OfL.C0i();
                                                            o0t.A0V = true;
                                                        }
                                                        if (z) {
                                                        }
                                                    }
                                                    InterfaceC162807jP interfaceC162807jP = o0t.A07;
                                                    if (interfaceC162807jP != null) {
                                                        interfaceC162807jP.CHV(2);
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                C1279160u.A00();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                }
            }
        } finally {
            C1279160u.A00();
        }
    }
}
