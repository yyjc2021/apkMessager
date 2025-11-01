package p000X;

import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gu1 */
/* loaded from: classes7.dex */
public final class C35538Gu1 implements HO2 {

    /* renamed from: $t */
    public final int f1917$t;
    public final Object A00;

    @NeverInline
    public C35538Gu1(Object obj, int i) {
        this.f1917$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HO2
    public final void DAf(ThreadKey threadKey, int i, boolean z) {
        InterfaceC30127E9n interfaceC30127E9n;
        switch (this.f1917$t) {
            case 0:
                B6A b6a = (B6A) this.A00;
                b6a.A00 = 0;
                B6A.A04(b6a);
                return;
            case 1:
                interfaceC30127E9n = ((ThreadSettingsLeaveGroupClickHandler) this.A00).A0B;
                break;
            default:
                interfaceC30127E9n = ((LeaveConversationMenuItem) this.A00).A08;
                break;
        }
        interfaceC30127E9n.Cfy(i);
    }
}
