package p000X;

import com.facebook.xapp.messaging.composer.aibot.event.MarketplaceMetaAITrustNewMessagesEvent;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AKB implements InterfaceC30531Og {
    public final C4H5 A00;

    @NeverInline
    public AKB(C4H5 c4h5) {
        C24750yX.A0G(c4h5, 1);
        this.A00 = c4h5;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
            throw C18P.A0c(str);
        }
        OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
        C24750yX.A0G(onNewMessagesRendered, 0);
        C4H5 c4h5 = this.A00;
        List list = onNewMessagesRendered.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = ((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A05.A06;
            C24750yX.A0C(str2);
            Long lA0g = AbstractC18180ln.A0g(str2);
            if (lA0g != null) {
                arrayListA0t.add(lA0g);
            }
        }
        MarketplaceMetaAITrustNewMessagesEvent marketplaceMetaAITrustNewMessagesEvent = new MarketplaceMetaAITrustNewMessagesEvent();
        marketplaceMetaAITrustNewMessagesEvent.A00 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(marketplaceMetaAITrustNewMessagesEvent);
    }
}
