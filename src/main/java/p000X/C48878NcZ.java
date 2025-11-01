package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Deque;
import redex.C$StoreFenceHelper;

/* renamed from: X.NcZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48878NcZ implements DefaultLifecycleObserver, InterfaceC50492OVf {
    public Fragment A00;
    public C44944LDo A01;
    public MZX A02;
    public InterfaceC50855OfR A03;
    public boolean A04;

    @Override // p000X.InterfaceC50492OVf
    public MZN AYr() {
        String strAYv;
        C44937LDf c44937LDf;
        C49954O5r c49954O5r = this.A01.A04;
        Deque deque = c49954O5r.A00.A0O;
        if (deque.isEmpty() || (c44937LDf = (C44937LDf) deque.peek()) == null || (strAYv = c44937LDf.A03.AYv()) == null) {
            strAYv = c49954O5r.A01;
        }
        C24750yX.A0G(strAYv, 1);
        MZN mzn = new MZN();
        mzn.A00 = strAYv;
        mzn.A01 = strAYv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mzn;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.A03.AO2();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.A04) {
            MZX mzx = this.A02;
            if (mzx != null) {
                this.A03.CfG(mzx);
                this.A02 = null;
            }
            this.A04 = false;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
    }
}
