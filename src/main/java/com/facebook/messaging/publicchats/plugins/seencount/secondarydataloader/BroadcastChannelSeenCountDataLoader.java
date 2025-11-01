package com.facebook.messaging.publicchats.plugins.seencount.secondarydataloader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC12100Xa;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C2A9;
import p000X.C2TH;
import p000X.C60P;
import p000X.C97F;
import p000X.LBZ;
import p000X.OV1;

/* loaded from: classes5.dex */
public final class BroadcastChannelSeenCountDataLoader {
    public C60P A00;
    public final C273418w A01;
    public final C97F A02;
    public final C180548eO A03;
    public final Context A04;
    public final ThreadKey A05;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.97F] */
    public BroadcastChannelSeenCountDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, fbUserSession, c180548eO, threadKey);
        this.A04 = context;
        this.A03 = c180548eO;
        this.A05 = threadKey;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 69386);
        this.A02 = new OV1() { // from class: X.97F
            @Override // p000X.OV1
            public void CSm(C6CQ c6cq) {
                this.A00.A03.A01(C6CQ.class, c6cq);
            }
        };
    }

    public final void A00() {
        MessagesCollection messagesCollection;
        C60P c60p;
        MessagesCollection messagesCollection2;
        ImmutableList immutableList;
        C60P c60p2 = this.A00;
        if (c60p2 != null && (messagesCollection = c60p2.A01) != null && messagesCollection.A03 && C2TH.A07(c60p2.A02) && (c60p = this.A00) != null && (messagesCollection2 = c60p.A01) != null && (immutableList = messagesCollection2.A01) != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Message message = (Message) next;
                if (message.A04() != C2A9.A04 || message.A09 != null) {
                    arrayListA0t.add(next);
                }
            }
            Message message2 = (Message) AbstractC12100Xa.A0V(arrayListA0t);
            if (message2 != null) {
                LBZ lbz = (LBZ) C273418w.A0D(this.A01);
                long jA0w = this.A05.A0w();
                String str = message2.A1f;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                lbz.A01(this.A02, str, jA0w);
            }
        }
        ((LBZ) C273418w.A0D(this.A01)).A02();
    }
}
