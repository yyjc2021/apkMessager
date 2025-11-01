package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.mapbox.FbLocationSource$LifecycleCallback;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000X.AnonymousClass451;
import p000X.C18O;
import p000X.C46856MTb;
import p000X.C49948O5i;
import p000X.O83;
import redex.C$StoreFenceHelper;

/* renamed from: X.O5i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49948O5i implements InterfaceC55885Rrg {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public FbLocationSource$LifecycleCallback A06;
    public Map mRequests;

    @Override // p000X.InterfaceC55885Rrg
    public void AvR(OXI oxi) {
        C48673NGf c48673NGfA03 = ((NNS) this.A01.get()).A03("FbLocationSource", MJh.A0i);
        if (c48673NGfA03 != null) {
            oxi.onSuccess(C47869Mpe.A00(new Location(c48673NGfA03.A00)));
        } else {
            oxi.onFailure(AnonymousClass001.A0T("No last location"));
        }
    }

    @Override // p000X.InterfaceC55885Rrg
    public void Cp2(OXI oxi) {
        C46856MTb c46856MTb = (C46856MTb) this.mRequests.remove(oxi);
        if (c46856MTb != null) {
            c46856MTb.A02.A0B();
        }
        if (this.mRequests.size() != 0 || this.A06 == null) {
            return;
        }
        ((Application) this.A00.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.A06);
        this.A06 = null;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [com.facebook.maps.mapbox.FbLocationSource$LifecycleCallback] */
    @Override // p000X.InterfaceC55885Rrg
    public void CrN(Looper looper, OXI oxi, QWS qws) {
        C46856MTb c46856MTb;
        C0M4 c0m4 = this.A02;
        if (((C99214kJ) c0m4.get()).A04() != C0RG.A0N) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Location update failed. Status is:");
            oxi.onFailure(AnonymousClass001.A0T(AnonymousClass001.A0b(((C99214kJ) c0m4.get()).A02(C0RG.A0C, false), sbA0k)));
            return;
        }
        InterfaceC76673fl interfaceC76673fl = this.A05;
        final FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
        if (this.A06 == null) {
            this.A06 = new Application.ActivityLifecycleCallbacks(fbUserSessionA0F, this) { // from class: com.facebook.maps.mapbox.FbLocationSource$LifecycleCallback
                public final FbUserSession A00;
                public final /* synthetic */ C49948O5i A01;

                {
                    this.A01 = this;
                    this.A00 = fbUserSessionA0F;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    Iterator itA0u = C18O.A0u(this.A01.mRequests);
                    while (itA0u.hasNext()) {
                        ((C46856MTb) itA0u.next()).A02.A0B();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    C49948O5i c49948O5i = this.A01;
                    ((AnonymousClass451) c49948O5i.A04.get()).schedule(new O83(c49948O5i), TimeUnit.SECONDS, 1L);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }
            };
            ((Application) this.A00.getApplicationContext()).registerActivityLifecycleCallbacks(this.A06);
        }
        if (this.mRequests.containsKey(oxi) && (c46856MTb = (C46856MTb) this.mRequests.remove(oxi)) != null) {
            c46856MTb.A02.A0B();
        }
        NPn nPn = (NPn) AbstractC272018e.A09(interfaceC76673fl, 132849);
        Integer num = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48202Mvr c48202Mvr = new C48202Mvr(null, num, null, Long.valueOf(TimeUnit.SECONDS.toMillis(C18N.A0B(C18N.A0N(this.A03), 36593933110806420L))), 3.0f, 0.6666667f, 0, 1000L, false, false, true, false, false);
        C49547NqO c49547NqO = new C49547NqO(this, oxi);
        nPn.A0C(c49547NqO, c48202Mvr, "Mapbox", MJh.A0i);
        C46856MTb c46856MTb2 = new C46856MTb();
        c46856MTb2.A02 = nPn;
        c46856MTb2.A01 = c48202Mvr;
        c46856MTb2.A00 = c49547NqO;
        c46856MTb2.A03 = "Mapbox";
        this.mRequests.put(oxi, c46856MTb2);
    }
}
