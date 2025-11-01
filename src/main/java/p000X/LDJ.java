package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bloks.foa.screen.tracker.ActivityLifecycleTracker;

/* loaded from: classes9.dex */
public final class LDJ {
    public LDR A00;
    public final int A01;
    public final Fragment A02;
    public final C0X0 A03;
    public final ActivityLifecycleTracker A04;
    public final LDI A05;
    public final LDM A06;
    public final Integer A07;
    public final InterfaceC50499OVq A08;

    public LDJ(Bundle bundle, Fragment fragment, InterfaceC50499OVq interfaceC50499OVq) {
        this.A02 = fragment;
        this.A08 = interfaceC50499OVq;
        C0X0 parentFragmentManager = fragment.mFragmentManager;
        parentFragmentManager = parentFragmentManager == null ? fragment.getParentFragmentManager() : parentFragmentManager;
        this.A03 = parentFragmentManager;
        this.A01 = bundle != null ? bundle.getInt("key_bloks_navigation_tracker_backstack_size") : parentFragmentManager.A0T();
        LDM ldm = new LDM(this);
        this.A06 = ldm;
        FragmentActivity activity = fragment.getActivity();
        L9C l9c = new L9C(this, 8);
        if (activity != null) {
            this.A04 = new ActivityLifecycleTracker(activity, l9c);
        } else {
            this.A04 = null;
        }
        if (fragment.mParentFragment != null) {
            Fragment fragmentRequireParentFragment = fragment.requireParentFragment();
            C0X0 parentFragmentManager2 = fragmentRequireParentFragment.mFragmentManager;
            parentFragmentManager2 = parentFragmentManager2 == null ? fragmentRequireParentFragment.getParentFragmentManager() : parentFragmentManager2;
            int i = bundle != null ? bundle.getInt("key_bloks_navigation_tracker_parent_backstack_size") : parentFragmentManager2.A0T();
            this.A07 = Integer.valueOf(i);
            this.A05 = new LDI(fragment.requireParentFragment(), parentFragmentManager2, l9c, i);
        } else {
            this.A07 = null;
            this.A05 = null;
        }
        if (((LDI) ldm).A00) {
            return;
        }
        ((LDI) ldm).A00 = true;
        C0X0 c0x0 = ldm.A04;
        c0x0.A1I(ldm, false);
        c0x0.A1J(ldm);
    }

    public static final void A00(LDJ ldj, LDR ldr) {
        InterfaceC50499OVq interfaceC50499OVq;
        Integer num;
        if (ldr != ldj.A00) {
            ldj.A00 = ldr;
            int iOrdinal = ldr.ordinal();
            if (iOrdinal == 0) {
                ldj.A08.C33();
                return;
            }
            if (iOrdinal == 1) {
                interfaceC50499OVq = ldj.A08;
                num = C0RG.A01;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                interfaceC50499OVq = ldj.A08;
                num = C0RG.A0C;
            }
            interfaceC50499OVq.C3y(num);
        }
    }
}
