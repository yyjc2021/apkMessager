package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.base.fragment.NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LSz extends C62082rd {
    public static final String __redex_internal_original_name = "AbstractNavigableFragmentController";
    public OT6 A01;
    public int A00 = 0;
    public C47652Mlx A02 = new C47652Mlx();
    public final InterfaceC50504OVv A03 = new C49025NfF(this);

    private void A01() {
        Fragment fragmentA0a;
        AbstractC93744aC.A17(requireContext());
        ArrayList arrayList = this.A02.A00;
        int iA06 = ECF.A06(arrayList);
        String str = null;
        while (true) {
            if (iA06 >= 0) {
                if (((NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry) arrayList.get(iA06)).A01) {
                    Preconditions.checkState(((NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry) arrayList.remove(iA06)).A01);
                    break;
                }
                int i = iA06 - 1;
                NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry = (NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry) arrayList.remove(iA06);
                if (str == null) {
                    str = navigableFragmentControllerBackStackHandler$ShadowBackstackEntry.A00;
                }
                iA06 = i;
            } else {
                break;
            }
        }
        if (str == null || (fragmentA0a = getChildFragmentManager().A0a(str)) == null) {
            return;
        }
        AbstractC22359AkK.A1D(fragmentA0a, getChildFragmentManager());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A02(Intent intent, LSz lSz, NavigableFragment navigableFragment) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        if (C0A8.A01(lSz.getChildFragmentManager())) {
            if (!AnonymousClass001.A1W("com.facebook.fragment.FRAGMENT_ACTION", intent)) {
                if (!AnonymousClass001.A1W("com.facebook.fragment.BACK_ACTION", intent)) {
                    lSz.A01.C5p(intent, navigableFragment);
                    return;
                } else {
                    lSz.A01();
                    lSz.getChildFragmentManager().A0v();
                    return;
                }
            }
            String className = intent.getComponent().getClassName();
            if (className != null) {
                Bundle extras = intent.getExtras();
                boolean z2 = false;
                if (extras != null) {
                    boolean z3 = extras.getBoolean("com.facebook.fragment.PUSH_BACK_STACK", false);
                    z = extras.getBoolean("com.facebook.fragment.CLEAR_BACK_STACK", false);
                    i = extras.getInt("com.facebook.fragment.ENTER_ANIM", 0);
                    i2 = extras.getInt("com.facebook.fragment.EXIT_ANIM", 0);
                    i3 = extras.getInt("com.facebook.fragment.POP_ENTER_ANIM", 0);
                    i4 = extras.getInt("com.facebook.fragment.POP_EXIT_ANIM", 0);
                    z2 = z3;
                } else {
                    z = false;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                intent.removeExtra("com.facebook.fragment.PUSH_BACK_STACK");
                intent.removeExtra("com.facebook.fragment.CLEAR_BACK_STACK");
                Bundle extras2 = intent.getExtras();
                synchronized (lSz) {
                    int i5 = lSz.A00;
                    lSz.A00 = i5 + 1;
                    String strValueOf = String.valueOf(i5);
                    Fragment fragmentInstantiate = Fragment.instantiate(lSz.getContext(), className, extras2);
                    ((NavigableFragment) fragmentInstantiate).D1j(lSz.A03);
                    if (z) {
                        lSz.getChildFragmentManager().A1O(null, 1);
                    }
                    C47652Mlx c47652Mlx = lSz.A02;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (z) {
                        ArrayList arrayList = c47652Mlx.A00;
                        if (!arrayList.isEmpty()) {
                            NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry = (NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry) arrayList.get(ECF.A06(arrayList));
                            for (int i6 = 0; i6 < ECF.A06(arrayList); i6++) {
                                NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry2 = (NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry) arrayList.get(i6);
                                if (!navigableFragmentControllerBackStackHandler$ShadowBackstackEntry2.A01) {
                                    builder.add((Object) navigableFragmentControllerBackStackHandler$ShadowBackstackEntry2.A00);
                                }
                            }
                            arrayList.clear();
                            if (z2) {
                                String str = navigableFragmentControllerBackStackHandler$ShadowBackstackEntry.A00;
                                NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry3 = new NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry();
                                navigableFragmentControllerBackStackHandler$ShadowBackstackEntry3.A00 = str;
                                navigableFragmentControllerBackStackHandler$ShadowBackstackEntry3.A01 = false;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayList.add(navigableFragmentControllerBackStackHandler$ShadowBackstackEntry3);
                            }
                        }
                    }
                    ArrayList arrayList2 = c47652Mlx.A00;
                    NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry4 = new NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry();
                    navigableFragmentControllerBackStackHandler$ShadowBackstackEntry4.A00 = strValueOf;
                    navigableFragmentControllerBackStackHandler$ShadowBackstackEntry4.A01 = z2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayList2.add(navigableFragmentControllerBackStackHandler$ShadowBackstackEntry4);
                    ImmutableList immutableListBuild = builder.build();
                    if (!immutableListBuild.isEmpty()) {
                        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(lSz);
                        C4GG it = immutableListBuild.iterator();
                        while (it.hasNext()) {
                            Fragment fragmentA0a = lSz.getChildFragmentManager().A0a(AnonymousClass001.A0h(it));
                            if (fragmentA0a != null) {
                                c0a7A0L.A0L(fragmentA0a);
                            }
                        }
                        c0a7A0L.A06();
                    }
                    C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(lSz);
                    c0a7A0L2.A0F(i, i2, i3, i4);
                    c0a7A0L2.A0T(fragmentInstantiate, strValueOf, R.id._name_removed__res_0x7f0b0cf7);
                    if (z2) {
                        c0a7A0L2.A0X(null);
                    }
                    c0a7A0L2.A06();
                }
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle != null) {
            this.A00 = bundle.getInt("tag_counter");
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("shadow_backstack");
            C47652Mlx c47652Mlx = new C47652Mlx();
            c47652Mlx.A00 = parcelableArrayList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c47652Mlx;
        }
    }

    @Override // p000X.C62082rd
    public boolean A1V() {
        return getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0cf7) != null;
    }

    public boolean A1X() {
        A01();
        return getChildFragmentManager().A1T();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof NavigableFragment) {
            ((NavigableFragment) fragment).D1j(this.A03);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(481440285);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03a6);
        C0DX.A08(1031564264, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("tag_counter", this.A00);
        bundle.putParcelableArrayList("shadow_backstack", AbstractC29301Ir.A02(this.A02.A00));
    }
}
