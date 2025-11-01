package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1fw */
/* loaded from: classes2.dex */
public final class C35421fw {
    public AbstractC63362tn A00;
    public final FbUserSession A01;
    public final PrivacyContext A02;
    public final Set A03;
    public final C35431fx A04;

    public C35421fw(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A03 = setNewSetFromMap;
        PrivacyContext privacyContext = PrivacyContext.$redex_init_class;
        PrivacyContext privacyContextNewPrivacyContext = PrivacyContext.newPrivacyContext(Collections.singleton("GroupCreationObserver"));
        C24750yX.A0C(privacyContextNewPrivacyContext);
        this.A02 = privacyContextNewPrivacyContext;
        this.A04 = (C35431fx) C1C7.A01(null, null, fbUserSession, 67432);
    }
}
