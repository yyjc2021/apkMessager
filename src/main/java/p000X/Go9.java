package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class Go9 implements HNL {

    /* renamed from: $t */
    public final int f1889$t;
    public final Object A00;
    public final Object A01;

    public Go9(Object obj, Object obj2, int i) {
        this.f1889$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.HNL
    public void CGe(FbUserSession fbUserSession, Integer num) throws NumberFormatException {
        if (this.f1889$t == 0) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("at", AbstractC33111FkA.A00(C0RG.A0C));
            AbstractC68873Dk.A00(fbUserSession).A04((InboxTrackableItem) this.A01, "longpressinbox:mute", mapA0w);
        } else {
            C24750yX.A0G(num, 1);
            AbstractC36680HbT.A00((C36624HaZ) this.A01, new C44871L9k(C24750yX.A07(AbstractC33415FpG.A00(num))), (InterfaceC44543KyP) this.A00);
        }
    }
}
