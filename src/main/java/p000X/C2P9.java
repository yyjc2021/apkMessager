package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2P9 */
/* loaded from: classes2.dex */
public final class C2P9 {
    public final C0M4 A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final InterfaceC12750aj A03;
    public final InterfaceC12750aj A04;
    public final InterfaceC12750aj A05;
    public final InterfaceC12750aj A06;

    public C2P9(C1Ae c1Ae) {
        this.A01 = c1Ae;
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A00 = c18u;
        this.A03 = new C62302s0(c1Ae, 7);
        this.A06 = new C62302s0(c1Ae, 10);
        this.A05 = new C62302s0(c1Ae, 9);
        this.A04 = new C62302s0(c1Ae, 8);
        this.A02 = C273318u.A03(c1Ae.A00.A00, 132786);
    }

    public static final InstantGameInfoProperties A00(C2P9 c2p9, ThreadSummary threadSummary) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        Message message = null;
        MessagesCollection messagesCollectionA04 = ((C36611i3) c2p9.A03.get()).A04(threadSummary.A0i);
        if (messagesCollectionA04 != null) {
            ImmutableList immutableList = messagesCollectionA04.A01;
            if (!immutableList.isEmpty()) {
                message = (Message) C18N.A0p(immutableList);
            }
        }
        if (message == null || (genericAdminMessageInfo = message.A0D) == null || (genericAdminMessageExtensibleData = genericAdminMessageInfo.A03) == null || !(genericAdminMessageExtensibleData instanceof InstantGameInfoProperties)) {
            return null;
        }
        return (InstantGameInfoProperties) genericAdminMessageExtensibleData;
    }
}
