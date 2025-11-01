package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.model.PresenceList;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1YM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YM {
    public final /* synthetic */ DefaultPresenceManager A00;

    public C1YM(DefaultPresenceManager defaultPresenceManager) {
        this.A00 = defaultPresenceManager;
    }

    public void A00() {
        DefaultPresenceManager defaultPresenceManager = this.A00;
        AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
        Integer numA07 = DefaultPresenceManager.A07(defaultPresenceManager);
        anonymousClass214A02.A02("DefaultPresenceManager", AbstractC10760Rg.A0Z("[presence] onTransportConnected() for ", numA07 != null ? AbstractC83433u5.A00(numA07) : XplatRemoteAsset.UNKNOWN), new Object[0]);
        DefaultPresenceManager.A0F(new C3T3(defaultPresenceManager, 0), defaultPresenceManager);
    }

    public void A01() {
        C1BN.A09();
        DefaultPresenceManager defaultPresenceManager = this.A00;
        AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
        Integer numA07 = DefaultPresenceManager.A07(defaultPresenceManager);
        anonymousClass214A02.A02("DefaultPresenceManager", AbstractC10760Rg.A0Z("[presence] onTransportDisconnected() for ", numA07 != null ? AbstractC83433u5.A00(numA07) : XplatRemoteAsset.UNKNOWN), C18N.A1Z());
        DefaultPresenceManager.A0F(new C3T3(defaultPresenceManager, 1), defaultPresenceManager);
    }

    public void A02(PresenceList presenceList, String str, String str2, boolean z) {
        int i;
        FbUserSession fbUserSession = C19p.A07;
        DefaultPresenceManager defaultPresenceManager = this.A00;
        FbUserSession fbUserSessionA06 = C1BN.A06(DefaultPresenceManager.A00(defaultPresenceManager));
        DefaultPresenceManager.A0F(new C56J(fbUserSessionA06, defaultPresenceManager, presenceList, "/t_p", z), defaultPresenceManager);
        ConcurrentMap concurrentMap = defaultPresenceManager.A0x;
        Collection collectionValues = concurrentMap.values();
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((C51262Oq) it.next()).A08 && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        } else {
            i = 0;
        }
        int size = concurrentMap.size() - i;
        Integer numA07 = DefaultPresenceManager.A07(defaultPresenceManager);
        if (numA07 != null) {
            C83423u4 c83423u4 = (C83423u4) C273418w.A0D(defaultPresenceManager.A0W);
            ImmutableList immutableListA0c = presenceList.A00;
            if (immutableListA0c == null) {
                immutableListA0c = C18N.A0c();
            }
            c83423u4.A00(fbUserSessionA06, immutableListA0c, numA07, str, C05A.A07(C18N.A17("totalActiveUsers", String.valueOf(i)), C18N.A17("totalInactiveUsers", String.valueOf(size)), C18N.A17("responseType", str2)));
        }
    }
}
