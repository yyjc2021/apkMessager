package p000X;

import com.facebook.base.fragment.AbstractNavigableFragment;

/* loaded from: classes9.dex */
public final class OA7 implements Runnable {
    public static final String __redex_internal_original_name = "AbstractNavigableFragment$1";
    public final /* synthetic */ AbstractNavigableFragment A00;
    public final /* synthetic */ InterfaceC50504OVv A01;

    public OA7(AbstractNavigableFragment abstractNavigableFragment, InterfaceC50504OVv interfaceC50504OVv) {
        this.A00 = abstractNavigableFragment;
        this.A01 = interfaceC50504OVv;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC50504OVv interfaceC50504OVv = this.A01;
        AbstractNavigableFragment abstractNavigableFragment = this.A00;
        interfaceC50504OVv.C5p(abstractNavigableFragment.A00, abstractNavigableFragment);
        abstractNavigableFragment.A00 = null;
    }
}
