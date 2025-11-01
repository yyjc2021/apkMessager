package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.25A */
/* loaded from: classes2.dex */
public final class C25A {
    public final FbUserSession A00;

    public C25A(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @NeverInline
    public final C28061Ce A00() {
        return C28061Ce.A01.A03(AbstractC28041Cc.A0B.A06("scheduled_breaks/").A06("SCHEDULED_BREAKS_END_TIME_KEY"), ((FbUserSessionImpl) this.A00).A00);
    }

    public final C28061Ce A01() {
        return C28061Ce.A01.A03(AbstractC28041Cc.A0B.A06("scheduled_breaks/").A06("SCHEDULED_BREAKS_ENFORCED_DAYS_KEY"), ((FbUserSessionImpl) this.A00).A00);
    }

    public final C28061Ce A02() {
        return C28061Ce.A01.A03(AbstractC28041Cc.A0B.A06("scheduled_breaks/").A06("SCHEDULED_BREAKS_GUARDIAN_ID_KEY"), ((FbUserSessionImpl) this.A00).A00);
    }

    @NeverInline
    public final C28061Ce A03() {
        return C28061Ce.A01.A03(AbstractC28041Cc.A0B.A06("scheduled_breaks/").A06("SCHEDULED_BREAKS_START_TIME_KEY"), ((FbUserSessionImpl) this.A00).A00);
    }
}
