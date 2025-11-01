package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.sendlistener.event.SetSendListenerEvent;
import com.google.common.base.Preconditions;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.6wg */
/* loaded from: classes4.dex */
public final class C148836wg implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;
    public final C146906tL A03;

    public C148836wg(C148826wf c148826wf) {
        HashSet hashSet = new HashSet();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = hashSet;
        this.A03 = c146906tL;
        ThreadKey threadKey = c148826wf.A00;
        if (threadKey == null) {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
        this.A02 = threadKey;
        this.A00 = null;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A03;
        C24750yX.A0G(c146906tL, 0);
        c146906tL.A00 = new LinkedHashSet();
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class, SetSendListenerEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SendListenerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof SetSendListenerEvent) {
            A00();
            SetSendListenerEvent setSendListenerEvent = (SetSendListenerEvent) composerEvent;
            C146906tL c146906tL = this.A03;
            C24750yX.A0G(setSendListenerEvent, 0);
            C24750yX.A0G(c146906tL, 1);
            Set set = (Set) c146906tL.A00;
            if (set != null) {
                set.add(new WeakReference(setSendListenerEvent.A00));
                return;
            }
            return;
        }
        if (composerEvent instanceof MessageSentEvent) {
            A00();
            MessageSentEvent messageSentEvent = (MessageSentEvent) composerEvent;
            ThreadKey threadKey = this.A02;
            Set set2 = (Set) this.A03.A00;
            C24750yX.A0G(messageSentEvent, 0);
            C24750yX.A0G(threadKey, 1);
            C24750yX.A0G(set2, 2);
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                InterfaceC163057jp interfaceC163057jp = (InterfaceC163057jp) ((Reference) it.next()).get();
                if (interfaceC163057jp != null) {
                    interfaceC163057jp.CFI(threadKey, messageSentEvent.A00);
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
