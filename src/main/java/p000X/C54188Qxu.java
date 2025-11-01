package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.maps.FbMapFragmentDelegate;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Qxu */
/* loaded from: classes10.dex */
public final class C54188Qxu implements C0KA {

    /* renamed from: $t */
    public final int f3148$t;
    public final Object A00;

    public C54188Qxu(Object obj, int i) {
        this.f3148$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0KA
    public final void Bpj(Fragment fragment, C0X0 c0x0) {
        if (this.f3148$t != 0) {
            C24750yX.A0G(fragment, 1);
            if (fragment instanceof FbMapFragmentDelegate) {
                ((FbMapFragmentDelegate) fragment).A1Q(new C42520KAs((LocationMultiLocationMapCardDialogFragment) this.A00));
                return;
            }
            return;
        }
        C51528Oun c51528Oun = (C51528Oun) this.A00;
        C24750yX.A0G(fragment, 2);
        Set set = c51528Oun.A04;
        if (C07260Aa.A00(set).remove(fragment.mTag)) {
            fragment.getLifecycle().addObserver(c51528Oun.A02);
        }
        Map map = c51528Oun.A03;
        C07260Aa.A02(map).remove(fragment.mTag);
    }
}
