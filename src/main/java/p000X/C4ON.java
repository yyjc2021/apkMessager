package p000X;

import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.4ON */
/* loaded from: classes3.dex */
public abstract class C4ON extends C4OO implements InterfaceC879547v, C0LR, C4Le, InterfaceC872444a {
    public static final String __redex_internal_original_name = "FbListFragment";
    public C40091ox A00;
    public final C42331tW A01 = (C42331tW) C272118f.A01(65952);
    public final C0M4 A02 = C271818c.A00(115373);
    public final C0M4 A03 = C271918d.A00(67677);

    @Override // p000X.C4Le
    public /* bridge */ /* synthetic */ C40091ox App() {
        return this.A00;
    }

    @Override // p000X.InterfaceC879547v
    public C0X0 BH4() {
        return this.mFragmentManager;
    }

    @Override // p000X.InterfaceC872444a
    public Object CkN(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        Object context = this.mParentFragment;
        if (!(context instanceof InterfaceC872444a)) {
            context = getContext();
            if (!(context instanceof InterfaceC872444a)) {
                return null;
            }
        }
        return ((InterfaceC872444a) context).CkN(cls);
    }

    @Override // p000X.InterfaceC879547v
    public void DE7() {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj != null && this.mHasMenu && isAdded() && !isHidden() && isMenuVisible()) {
            abstractC11930Wj.A05();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1642857196);
        super.onCreate(bundle);
        this.A03.get();
        this.A00 = new C40091ox(this);
        C0DX.A08(901251531, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        C0M4 c0m4 = this.A02;
        if (c0m4.get() != null) {
            Iterator it = ((C92364Tn) c0m4.get()).A00.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onAfterHiddenChanged");
            }
        }
        C40091ox c40091ox = this.A00;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }
}
