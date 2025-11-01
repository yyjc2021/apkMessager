package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.archivedchats.plugins.core.eventsconfig.ArchiveEventsConfigProviderImpl;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DZx */
/* loaded from: classes6.dex */
public final class C28412DZx implements C4EK, C4F9 {
    public static final Map A04 = C05A.A0D(AbstractC93754aD.A1b("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)));
    public C28394DZf A00;
    public C28406DZr A01;
    public C28405DZq A02;
    public final /* synthetic */ ArchiveEventsConfigProviderImpl A03;

    public C28412DZx(ArchiveEventsConfigProviderImpl archiveEventsConfigProviderImpl) {
        this.A03 = archiveEventsConfigProviderImpl;
        Context context = archiveEventsConfigProviderImpl.A00;
        FbUserSession fbUserSession = archiveEventsConfigProviderImpl.A01;
        InterfaceC875945w interfaceC875945w = archiveEventsConfigProviderImpl.A03;
        AbstractC90674Kz abstractC90674Kz = archiveEventsConfigProviderImpl.A02;
        AbstractC22363AkO.A1U(context, fbUserSession, interfaceC875945w, abstractC90674Kz);
        C28394DZf c28394DZf = new C28394DZf();
        c28394DZf.A00 = context;
        c28394DZf.A01 = fbUserSession;
        c28394DZf.A03 = interfaceC875945w;
        c28394DZf.A02 = abstractC90674Kz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29960E3b c29960E3bA00 = C29960E3b.A00(archiveEventsConfigProviderImpl, 37);
        C1OX c1ox = new C1OX(c28394DZf);
        c29960E3bA00.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        C24750yX.A0K(c4hh, "null cannot be cast to non-null type com.facebook.messaging.archivedchats.plugins.core.eventsconfig.ArchiveEventsGlobalConfig");
        this.A00 = (C28394DZf) c4hh;
        Object obj = arrayList.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.archivedchats.plugins.core.eventsconfig.ArchiveUiThreadQueueConfig");
        this.A01 = (C28406DZr) obj;
        Object obj2 = arrayList2.get(0);
        C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.selectivesync.communitycontainers.handlerconfig.archive.SelectiveSyncArchiveCommunityContainersConfig");
        this.A02 = (C28405DZq) obj2;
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
        return (C1OU) A04.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 1;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        if (i != 0) {
            throw C18N.A16();
        }
        return new C120025lF(this.A00.A01, this.A02);
    }
}
