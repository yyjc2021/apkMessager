package p000X;

import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJB implements InterfaceC878647k {
    public final /* synthetic */ KJE A00;

    public KJB(KJE kje) {
        this.A00 = kje;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        Location location = (Location) obj;
        if (location == null) {
            C18960nH.A0F("ShareLocationRequestHandler", "Location data is missing or permission denied");
            return C1E6.A09(GSH.error(FN3.A0I));
        }
        KJE kje = this.A00;
        C38823Iad c38823Iad = kje.A06;
        InterfaceC44515Kxx interfaceC44515Kxx = kje.A03;
        InterfaceC44516Kxy interfaceC44516Kxy = kje.A05;
        InterfaceC44552KyY interfaceC44552KyY = kje.A04;
        ThreadKey threadKey = kje.A07.A00;
        long jNow = c38823Iad.A00.now() + AbstractC22355AkG.A04(kje.A00 * 60);
        String strA0z = threadKey.A0z();
        C42339K3s c42339K3s = new C42339K3s();
        c42339K3s.A01 = interfaceC44515Kxx;
        c42339K3s.A02 = interfaceC44552KyY;
        c42339K3s.A03 = interfaceC44516Kxy;
        c42339K3s.A05 = strA0z;
        c42339K3s.A04 = location;
        c42339K3s.A00 = jNow;
        c42339K3s.A06 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SettableFuture settableFutureA0f = C18N.A0f();
        interfaceC44515Kxx.DCn(new C42331K3k(new C42331K3k(settableFutureA0f, c38823Iad, 6), c42339K3s, 1), location, strA0z, jNow);
        return settableFutureA0f;
    }
}
