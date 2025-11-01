package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.api.GraphQLInterstitialsResult;
import com.facebook.interstitial.configuration.InterstitialConfigurationComponent;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class ODO implements Runnable {
    public static final String __redex_internal_original_name = "InterstitialConfigurationComponent$InterstitialsBatchComponent$onOperationResult$1";
    public final /* synthetic */ C49524Npx A00;
    public final /* synthetic */ InterstitialConfigurationComponent A01;
    public final /* synthetic */ List A02;

    public ODO(C49524Npx c49524Npx, InterstitialConfigurationComponent interstitialConfigurationComponent, List list) {
        this.A01 = interstitialConfigurationComponent;
        this.A00 = c49524Npx;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        InterstitialConfigurationComponent interstitialConfigurationComponent = this.A01;
        C118995iy c118995iy = (C118995iy) C273418w.A0D(interstitialConfigurationComponent.A02);
        C49524Npx c49524Npx = this.A00;
        FbUserSession fbUserSession = c49524Npx.A01;
        N1k n1kA00 = c118995iy.A00(fbUserSession);
        if (n1kA00 != null) {
            List list = this.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (obj instanceof GraphQLInterstitialsResult) {
                    arrayListA0t.add(obj);
                }
            }
            LinkedHashMap linkedHashMapA01 = AbstractC48451N5q.A01(AbstractC12100Xa.A0m(arrayListA0t));
            Iterator itA0t = C18O.A0t(linkedHashMapA01);
            while (itA0t.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0t);
                long j = Long.parseLong(strA0h);
                n1kA00.A01("FETCH_COMPLETE", c49524Npx.A00, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_configuration_component"), (Set) linkedHashMapA01.get(strA0h), j);
            }
        }
        ((C58342jQ) C273418w.A0D(interstitialConfigurationComponent.A07)).A0b(fbUserSession, c49524Npx.A00, this.A02);
        c49524Npx.A00 = null;
    }
}
