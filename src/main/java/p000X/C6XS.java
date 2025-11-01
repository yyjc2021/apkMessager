package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.broadcastunitid.BroadcastUnitIDPlatformMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6XS */
/* loaded from: classes4.dex */
public final class C6XS implements InterfaceC22100Afi {
    public final C35291fi A00 = (C35291fi) C273518x.A00(65723).A00.get();

    @Override // p000X.InterfaceC22100Afi
    public void BhX(FbUserSession fbUserSession, Message message) {
        C35291fi c35291fi = this.A00;
        if (C7CQ.A00 == null) {
            synchronized (C7CQ.class) {
                if (C7CQ.A00 == null) {
                    C7CQ.A00 = new C7CQ(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C7CQ.A00.A00.A3q("mn_platform_msg_imp");
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", AbstractC36434HSp.A00(118));
            abstractC62122riA3q.A09("message_id", message.A1f);
            ThreadKey threadKey = message.A0V;
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            abstractC62122riA3q.A08("page_id", threadKey.A0w());
            abstractC62122riA3q.A09("commerce_message_type", message.A1Z);
            BroadcastUnitIDPlatformMetadata broadcastUnitIDPlatformMetadata = (BroadcastUnitIDPlatformMetadata) message.A1D.get(EnumC113895Vy.A04);
            abstractC62122riA3q.A09("broadcast_unit_id", broadcastUnitIDPlatformMetadata != null ? broadcastUnitIDPlatformMetadata.A00 : null);
            abstractC62122riA3q.A03();
        }
    }

    @Override // p000X.InterfaceC22100Afi
    public boolean D89(Message message) {
        String str = message.A1Z;
        return ((str == null || str.length() == 0 || str.equalsIgnoreCase("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) && message.A1D.get(EnumC113895Vy.A04) == null) ? false : true;
    }
}
