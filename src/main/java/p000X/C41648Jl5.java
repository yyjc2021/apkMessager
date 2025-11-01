package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.syncbottomsheet.MSGBloksSyncBottomSheetFragment;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jl5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41648Jl5 {
    public static final C41648Jl5 A00 = new C41648Jl5();

    public final void A00(AbstractC36523HXa abstractC36523HXa, HYD hyd, Map map, Function0 function0) {
        C0X0 c0x0BH4;
        HYK hyk;
        C09Z c09z;
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment;
        C09Z c09z2;
        boolean zA0Q = C24750yX.A0Q(0, abstractC36523HXa, hyd);
        if (abstractC36523HXa instanceof LD7) {
            c0x0BH4 = ((LD7) abstractC36523HXa).A02;
        } else {
            FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(abstractC36523HXa.A00, FbFragmentActivity.class);
            if (fragmentActivity == null) {
                return;
            } else {
                c0x0BH4 = fragmentActivity.BH4();
            }
        }
        if (c0x0BH4 != null) {
            boolean zA1X = C18N.A1X(C1CO.A03(), 2378185853504595133L);
            Fragment fragmentA0a = c0x0BH4.A0a("MSG_BLOKS_BOTTOM_SHEET");
            if (zA1X) {
                if ((fragmentA0a instanceof MSGBloksSyncBottomSheetFragment) && (c09z2 = (C09Z) fragmentA0a) != null) {
                    c09z2.A0z();
                }
                L72 l72 = new L72(function0, 27);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("COLOR_SCHEME_ARG", abstractC36523HXa.A02.A01);
                bundleA0G.putBoolean("SKIP_COLLAPSED_STATE_ARG", false);
                MSGBloksSyncBottomSheetFragment mSGBloksSyncBottomSheetFragment = new MSGBloksSyncBottomSheetFragment();
                mSGBloksSyncBottomSheetFragment.setArguments(bundleA0G);
                ((LegacyMigBottomSheetDialogFragment) mSGBloksSyncBottomSheetFragment).A00 = new DialogInterfaceOnDismissListenerC42103JvW(l72, 0);
                List list = mSGBloksSyncBottomSheetFragment.A00;
                if (!list.isEmpty()) {
                    AbstractC36971HgL.A02("MSGBloksSyncBottomSheetFragment", "Attempting to open an already open bottomsheet. Ignoring.");
                    return;
                }
                Context context = abstractC36523HXa.A00;
                K3O k3o = new K3O();
                k3o.A00 = context;
                k3o.A01 = abstractC36523HXa;
                hyk = K3O.A00(k3o, hyd, list, map, 0);
                legacyMigBottomSheetDialogFragment = mSGBloksSyncBottomSheetFragment;
            } else {
                if ((fragmentA0a instanceof LegacyMigBottomSheetDialogFragment) && (c09z = (C09Z) fragmentA0a) != null) {
                    c09z.A0z();
                }
                MigColorScheme migColorScheme = abstractC36523HXa.A02.A01;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("COLOR_SCHEME_ARG", migColorScheme);
                bundleA0G2.putBoolean("SKIP_COLLAPSED_STATE_ARG", zA0Q);
                LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment2 = new LegacyMigBottomSheetDialogFragment();
                legacyMigBottomSheetDialogFragment2.setArguments(bundleA0G2);
                legacyMigBottomSheetDialogFragment2.A00 = new DialogInterfaceOnDismissListenerC42103JvW(function0, zA0Q ? 1 : 0);
                hyk = new HYK(null, C29X.A02, hyd, abstractC36523HXa, null, map);
                legacyMigBottomSheetDialogFragment = legacyMigBottomSheetDialogFragment2;
            }
            C24750yX.A0G(hyk, 2);
            legacyMigBottomSheetDialogFragment.A02 = hyk;
            legacyMigBottomSheetDialogFragment.A0x(c0x0BH4, "MSG_BLOKS_BOTTOM_SHEET");
        }
    }
}
