package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.forward.MessageForwardUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150136yr implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final InterfaceC30102E8o A05;

    /* JADX WARN: Multi-variable type inference failed */
    public C150136yr(C149896yT c149896yT) {
        ThreadKey threadKey = c149896yT.A02;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A04 = threadKey;
            Context context = c149896yT.A00;
            threadKey2 = context;
            if (context != 0) {
                this.A02 = context;
                InterfaceC30102E8o interfaceC30102E8o = c149896yT.A03;
                threadKey2 = interfaceC30102E8o;
                if (interfaceC30102E8o != 0) {
                    this.A05 = interfaceC30102E8o;
                    FbUserSession fbUserSession = c149896yT.A01;
                    threadKey2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A03 = fbUserSession;
                        this.A00 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    public C150136yr(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC30102E8o interfaceC30102E8o) {
        if (threadKey == null) {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
        this.A04 = threadKey;
        this.A02 = context;
        this.A05 = interfaceC30102E8o;
        this.A03 = fbUserSession;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(ForwardMessageEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ForwardMessagePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ForwardMessageEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ForwardMessageEvent forwardMessageEvent = (ForwardMessageEvent) composerEvent;
            InterfaceC30102E8o interfaceC30102E8o = this.A05;
            ThreadKey threadKey = this.A04;
            Context context = this.A02;
            FbUserSession fbUserSession = this.A03;
            C24750yX.A0G(forwardMessageEvent, 0);
            C18Q.A0J(1, interfaceC30102E8o, threadKey, context, fbUserSession);
            MessageForwardUtil.A02(context, fbUserSession, (GDE) C28231Dh.A01(context, 99999), threadKey, interfaceC30102E8o, forwardMessageEvent, ((FbUserSessionImpl) fbUserSession).A00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
