package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.1fk */
/* loaded from: classes2.dex */
public final class C35301fk {
    public boolean A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C4GU A04;
    public final Set A05;

    public C35301fk(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = C273518x.A00(65663);
        this.A02 = fbUserSession;
        this.A04 = new C63732ub(this, 5);
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A05 = setNewSetFromMap;
    }

    public final synchronized void A00(C4KZ c4kz) {
        C24750yX.A0G(c4kz, 0);
        String str = ((FbUserSessionImpl) this.A02).A00;
        if (!this.A01) {
            ((FbSharedPreferences) this.A03.A00.get()).CmX(this.A04, C28061Ce.A01.A03(AbstractC33181bR.A02, str));
            this.A01 = true;
        }
        if (!this.A00) {
            ((FbSharedPreferences) this.A03.A00.get()).CmX(this.A04, C28061Ce.A01.A03(AbstractC33181bR.A01, str));
            this.A00 = true;
        }
        this.A05.add(c4kz);
    }

    public final synchronized void A01(C4KZ c4kz) {
        C24750yX.A0G(c4kz, 0);
        Set set = this.A05;
        set.remove(c4kz);
        if (set.isEmpty()) {
            String str = ((FbUserSessionImpl) this.A02).A00;
            if (this.A01) {
                C273418w.A0B(this.A03).DH1(this.A04, C28061Ce.A01.A03(AbstractC33181bR.A02, str));
                this.A01 = false;
            }
            if (this.A00) {
                C273418w.A0B(this.A03).DH1(this.A04, C28061Ce.A01.A03(AbstractC33181bR.A01, str));
                this.A00 = false;
            }
        }
    }
}
