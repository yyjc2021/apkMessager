package p000X;

import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gib */
/* loaded from: classes7.dex */
public final class C34983Gib implements InterfaceC36370HPv {
    public final /* synthetic */ SwitchAccountActivity A00;

    public C34983Gib(SwitchAccountActivity switchAccountActivity) {
        this.A00 = switchAccountActivity;
    }

    @Override // p000X.InterfaceC36370HPv
    public void C8f(C33704FuB c33704FuB) {
        SwitchAccountActivity switchAccountActivity = this.A00;
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        if (switchAccountActivity.A00 == null || c33704FuB.A00 == null) {
            return;
        }
        C8g(ECG.A15(c33704FuB));
    }

    @Override // p000X.InterfaceC36370HPv
    public void C8g(List list) {
        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo;
        SwitchAccountActivity switchAccountActivity = this.A00;
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        if (switchAccountActivity.A00 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C33704FuB c33704FuB = (C33704FuB) it.next();
                if (c33704FuB != null && (linkedFbUserFromIgSessionInfo = c33704FuB.A00) != null) {
                    arrayListA0t.add(linkedFbUserFromIgSessionInfo);
                }
            }
            F4O f4o = switchAccountActivity.A00;
            if (f4o == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            f4o.A1f(arrayListA0t);
        }
    }

    @Override // p000X.InterfaceC36370HPv
    public void CVe(List list) {
        SwitchAccountActivity switchAccountActivity = this.A00;
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        List list2 = switchAccountActivity.A0D;
        list2.clear();
        list2.addAll(list);
        F4O f4o = switchAccountActivity.A00;
        if (f4o != null) {
            f4o.A1g(list2);
        }
    }
}
