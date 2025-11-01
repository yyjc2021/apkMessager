package p000X;

import com.facebook.messaging.communitymessaging.plugins.memberactions.leavechat.LeaveChatImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GlJ */
/* loaded from: classes7.dex */
public final class C35144GlJ implements HQ1 {

    /* renamed from: $t */
    public final int f1861$t;
    public final Object A00;

    public C35144GlJ(Object obj, int i) {
        this.f1861$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HQ1
    public void BxL() {
        switch (this.f1861$t) {
            case 4:
            case 5:
                if (C2TH.A07((ThreadSummary) this.A00)) {
                    C272118f.A01(68126);
                    C118315hS.A0A(CO7.A0M, 3);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // p000X.HQ1
    public void C4K() {
        if (3 - this.f1861$t == 0) {
            EVt.A05((EVt) ((C35254Gon) this.A00).A00, "leave_conversation_dismiss");
        }
    }

    @Override // p000X.HQ1
    public void onSuccess() {
        switch (this.f1861$t) {
            case 0:
                ((LeaveChatImplementation) this.A00).A07.C13("close_button");
                break;
            case 1:
                ((LeaveConversationMenuItem) this.A00).A07.CBZ();
                break;
            case 2:
                ((LeaveConversationMenuItem) this.A00).A07.CZq();
                break;
            case 3:
                EVt.A05((EVt) ((C35254Gon) this.A00).A00, "close_button");
                break;
        }
    }
}
