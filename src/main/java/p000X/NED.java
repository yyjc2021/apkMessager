package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.orca.R;
import java.util.Collections;
import java.util.Map;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NED {
    public static final LER A00(Context context, C48951Ndv c48951Ndv, EBX ebx, InterfaceC44480KxM interfaceC44480KxM, Integer num) {
        SparseArray sparseArray;
        C24750yX.A0I(context, interfaceC44480KxM);
        C24750yX.A0G(num, 4);
        if (context instanceof Activity) {
            AbstractC22355AkG.A0B((Activity) context).setTag(R.id._name_removed__res_0x7f0b167f, "app_root_window");
        }
        SparseArray sparseArray2 = c48951Ndv.A01;
        if (sparseArray2 == null || (sparseArray = sparseArray2.clone()) == null) {
            sparseArray = new SparseArray(3);
        }
        sparseArray.put(R.id._name_removed__res_0x7f0b0235, c48951Ndv.A06);
        sparseArray.put(R.id._name_removed__res_0x7f0b0259, ebx);
        InterfaceC50500OVr interfaceC50500OVr = c48951Ndv.A02;
        sparseArray.put(R.id._name_removed__res_0x7f0b025b, interfaceC50500OVr != null ? Integer.valueOf(interfaceC50500OVr.BC9()) : null);
        sparseArray.put(R.id._name_removed__res_0x7f0b025a, c48951Ndv.A07);
        LER ler = new LER();
        ler.A00 = context;
        ler.A01 = c48951Ndv;
        ler.A03 = num;
        HYD hyd = c48951Ndv.A03;
        Map mapEmptyMap = Collections.emptyMap();
        new SparseArray();
        Map map = c48951Ndv.A09;
        LBR.A00(hyd);
        ler.A02 = new C36768Hcy(context, sparseArray, hyd, interfaceC44480KxM, mapEmptyMap, map);
        ler.A04 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ebx.getLifecycle().addObserver(ler);
        return ler;
    }

    public final LER A01(Context context, Bundle bundle, EBX ebx, InterfaceC44480KxM interfaceC44480KxM) throws MLO {
        try {
            int i = bundle.getInt("bloks_screen_navigation_state", MaE.A00(C0RG.A00));
            for (Integer num : C0RG.A00(3)) {
                if (MaE.A00(num) == i) {
                    return A00(context, C48951Ndv.A0B.A01(bundle), ebx, interfaceC44480KxM, num);
                }
            }
            throw new NoSuchElementException(AbstractC22351AkC.A00(1));
        } catch (MLO e) {
            Bundle bundle2 = bundle.getBundle("key_screen_container_props_bundle");
            AbstractC36971HgL.A00(null, "ScreenContainerDelegate", AbstractC10760Rg.A0Z("Failed to properly initialize screen props for screen with appId: ", bundle2 != null ? bundle2.getString("key_app_id") : null), e);
            throw e;
        }
    }
}
