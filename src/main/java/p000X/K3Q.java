package p000X;

import android.content.Context;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.syncbottomsheet.MSGBloksSyncBottomSheetFragment;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K3Q implements InterfaceC44628Kzm {

    /* renamed from: $t */
    public final int f2352$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public K3Q(Pair pair, AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, HTZ htz, Map map, int i) {
        this.f2352$t = i;
        if (i != 0) {
            this.A03 = abstractC36523HXa;
            this.A01 = pair;
            this.A00 = map;
            this.A02 = htz;
            this.A04 = c36624HaZ;
        } else {
            this.A02 = abstractC36523HXa;
            this.A00 = pair;
            this.A04 = map;
            this.A01 = htz;
            this.A03 = c36624HaZ;
        }
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        AbstractC36523HXa abstractC36523HXa;
        C0X0 c0x0BH4;
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment;
        MSGBloksSyncBottomSheetFragment mSGBloksSyncBottomSheetFragment;
        if (this.f2352$t != 0) {
            if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02) == null) {
                abstractC36523HXa = (AbstractC36523HXa) this.A03;
            }
            Object obj = ((Pair) this.A01).second;
            C24750yX.A0B(obj);
            HYD hyd = (HYD) obj;
            L8D l8d = new L8D(6, this.A02, this.A04, abstractC36523HXa);
            Map map = (Map) this.A00;
            boolean zA0U = C24750yX.A0U(abstractC36523HXa, hyd);
            boolean zA1X = C18N.A1X(C1CO.A03(), 2378185853504595133L);
            if (abstractC36523HXa instanceof LD7) {
                c0x0BH4 = ((LD7) abstractC36523HXa).A02;
            } else {
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(abstractC36523HXa.A00, FbFragmentActivity.class);
                c0x0BH4 = fragmentActivity == null ? null : fragmentActivity.BH4();
            }
            if (zA1X) {
                if (c0x0BH4 != null) {
                    Fragment fragmentA0a = c0x0BH4.A0a("MSG_BLOKS_BOTTOM_SHEET");
                    if ((fragmentA0a instanceof MSGBloksSyncBottomSheetFragment) && (mSGBloksSyncBottomSheetFragment = (MSGBloksSyncBottomSheetFragment) fragmentA0a) != null) {
                        ((LegacyMigBottomSheetDialogFragment) mSGBloksSyncBottomSheetFragment).A00 = new DialogInterfaceOnDismissListenerC42103JvW(l8d, 2);
                        List list = mSGBloksSyncBottomSheetFragment.A00;
                        K3O k3o = (K3O) AbstractC12100Xa.A0X(list);
                        Context context2 = abstractC36523HXa.A00;
                        K3O k3o2 = new K3O();
                        k3o2.A00 = context2;
                        k3o2.A01 = abstractC36523HXa;
                        mSGBloksSyncBottomSheetFragment.A1R(K3O.A00(k3o2, hyd, list, map, zA0U ? 1 : 0));
                        if (k3o != null) {
                            Integer num2 = C0RG.A01;
                            C24750yX.A0G(num2, zA0U ? 1 : 0);
                            if (k3o.A04 != num2) {
                                k3o.A04 = C0RG.A0C;
                            }
                        }
                        Integer num3 = k3o2.A04;
                        Integer num4 = C0RG.A01;
                        if (num3 != num4) {
                            k3o2.A04 = num4;
                            if (k3o2.A02 != null) {
                                C36687Hba.A03.A06(k3o2);
                            }
                        }
                    }
                }
            } else if (c0x0BH4 != null) {
                Fragment fragmentA0a2 = c0x0BH4.A0a("MSG_BLOKS_BOTTOM_SHEET");
                if ((fragmentA0a2 instanceof LegacyMigBottomSheetDialogFragment) && (legacyMigBottomSheetDialogFragment = (LegacyMigBottomSheetDialogFragment) fragmentA0a2) != null) {
                    legacyMigBottomSheetDialogFragment.A00 = new DialogInterfaceOnDismissListenerC42103JvW(l8d, 3);
                    legacyMigBottomSheetDialogFragment.A1R(new HYK(null, C29X.A02, hyd, abstractC36523HXa, null, map));
                }
            }
        } else {
            if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02) == null) {
                abstractC36523HXa = (AbstractC36523HXa) this.A02;
            }
            C41648Jl5 c41648Jl5 = C41648Jl5.A00;
            Object obj2 = ((Pair) this.A00).second;
            C24750yX.A0B(obj2);
            c41648Jl5.A00(abstractC36523HXa, (HYD) obj2, (Map) this.A04, new L8D(5, this.A01, this.A03, abstractC36523HXa));
        }
        abstractC36523HXa.A01().A01(AbstractC56223RyW.A00(102));
    }
}
