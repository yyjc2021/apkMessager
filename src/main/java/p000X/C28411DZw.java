package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.plugins.core.eventsconfig.MarketplaceEventsConfigProviderImpl;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DZw */
/* loaded from: classes6.dex */
public final class C28411DZw implements C4EK, C4F9 {
    public static final Map A03 = C05A.A0D(C18N.A17("com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)), C18N.A17("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)), C18N.A17("com.facebook.xapp.messaging.threadlist.events.OnThreadListTailFetchLoading", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)));
    public C28395DZg A00;
    public C28407DZs A01;
    public final /* synthetic */ MarketplaceEventsConfigProviderImpl A02;

    public C28411DZw(MarketplaceEventsConfigProviderImpl marketplaceEventsConfigProviderImpl) {
        this.A02 = marketplaceEventsConfigProviderImpl;
        Context context = marketplaceEventsConfigProviderImpl.A00;
        FbUserSession fbUserSession = marketplaceEventsConfigProviderImpl.A01;
        InterfaceC875945w interfaceC875945w = marketplaceEventsConfigProviderImpl.A03;
        AbstractC90674Kz abstractC90674Kz = marketplaceEventsConfigProviderImpl.A02;
        AbstractC22363AkO.A1U(context, fbUserSession, interfaceC875945w, abstractC90674Kz);
        C28395DZg c28395DZg = new C28395DZg();
        c28395DZg.A00 = context;
        c28395DZg.A01 = fbUserSession;
        c28395DZg.A03 = interfaceC875945w;
        c28395DZg.A02 = abstractC90674Kz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C22554AnZ c22554AnZ = new C22554AnZ(marketplaceEventsConfigProviderImpl, 18);
        C1OX c1ox = new C1OX(c28395DZg);
        c22554AnZ.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        C24750yX.A0K(c4hh, "null cannot be cast to non-null type com.facebook.messaging.marketplace.plugins.core.eventsconfig.MarketplaceEventsGlobalConfig");
        this.A00 = (C28395DZg) c4hh;
        Object obj = arrayList.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.marketplace.plugins.core.eventsconfig.MarketplaceUiThreadQueueConfig");
        this.A01 = (C28407DZs) obj;
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        if (i == 0) {
            return this.A01.A00;
        }
        throw C18N.A16();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 1;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A03.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 1;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        if (i == 0) {
            return new C2RR(this.A00.A01);
        }
        throw C18N.A16();
    }
}
