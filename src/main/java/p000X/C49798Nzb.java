package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nzb */
/* loaded from: classes9.dex */
public final class C49798Nzb implements C14Z {
    public final C273418w A00;
    public final C46767MOz A01;
    public final Context A02;
    public final FbUserSession A03;

    public C49798Nzb() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A00 = ECF.A0Y();
        FbUserSession fbUserSessionA0B = AbstractC22362AkN.A0B(contextA0D);
        this.A03 = fbUserSessionA0B;
        C47693Mmd c47693Mmd = (C47693Mmd) C1Y5.A00("com_facebook_messaging_mqtt_plugins_interfaces_lifecycle_MessagingMqttLifeCycleInterfaceSpec", "All", new Object[]{fbUserSessionA0B});
        C46767MOz c46767MOz = new C46767MOz();
        c46767MOz.A00 = c47693Mmd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c46767MOz;
    }

    @Override // p000X.C14Z
    public void BxN(C262314h c262314h, long j) {
        C273418w.A0E(this.A00).execute(new RunnableC50114ODa(this, c262314h, j));
    }

    @Override // p000X.C14Z
    public void C0p(long j, String str) {
        C24750yX.A0G(str, 1);
        C273418w.A0E(this.A00).execute(new RunnableC50062OBa(this, j));
    }
}
