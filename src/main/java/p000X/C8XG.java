package p000X;

import android.content.Context;
import com.facebook.user.model.UserKey;
import java.lang.ref.WeakReference;

/* renamed from: X.8XG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XG extends AbstractC89004Da {
    public final C8XH A00;

    public C8XG(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C8XH c8xh = (C8XH) AbstractC272018e.A07(context, 66640);
        this.A00 = c8xh;
        c8xh.A00 = new WeakReference(c41681s6);
    }

    @Override // p000X.AbstractC89004Da
    public boolean A00(C56K c56k, UserKey userKey) {
        C41681s6 c41681s6;
        WeakReference weakReference = this.A00.A00;
        if (weakReference == null || (c41681s6 = (C41681s6) weakReference.get()) == null) {
            return false;
        }
        if (c41681s6.A02 == null) {
            return true;
        }
        c41681s6.A0S(new C52122Sr(new Object[0], 0), "updateState:SenderTile.onPresenceChanged");
        return true;
    }
}
