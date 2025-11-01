package p000X;

import android.content.Context;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6rf */
/* loaded from: classes4.dex */
public final class C145996rf implements InterfaceC163837l8 {
    public C1GB A00;
    public boolean A01;
    public ComponentTree A02;
    public final C273418w A03;
    public final Object A04;
    public final AtomicReference A05;
    public final LithoView A06;
    public final C4CM A07;
    public final InterfaceC163127jw A08;
    public final boolean A09;
    public final boolean A0A;

    public C145996rf(LithoView lithoView, InterfaceC163127jw interfaceC163127jw, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC163127jw, 2);
        this.A06 = lithoView;
        this.A08 = interfaceC163127jw;
        this.A0A = z;
        this.A09 = z2;
        C4CM c4cmA02 = AbstractC29461Jl.A02();
        C24750yX.A0C(c4cmA02);
        this.A07 = c4cmA02;
        this.A03 = C273518x.A00(68568);
        this.A05 = new AtomicReference();
        this.A04 = new Object();
    }

    private final C1GB A00(C41681s6 c41681s6, Object obj) {
        if (obj != null) {
            return this.A08.Cpn(c41681s6, obj);
        }
        C144586p4 c144586p4 = (C144586p4) this.A08;
        C130556Cj c130556Cj = new C130556Cj(InterfaceC142656lo.A00);
        c130556Cj.A03 = c144586p4.A0L;
        C186738qX c186738qX = new C186738qX(3, c41681s6, c144586p4, new C130686Cw(c130556Cj));
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return new C2YA((C1GB) c186738qX.invoke(), (C03R[]) Arrays.copyOf(AbstractC144326od.A01(context), 2), null);
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        this.A05.set(obj);
        C41681s6 c41681s6 = this.A06.A0A;
        C1GB c1gbA00 = A00(new C41681s6(c41681s6, c41681s6.A07), obj);
        if (!this.A0A) {
            ComponentTree componentTree = this.A02;
            if (componentTree == null) {
                C24750yX.A0O("componentTree");
                throw C0RU.createAndThrow();
            }
            componentTree.A0L(c1gbA00);
            return;
        }
        synchronized (this.A04) {
            if (this.A01) {
                ComponentTree componentTree2 = this.A02;
                if (componentTree2 == null) {
                    C24750yX.A0O("componentTree");
                    throw C0RU.createAndThrow();
                }
                componentTree2.A0L(c1gbA00);
            } else {
                this.A00 = c1gbA00;
            }
        }
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(final Object obj) {
        boolean z = this.A0A;
        LithoView lithoView = this.A06;
        if (z) {
            lithoView.A10(new C479929i());
            ComponentTree componentTree = lithoView.A00;
            if (componentTree == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            componentTree.A0N(new C34948Gi1(this, componentTree, 1));
        } else {
            C41681s6 c41681s6 = lithoView.A0A;
            C24750yX.A0C(c41681s6);
            C1GB c1gbA00 = A00(c41681s6, obj);
            if (obj != null) {
                c1gbA00 = new C479929i();
            }
            lithoView.A10(c1gbA00);
        }
        ComponentTree componentTree2 = lithoView.A00;
        if (componentTree2 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A02 = componentTree2;
        if (this.A09) {
            componentTree2.A0R((C6F5) ((C1723583c) this.A03.A00.get()).A00.getValue());
        }
        if (obj != null) {
            final Object obj2 = this.A05.get();
            this.A07.Chr(new Runnable() { // from class: X.84u
                public static final String __redex_internal_original_name = "DataRenderingObserver$receiveInitial$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C145996rf c145996rf = this.A00;
                    AtomicReference atomicReference = c145996rf.A05;
                    Object obj3 = obj2;
                    Object obj4 = obj;
                    if (C1GT.A00(atomicReference, obj3, obj4)) {
                        c145996rf.ClC(obj4);
                    }
                }
            }, "postToReceiveAdditional");
        }
    }
}
