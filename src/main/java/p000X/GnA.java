package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.messages.plugins.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener;
import com.facebook.messaging.search.messages.repository.MessageSearchRepositoryImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GnA implements HND {

    /* renamed from: $t */
    public final int f1876$t;
    public final Object A00;
    public final Object A01;

    public GnA(Object obj, Object obj2, int i) {
        this.f1876$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HND
    public void Bwk(Long l) {
        InterfaceC09350Kg interfaceC09350Kg;
        boolean z;
        if (this.f1876$t != 0) {
            if (l != null) {
                MessageSearchRepositoryImpl messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) this.A01;
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                messageSearchRepositoryImpl.A04 = new C35419Grj(messageSearchRepositoryImpl.A00, messageSearchRepositoryImpl.A01, messageSearchRepositoryImpl.A02, l, messageSearchRepositoryImpl.A06, 2);
                messageSearchRepositoryImpl.A0B.D60(l);
                z = true;
            } else {
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                z = false;
            }
            interfaceC09350Kg.resumeWith(Boolean.valueOf(z));
            return;
        }
        InChatSearchThreadViewOpener inChatSearchThreadViewOpener = (InChatSearchThreadViewOpener) this.A01;
        if (inChatSearchThreadViewOpener.A06 || l == null) {
            return;
        }
        C0M4 c0m4A0I = AbstractC165607oQ.A0I((C273418w) this.A00);
        String str = inChatSearchThreadViewOpener.A05;
        C144996pk.A00(new MessagePkFetchEnd(str, l));
        c0m4A0I.get();
        C144996pk.A00(new ThreadViewOpener(str, "InChatSearchThreadViewOpener"));
        FbUserSession fbUserSession = inChatSearchThreadViewOpener.A01;
        Context context = inChatSearchThreadViewOpener.A00;
        ThreadKey threadKey = inChatSearchThreadViewOpener.A02;
        long jLongValue = l.longValue();
        ImmutableList immutableList = inChatSearchThreadViewOpener.A03;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            ECJ.A1G(arrayListA1R, it);
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA1R);
        AbstractC93764aE.A13(fbUserSession, context, threadKey);
        Intent intentPutExtra = GJS.A00(context, threadKey, arrayListA0v).putExtra("anchored_message_pk", jLongValue);
        C24750yX.A0C(intentPutExtra);
        AbstractC10200Or.A09(context, intentPutExtra);
    }
}
