package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9TX */
/* loaded from: classes5.dex */
public final class C9TX extends AbstractC89004Da {

    /* renamed from: $t */
    public final int f698$t;
    public final Object A00;

    public C9TX(Object obj, int i) {
        this.f698$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC89004Da
    public boolean A00(C56K c56k, UserKey userKey) {
        C206949rk c206949rk;
        switch (this.f698$t) {
            case 0:
                B4K b4k = (B4K) this.A00;
                FbUserSession fbUserSession = b4k.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                B4K.A01(fbUserSession, b4k);
                return true;
            case 1:
                boolean zA0Q = C24750yX.A0Q(0, userKey, c56k);
                A19 a19 = (A19) this.A00;
                C182418iB c182418iB = a19.A00;
                if (c182418iB == null) {
                    return false;
                }
                boolean zA00 = c56k.A00(c182418iB.A00);
                C182418iB c182418iB2 = a19.A00;
                if (c182418iB2 == null || (c206949rk = a19.A01) == null) {
                    return zA0Q;
                }
                C201659hZ c201659hZ = c182418iB2.A01;
                boolean z = c182418iB2.A05;
                ThreadKey threadKey = c182418iB2.A00;
                User user = c182418iB2.A02;
                HashSet hashSetA0y = C18N.A0y(c182418iB2.A04);
                C182418iB c182418iB3 = new C182418iB();
                c182418iB3.A01 = c201659hZ;
                c182418iB3.A05 = z;
                c182418iB3.A06 = zA00;
                c182418iB3.A00 = threadKey;
                c182418iB3.A02 = user;
                c182418iB3.A03 = userKey;
                c182418iB3.A04 = Collections.unmodifiableSet(hashSetA0y);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                a19.A00 = c182418iB3;
                if (c182418iB3.A00 != c206949rk.A00.A02) {
                    return zA0Q;
                }
                c206949rk.A01.A02(c182418iB3);
                return zA0Q;
            case 2:
                AnonymousClass624 anonymousClass624 = (AnonymousClass624) this.A00;
                anonymousClass624.A06.execute(new RunnableC21528AQe(anonymousClass624));
                return true;
            default:
                return false;
        }
    }
}
