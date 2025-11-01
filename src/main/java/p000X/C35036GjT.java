package p000X;

import com.facebook.messaging.communitymessaging.plugins.memberactions.leavechat.LeaveChatImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;

/* renamed from: X.GjT */
/* loaded from: classes7.dex */
public final class C35036GjT implements InterfaceC36337HOm {

    /* renamed from: $t */
    public final int f1845$t;
    public final Object A00;

    public C35036GjT(Object obj, int i) {
        this.f1845$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36337HOm
    public void CBa() {
    }

    @Override // p000X.InterfaceC36337HOm
    public void CBc() {
        HPU hpu;
        switch (this.f1845$t) {
            case 0:
                ((LeaveChatImplementation) this.A00).A07.C13("close_button");
                return;
            case 1:
                hpu = ((ThreadSettingsLeaveGroupClickHandler) this.A00).A0A;
                break;
            default:
                hpu = ((LeaveConversationMenuItem) this.A00).A07;
                break;
        }
        hpu.CBZ();
    }
}
