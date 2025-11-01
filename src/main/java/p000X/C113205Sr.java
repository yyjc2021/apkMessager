package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5Sr */
/* loaded from: classes4.dex */
public final class C113205Sr {
    public C6FA A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C113215Ss A03;
    public final C0WC A04;
    public final C0WF A05;
    public final C113225St A06;

    public C113205Sr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        C0VW c0vw = new C0VW(false);
        this.A04 = c0vw;
        this.A05 = c0vw;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        this.A03 = new C113215Ss((C4KV) C1C7.A02(null, fbUserSession, 16585));
        this.A02 = C273518x.A00(16437);
        this.A06 = (C113225St) C272118f.A01(68529);
    }

    public final C0WF A00() {
        if (this.A00 == null) {
            this.A03.A00().addResultCallback((Executor) this.A02.A00.get(), new C187358rd((Function1) new C186588qH(this, 8), 32));
        }
        return this.A05;
    }

    public boolean A01() {
        return !((Boolean) this.A05.getValue()).booleanValue();
    }
}
