package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsConfigProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ArE */
/* loaded from: classes6.dex */
public final class C22763ArE implements C4EK, C4F9 {
    public static final Map A04 = C05A.A0D(AbstractC93754aD.A1b("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", AbstractC22362AkN.A0t(AbstractC22356AkH.A1Z(0), 0)));
    public C28396DZh A00;
    public C3UD A01;
    public C28403DZo A02;
    public final /* synthetic */ CommunityChannelListEventsConfigProviderImplementation A03;

    public C22763ArE(CommunityChannelListEventsConfigProviderImplementation communityChannelListEventsConfigProviderImplementation) throws NumberFormatException {
        this.A03 = communityChannelListEventsConfigProviderImplementation;
        Context context = communityChannelListEventsConfigProviderImplementation.A00;
        FbUserSession fbUserSession = communityChannelListEventsConfigProviderImplementation.A01;
        InterfaceC875945w interfaceC875945w = communityChannelListEventsConfigProviderImplementation.A04;
        AbstractC90674Kz abstractC90674Kz = communityChannelListEventsConfigProviderImplementation.A02;
        ThreadKey threadKey = communityChannelListEventsConfigProviderImplementation.A03;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC22363AkO.A1U(context, fbUserSession, interfaceC875945w, abstractC90674Kz);
        C28396DZh c28396DZh = new C28396DZh();
        c28396DZh.A00 = context;
        c28396DZh.A01 = fbUserSession;
        c28396DZh.A04 = interfaceC875945w;
        c28396DZh.A02 = abstractC90674Kz;
        c28396DZh.A03 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29964E3f c29964E3fA00 = C29964E3f.A00(communityChannelListEventsConfigProviderImplementation, 12);
        C1OX c1ox = new C1OX(c28396DZh);
        c29964E3fA00.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        C24750yX.A0K(c4hh, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.plugins.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsGlobalConfig");
        this.A00 = (C28396DZh) c4hh;
        Object obj = arrayList.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.plugins.channellist.communitychannellisteventsconfigprovider.CommunityChannelListNormalBackgroundQueueConfig");
        this.A01 = (C3UD) obj;
        Object obj2 = arrayList2.get(0);
        C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.selectivesync.communitychannellist.eventhandler.SelectiveSyncCommunityChannelListConfig");
        this.A02 = (C28403DZo) obj2;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        C40071ov c40071ov;
        if (i != 0) {
            throw C18N.A16();
        }
        if (this.A02.isEnabled()) {
            C28396DZh c28396DZh = this.A00;
            Context context = c28396DZh.A00;
            FbUserSession fbUserSession = c28396DZh.A01;
            ThreadKey threadKey = c28396DZh.A03;
            AbstractC93764aE.A0j(1, context, fbUserSession, threadKey);
            C28416Da8 c28416Da8 = new C28416Da8();
            c28416Da8.A00 = context;
            c28416Da8.A01 = fbUserSession;
            c28416Da8.A05 = threadKey;
            c28416Da8.A03 = AbstractC29061Hl.A02(fbUserSession, 65699);
            c28416Da8.A04 = AbstractC22354AkF.A0J();
            c28416Da8.A02 = C273518x.A00(82551);
            c28416Da8.A06 = new C2X3();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c40071ov = c28416Da8;
        } else {
            c40071ov = C40071ov.A00;
        }
        return c40071ov;
    }
}
