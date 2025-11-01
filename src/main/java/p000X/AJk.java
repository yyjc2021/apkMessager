package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTypingEvent;
import com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJk implements InterfaceC164527mK {
    public FbUserSession A00;
    public ThreadKey A01;
    public InterfaceC163137jx A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{TextInputTypingEvent.class, TextTabSelectedEvent.class, C74n.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotPrefetchPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (!(composerEvent instanceof TextInputTypingEvent)) {
            if (composerEvent instanceof C74n) {
                if (!this.A04) {
                    this.A04 = true;
                }
                C209139ws c209139ws = (C209139ws) C272118f.A01(69238);
                C273418w.A0C(c209139ws.A05).markerEnd(814289057, c209139ws.A00, (short) 2);
                C1BN.A09();
                c209139ws.A00(c209139ws.A01, c209139ws.A02);
                return;
            }
            if (composerEvent instanceof TextTabSelectedEvent) {
                if (!this.A04) {
                    this.A04 = true;
                }
                C209139ws c209139ws2 = (C209139ws) C272118f.A01(69238);
                if (c209139ws2.A03) {
                    return;
                }
                C273418w.A0C(c209139ws2.A05).markerPoint(814289057, c209139ws2.A00, AbstractC93724aA.A00(1061));
                c209139ws2.A03 = true;
                return;
            }
            return;
        }
        if (!this.A04) {
            this.A04 = true;
        }
        TextInputTypingEvent textInputTypingEvent = (TextInputTypingEvent) composerEvent;
        FbUserSession fbUserSession = this.A00;
        InterfaceC163137jx interfaceC163137jx = this.A02;
        ThreadKey threadKey = this.A01;
        C24750yX.A0I(c137236bs, textInputTypingEvent);
        AbstractC93764aE.A0k(2, fbUserSession, interfaceC163137jx, threadKey);
        Integer num = textInputTypingEvent.A00;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            C209139ws c209139ws3 = (C209139ws) C272118f.A01(69238);
            if (!c209139ws3.A04) {
                C273418w.A0C(c209139ws3.A05).markerPoint(814289057, c209139ws3.A00, "typing_start");
                c209139ws3.A04 = true;
            }
            LifecycleOwner lifecycleOwnerBjK = interfaceC163137jx.BjK();
            if (lifecycleOwnerBjK != null) {
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(num2), new C22471AmB(fbUserSession, c137236bs, threadKey, null, 39), AbstractC43061un.A00(lifecycleOwnerBjK, AbstractC43031uk.A01()), 2);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}
