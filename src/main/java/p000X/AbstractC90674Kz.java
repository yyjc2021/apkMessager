package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.inject.FbInjector;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.4Kz */
/* loaded from: classes3.dex */
public abstract class AbstractC90674Kz {
    public boolean A00;
    public final String A01;
    public final Map A02 = new ConcurrentHashMap();

    public AbstractC90674Kz(String str) {
        this.A01 = str;
    }

    public final Object A00(int i) {
        Context context;
        if (this.A00) {
            C18960nH.A0G(AbstractC36434HSp.A00(88), AbstractC10760Rg.A0k("Surface(", this.A01, ") was already destroyed."));
        }
        Integer numA00 = AbstractC272618k.A00(Integer.valueOf(i));
        C24750yX.A0C(numA00);
        Map map = this.A02;
        Object objA03 = map.get(numA00);
        if (objA03 == null) {
            synchronized (map) {
                objA03 = map.get(numA00);
                if (objA03 == null) {
                    C34921ew c34921ew = (C34921ew) this;
                    Fragment fragment = (Fragment) c34921ew.A01.get();
                    if ((fragment == null || (context = fragment.getContext()) == null) && (context = c34921ew.A00) == null) {
                        throw C18O.A0X("Fragment ", ((AbstractC90674Kz) c34921ew).A01, " not attached. Surface scoped types (currently) cannot be injected in unattached Fragments. See https://fburl.com/surfacescope for help.");
                    }
                    C45U c45u = FbInjector.get(context);
                    C24750yX.A0K(c45u, "null cannot be cast to non-null type com.facebook.inject.ScopeAwareInjector");
                    InterfaceC76673fl interfaceC76673fl = (InterfaceC76673fl) c45u;
                    C272318h c272318hARv = interfaceC76673fl.ARv();
                    try {
                        objA03 = C17L.A03(i, interfaceC76673fl, this);
                        interfaceC76673fl.ASm(c272318hARv);
                        map.put(numA00, objA03);
                    } catch (Throwable th) {
                        interfaceC76673fl.ASm(c272318hARv);
                        throw th;
                    }
                }
            }
        }
        return objA03;
    }
}
