package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3T5 */
/* loaded from: classes2.dex */
public final class C3T5 implements InterfaceC55938Rsp {
    public final C273418w A01 = C273518x.A00(16494);
    public final int A02 = AbstractC08010Dg.A01.A06(1, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    public AtomicBoolean A00 = new AtomicBoolean(false);
    public final Map A04 = new ConcurrentHashMap();
    public final FbNetworkManager A03 = (FbNetworkManager) C272118f.A01(65824);

    @Override // p000X.InterfaceC55938Rsp
    public void A5K(String str) {
        String strA00 = AbstractC76793hO.A00(222);
        C24750yX.A0G(str, 1);
        if (this.A00.get()) {
            C273418w.A0C(this.A01).markerAnnotate(314649896, this.A02, strA00, str);
        }
    }

    @Override // p000X.InterfaceC55938Rsp
    public void A6c() {
        AtomicBoolean atomicBoolean = this.A00;
        if (atomicBoolean.get()) {
            C273418w.A0C(this.A01).markerEnd(314649896, this.A02, (short) 2);
        }
        atomicBoolean.set(false);
        this.A04.clear();
    }

    @Override // p000X.InterfaceC55938Rsp
    public void A6d(String str, Map map) {
        if (this.A00.get()) {
            Map map2 = this.A04;
            int iA03 = C18P.A03(C18N.A0m(str, map2));
            map.put("is_connected_to_internet", String.valueOf(this.A03.A0R()));
            map.put(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
            ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                arrayListA0u.add(AbstractC10760Rg.A0b(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13), ':'));
            }
            C273418w.A0C(this.A01).markerPoint(314649896, this.A02, iA03 > 0 ? AbstractC10760Rg.A0P(str, '_', iA03) : str, C18O.A0j(", ", arrayListA0u, null));
            C18N.A1N(str, map2, iA03 + 1);
        }
    }

    @Override // p000X.InterfaceC55938Rsp
    public void A6e() {
        AtomicBoolean atomicBoolean = this.A00;
        atomicBoolean.set(false);
        this.A04.clear();
        C273418w.A0C(this.A01).markerStart(314649896, this.A02, false);
        atomicBoolean.set(true);
    }

    @Override // p000X.InterfaceC55938Rsp
    public boolean Bc2() {
        return this.A00.get();
    }
}
