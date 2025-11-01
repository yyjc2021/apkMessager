package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1fK */
/* loaded from: classes2.dex */
public final class C35101fK implements LifecycleOwner {
    public static final InterfaceC878747m A0A = new InterfaceC878747m() { // from class: X.1fM
        @Override // p000X.InterfaceC878747m
        public void C6m() {
        }

        @Override // p000X.InterfaceC878747m
        public void C6q() {
        }
    };
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final LifecycleRegistry A06;
    public final C62082rd A07;
    public final Lifecycle A08;
    public final InterfaceC878747m A09;

    public C35101fK(C62082rd c62082rd, InterfaceC878747m interfaceC878747m) {
        this.A09 = interfaceC878747m;
        this.A07 = c62082rd;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.A06 = lifecycleRegistry;
        this.A02 = true;
        A03(c62082rd);
        if (c62082rd.getHost() != null) {
            C62082rd c62082rd2 = this.A07;
            HashMap map = AbstractC35181fW.A00;
            List arrayList = (List) map.get(c62082rd2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(c62082rd2, arrayList);
            }
            arrayList.add(this);
        }
        c62082rd.A1T(new AbstractC90684La(this) { // from class: X.1fP
            public final C35101fK A00;

            public C35151fP(C35101fK this) {
                this.A00 = this;
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void BoR(Bundle bundle, Fragment fragment) {
                C24750yX.A0G(fragment, 0);
                this.A00.A03(fragment);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void BoT(Context context, Fragment fragment) {
                C35101fK c35101fK = this.A00;
                C62082rd c62082rd3 = c35101fK.A07;
                HashMap map2 = AbstractC35181fW.A00;
                List arrayList2 = (List) map2.get(c62082rd3);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map2.put(c62082rd3, arrayList2);
                }
                arrayList2.add(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void Boc(Bundle bundle, Fragment fragment) {
                this.A00.A06.setCurrentState(Lifecycle.State.CREATED);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void Bod(Fragment fragment, boolean z) {
                C35101fK c35101fK = this.A00;
                c35101fK.A01 = z;
                C35101fK.A01(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void Bom(Bundle bundle, View view, Fragment fragment) {
                C35101fK c35101fK = this.A00;
                c35101fK.A00 = true;
                C35101fK.A01(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
            public void Bon(Fragment fragment) {
                C35101fK c35101fK = this.A00;
                c35101fK.A00 = false;
                C35101fK.A01(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void Bpi(Fragment fragment, Fragment fragment2) {
                C24750yX.A0G(fragment2, 1);
                C35101fK.A00(fragment2, this.A00);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK
            public void BrS(Fragment fragment) {
                this.A00.A02();
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
            public void C05(Fragment fragment) {
                LifecycleRegistry lifecycleRegistry2 = this.A00.A06;
                if (lifecycleRegistry2.state != Lifecycle.State.INITIALIZED) {
                    lifecycleRegistry2.setCurrentState(Lifecycle.State.DESTROYED);
                }
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
            public void CU0(Fragment fragment, boolean z, boolean z2) {
                C35101fK c35101fK = this.A00;
                c35101fK.A04 = z;
                C35101fK.A01(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
            public void CVk(Fragment fragment) {
                C35101fK c35101fK = this.A00;
                c35101fK.A03 = true;
                C35101fK.A01(c35101fK);
            }

            @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
            public void CWv(Fragment fragment) {
                C35101fK c35101fK = this.A00;
                c35101fK.A03 = false;
                C35101fK.A01(c35101fK);
            }
        });
        this.A08 = lifecycleRegistry;
    }

    public static final void A00(Fragment fragment, C35101fK c35101fK) {
        C24750yX.A0G(fragment, 0);
        List<C35101fK> list = (List) AbstractC35181fW.A00.get(fragment);
        if (list == null) {
            list = C17700kr.A00;
        }
        for (C35101fK c35101fK2 : list) {
            c35101fK2.A02 = c35101fK.A05;
            A01(c35101fK2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C35101fK c35101fK) {
        boolean z;
        if (!c35101fK.A01 && c35101fK.A04 && c35101fK.A03 && c35101fK.A00 && c35101fK.A02) {
            z = true;
            if (AbstractC07660Bt.A03) {
            }
        } else {
            z = false;
        }
        if (z != c35101fK.A05) {
            c35101fK.A05 = z;
            if (z) {
                c35101fK.A06.setCurrentState(Lifecycle.State.RESUMED);
                c35101fK.A09.C6q();
            } else {
                c35101fK.A09.C6m();
                c35101fK.A06.setCurrentState(Lifecycle.State.CREATED);
            }
            C62082rd c62082rd = c35101fK.A07;
            for (Fragment fragment : (c62082rd.mHost != null ? c62082rd.mChildFragmentManager : c62082rd.getChildFragmentManager()).A0U.A0B()) {
                C24750yX.A0F(fragment);
                A00(fragment, c35101fK);
            }
        }
    }

    public final void A02() {
        C62082rd c62082rd = this.A07;
        HashMap map = AbstractC35181fW.A00;
        List list = (List) map.get(c62082rd);
        if (list != null) {
            list.remove(this);
            if (list.isEmpty()) {
                map.remove(c62082rd);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Fragment fragment) {
        boolean z;
        this.A01 = fragment.isHidden();
        this.A04 = fragment.mUserVisibleHint;
        this.A00 = fragment.mView != null;
        boolean zIsAtLeast = fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
        this.A03 = zIsAtLeast;
        if (!this.A01 && this.A04 && zIsAtLeast && this.A00 && this.A02) {
            z = true;
            if (AbstractC07660Bt.A03) {
            }
        } else {
            z = false;
        }
        this.A05 = z;
        this.A06.setCurrentState(z ? Lifecycle.State.RESUMED : fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) ? Lifecycle.State.CREATED : Lifecycle.State.INITIALIZED);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A08;
    }
}
