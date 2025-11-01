package p000X;

import com.facebook.user.model.UserKey;

/* renamed from: X.9vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208759vx {
    public final /* synthetic */ C8KZ A00;

    public C208759vx(C8KZ c8kz) {
        this.A00 = c8kz;
    }

    public void A00() {
        C8KZ c8kz = this.A00;
        if (c8kz.A0J != null) {
            C273418w.A0G(c8kz.A0B);
            UserKey userKey = c8kz.A0J;
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0C(userKey.f3830id);
            AbstractC78323kT.A01("render_remote_video_stopped", null, null, C17700kr.A00, null, false);
        }
        if (C8r3.A0T(c8kz) && ((C186878ql) C8r3.A0O(c8kz)).A08) {
            return;
        }
        C208159uR c208159uRA00 = C8KZ.A00(c8kz);
        c208159uRA00.A08 = true;
        C186878ql.A00(c208159uRA00, c8kz);
    }
}
