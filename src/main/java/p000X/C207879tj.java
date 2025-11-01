package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.9tj */
/* loaded from: classes5.dex */
public final class C207879tj {
    public FbUserSession A00;
    public AnonymousClass469 A01;
    public Map A02;
    public Set A03;
    public ExecutorService A04;

    public static final C207879tj A00(Object obj) {
        C207879tj c207879tj = new C207879tj();
        c207879tj.A04 = (ExecutorService) C272118f.A01(16422);
        c207879tj.A01 = (AnonymousClass469) C272118f.A01(16406);
        c207879tj.A02 = AnonymousClass001.A0w();
        c207879tj.A03 = AnonymousClass001.A0x();
        c207879tj.A00 = (FbUserSession) obj;
        Integer num = C1C7.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c207879tj;
    }
}
